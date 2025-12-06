package hfgsv.framework.resolver;

import org.springframework.core.MethodParameter;
import org.springframework.core.ResolvableType;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.util.Assert;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

import hfgsv.framework.base.FormBase;
import hfgsv.framework.payload.ReqPackage;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ReqPackageResolver implements HandlerMethodArgumentResolver {

	private final List<HttpMessageConverter<?>> messageConverters;

	public ReqPackageResolver(List<HttpMessageConverter<?>> messageConverters) {
		Assert.notEmpty(messageConverters, "HttpMessageConverter列表不能为空");
		this.messageConverters = messageConverters;
	}

	@Override
	public boolean supportsParameter(MethodParameter parameter) {
		return ReqPackage.class.isAssignableFrom(parameter.getParameterType());
	}

	@Override
	public Object resolveArgument(MethodParameter parameter,
			ModelAndViewContainer mavContainer,
			NativeWebRequest webRequest,
			WebDataBinderFactory binderFactory) throws Exception {

		// 1. 获取Servlet原生对象
		HttpServletRequest request = webRequest.getNativeRequest(HttpServletRequest.class);
		HttpServletResponse response = webRequest.getNativeResponse(HttpServletResponse.class);
		HttpSession session = request.getSession();

		// 2. 解析ReqPackage的实际泛型类型（核心修复）
		Class<?> formClass = getActualFormClass(parameter);
		if (formClass == null || !FormBase.class.isAssignableFrom(formClass)) {
			throw new IllegalArgumentException("ReqPackage的泛型参数必须是FormBase的子类");
		}

		// 3. 解析RequestBody为泛型T（兼容GET/POST）
		FormBase form = null;
		if (request.getContentType() != null &&
				request.getContentType().contains("application/json") &&
				request.getContentLength() > 0) {
			form = (FormBase) readRequestBody(request, formClass);
		}

		// 4. 封装ReqPackage
		ReqPackage<FormBase> reqPackage = new ReqPackage<>();
		reqPackage.setRequest(request);
		reqPackage.setResponse(response);
		reqPackage.setSession(session);
		reqPackage.setForm(form);

		// 从form或URL参数获取eventId
		String eventId = (form != null && form.getEventId() != null)
				? form.getEventId()
				: request.getParameter("eventId");
		reqPackage.setEventId(eventId);

		return reqPackage;
	}

	/**
	 * 解析ReqPackage的实际泛型参数类型（兼容TypeVariable）
	 */
	private Class<?> getActualFormClass(MethodParameter parameter) {
		Type genericType = parameter.getGenericParameterType();
		if (!(genericType instanceof ParameterizedType)) {
			return null;
		}

		Type[] typeArguments = ((ParameterizedType) genericType).getActualTypeArguments();
		if (typeArguments.length == 0) {
			return null;
		}
		Type formType = typeArguments[0];

		// 直接Class类型
		if (formType instanceof Class<?>) {
			return (Class<?>) formType;
		}

		// TypeVariable类型（如ControllerBase<T>）
		if (formType instanceof TypeVariable<?>) {
			Class<?> controllerClass = parameter.getContainingClass();
			ResolvableType superType = ResolvableType.forClass(controllerClass).getSuperType();
			Class<?> superRawType = superType.resolve();
			if (superRawType == null) {
				return null;
			}

			TypeVariable<?>[] superTypeVariables = superRawType.getTypeParameters();
			ResolvableType[] superActualGenerics = superType.getGenerics();
			TypeVariable<?> targetVariable = (TypeVariable<?>) formType;

			for (int i = 0; i < superTypeVariables.length; i++) {
				if (superTypeVariables[i].getName().equals(targetVariable.getName())) {
					return superActualGenerics[i].resolve();
				}
			}
		}

		return null;
	}

	/**
	 * 解析请求体（仅JSON）
	 */
	@SuppressWarnings("unchecked")
	private Object readRequestBody(HttpServletRequest request, Class<?> targetClass) throws IOException {
		ServletServerHttpRequest inputMessage = new ServletServerHttpRequest(request);
		MediaType contentType = inputMessage.getHeaders().getContentType();

		for (HttpMessageConverter<?> converter : this.messageConverters) {
			if (converter.canRead(targetClass, contentType)) {
				return ((HttpMessageConverter<Object>) converter).read(targetClass, inputMessage);
			}
		}

		throw new HttpMessageNotReadableException(
				"No HttpMessageConverter found for type [" + targetClass.getName() + "]", inputMessage);
	}
}