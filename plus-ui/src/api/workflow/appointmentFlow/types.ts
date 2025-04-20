export interface AppointmentFlowVO {
  id: string | number;
  appointmentFlowType: string;
  startDate: string;
  endDate: string;
  appointmentFlowDays: number;
  remark: string;
  status?: string;
}

export interface AppointmentFlowForm extends BaseEntity {
  id?: string | number;
  appointmentFlowType?: string;
  startDate?: string;
  endDate?: string;
  appointmentFlowDays?: number;
  remark?: string;
  status?: string;
}

export interface AppointmentFlowQuery extends PageQuery {
  startAppointmentFlowDays?: number;
  endAppointmentFlowDays?: number;
}
