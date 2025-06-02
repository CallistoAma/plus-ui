export interface RouterJumpVo {
  businessId: string;
  taskId: string | number;
  type: string;
  formCustom: string;
  formPath: string;
}

export interface RouterJumpVo2 {
  businessId: string;
  taskId: string | number;
  type: string;
  formCustom: string;
  formPath: string;
  appointmentId: string;
}
//教工卡申请流程
export interface RouterJumpVo3 {
  businessId: string;
  taskId: string | number;
  type: string;
  formCustom: string;
  formPath: string;
}

export interface StartProcessBo {
  businessId: string | number;
  flowCode: string;
  variables: any;
}

//聘期
export interface RouterJumpVo4 {
  businessId: string;
  taskId: string | number;
  type: string;
  formCustom: string;
  formPath: string;
  detailId: string;
}
