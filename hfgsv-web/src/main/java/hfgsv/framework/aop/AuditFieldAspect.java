package hfgsv.framework.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import hfgsv.db.entity.base.EntityBase;
import hfgsv.framework.constant.DateFormatConstant;
import hfgsv.framework.util.DateFormatUtil;

/**
 * 审计字段自动填充AOP：适配String类型日期（yyyy/MM/dd HH:mm:ss.SSS）
 */
@Aspect
@Component
public class AuditFieldAspect {

	/**
	 * 切入点：拦截所有Mapper的新增（insert*）和更新（update*）方法
	 * 且方法参数包含 EntityBase 子类
	 */
	@Pointcut("execution(* hfgsv.db.mapper..*Mapper.insert*(..)) || execution(* hfgsv.db.mapper..*Mapper.update*(..))")
	public void auditPointcut() {
	}

	/**
	 * 前置通知：填充审计字段（重点修改日期赋值逻辑）
	 */
	@Before("auditPointcut()")
	public void fillAuditFields(JoinPoint joinPoint) {
		// 1. 获取方法参数
		Object[] args = joinPoint.getArgs();
		if (args == null || args.length == 0) {
			return;
		}
		Object param = args[0];
		if (!(param instanceof EntityBase entityBase)) {
			return; // 非EntityBase子类，不处理
		}

		String currentUserId = "";
		String currentEventId = "";
		String currentTimeStr = DateFormatUtil.getCurrentTimeStr(DateFormatConstant.DATETIME_FULL_WITH_MILLIS_SLASH);

		entityBase.setUpdUserId(currentUserId);
		entityBase.setUpdEventId(currentEventId);
		entityBase.setUpdDate(currentTimeStr); // String类型日期
		// 4. 区分新增/更新，填充字段
		String methodName = joinPoint.getSignature().getName();
		if (methodName.startsWith("insert")) {
			// 新增：创建字段 + 更新字段都赋值
			entityBase.setCrtUserId(currentUserId);
			entityBase.setCrtEventId(currentEventId);
			entityBase.setCrtDate(currentTimeStr); // String类型日期
		}
	}
}