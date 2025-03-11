
// 定义 PersonInfoVO 接口，继承自 BaseEntity
export interface PersonInfoVO extends BaseEntity {
  id: number;
  userid: number;
  positionid: number;
  name: string;
  gender: string;
  nationality: string;
  birthDate: string | null;
  nativePlace: string;
  idNumber: string;
  ethnicity: string;
  politicalStatus: string;
  graduatedSchool: string;
  highestEducation: string;
  highestDegree: string;
  major: string;
  contactPhone: string;
  email: string;
  department: string;
  address: string;
  administrativePosition: string;
  professionalPosition: string;
  startDate: string | null;
  hasTeachingTitle: boolean;
  teachingTitle: string;
  titleObtainedInfo: string;
  hasTeacherCertificate: boolean;
  hasTrainingCertificate: boolean;
  status: number;
  extJson: any;
  standby1: string;
}

// 定义 PersonInfoQuery 接口，继承自 PageQuery
export interface PersonInfoQuery extends PageQuery {
  userid: number;
  positionid: number;
  name: string;
  gender: string;
  nationality: string;
  nativePlace: string;
  idNumber: string;
  ethnicity: string;
  politicalStatus: string;
  graduatedSchool: string;
  highestEducation: string;
  highestDegree: string;
  major: string;
  contactPhone: string;
  email: string;
  department: string;
  address: string;
  administrativePosition: string;
  professionalPosition: string;
  status: number;
}

// 定义 PersonInfoForm 接口
export interface PersonInfoForm {
  id: number;
  userid: number;
  positionid: number;
  name: string;
  gender: string;
  nationality: string;
  birthDate: string | null;
  nativePlace: string;
  idNumber: string;
  ethnicity: string;
  politicalStatus: string;
  graduatedSchool: string;
  highestEducation: string;
  highestDegree: string;
  major: string;
  contactPhone: string;
  email: string;
  department: string;
  address: string;
  administrativePosition: string;
  professionalPosition: string;
  startDate: string | null;
  hasTeachingTitle: boolean;
  teachingTitle: string;
  titleObtainedInfo: string;
  hasTeacherCertificate: boolean;
  hasTrainingCertificate: boolean;
  status: number;
  extJson: any;
  standby1: string;
}
