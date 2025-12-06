package hfgsv.framework.constant;

import java.time.ZoneId;

/**
 * 时区枚举类
 * 封装常用时区，避免硬编码ZoneId字符串，支持快速选型
 *
 * @author 开发者
 * @date 2025/12/05
 */
public enum TimeZoneEnum {
	/**
	 * 东八区（上海/北京）：核心业务默认时区
	 */
	SHANGHAI("Asia/Shanghai", "东八区（中国标准时间）"),
	/**
	 * 世界协调时间（UTC）：接口交互/国际化场景
	 */
	UTC("UTC", "世界协调时间（UTC）"),
	/**
	 * 纽约（西五区）：北美业务场景
	 */
	NEW_YORK("America/New_York", "西五区（纽约）"),
	/**
	 * 伦敦（零时区）：欧洲业务场景
	 */
	LONDON("Europe/London", "零时区（伦敦）"),
	/**
	 * 东京（东九区）：日韩业务场景
	 */
	TOKYO("Asia/Tokyo", "东九区（东京）"),
	/**
	 * 悉尼（东十区）：澳新业务场景
	 */
	SYDNEY("Australia/Sydney", "东十区（悉尼）");

	/**
	 * 时区ID（兼容java.time.ZoneId）
	 */
	private final String zoneId;
	/**
	 * 时区描述（便于文档/日志理解）
	 */
	private final String desc;

	TimeZoneEnum(String zoneId, String desc) {
		this.zoneId = zoneId;
		this.desc = desc;
	}

	// ========== 核心工具方法 ==========
	/**
	 * 获取枚举对应的ZoneId（避免重复创建）
	 */
	public ZoneId getZoneId() {
		return ZoneId.of(this.zoneId);
	}

	/**
	 * 按zoneId字符串匹配枚举（容错：匹配不到返回null）
	 */
	public static TimeZoneEnum matchByZoneId(String zoneId) {
		if (zoneId == null || zoneId.isBlank()) {
			return null;
		}
		for (TimeZoneEnum zoneEnum : values()) {
			if (zoneEnum.zoneId.equals(zoneId)) {
				return zoneEnum;
			}
		}
		return null;
	}

	// ========== getter ==========
	public String getZoneIdStr() {
		return zoneId;
	}

	public String getDesc() {
		return desc;
	}
}