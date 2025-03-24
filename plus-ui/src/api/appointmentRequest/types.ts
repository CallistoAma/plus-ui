
export interface AppointmentTableVO extends BaseEntity {
  appointmentId: number;
  positionId: number;
  positionName: string;
  appointmentType: string;
  positionmentType: string;
  userId: number;
  userName: string;
  teachingWorkloadId: number;
  achievementId: number;
  selfEvaluationId: number;
  applicantCommitmentId: number;
  hospitalQualificationReviewId: number;
  teachingAffairsReviewId: number;
  hospitalRecommendationId: number;
  status: number;
  standby1: number | null;s
  standby2: string | null;
  reservedField: any; // 可替换为具体接口类型
}

// 封装创建或更新聘任表的表单数据（Form）
export interface AppointmentTableForm {
  appointmentId?: number; // 更新时必填，创建时由后端生成
  positionId: number;
  positionName: string;
  appointmentType: string;
  positionmentType: string;
  userId: number;
  userName: string;
  teachingWorkloadId: number;
  achievementId: number;
  selfEvaluationId: number;
  applicantCommitmentId: number;
  hospitalQualificationReviewId: number;
  teachingAffairsReviewId: number;
  hospitalRecommendationId: number;
  status: number;
  standby1?: number | null;
  standby2?: string | null;
  reservedField?: any; // 可替换为具体接口类型
}