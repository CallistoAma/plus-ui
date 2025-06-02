export interface AnnualAssessFlowVO {
  id: string | number;
  detailId: string | number;
  selfReview: string;
  facultyReview: string;
  collegeReview: string;
  status: string;
}

export interface AnnualAssessFlowForm extends BaseEntity {
  id?: string | number;
  detailId?: string | number;
  selfReview?: string;
  facultyReview?: string;
  collegeReview?: string;
  status?: string;
}
