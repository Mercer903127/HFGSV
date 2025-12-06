package hfgsv.framework.constant;

import java.time.format.DateTimeFormatter;

/**
 * 日期格式常量类
 * 统一管理所有日期时间格式字符串 + 对应的DateTimeFormatter（线程安全）
 *
 * @author 开发者
 * @date 2025/12/05
 */
public final class DateFormatConstant {
	// ============================ 完整日期时间（年月日时分秒） ============================
	/**
	 * 完整日期时间（带毫秒）- 斜杠分隔：yyyy/MM/dd HH:mm:ss.SSS
	 * 场景：审计字段（crt_date/upd_date）、精准日志时间
	 */
	public static final String DATETIME_FULL_WITH_MILLIS_SLASH = "yyyy/MM/dd HH:mm:ss.SSS";
	/**
	 * 完整日期时间（不带毫秒）- 斜杠分隔：yyyy/MM/dd HH:mm:ss
	 * 场景：普通业务操作时间、订单创建时间
	 */
	public static final String DATETIME_FULL_WITHOUT_MILLIS_SLASH = "yyyy/MM/dd HH:mm:ss";
	/**
	 * 完整日期时间（带毫秒）- 横线分隔：yyyy-MM-dd HH:mm:ss.SSS
	 * 场景：接口交互、JSON返回时间
	 */
	public static final String DATETIME_FULL_WITH_MILLIS_HYPHEN = "yyyy-MM-dd HH:mm:ss.SSS";
	/**
	 * 完整日期时间（不带毫秒）- 横线分隔：yyyy-MM-dd HH:mm:ss
	 * 场景：报表统计、导出文件时间
	 */
	public static final String DATETIME_FULL_WITHOUT_MILLIS_HYPHEN = "yyyy-MM-dd HH:mm:ss";
	/**
	 * 完整日期时间（无秒）- 斜杠分隔：yyyy/MM/dd HH:mm
	 * 场景：粗略时间展示、筛选条件（按小时）
	 */
	public static final String DATETIME_NO_SECOND_SLASH = "yyyy/MM/dd HH:mm";

	// ============================ 仅日期 ============================
	/**
	 * 仅日期 - 斜杠分隔：yyyy/MM/dd
	 * 场景：生日、入职日期、报表日期维度
	 */
	public static final String DATE_ONLY_SLASH = "yyyy/MM/dd";
	/**
	 * 仅日期 - 横线分隔：yyyy-MM-dd
	 * 场景：HTTP请求参数、数据库查询条件
	 */
	public static final String DATE_ONLY_HYPHEN = "yyyy-MM-dd";

	// ============================ 仅时间 ============================
	/**
	 * 仅时间（带毫秒）：HH:mm:ss.SSS
	 * 场景：耗时统计、精准操作时长
	 */
	public static final String TIME_FULL_WITH_MILLIS = "HH:mm:ss.SSS";
	/**
	 * 仅时间（不带毫秒）：HH:mm:ss
	 * 场景：打卡时间、活动开始/结束时间
	 */
	public static final String TIME_FULL_WITHOUT_MILLIS = "HH:mm:ss";
	/**
	 * 仅时间（无秒）：HH:mm
	 * 场景：预约时间、提醒时间
	 */
	public static final String TIME_NO_SECOND = "HH:mm";

	// ============================ 对应DateTimeFormatter（与字符串常量一一对应）
	// ============================
	public static final DateTimeFormatter DATETIME_FULL_WITH_MILLIS_SLASH_FORMATTER = DateTimeFormatter
			.ofPattern(DATETIME_FULL_WITH_MILLIS_SLASH);
	public static final DateTimeFormatter DATETIME_FULL_WITHOUT_MILLIS_SLASH_FORMATTER = DateTimeFormatter
			.ofPattern(DATETIME_FULL_WITHOUT_MILLIS_SLASH);
	public static final DateTimeFormatter DATETIME_FULL_WITH_MILLIS_HYPHEN_FORMATTER = DateTimeFormatter
			.ofPattern(DATETIME_FULL_WITH_MILLIS_HYPHEN);
	public static final DateTimeFormatter DATETIME_FULL_WITHOUT_MILLIS_HYPHEN_FORMATTER = DateTimeFormatter
			.ofPattern(DATETIME_FULL_WITHOUT_MILLIS_HYPHEN);
	public static final DateTimeFormatter DATETIME_NO_SECOND_SLASH_FORMATTER = DateTimeFormatter
			.ofPattern(DATETIME_NO_SECOND_SLASH);

	public static final DateTimeFormatter DATE_ONLY_SLASH_FORMATTER = DateTimeFormatter.ofPattern(DATE_ONLY_SLASH);
	public static final DateTimeFormatter DATE_ONLY_HYPHEN_FORMATTER = DateTimeFormatter.ofPattern(DATE_ONLY_HYPHEN);

	public static final DateTimeFormatter TIME_FULL_WITH_MILLIS_FORMATTER = DateTimeFormatter
			.ofPattern(TIME_FULL_WITH_MILLIS);
	public static final DateTimeFormatter TIME_FULL_WITHOUT_MILLIS_FORMATTER = DateTimeFormatter
			.ofPattern(TIME_FULL_WITHOUT_MILLIS);
	public static final DateTimeFormatter TIME_NO_SECOND_FORMATTER = DateTimeFormatter.ofPattern(TIME_NO_SECOND);

	// ============================ 私有构造器：禁止实例化 ============================
	private DateFormatConstant() {
		throw new UnsupportedOperationException("DateConstant 是常量类，禁止实例化！");
	}
}