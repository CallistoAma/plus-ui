export interface projectBudgetData {
    projectId: number;
    budgetName: string;
    allBudget: number;
}
export interface budgetType {
    budgetName: string;   //预算名称
    budgetDisc: string;   //预算描述
}
export interface BudgetQuery extends PageQuery {
    projectId: number;
    budgetName: string;
    budgetValue: number;
}
export interface BudgetRecordQuery extends PageQuery {
    id: number;
    projectId: number;
    projectName: string;
    budgetRecords: budgetRecordsVo[];
}
export interface budgetRecordsVo {
    itemName: string;
    value: number;
    subItems: subItemsVo[];
}
export interface subItemsVo {
    name: string;
    keyword: string;
    amount: number;
    remarks: string;
}
export interface BudgetVO extends BaseEntity {
    id: number;
    projectId: number;
    projectName: string;
    allBudget: number;
    budgetItems: budgetItemVo[];
    status: string;
}
export interface BudgetRecordVO extends BaseEntity {
    id: number;
    projectId: number;
    projectName: string;
    budgetRecords: budgetRecordsVo[];
    status: string;
}
export interface budgetItemVo {
    budgetName: string;
    budgetValue: number;
}

export interface ProjectBudgeQuery extends PageQuery {
    projectName: string;
    allBudget: number;
}

export interface recordBriefListVo {
    id: number;
    projectId: number;
    projectName: string;
    expense: number;
    createTime: string;
    status: string;
}
export interface RecordBriefVO extends BaseEntity {
    id: number;
    projectId: number;
    projectName: string;
    status: string;
}