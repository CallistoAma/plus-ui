export interface StaffProfileListVO {
  /**
   * 申请人名称
   */
  name: string;

  /**
   * 性别
   */
  sex: string;

  /**
   * 国籍/地区
   */
  region: string;

  /**
   * 出生日期
   */
  birthDay: string;

  /**
   * 民族
   */
  nationality: string;

  /**
   * 籍贯
   */
  nativePlace: string;

  /**
   * 联系电话
   */
  phone: string;

  /**
   * 电子邮箱
   */
  email: string;

  /**
   * 科室
   */
  department: string;

  /**
   * 婚姻状况
   */
  maritalStatus: string;

  /**
   * 通讯地址
   */
  contactAddress: string;

  /**
   * 是否内部人员
   */
  insider: string | number;

  /**
   * 照片
   */
  picture: string;

  /**
   * 照片Url
   */
  pictureUrl: string;
  /**
   * 申请状态
   */
  status: string;

  /**
   * 教工号
   */
  staffNumber: string;

}

export interface StaffProfileListForm extends BaseEntity {
  /**
   * 申请人名称
   */
  name?: string;

  /**
   * 性别
   */
  sex?: string;

  /**
   * 国籍/地区
   */
  region?: string;

  /**
   * 出生日期
   */
  birthDay?: string;

  /**
   * 民族
   */
  nationality?: string;

  /**
   * 籍贯
   */
  nativePlace?: string;

  /**
   * 联系电话
   */
  phone?: string;

  /**
   * 电子邮箱
   */
  email?: string;

  /**
   * 科室
   */
  department?: string;

  /**
   * 婚姻状况
   */
  maritalStatus?: string;

  /**
   * 通讯地址
   */
  contactAddress?: string;

  /**
   * 是否内部人员
   */
  insider?: string | number;

  /**
   * 照片
   */
  picture?: string;

  /**
   * 申请状态
   */
  status?: string;

  /**
   * 教工号
   */
  staffNumber?: string;

}

export interface StaffProfileListQuery extends PageQuery {

  /**
   * 申请人名称
   */
  name?: string;

  /**
   * 联系电话
   */
  phone?: string;

  /**
   * 电子邮箱
   */
  email?: string;

  /**
   * 科室
   */
  department?: string;

  /**
   * 申请状态
   */
  status?: string;

  /**
   * 教工号
   */
  staffNumber?: string;

  /**
   * 日期范围参数
   */
  params?: any;

  /**
   * 流程编码
   */
  flowCode?: string;


}



