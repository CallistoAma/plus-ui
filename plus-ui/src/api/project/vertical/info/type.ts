export interface ProjectInfoVO extends BaseEntity {
  id: string | number;
  projectNum?: string | number; //项目编号
  projectName?: string;
  projectType?: string | number; //项目类型
  projectManager?: string; //项目负责人
  projectManagerTel?: number | string;//负责人电话

  projectStatus?: string | number;//项目状态
  description?: string; //项目描述
  attachments?: string;//附件
  budgets?: Array<BudgetItem> // 预算，应为数组类型，其中 BudgetItem 是另一个接口定义预算项目详情
  members?: Array<MemberItem> //项目成员
  fundingSource?: string; //项目来源

  approvalType?: string | number; //审查类型
  status?: string | number;//审核状态
  approvalTime?: string;//审核时间

  establishmentDate?: string;//立项日期
  startDate?: string; //开始日期
  plannedClosingDate?: string;//计划结项日期
  actualClosingDate?: string;//实际结项日期
  department?: number; //所属单位

  processInstanceId?:number //每一条项目信息对应的流程实例

}

export interface ProjectInfoForm extends ProjectInfoVO {

}

export interface ProjectInfoQuery extends PageQuery {
  projectName?: string;
  projectType?: string | number;
  projectManager?: string;
  projectStatus?: string | number;
  projectNum?: string | number;
  establishmentDates?: string[];
  department?: string;
}

// 定义 BudgetItem 接口，用于表示预算中的每个条目
export interface BudgetItem {
  category?: string;
  amount?: number;
  description?: string;
}

export interface MemberItem {
  name?: string,
  title?: string,
  birthDate?: string,
  major?: string,
  company?: string,
  role?: string
}
