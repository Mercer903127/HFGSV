package hfgsv.framework.util;

import hfgsv.framework.constant.DecimalFormatConstant;

import java.math.BigDecimal;
import java.math.RoundingMode; // 新增导入：推荐的枚举类
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 数字格式化工具类
 * 核心特性：
 * 1. 基于DecimalFormatConstant，统一格式规范；
 * 2. 空值兜底、异常友好处理，避免NPE/解析异常；
 * 3. 适配多线程场景（ThreadLocal封装格式器）；
 * 4. 补充常用数字处理方法（保留小数、四舍五入、金额格式化等）；
 * 5. 兼容Java 9+：使用RoundingMode枚举替代废弃的BigDecimal常量。
 *
 * @author 开发者
 * @date 2025/12/05
 */
public final class DecimalUtil {
	// ============================ 线程安全的格式器封装（避免多线程问题） ============================
	/**
	 * 金额格式器（千分位+2位小数）- ThreadLocal封装，多线程安全
	 */
	private static final ThreadLocal<DecimalFormat> AMOUNT_TWO_DECIMAL_THOUSAND_SEP_FORMATTER = ThreadLocal
			.withInitial(() -> new DecimalFormat(DecimalFormatConstant.AMOUNT_TWO_DECIMAL_THOUSAND_SEP));
	/**
	 * 百分比格式器（2位小数）- ThreadLocal封装，多线程安全
	 */
	private static final ThreadLocal<DecimalFormat> PERCENT_TWO_DECIMAL_FORMATTER = ThreadLocal
			.withInitial(() -> new DecimalFormat(DecimalFormatConstant.PERCENT_TWO_DECIMAL));

	// ============================ 私有构造器：防止工具类被实例化 ============================
	private DecimalUtil() {
		throw new UnsupportedOperationException("DecimalUtil 是工具类，禁止实例化！");
	}

	// ============================ 核心格式化方法（数字 → 字符串） ============================
	/**
	 * 数字格式化：使用指定格式字符串
	 * 
	 * @param number    待格式化数字（null返回空字符串）
	 * @param formatStr 格式字符串（推荐用DecimalFormatConstant常量）
	 * @return 格式化后的字符串
	 */
	public static String format(Number number, String formatStr) {
		// 空值兜底
		if (Objects.isNull(number) || Objects.isNull(formatStr) || formatStr.isBlank()) {
			return "";
		}
		// 局部创建格式器（避免多线程问题）
		DecimalFormat formatter = new DecimalFormat(formatStr);
		try {
			return formatter.format(number);
		} catch (IllegalArgumentException e) {
			System.err.println("数字格式化失败！number=" + number + ", formatStr=" + formatStr + ", 异常：" + e.getMessage());
			return "";
		}
	}

	/**
	 * 数字格式化：使用指定DecimalFormat实例
	 * 
	 * @param number    待格式化数字（null返回空字符串）
	 * @param formatter DecimalFormat实例（推荐用DecimalFormatConstant常量）
	 * @return 格式化后的字符串
	 */
	public static String format(Number number, DecimalFormat formatter) {
		if (Objects.isNull(number) || Objects.isNull(formatter)) {
			return "";
		}
		try {
			return formatter.format(number);
		} catch (IllegalArgumentException e) {
			System.err.println("数字格式化失败！number=" + number + ", formatter=" + formatter + ", 异常：" + e.getMessage());
			return "";
		}
	}

	// ============================ 核心解析方法（字符串 → 数字） ============================
	/**
	 * 字符串解析为数字：使用指定格式字符串
	 * 
	 * @param numStr    待解析字符串（null/空返回null）
	 * @param formatStr 格式字符串（推荐用DecimalFormatConstant常量）
	 * @return 解析后的Number（失败返回null）
	 */
	public static Number parse(String numStr, String formatStr) {
		if (Objects.isNull(numStr) || numStr.isBlank() || Objects.isNull(formatStr) || formatStr.isBlank()) {
			return null;
		}
		DecimalFormat formatter = new DecimalFormat(formatStr);
		try {
			return formatter.parse(numStr);
		} catch (ParseException | IllegalArgumentException e) {
			System.err.println("数字解析失败！numStr=" + numStr + ", formatStr=" + formatStr + ", 异常：" + e.getMessage());
			return null;
		}
	}

	/**
	 * 字符串解析为数字：使用指定DecimalFormat实例
	 * 
	 * @param numStr    待解析字符串（null/空返回null）
	 * @param formatter DecimalFormat实例（推荐用DecimalFormatConstant常量）
	 * @return 解析后的Number（失败返回null）
	 */
	public static Number parse(String numStr, DecimalFormat formatter) {
		if (Objects.isNull(numStr) || numStr.isBlank() || Objects.isNull(formatter)) {
			return null;
		}
		try {
			return formatter.parse(numStr);
		} catch (ParseException | IllegalArgumentException e) {
			System.err.println("数字解析失败！numStr=" + numStr + ", formatter=" + formatter + ", 异常：" + e.getMessage());
			return null;
		}
	}

	// ============================ 快捷工具方法（高频场景） ============================
	/**
	 * 金额格式化（千分位+2位小数，多线程安全）
	 * 
	 * @param amount 金额数字（null返回空字符串）
	 * @return 格式化后的金额字符串（如 123,456.78）
	 */
	public static String formatAmount(Number amount) {
		if (Objects.isNull(amount)) {
			return "";
		}
		try {
			return AMOUNT_TWO_DECIMAL_THOUSAND_SEP_FORMATTER.get().format(amount);
		} catch (IllegalArgumentException e) {
			System.err.println("金额格式化失败！amount=" + amount + ", 异常：" + e.getMessage());
			return "";
		}
	}

	/**
	 * 百分比格式化（2位小数，多线程安全）
	 * 
	 * @param rate 比率（如 0.9987 → 99.87%）
	 * @return 格式化后的百分比字符串
	 */
	public static String formatPercent(Number rate) {
		if (Objects.isNull(rate)) {
			return "";
		}
		try {
			return PERCENT_TWO_DECIMAL_FORMATTER.get().format(rate);
		} catch (IllegalArgumentException e) {
			System.err.println("百分比格式化失败！rate=" + rate + ", 异常：" + e.getMessage());
			return "";
		}
	}

	/**
	 * 保留指定小数位（四舍五入）
	 * 
	 * @param num   原始数字
	 * @param scale 保留小数位数
	 * @return 保留小数后的BigDecimal（null返回0）
	 */
	public static BigDecimal keepScale(Number num, int scale) {
		if (Objects.isNull(num)) {
			return BigDecimal.ZERO;
		}
		BigDecimal bd = new BigDecimal(num.toString());
		// 核心修改：替换废弃的BigDecimal.ROUND_HALF_UP → RoundingMode.HALF_UP
		return bd.setScale(scale, RoundingMode.HALF_UP);
	}

	/**
	 * 解析金额字符串为BigDecimal（千分位+2位小数格式）
	 * 
	 * @param amountStr 金额字符串（如 "123,456.78"）
	 * @return 解析后的BigDecimal（失败返回0）
	 */
	public static BigDecimal parseAmount(String amountStr) {
		Number num = parse(amountStr, DecimalFormatConstant.AMOUNT_TWO_DECIMAL_THOUSAND_SEP);
		if (Objects.isNull(num)) {
			return BigDecimal.ZERO;
		}
		// 核心修改：替换废弃的BigDecimal.ROUND_HALF_UP → RoundingMode.HALF_UP
		return new BigDecimal(num.toString()).setScale(2, RoundingMode.HALF_UP);
	}

	/**
	 * 生成指定范围的随机数（整数）
	 * 
	 * @param min 最小值（包含）
	 * @param max 最大值（包含）
	 * @return 随机整数
	 */
	public static int randomInt(int min, int max) {
		if (min > max) {
			throw new IllegalArgumentException("最小值不能大于最大值！min=" + min + ", max=" + max);
		}
		return ThreadLocalRandom.current().nextInt(min, max + 1);
	}

	/**
	 * 生成指定范围的随机数（小数）
	 * 
	 * @param min   最小值（包含）
	 * @param max   最大值（包含）
	 * @param scale 保留小数位数
	 * @return 随机小数（四舍五入）
	 */
	public static BigDecimal randomDecimal(double min, double max, int scale) {
		if (min > max) {
			throw new IllegalArgumentException("最小值不能大于最大值！min=" + min + ", max=" + max);
		}
		double random = ThreadLocalRandom.current().nextDouble(min, max);
		return keepScale(random, scale); // 复用已修正的keepScale方法
	}
}