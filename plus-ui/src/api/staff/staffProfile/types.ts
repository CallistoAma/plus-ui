export interface StaffProfileVO {
  /**
   * 教工号
   */
  staffNumber: string;

  /**
   * 用户id
   */
  userId: string | number;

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
   * 流程状态
   */
  status: string;

}

export interface StaffProfileForm extends BaseEntity {
  /**
   * 教工号
   */
  staffNumber?: string;

  /**
   * 用户id
   */
  userId?: string | number;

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
   * 流程状态
   */
  status?: string;

}

export interface StaffProfileQuery extends PageQuery {

  /**
   * 日期范围参数
   */
  params?: any;
}



