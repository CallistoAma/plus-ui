export interface ProductVO {
  /**
   * 序号
   */
  id: string | number;

  /**
   * 成果内容
   */
  productContent: string;

  /**
   * 成果类型
   */
  productType: string;

  /**
   * 具体描述
   */
  productDecription: string;

  /**
   * 获得时间
   */
  productTime: string;

  /**
   * 认定等级
   */
  productLevel: string;

  /**
   * 附件
   */
  attachment: string;

  /**
   * 状态
   */
  state?: string;

  /**
   * 文件名
   */
  fileName?: string;
}

export interface ProductForm extends BaseEntity {
  /**
   * 序号
   */
  id?: string | number;

  /**
   * 成果内容
   */
  productContent?: string;

  /**
   * 成果类型
   */
  productType?: string;

  /**
   * 具体描述
   */
  productDecription?: string;

  /**
   * 获得时间
   */
  productTime?: string;

  /**
   * 认定等级
   */
  productLevel?: string;

  /**
   * 附件
   */
  attachment?: string;
}

export interface ProductQuery extends PageQuery {
  /**
   * 成果内容
   */
  productContent?: string;

  /**
   * 成果类型
   */
  productType?: string;

  /**
   * 认定等级
   */
  productLevel?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
