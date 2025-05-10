import request from '@/utils/request';
import { budgetType, budgetItemVo, BudgetQuery, ProjectBudgeQuery, BudgetRecordQuery, budgetRecordsVo, RecordBriefVO } from '@/api/project/budget/types'

// 查询经费类型列表
export function budgetType(data: budgetType): any {
    return request({
        url: '/budget/type',
        method: 'get',
        data: data
    });
}

//提交经费申请
export const addBudgetData = (data: budgetItemVo) => {
    return request({
        url: '/budget/apply',
        method: 'post',
        data: data
    });
}
//提交经费记录
export const addBudgetRecord = (data: budgetRecordsVo) => {
    return request({
        url: '/budget/record',
        method: 'post',
        data: data
    });
}
//修改经费申请
export const updateBudgetData = (data: budgetItemVo) => {
    return request({
        url: '/budget',
        method: 'put',
        data: data
    });
}

//查看经费列表
export const listBudgetData = (query: BudgetQuery) => {
    return request({
        url: `/budget/list`,
        method: 'get',
        params: query
    });
};
//查看经费记录列表
export const listBudgetRecord = (query: BudgetRecordQuery) => {
    return request({
        url: `/budget/record/list`,
        method: 'get',
        params: query
    });
};

//查看项目-经费列表
export const listBudget = (query: ProjectBudgeQuery) => {
    return request({
        url: `/budget/project/list`,
        method: 'get',
        params: query
    });
};

//查询经费使用简要信息列表
export const listRecordBrief = (query: RecordBriefVO) => {
    return request({
        url: `/budget/record/brief/list`,
        method: 'get',
        params: query
    });
};

//获取经费详情
export const BudgetRecordDetail = (id: number | string) => {
    return request({
        url: `/budget/record/${id}`,
        method: 'get'
    });
};
//获取经费记录详情
export const BudgetDetail = (id: number | string) => {
    return request({
        url: `/budget/${id}`,
        method: 'get'
    });
};

//获取经费使用信息
export const RecordInfo = (projectId: number | string) => {
    return request({
        url: `/budget/record/info/${projectId}`,
        method: 'get'
    });
};

//删除经费
export const deleteBudget = (ids: number | string) => {
    return request({
        url: `/budget/${ids}`,
        method: 'delete'
    });
};

//删除经费使用
export const deleteBudgetRecord = (ids: number | string) => {
    return request({
        url: `/budget/record/${ids}`,
        method: 'delete'
    });
};