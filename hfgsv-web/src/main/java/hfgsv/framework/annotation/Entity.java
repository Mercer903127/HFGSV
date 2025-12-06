package hfgsv.framework.annotation;

// 必须导入的核心类（缺一不可）
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义注解示例（解决ElementType/RetentionPolicy无法解析的问题）
 */
@Documented
@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Entity {
	String tableName() default "";

	String value() default "";
}