package hfgsv.framework.constant;

/**
 * 消息类型枚举
 * 对应AMZMessage的type字段：
 * I - 信息（Info）、E - 错误（Error）、W - 警告（Warn）
 *
 * @author 开发者
 * @date 2025/12/05
 */
public enum MessageTypeEnum {
	/**
	 * 信息类型（提示类消息）
	 */
	INFO("I", "信息"),
	/**
	 * 错误类型（异常类消息）
	 */
	ERROR("E", "错误"),
	/**
	 * 警告类型（提醒类消息）
	 */
	WARN("W", "警告");

	/**
	 * 消息类型值（对应AMZMessage的type字段，1位字符）
	 */
	private final String type;

	/**
	 * 类型描述（便于日志/前端展示）
	 */
	private final String desc;

	// 构造器
	MessageTypeEnum(String type, String desc) {
		this.type = type;
		this.desc = desc;
	}

	/**
	 * 根据type值匹配枚举（容错：匹配不到返回null）
	 * 
	 * @param type 消息类型值（I/E/W）
	 * @return 对应枚举项 | null
	 */
	public static MessageTypeEnum matchByType(String type) {
		if (type == null || type.isBlank()) {
			return null;
		}
		for (MessageTypeEnum enumItem : values()) {
			if (enumItem.type.equals(type.trim())) {
				return enumItem;
			}
		}
		return null;
	}

	// ========== getter ==========
	public String getType() {
		return type;
	}

	public String getDesc() {
		return desc;
	}
}