package hfgsv.framework.base;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import hfgsv.framework.payload.ReqPackage;
import hfgsv.framework.payload.ResPackage;

@RestController
public abstract class ControllerBase<T extends FormBase> {

	@RequestMapping( method = { RequestMethod.GET, RequestMethod.POST })
	public ResPackage<?> handleRequest(ReqPackage<T> reqPackage){
		// some init method
		return dispatchAction(reqPackage);
	}

	public abstract ResPackage<?> dispatchAction(ReqPackage<T> reqPackage);
}