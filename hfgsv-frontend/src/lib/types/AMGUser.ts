// AMGUser类型定义，对应后端hfgsv.db.entity.amg.AMGUser类
export interface AMGUser {
  /**
   * 用户ID
   */
  userId: string;

  /**
   * 名（First Name）
   */
  fName: string;

  /**
   * 姓（Last Name/Patronymic Name）
   */
  pName: string;

  /**
   * 部门ID
   */
  depId: string;

  /**
   * 权限ID（Authority ID）
   */
  athId: string;

  /**
   * HFG标识
   */
  hfgId: string;

  /**
   * 删除标志（0：未删除，1：已删除）
   */
  delFlg: string;

  /**
   * 创建用户ID
   */
  crtUserId: string;

  /**
   * 创建事件ID
   */
  crtEventId: string;

  /**
   * 创建时间
   */
  crtDate: string;

  /**
   * 更新用户ID
   */
  updUserId: string;

  /**
   * 更新事件ID
   */
  updEventId: string;

  /**
   * 更新时间
   */
  updDate: string;
}