export interface ProfessorDetailVO {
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
   * 证件类型
   */
  licenseType: string;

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
   * 应聘学科
   */
  subject: string;

  /**
   * 应聘岗位
   */
  position: string;

  /**
   * 申请方式
   */
  applyMethod: string;

  /**
   * 研究方向或专业方向
   */
  researchDirection: string;

  /**
   * 最高学历
   */
  highestEducation: string;

  /**
   * 主动对接国家或地方战略需求，承担科技攻关科研情况
   */
  researchPerformance1: string;

  /**
   * 阐述科研业绩中代表性成果的创新点和意义
   */
  researchPerformance2: string;

  /**
   * 校内担任社会工作及服务工作情况
   */
  socialPerformance1: string;

  /**
   * 校外担任社会工作及服务工作情况
   */
  socialPerformance2: string;

  /**
   * 从事科技开发、成果推广、科技扶贫等情况及证明材料
   */
  socialPerformance3: string;

  /**
   * 重要学术组织任职及重要学术报告
   */
  socialPerformance4: string;

  /**
   * 外语掌握情况
   */
  selfIntroduction1: string;

  /**
   * 个人思想政治表现、立德树人情况
   */
  selfIntroduction2: string;

  /**
   * 教学科研、社会服务和继续教育等情况
   */
  selfIntroduction3: string;

  /**
   * 教学科研（专任教师）/技术支撑（实验技术人员）等工作计划 
   */
  selfIntroduction4: string;

  /**
   * 申报承诺
   */
  selfIntroduction5: string;

  /**
   * 教育背景（从本科/专科填起）
   */
  educationBackgroundWorkExperience1: string;

  /**
   * 工作简历 
   */
  educationBackgroundWorkExperience2: string;

  /**
   * 教学情况
   */
  teachingSituation1: string;

  /**
   * 教学项目
   */
  teachingSituation2: string;

  /**
   * 教学奖项
   */
  teachingSituation3: string;

  /**
   * 科研项目
   */
  researchSituation1: string;

  /**
   * 论文情况
   */
  researchSituation2: string;

  /**
   * 著作情况
   */
  researchSituation3: string;

  /**
   * 科研奖项
   */
  researchSituation4: string;

  /**
   * 科研项目到校经费
   */
  researchSituation5: string;

  /**
   * 咨询报告及采纳类成果
   */
  researchSituation6: string;

  /**
   * 各类专利及软件著作权
   */
  researchSituation7: string;

  /**
   * 其他业绩
   */
  other1: string;

  /**
   * 班主任和辅导员任职经历
   */
  other2: string;

  /**
   * 配偶信息
   */
  other3: string;

}

export interface ProfessorDetailForm extends BaseEntity {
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
   * 证件类型
   */
  licenseType?: string;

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
   * 应聘学科
   */
  subject?: string;

  /**
   * 应聘岗位
   */
  position?: string;

  /**
   * 申请方式
   */
  applyMethod?: string;

  /**
   * 研究方向或专业方向
   */
  researchDirection?: string;

  /**
   * 最高学历
   */
  highestEducation?: string;

  /**
   * 主动对接国家或地方战略需求，承担科技攻关科研情况
   */
  researchPerformance1?: string;

  /**
   * 阐述科研业绩中代表性成果的创新点和意义
   */
  researchPerformance2?: string;

  /**
   * 校内担任社会工作及服务工作情况
   */
  socialPerformance1?: string;

  /**
   * 校外担任社会工作及服务工作情况
   */
  socialPerformance2?: string;

  /**
   * 从事科技开发、成果推广、科技扶贫等情况及证明材料
   */
  socialPerformance3?: string;

  /**
   * 重要学术组织任职及重要学术报告
   */
  socialPerformance4?: string;

  /**
   * 外语掌握情况
   */
  selfIntroduction1?: string;

  /**
   * 个人思想政治表现、立德树人情况
   */
  selfIntroduction2?: string;

  /**
   * 教学科研、社会服务和继续教育等情况
   */
  selfIntroduction3?: string;

  /**
   * 教学科研（专任教师）/技术支撑（实验技术人员）等工作计划 
   */
  selfIntroduction4?: string;

  /**
   * 申报承诺
   */
  selfIntroduction5?: string;

  /**
   * 教育背景（从本科/专科填起）
   */
  educationBackgroundWorkExperience1?: string;

  /**
   * 工作简历 
   */
  educationBackgroundWorkExperience2?: string;

  /**
   * 教学情况
   */
  teachingSituation1?: string;

  /**
   * 教学项目
   */
  teachingSituation2?: string;

  /**
   * 教学奖项
   */
  teachingSituation3?: string;

  /**
   * 科研项目
   */
  researchSituation1?: string;

  /**
   * 论文情况
   */
  researchSituation2?: string;

  /**
   * 著作情况
   */
  researchSituation3?: string;

  /**
   * 科研奖项
   */
  researchSituation4?: string;

  /**
   * 科研项目到校经费
   */
  researchSituation5?: string;

  /**
   * 咨询报告及采纳类成果
   */
  researchSituation6?: string;

  /**
   * 各类专利及软件著作权
   */
  researchSituation7?: string;

  /**
   * 其他业绩
   */
  other1?: string;

  /**
   * 班主任和辅导员任职经历
   */
  other2?: string;

  /**
   * 配偶信息
   */
  other3?: string;

}

export interface ProfessorDetailQuery extends PageQuery {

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
   * 证件类型
   */
  licenseType?: string;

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
   * 应聘学科
   */
  subject?: string;

  /**
   * 应聘岗位
   */
  position?: string;

  /**
   * 申请方式
   */
  applyMethod?: string;

  /**
   * 研究方向或专业方向
   */
  researchDirection?: string;

  /**
   * 最高学历
   */
  highestEducation?: string;

  /**
   * 主动对接国家或地方战略需求，承担科技攻关科研情况
   */
  researchPerformance1?: string;

  /**
   * 阐述科研业绩中代表性成果的创新点和意义
   */
  researchPerformance2?: string;

  /**
   * 校内担任社会工作及服务工作情况
   */
  socialPerformance1?: string;

  /**
   * 校外担任社会工作及服务工作情况
   */
  socialPerformance2?: string;

  /**
   * 从事科技开发、成果推广、科技扶贫等情况及证明材料
   */
  socialPerformance3?: string;

  /**
   * 重要学术组织任职及重要学术报告
   */
  socialPerformance4?: string;

  /**
   * 外语掌握情况
   */
  selfIntroduction1?: string;

  /**
   * 个人思想政治表现、立德树人情况
   */
  selfIntroduction2?: string;

  /**
   * 教学科研、社会服务和继续教育等情况
   */
  selfIntroduction3?: string;

  /**
   * 教学科研（专任教师）/技术支撑（实验技术人员）等工作计划 
   */
  selfIntroduction4?: string;

  /**
   * 申报承诺
   */
  selfIntroduction5?: string;

  /**
   * 教育背景（从本科/专科填起）
   */
  educationBackgroundWorkExperience1?: string;

  /**
   * 工作简历 
   */
  educationBackgroundWorkExperience2?: string;

  /**
   * 教学情况
   */
  teachingSituation1?: string;

  /**
   * 教学项目
   */
  teachingSituation2?: string;

  /**
   * 教学奖项
   */
  teachingSituation3?: string;

  /**
   * 科研项目
   */
  researchSituation1?: string;

  /**
   * 论文情况
   */
  researchSituation2?: string;

  /**
   * 著作情况
   */
  researchSituation3?: string;

  /**
   * 科研奖项
   */
  researchSituation4?: string;

  /**
   * 科研项目到校经费
   */
  researchSituation5?: string;

  /**
   * 咨询报告及采纳类成果
   */
  researchSituation6?: string;

  /**
   * 各类专利及软件著作权
   */
  researchSituation7?: string;

  /**
   * 其他业绩
   */
  other1?: string;

  /**
   * 班主任和辅导员任职经历
   */
  other2?: string;

  /**
   * 配偶信息
   */
  other3?: string;

    /**
     * 日期范围参数
     */
    params?: any;
}



