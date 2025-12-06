package hfgsv.framework.util;

import hfgsv.framework.constant.TimeZoneEnum;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;

import org.springframework.stereotype.Component;

/**
 * 日期时间格式化工具类
 * 核心特性：
 * 1. 线程安全（基于Java8+ DateTimeFormatter）；
 * 2. 依赖DateConstant管理格式常量，TimeZoneEnum管理时区；
 * 3. 空值兜底、异常友好处理；
 * 4. 兼容原有方法，扩展时区选型能力。
 *
 * @author 开发者
 * @date 2025/12/05
 */
@Component
public final class DateFormatUtil {
	/**
	 * 默认时区：东八区（关联枚举，避免硬编码）
	 */
	public static final TimeZoneEnum DEFAULT_TIME_ZONE = TimeZoneEnum.SHANGHAI;

	// ============================ 私有构造器：防止工具类被实例化 ============================
	private DateFormatUtil() {
		throw new UnsupportedOperationException("DateFormatUtil 是工具类，禁止实例化！");
	}

	// ============================ 核心工具方法（保留原有逻辑，替换常量引用） ============================

	/**
	 * 获取当前系统时间（默认时区：东八区）
	 */
	public static LocalDateTime getCurrentLocalDateTime() {
		return getCurrentLocalDateTime(DEFAULT_TIME_ZONE);
	}

	/**
	 * 扩展：获取指定时区的当前系统时间
	 */
	public static LocalDateTime getCurrentLocalDateTime(TimeZoneEnum timeZone) {
		TimeZoneEnum targetZone = Objects.requireNonNullElse(timeZone, DEFAULT_TIME_ZONE);
		return LocalDateTime.now(targetZone.getZoneId());
	}

	/**
	 * 获取当前时间的指定格式字符串（默认时区：东八区）
	 *
	 * @param formatStr 日期格式字符串（如 DateConstant.DATETIME_FULL_WITH_MILLIS_SLASH）
	 * @return 格式化后的时间字符串
	 */
	public static String getCurrentTimeStr(String formatStr) {
		return getCurrentTimeStr(formatStr, DEFAULT_TIME_ZONE);
	}

	/**
	 * 扩展：获取指定时区的当前时间字符串
	 */
	public static String getCurrentTimeStr(String formatStr, TimeZoneEnum timeZone) {
		return formatLocalDateTime(getCurrentLocalDateTime(timeZone), formatStr);
	}

	/**
	 * 获取当前时间的指定格式字符串（默认时区：东八区）
	 *
	 * @param formatter DateTimeFormatter（如 DateConstant.DATETIME_FULL_WITH_MILLIS_SLASH_FORMATTER）
	 * @return 格式化后的时间字符串
	 */
	public static String getCurrentTimeStr(DateTimeFormatter formatter) {
		return getCurrentTimeStr(formatter, DEFAULT_TIME_ZONE);
	}

	/**
	 * 扩展：获取指定时区的当前时间字符串
	 */
	public static String getCurrentTimeStr(DateTimeFormatter formatter, TimeZoneEnum timeZone) {
		return formatLocalDateTime(getCurrentLocalDateTime(timeZone), formatter);
	}

	/**
	 * LocalDateTime 转 指定格式的字符串
	 *
	 * @param time      待格式化的LocalDateTime（null返回空字符串）
	 * @param formatStr 日期格式字符串（推荐用DateConstant常量）
	 * @return 格式化后的字符串
	 */
	public static String formatLocalDateTime(LocalDateTime time, String formatStr) {
		if (Objects.isNull(time) || Objects.isNull(formatStr) || formatStr.isBlank()) {
			return "";
		}
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formatStr);
		return time.format(formatter);
	}

	/**
	 * LocalDateTime 转 指定格式的字符串
	 *
	 * @param time      待格式化的LocalDateTime（null返回空字符串）
	 * @param formatter DateTimeFormatter（推荐用DateConstant常量）
	 * @return 格式化后的字符串
	 */
	public static String formatLocalDateTime(LocalDateTime time, DateTimeFormatter formatter) {
		if (Objects.isNull(time) || Objects.isNull(formatter)) {
			return "";
		}
		return time.format(formatter);
	}

	/**
	 * 字符串 转 LocalDateTime（默认时区：东八区）
	 *
	 * @param timeStr   时间字符串（如 "2025/12/05 16:30:45.123"）
	 * @param formatStr 日期格式字符串（推荐用DateConstant常量）
	 * @return LocalDateTime（解析失败返回null）
	 */
	public static LocalDateTime parseToLocalDateTime(String timeStr, String formatStr) {
		return parseToLocalDateTime(timeStr, formatStr, DEFAULT_TIME_ZONE);
	}

	/**
	 * 扩展：指定时区解析字符串为LocalDateTime
	 */
	public static LocalDateTime parseToLocalDateTime(String timeStr, String formatStr, TimeZoneEnum timeZone) {
		if (Objects.isNull(timeStr) || timeStr.isBlank() || Objects.isNull(formatStr) || formatStr.isBlank()) {
			return null;
		}
		TimeZoneEnum targetZone = Objects.requireNonNullElse(timeZone, DEFAULT_TIME_ZONE);
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formatStr).withZone(targetZone.getZoneId());
			return LocalDateTime.parse(timeStr, formatter);
		} catch (DateTimeParseException e) {
			System.err.println("日期字符串解析失败！timeStr=" + timeStr + ", formatStr=" + formatStr + ", 时区=" + targetZone.getDesc() + ", 异常：" + e.getMessage());
			return null;
		}
	}

	/**
	 * 字符串 转 LocalDateTime（默认时区：东八区）
	 *
	 * @param timeStr   时间字符串
	 * @param formatter DateTimeFormatter（推荐用DateConstant常量）
	 * @return LocalDateTime（解析失败返回null）
	 */
	public static LocalDateTime parseToLocalDateTime(String timeStr, DateTimeFormatter formatter) {
		return parseToLocalDateTime(timeStr, formatter, DEFAULT_TIME_ZONE);
	}

	/**
	 * 扩展：指定时区解析字符串为LocalDateTime
	 */
	public static LocalDateTime parseToLocalDateTime(String timeStr, DateTimeFormatter formatter, TimeZoneEnum timeZone) {
		if (Objects.isNull(timeStr) || timeStr.isBlank() || Objects.isNull(formatter)) {
			return null;
		}
		TimeZoneEnum targetZone = Objects.requireNonNullElse(timeZone, DEFAULT_TIME_ZONE);
		try {
			return LocalDateTime.parse(timeStr, formatter.withZone(targetZone.getZoneId()));
		} catch (DateTimeParseException e) {
			System.err.println("日期字符串解析失败！timeStr=" + timeStr + ", formatter=" + formatter + ", 时区=" + targetZone.getDesc() + ", 异常：" + e.getMessage());
			return null;
		}
	}

	// ============================ 新增：时区转换工具方法（补充枚举能力） ============================
	/**
	 * LocalDateTime 转换为指定时区的LocalDateTime
	 */
	public static LocalDateTime convertTimeZone(LocalDateTime time, TimeZoneEnum sourceZone, TimeZoneEnum targetZone) {
		if (Objects.isNull(time)) {
			return null;
		}
		TimeZoneEnum srcZone = Objects.requireNonNullElse(sourceZone, DEFAULT_TIME_ZONE);
		TimeZoneEnum tgtZone = Objects.requireNonNullElse(targetZone, DEFAULT_TIME_ZONE);
		// 先转ZonedDateTime，再转目标时区，最后转回LocalDateTime
		return time.atZone(srcZone.getZoneId())
				.withZoneSameInstant(tgtZone.getZoneId())
				.toLocalDateTime();
	}
}