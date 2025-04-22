export interface StaffProfileFlowVO {
  id: string | number;
  status: string;
  /**
   * 教工号
   */
  staffNumber: string;
  userId: string | number;
  name: string;
  sex: string;
  region: string;
  birthDay: string;
  nationality: string;
  nativePlace: string;
  phone: string;
  email: string;
  department: string;
  maritalStatus: string;
  contactAddress: string;
  insider: string | number;
  picture: string;
}

export interface StaffProfileFlowForm extends BaseEntity {
  id?: string | number;
  status?: string;
  /**
   * 教工号
   */
  staffNumber?: string;
  userId?: string | number;
  name?: string;
  sex?: string;
  region?: string;
  birthDay?: string;
  nationality?: string;
  nativePlace?: string;
  phone?: string;
  email?: string;
  department?: string;
  maritalStatus?: string;
  contactAddress?: string;
  insider?: string | number;
  picture?: string;
}

export interface StaffProfileFlowQuery extends PageQuery {
  startStaffProfileFlowDays?: number;
  endStaffProfileFlowDays?: number;
}
