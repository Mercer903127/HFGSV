package hfgsv.app.proto.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hfgsv.app.proto.form.Proto01Form;
import hfgsv.app.proto.service.Proto01Service;
import hfgsv.db.entity.amg.AMGUser;
import hfgsv.framework.base.ControllerBase;
import hfgsv.framework.payload.ReqPackage;
import hfgsv.framework.payload.ResPackage;

@RestController
@RequestMapping(value = "/proto01")
public class Proto01Controller extends ControllerBase<Proto01Form> {

	@Autowired
	private Proto01Service service;
	/**
	 * 统一入口
	 */
	@Override
	public ResPackage<?> dispatchAction(ReqPackage<Proto01Form> reqPackage) {
		// 1. 从ReqPackage中获取eventId（或从form中获取）
		String eventId = reqPackage.getEventId(); // 你单独添加的eventId成员
		// 备用：从form中获取eventId（FormBase已定义eventId）
		// String eventId = reqPackage.getForm().getEventId();

		// 2. 根据eventId分发业务逻辑
		return switch (eventId) {
			case "Proto01_E01" -> handleHello(reqPackage);
			case "Proto01_E02" -> handleUser(reqPackage);
			case "error" -> handleError();
			default -> ResPackage.error("无效的eventId：" + eventId);
		};
	}

	/**
	 * 处理hello逻辑
	 */
	private ResPackage<Proto01Form> handleHello(ReqPackage<Proto01Form> reqPackage) {
		// 从form中获取name参数（Proto01Form无name？可临时从request取或扩展Form）
		Proto01Form form = reqPackage.getForm();
		String name = reqPackage.getRequest().getParameter("name");
		String msg = "Hello, " + (name == null ? "前端小伙伴" : name) + "！";
		List<AMGUser> l = service.protoSearch();
		l.size();
		form.setMessage(msg);
		return ResPackage.success(form); 
	}

	/**
	 * 处理user逻辑
	 */
	private ResPackage<Proto01Form> handleUser(ReqPackage<Proto01Form> reqPackage) {
		// 从Proto01Form中获取参数（已通过RequestBody解析）
		Proto01Form form = reqPackage.getForm();
		form.setMessage("用户信息已接收");

		return ResPackage.success(form); 
	}

	/**
	 * 处理error逻辑
	 */
	private ResPackage<Void> handleError() {
		return ResPackage.error("模拟错误：参数不能为空");
	}
}
