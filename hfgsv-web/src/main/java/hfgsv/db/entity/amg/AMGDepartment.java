package hfgsv.db.entity.amg;

import hfgsv.db.entity.base.EntityBase;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * AMG部门信息表实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class AMGDepartment extends EntityBase {
	/**
	 * 部门ID（11位纯数字，主键）
	 */
	private String depId;

	/**
	 * 总部分支代码（2位）
	 */
	private String hqBranchCode;

	/**
	 * 部门层级代码（3位）
	 */
	private String depCode;

	/**
	 * 科室代码（3位）
	 */
	private String secCode;

	/**
	 * 小组代码（3位）
	 */
	private String grpCode;

	/**
	 * 部门名称
	 */
	private String depName;

	/**
	 * 责任者ID（关联amg_user.user_id）
	 */
	private String chargeUserId;

	/**
	 * 删除标志（0：未删除，1：已删除）
	 */
	private String delFlg;
}