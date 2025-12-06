package hfgsv.app.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hfgsv.app.auth.form.DummyForm;
import hfgsv.db.entity.amg.AMGUser;
import hfgsv.db.mapper.entityMapper.amg.AMGUserMapper;
import hfgsv.framework.base.ControllerBase;
import hfgsv.framework.payload.ReqPackage;
import hfgsv.framework.payload.ResPackage;

import java.util.ArrayList;
import java.util.List;

/**
 * 虚拟登录控制器
 * 用于处理虚拟登录模式下的用户数据获取
 */
@RestController
@RequestMapping(value = "/dummy")
public class DummyController extends ControllerBase<DummyForm> {

    @Autowired
    private AMGUserMapper userMapper; // AMG用户Mapper，用于从数据库获取用户数据
    
    /**
     * 分发处理虚拟登录请求
     * 获取所有用户数据并返回
     */
    @Override
    public ResPackage<?> dispatchAction(ReqPackage<DummyForm> reqPackage) {
        // 从数据库获取所有用户数据
        List<AMGUser> userList = userMapper.selectAll();
        
        // 如果数据库中没有用户数据，创建模拟的AMGUser数据
        if (userList == null || userList.isEmpty()) {
            userList = new ArrayList<>();
            
            // 创建模拟的管理员用户
            AMGUser adminUser = new AMGUser();
            adminUser.setUserId("1");
            adminUser.setFName("管理员");
            adminUser.setPName("用户");
            adminUser.setHfgId("admin@example.com");
            adminUser.setAthId("管理员");
            userList.add(adminUser);
            
            // 创建模拟的普通用户
            AMGUser regularUser = new AMGUser();
            regularUser.setUserId("2");
            regularUser.setFName("普通");
            regularUser.setPName("用户");
            regularUser.setHfgId("user1@example.com");
            regularUser.setAthId("普通用户");
            userList.add(regularUser);
        }
        
        // 直接返回AMGUser列表给前端页面
        return ResPackage.success(userList);
    }
    

}