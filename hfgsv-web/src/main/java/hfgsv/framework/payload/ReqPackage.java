package hfgsv.framework.payload;

import hfgsv.framework.base.FormBase;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.Data;

@Data
public class ReqPackage<T extends FormBase> {
	private HttpServletRequest request;
	private HttpServletResponse response;
	private HttpSession session;
	private T form; // 泛型表单（RequestBody）
	private String eventId;
}
