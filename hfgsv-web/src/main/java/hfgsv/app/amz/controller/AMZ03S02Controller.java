package hfgsv.app.amz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hfgsv.app.amz.form.AMZ03S02Form;
import hfgsv.app.amz.service.AMZ03S02InsertService;
import hfgsv.framework.base.ControllerBase;
import hfgsv.framework.payload.ReqPackage;
import hfgsv.framework.payload.ResPackage;

@RestController
@RequestMapping(value = "/AMZ03S02")
public class AMZ03S02Controller extends ControllerBase<AMZ03S02Form>{
	private final static String AMZ03S02_E01 = "AMZ03S02_E01";
	private final static String AMZ03S02_E02 = "AMZ03S02_E02";

	@Autowired
	AMZ03S02InsertService insertService;

	@Override
	public ResPackage<?> dispatchAction(ReqPackage<AMZ03S02Form> reqPackage) {
		// 1. 从ReqPackage中获取eventId（或从form中获取）
		String eventId = reqPackage.getEventId(); // 你单独添加的eventId成员
		// 备用：从form中获取eventId（FormBase已定义eventId）
		// String eventId = reqPackage.getForm().getEventId();

		// 2. 根据eventId分发业务逻辑
		return switch (eventId) {
			case AMZ03S02_E01 -> handleInit(reqPackage);
			case AMZ03S02_E02 -> handleInsert(reqPackage);

			default -> ResPackage.error("无效的eventId：" + eventId);
		};
	}

	/**
	 * 处理init逻辑
	 */
	private ResPackage<AMZ03S02Form> handleInit(ReqPackage<AMZ03S02Form> reqPackage) {
		AMZ03S02Form form = reqPackage.getForm();

		return ResPackage.success(form); 
	}

	/**
	 * 处理insert逻辑
	 */
	private ResPackage<AMZ03S02Form> handleInsert(ReqPackage<AMZ03S02Form> reqPackage) {
		AMZ03S02Form form = reqPackage.getForm();
		insertService.insertUser(form);
		return ResPackage.success(form); 
	}
}
