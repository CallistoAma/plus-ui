export interface TenureAssessFlowVO {
  id: string | number;
  detailId: string | number;
  selfReview: string;
  hospitalReview: string;
  collegeReview: string;
  schoolReview: string;
  status: string;
}

export interface TenureAssessFlowForm extends BaseEntity {
  id?: string | number;
  detailId?: string | number;
  selfReview?: string;
  hospitalReview?: string;
  collegeReview?: string;
  schoolReview?: string;
  status?: string;
}
