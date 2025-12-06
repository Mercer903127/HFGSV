package hfgsv.framework.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import hfgsv.framework.resolver.ReqPackageResolver;
import lombok.Data;

@Configuration  // 配置类标识
@ConfigurationProperties(prefix = "cors")  // 绑定cors前缀配置
@Data  // Lombok生成getter/setter
public class WebConfig implements WebMvcConfigurer {
	// ------------------- 原CorsConfig的字段和Bean -------------------
	private String allowedOrigins;
	private String allowedMethods;
	private String allowedHeaders;
	private boolean allowCredentials;
	private long maxAge;

	@Bean
	public CorsFilter corsFilter() {
		CorsConfiguration config = new CorsConfiguration();

		// 允许的源：配置缺失时给默认值
		if (allowedOrigins != null && !allowedOrigins.isEmpty()) {
			for (String origin : allowedOrigins.split(",")) {
				config.addAllowedOriginPattern(origin);
			}
		} else {
			config.addAllowedOriginPattern("*"); // 开发环境临时默认值
		}

		// 允许的请求方法：配置缺失时给默认值
		if (allowedMethods != null && !allowedMethods.isEmpty()) {
			for (String method : allowedMethods.split(",")) {
				config.addAllowedMethod(method);
			}
		} else {
			config.addAllowedMethod("*");
		}

		// 允许的请求头：配置缺失时给默认值
		config.addAllowedHeader(allowedHeaders != null ? allowedHeaders : "*");
		config.setAllowCredentials(allowCredentials);
		config.setMaxAge(maxAge > 0 ? maxAge : 3600); // 默认缓存1小时

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", config);

		return new CorsFilter(source);
	}

	// 注入Spring容器中所有的HttpMessageConverter（推荐，自动包含Jackson）
	@Autowired
	private List<HttpMessageConverter<?>> messageConverters;

	@Override
	public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
		resolvers.add(new ReqPackageResolver(messageConverters));
	}
}
