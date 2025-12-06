package hfgsv.db.entity.amg;

import hfgsv.db.entity.base.EntityBase;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class AMGUser extends EntityBase {
	/**
	 * 用户ID
	 */
	private String userId;

	/**
	 * 用户ID
	 */
	private String userPwd;

	/**
	 * 名（First Name）
	 */
	private String fName;

	/**
	 * 姓（Last Name/Patronymic Name）
	 */
	private String pName;

	/**
	 * 部门ID
	 */
	private String depId;

	/**
	 * 权限ID（Authority ID）
	 */
	private String athId;

	/**
	 * HFG标识
	 */
	private String hfgId;

	/**
	 * 删除标志（0：未删除，1：已删除）
	 */
	private String delFlg;
}
