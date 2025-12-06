package hfgsv.app.auth.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hfgsv.framework.payload.ResPackage;

/**
 * 登录控制器
 * 用于处理正式登录请求
 * 目前暂未实现具体功能
 */
@RestController
@RequestMapping(value = "/login")
public class LoginController {
	
	/**
	 * 登录接口
	 * 暂时返回未实现的提示
	 */
	@RequestMapping
	public ResPackage<String> login() {
		// 目前暂不实现具体登录功能
		return ResPackage.success("登录接口暂未实现");
	}
}