package hfgsv.framework.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 项目自定义配置类
 * 用于读取application.yml中的hfgsv配置
 */
@Component
@ConfigurationProperties(prefix = "hfgsv")
public class HfgsvConfig {
    
    /**
     * 虚拟登录开关
     * true: 启用虚拟登录，直接进入系统
     * false: 使用真实登录流程
     */
    private boolean dummylogin = true; // 默认值设置为true
    
    /**
     * 获取虚拟登录开关状态
     * @return 是否启用虚拟登录
     */
    public boolean isDummylogin() {
        return dummylogin;
    }
    
    /**
     * 设置虚拟登录开关状态
     * @param dummylogin 是否启用虚拟登录
     */
    public void setDummylogin(boolean dummylogin) {
        this.dummylogin = dummylogin;
    }
}