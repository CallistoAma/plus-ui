export interface StaffProfileFlowVO {
  id: string | number;
  staffProfileFlowType: string;
  startDate: string;
  endDate: string;
  staffProfileFlowDays: number;
  remark: string;
  status?: string;
}

export interface StaffProfileFlowForm extends BaseEntity {
  id?: string | number;
  staffProfileFlowType?: string;
  startDate?: string;
  endDate?: string;
  staffProfileFlowDays?: number;
  remark?: string;
  status?: string;
}

export interface StaffProfileFlowQuery extends PageQuery {
  startStaffProfileFlowDays?: number;
  endStaffProfileFlowDays?: number;
}
