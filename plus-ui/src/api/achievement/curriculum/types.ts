export interface CurriculumVO {
  /**
   * 序号
   */
  id: string | number;

  /**
   * 课程名称
   */
  courseName: string;

  /**
   * 授课对象
   */
  courseStudent: string;

  /**
   * 授课专业
   */
  courseMajor: string;

  /**
   * 课程类型
   */
  courseType: string;

  /**
   * 授课学期
   */
  courseSemester: string;

  /**
   * 具体日期
   */
  courseDate: string;

  /**
   * 授课学时
   */
  courseHour: number;

  /**
   * 附件
   */
  attachment: string;

  /**
   * 文件名
   */
  fileName: string;

  /**
   * 状态
   */
  state: string;
}

export interface CurriculumForm extends BaseEntity {
  /**
   * 序号
   */
  id?: string | number;

  /**
   * 课程名称
   */
  courseName?: string;

  /**
   * 授课对象
   */
  courseStudent?: string;

  /**
   * 授课专业
   */
  courseMajor?: string;

  /**
   * 课程类型
   */
  courseType?: string;

  /**
   * 授课学期
   */
  courseSemester?: string;

  /**
   * 具体日期
   */
  courseDate?: string;

  /**
   * 授课学时
   */
  courseHour?: number;

  /**
   * 附件
   */
  attachment?: string;

  /**
   * 附件名
   */
  attachmentName?: string;

  /**
   * 状态
   */
  state?: string;
}

export interface CurriculumQuery extends PageQuery {
  /**
   * 课程名称
   */
  courseName?: string;

  /**
   * 授课专业
   */
  courseMajor?: string;

  /**
   * 课程类型
   */
  courseType?: string;

  /**
   * 授课学期
   */
  courseSemester?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
