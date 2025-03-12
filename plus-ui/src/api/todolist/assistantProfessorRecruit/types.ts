export interface AssistantProfessorRecruitVO {
  /**
   * 主键
   */
  id: string | number;

  /**
   * 申请人名称
   */
  name: string;

  /**
   * 性别
   */
  sex: string;

  /**
   * 聘任类型
   */
  recruitType: string;

  /**
   * 聘任部门
   */
  recruitDept: string;

  /**
   * 流程状态
   */
  flowStatus: string;

  /**
   * 创建时间
   */
  createTime: string;

}

export interface AssistantProfessorRecruitForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 申请人名称
   */
  name?: string;

  /**
   * 性别
   */
  sex?: string;

  /**
   * 聘任类型
   */
  recruitType?: string;

  /**
   * 聘任部门
   */
  recruitDept?: string;

  /**
   * 流程状态
   */
  flowStatus?: string;

}

export interface AssistantProfessorRecruitQuery extends PageQuery {

  /**
   * 申请人名称
   */
  name?: string;

  /**
   * 聘任类型
   */
  recruitType?: string;

  /**
   * 流程状态
   */
  flowStatus?: string;

  /**
   * 创建时间
   */
  createTime?: string;

    /**
     * 日期范围参数
     */
    params?: any;
}



