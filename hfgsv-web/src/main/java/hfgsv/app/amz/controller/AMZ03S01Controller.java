package hfgsv.app.amz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hfgsv.app.amz.form.AMZ03S01Form;
import hfgsv.app.amz.service.AMZ03S01InitService;
import hfgsv.app.amz.service.AMZ03S01SearchService;
import hfgsv.framework.base.ControllerBase;
import hfgsv.framework.payload.ReqPackage;
import hfgsv.framework.payload.ResPackage;

@RestController
@RequestMapping(value = "/AMZ03S01")
public class AMZ03S01Controller extends ControllerBase<AMZ03S01Form> {
	private final static String AMZ03S01_E01 = "AMZ03S01_E01";
	private final static String AMZ03S01_E02 = "AMZ03S01_E02";

	@Autowired
	AMZ03S01InitService initService;

	@Autowired
	AMZ03S01SearchService searchSerive;

	@Override
	public ResPackage<?> dispatchAction(ReqPackage<AMZ03S01Form> reqPackage) {
		String eventId = reqPackage.getEventId();

		return switch (eventId) {
			case AMZ03S01_E01 -> handleInit(reqPackage);
			case AMZ03S01_E02 -> handleSearch(reqPackage);

			default -> ResPackage.error("无效的eventId：" + eventId);
		};
	}

	/**
	 * 处理init逻辑
	 */
	private ResPackage<AMZ03S01Form> handleInit(ReqPackage<AMZ03S01Form> reqPackage) {
		AMZ03S01Form form = reqPackage.getForm();

		return ResPackage.success(form);
	}

	/**
	 * 处理Search逻辑
	 */
	private ResPackage<AMZ03S01Form> handleSearch(ReqPackage<AMZ03S01Form> reqPackage) {
		AMZ03S01Form form = reqPackage.getForm();

		return ResPackage.success(form);
	}
}
