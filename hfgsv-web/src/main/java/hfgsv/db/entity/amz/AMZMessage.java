package hfgsv.db.entity.amz;

import hfgsv.db.entity.base.EntityBase;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * AMZ消息信息表实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class AMZMessage extends EntityBase {
	/**
	 * 消息ID（7位，主键）
	 */
	private String messageId;

	/**
	 * 消息类型（1位字符，如：1-提示、2-警告、3-错误等）
	 */
	private String type;

	/**
	 * 消息内容（50位字符以内）
	 */
	private String message;
}