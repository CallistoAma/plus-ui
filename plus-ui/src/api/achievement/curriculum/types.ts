export interface CurriculumVO {
  id: string | number;
  courseName: string;
  courseStudent: string;
  courseMajor: string;
  courseType: string;
  courseNature: string;
  courseEnrollment: number;
  courseQuality: number;
  courseRemark?: string;
  courseSemester: string;
  courseDate: string;
  courseHour: number;
  attachment: string;
  fileName: string;
  state: string;
}

export interface CurriculumForm extends BaseEntity {
  id?: string | number;
  courseName?: string;
  courseStudent?: string;
  courseMajor?: string;
  courseType?: string;
  courseNature?: string;
  courseEnrollment?: number;
  courseQuality?: number;
  courseRemark?: string;
  courseSemester?: string;
  courseDate?: string;
  courseHour?: number;
  attachment?: string;
  attachmentName?: string;
  state?: string;
}

export interface CurriculumQuery extends PageQuery {
  courseName?: string;
  courseMajor?: string;
  courseType?: string;
  courseSemester?: string;
  params?: any;
}
