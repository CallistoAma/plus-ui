export interface projectVo {
  id: number; //主键
  name: string; //项目名称
  type: string; //项目类别
  dept: string; //承担科室
  researchType: number[]; //研究类型
  memberRole?: number;  //成员角色
  memberStatus?: number; //成员状态
  reviewDate: string; //跟踪审查日期
  approveCode: string; //审批件号
}
export interface ProjectQuery {
  name?: string;   //项目名称
  type?: string;   //期类别
  leader?: string;   //组长/参加
  dept?: string;   //科室
}
export interface pageQuery {
  pageSize: number;
  pageNum: number;
  orderByColumn: string;
  isAsc: string;
}
export interface ProjectInfoVo {
  id?: number; // 主键
  name: string; // 项目名称,必须
  type: string; // 项目类别,必须
  leader?: string; // 组长/参加
  multiCenter?: MulticenterVo[]; // 多中心
  otherRemark: string;    //其他
  source?: ProjectSourceVo[]; //来源，必须
  dept: string; // 承担科室
  director: string; // 科主任
  cooperation?: ProjectOrganizationVo[]; //参加单位信息
  memberList: ProjectMemberListVo[];
  researchType: number[]; //研究类型,必须
}
export interface MulticenterVo {
  multiCenter: number; // 多中心
  isInitiateSelf: number;
  center0: number;//预计中心数
  center1: number;//预计中心数
  group0: number;//预计入组数
  group1: number;//预计入组数
  group2: number;//预计入组数
}
export interface ProjectSourceVo {
  name: string; //项目来源名称
  budgetSupport: string;  //经费支持
  budget: string;  //经费额度
  legalPerson: string; //法人代表
  telephone: string; //电话
  fax: string; //传真
  postcode: string; //邮政编码
  contact: string; //联系人
  contactTelephone: string; //联系人手机
  contactPhone: string; //联系人电话
  contactFax: string; //联系人传真
  contactEmail: string; //联系人邮箱
  contactAddress: string; //联系人地址
}
export interface ProjectOrganizationVo {
  organization: string; //单位名称
  leaderOrganization: string; //组长单位
  leaderMainResearcher: string; //组长单位主要研究者
  phone: string; //电话
  email: string; //邮箱
  leaderContact: string; //组长单位伦理委员会联系人
  contactPhone: string; //联系人手机
  contactEmail: string; //联系人邮箱
}
export interface ProjectMemberListVo {
  id: number;
  projectId: number;
  isInner: number;
  userId: number;
  role: number;
  organization: string;
  dept: string;
  name: string;
  telephone: string;
  email: string;
  isGcp: number;
  isAcademic: number;
  assignment: string;
}
export interface inviteQuery {
  projectId: number;
  status: number;
}
