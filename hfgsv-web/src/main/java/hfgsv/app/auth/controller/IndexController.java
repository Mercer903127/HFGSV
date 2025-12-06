package hfgsv.app.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hfgsv.app.auth.form.IndexForm;
import hfgsv.framework.base.ControllerBase;
import hfgsv.framework.config.HfgsvConfig;
import hfgsv.framework.payload.ReqPackage;
import hfgsv.framework.payload.ResPackage;

/**
 * 首页控制器
 * 处理根路径请求，并根据配置决定重定向目标
 */
@RestController
@RequestMapping(value = "/")
public class IndexController extends ControllerBase<IndexForm> {

    @Autowired
    private HfgsvConfig hfgsvConfig;
    
    /**
     * 分发处理根路径请求
     * 根据dummylogin配置决定重定向目标
     */
    @Override
    public ResPackage<?> dispatchAction(ReqPackage<IndexForm> reqPackage) {
        // 创建响应数据
        IndexResponse response = new IndexResponse();
        
        // 设置是否启用虚拟登录
        response.setDummylogin(hfgsvConfig.isDummylogin());
        
        // 根据配置设置重定向URL
        if (hfgsvConfig.isDummylogin()) {
            response.setRedirectUrl("/dummylogin");
            response.setMessage("系统启用了虚拟登录模式，将重定向到虚拟登录页面");
        } else {
            response.setRedirectUrl("/login");
            response.setMessage("系统未启用虚拟登录，将重定向到登录页面");
        }
        
        return ResPackage.success(response);
    }
    
    /**
     * 首页响应内部类
     */
    public static class IndexResponse {
        private boolean dummylogin; // 是否启用虚拟登录
        private String redirectUrl;  // 重定向URL
        private String message;      // 提示消息
        
        // getter和setter方法
        public boolean isDummylogin() {
            return dummylogin;
        }
        
        public void setDummylogin(boolean dummylogin) {
            this.dummylogin = dummylogin;
        }
        
        public String getRedirectUrl() {
            return redirectUrl;
        }
        
        public void setRedirectUrl(String redirectUrl) {
            this.redirectUrl = redirectUrl;
        }
        
        public String getMessage() {
            return message;
        }
        
        public void setMessage(String message) {
            this.message = message;
        }
    }
}