package hfgsv.db.entity.base;

import hfgsv.framework.annotation.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntityBase {
	/**
	 * 创建用户ID
	 */
	private String crtUserId;

	/**
	 * 创建事件ID
	 */
	private String crtEventId;

	/**
	 * 创建时间
	 */
	private String crtDate;

	/**
	 * 更新用户ID
	 */
	private String updUserId;

	/**
	 * 更新事件ID
	 */
	private String updEventId;

	/**
	 * 更新时间
	 */
	private String updDate;
}
