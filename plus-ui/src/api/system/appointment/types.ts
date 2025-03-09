export interface AppointmentVO extends BaseEntity {
    positionId: number | string | undefined;
    unitName: string;
    jobCategory : string;
    jobName: string;
    talentProgram: string;
    discipline: string;
    contactPerson: string;
    contactInfo: string;
    creationTime: string;
    deadline: string;
    jobRequirements: string;
}

export interface AppointmentQuery extends PageQuery {
  positionId: string | number;

  unitName: string;

  // positionType: string;

  jobCategory: string;

  jobName: string;
  discipline: string;
    talentProgram: string;
    positionName: number;
}

export interface AppointmentForm {
  positionId: number | string | undefined;
  unitName: string;
  jobCategory : string;
  jobName: string;
  deptId: number
  positionName: number;
  talentProgram: string;
  discipline: string;
  contactPerson: string;
  contactInfo: string;
  creationTime: string;
  deadline: string;
  jobRequirements: string;
}
