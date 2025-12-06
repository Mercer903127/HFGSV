package hfgsv.framework.constant;

import java.text.DecimalFormat;

/**
 * 数字格式常量类
 * 统一管理所有数字格式字符串 +
 * 对应的DecimalFormat实例（注意：DecimalFormat非线程安全，建议局部使用/ThreadLocal封装）
 *
 * @author 开发者
 * @date 2025/12/05
 */
public final class DecimalFormatConstant {
	// ============================ 金额格式（金融/财务场景） ============================
	/**
	 * 金额（保留2位小数，千分位）：#,##0.00
	 * 场景：订单金额、支付金额、财务报表（如 1,234.56）
	 */
	public static final String AMOUNT_TWO_DECIMAL_THOUSAND_SEP = "#,##0.00";
	/**
	 * 金额（保留2位小数，无千分位）：0.00
	 * 场景：小额金额展示、明细金额（如 1234.56）
	 */
	public static final String AMOUNT_TWO_DECIMAL_NO_THOUSAND_SEP = "0.00";
	/**
	 * 金额（无小数，千分位）：#,##0
	 * 场景：大额整数金额、统计总额（如 1,234）
	 */
	public static final String AMOUNT_ZERO_DECIMAL_THOUSAND_SEP = "#,##0";
	/**
	 * 金额（带人民币符号，保留2位小数）：¥#,##0.00
	 * 场景：前端金额展示、发票金额（如 ¥1,234.56）
	 */
	public static final String AMOUNT_CNY_TWO_DECIMAL = "¥#,##0.00";

	// ============================ 百分比格式（统计/分析场景） ============================
	/**
	 * 百分比（保留2位小数）：0.00%
	 * 场景：转化率、增长率、占比（如 99.99%）
	 */
	public static final String PERCENT_TWO_DECIMAL = "0.00%";
	/**
	 * 百分比（保留1位小数）：0.0%
	 * 场景：粗略占比、简易统计（如 99.9%）
	 */
	public static final String PERCENT_ONE_DECIMAL = "0.0%";
	/**
	 * 百分比（整数）：0%
	 * 场景：整数占比、概览统计（如 100%）
	 */
	public static final String PERCENT_ZERO_DECIMAL = "0%";

	// ============================ 整数格式（通用场景） ============================
	/**
	 * 普通整数（无千分位）：0
	 * 场景：数量、次数、序号（如 1234）
	 */
	public static final String INTEGER_BASIC = "0";
	/**
	 * 整数（千分位）：#,##0
	 * 场景：大数值整数、统计数量（如 123,456）
	 */
	public static final String INTEGER_THOUSAND_SEP = "#,##0";
	/**
	 * 固定位数整数（补零）：000000
	 * 场景：编号、验证码、序列号（如 001234）
	 */
	public static final String INTEGER_FIXED_SIX_DIGIT = "000000";

	// ============================ 通用小数格式（非金额场景） ============================
	/**
	 * 小数（保留1位）：0.0
	 * 场景：长度、重量、温度（如 25.5）
	 */
	public static final String DECIMAL_ONE = "0.0";
	/**
	 * 小数（保留2位）：0.00
	 * 场景：精度要求中等的数值（如 12.34）
	 */
	public static final String DECIMAL_TWO = "0.00";
	/**
	 * 小数（保留3位，千分位）：#,##0.000
	 * 场景：高精度测量、科学计数（如 1,234.567）
	 */
	public static final String DECIMAL_THREE_THOUSAND_SEP = "#,##0.000";

	// ============================ 科学计数法（大数据/高精度场景） ============================
	/**
	 * 科学计数法（保留2位小数）：0.00E00
	 * 场景：超大/超小数值、科学计算（如 1.23E05）
	 */
	public static final String SCIENTIFIC_TWO_DECIMAL = "0.00E00";

	// ============================ 对应DecimalFormat实例（与字符串常量一一对应）
	// ============================
	// 金额格式
	public static final DecimalFormat AMOUNT_TWO_DECIMAL_THOUSAND_SEP_FORMATTER = new DecimalFormat(
			AMOUNT_TWO_DECIMAL_THOUSAND_SEP);
	public static final DecimalFormat AMOUNT_TWO_DECIMAL_NO_THOUSAND_SEP_FORMATTER = new DecimalFormat(
			AMOUNT_TWO_DECIMAL_NO_THOUSAND_SEP);
	public static final DecimalFormat AMOUNT_ZERO_DECIMAL_THOUSAND_SEP_FORMATTER = new DecimalFormat(
			AMOUNT_ZERO_DECIMAL_THOUSAND_SEP);
	public static final DecimalFormat AMOUNT_CNY_TWO_DECIMAL_FORMATTER = new DecimalFormat(AMOUNT_CNY_TWO_DECIMAL);

	// 百分比格式
	public static final DecimalFormat PERCENT_TWO_DECIMAL_FORMATTER = new DecimalFormat(PERCENT_TWO_DECIMAL);
	public static final DecimalFormat PERCENT_ONE_DECIMAL_FORMATTER = new DecimalFormat(PERCENT_ONE_DECIMAL);
	public static final DecimalFormat PERCENT_ZERO_DECIMAL_FORMATTER = new DecimalFormat(PERCENT_ZERO_DECIMAL);

	// 整数格式
	public static final DecimalFormat INTEGER_BASIC_FORMATTER = new DecimalFormat(INTEGER_BASIC);
	public static final DecimalFormat INTEGER_THOUSAND_SEP_FORMATTER = new DecimalFormat(INTEGER_THOUSAND_SEP);
	public static final DecimalFormat INTEGER_FIXED_SIX_DIGIT_FORMATTER = new DecimalFormat(INTEGER_FIXED_SIX_DIGIT);

	// 通用小数格式
	public static final DecimalFormat DECIMAL_ONE_FORMATTER = new DecimalFormat(DECIMAL_ONE);
	public static final DecimalFormat DECIMAL_TWO_FORMATTER = new DecimalFormat(DECIMAL_TWO);
	public static final DecimalFormat DECIMAL_THREE_THOUSAND_SEP_FORMATTER = new DecimalFormat(
			DECIMAL_THREE_THOUSAND_SEP);

	// 科学计数法
	public static final DecimalFormat SCIENTIFIC_TWO_DECIMAL_FORMATTER = new DecimalFormat(SCIENTIFIC_TWO_DECIMAL);

	// ============================ 私有构造器：禁止实例化 ============================
	private DecimalFormatConstant() {
		throw new UnsupportedOperationException("DecimalFormatConstant 是常量类，禁止实例化！");
	}
}