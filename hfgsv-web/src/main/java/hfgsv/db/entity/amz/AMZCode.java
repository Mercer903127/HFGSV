package hfgsv.db.entity.amz;

import hfgsv.db.entity.base.EntityBase;
import hfgsv.framework.annotation.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity("amz_code")
@Data
@EqualsAndHashCode(callSuper = true)
public class AMZCode extends EntityBase {
	/**
	 * 编码类型ID（如权限类型、部门类型等）
	 */
	private String codeId;

	/**
	 * 编码类型名称
	 */
	private String codeName;

	/**
	 * 编码值ID
	 */
	private String valueId;

	/**
	 * 编码值标签
	 */
	private String valueLabel;

	/**
	 * 编码值排序序号
	 */
	private Integer valueSeq;

	/**
	 * 删除标志（0：未删除，1：已删除）
	 */
	private String delFlg;
}