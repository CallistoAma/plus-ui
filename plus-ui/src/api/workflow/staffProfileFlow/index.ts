import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import qs from 'qs';
import { LeaveVO, LeaveQuery, LeaveForm } from '@/api/workflow/leave/types';
import { StaffProfileFlowForm, StaffProfileFlowQuery, StaffProfileFlowVO } from '@/api/workflow/staffProfileFlow/types';

/**
 * 查询教工卡申请流程列表
 * @param query
 * @returns {*}
 */

export const listStaffProfileFlow = (query?: StaffProfileFlowQuery): AxiosPromise<StaffProfileFlowVO[]> => {
  return request({
    url: '/workflow/staffProfile/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询教工卡申请流程信息
 * @param id
 */
export const getStaffProfileFlow = (id: string | number): AxiosPromise<StaffProfileFlowVO> => {
  return request({
    url: '/workflow/staffProfile/' + id,
    method: 'get'
  });
};

/**
 * 批量查询教工卡申请流程信息
 * @param id
 */
export const getStaffProfileFlowByIds = (ids: (string | number)[]): AxiosPromise<StaffProfileFlowVO[]> => {
  return request({
    url: '/workflow/staffProfile/listByIds',
    method: 'post',
    data: ids // 直接发送数组
  });
};

/**
 * 查询是否存在教工卡申请流程信息
 * @param id
 */
export const getStaffProfileFlowByUserId = (userId: string | number): AxiosPromise<boolean> => {
  return request({
    url: '/workflow/staffProfile/check/' + userId,
    method: 'get'
  });
};

/**
 * 新增教工卡申请流程
 * @param data
 */
export const addStaffProfileFlow = (data: StaffProfileFlowForm): AxiosPromise<StaffProfileFlowVO> => {
  return request({
    url: '/workflow/staffProfile',
    method: 'post',
    data: data
  });
};

/**
 * 修改教工卡申请流程
 * @param data
 */
export const updateStaffProfileFlow = (data: StaffProfileFlowForm): AxiosPromise<StaffProfileFlowVO> => {
  return request({
    url: '/workflow/staffProfile',
    method: 'put',
    data: data
  });
};

/**
 * 根据BusinessId获得TaskId
 * @param data
 */
export const getTaskIdByBusinessId = ( businessId: string ): AxiosPromise<string> => {
  return request({
    url: '/workflow/staffProfile/getTaskId/' + businessId,
    method: 'get'
  });
};

// export const getTaskIdByBusinessId = ( businessId: string ): AxiosPromise<string> => {
//   return request({
//     url: '/workflow/staffProfile/getTaskId',
//     method: 'get',
//     params: { businessId }
//   });
// };

/**
 * 删除教工卡申请流程
 * @param id
 */
export const delStaffProfileFlow = (id: string | number | Array<string | number>) => {
  return request({
    url: '/workflow/staffProfile/' + id,
    method: 'delete'
  });
};

// export const delStaffProfileFlow = (ids: string | number | Array<string | number>) => {
//   return request({
//     url: '/workflow/staffProfile',
//     method: 'delete',
//     params: { ids }
//   });
// };
