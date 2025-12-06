package hfgsv.app.auth.form;

import hfgsv.framework.base.FormBase;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 虚拟登录表单类
 * 用于处理虚拟登录请求的表单数据
 */
@Data
@EqualsAndHashCode(callSuper=true)
public class DummyForm extends FormBase {
    // 可以根据需要添加字段
}