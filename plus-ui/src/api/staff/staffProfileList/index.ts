import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { StaffProfileListVO, StaffProfileListForm, StaffProfileListQuery } from '@/api/staff/staffProfileList/types';

/**
 * 查询教工信息管理列表
 * @param query
 * @returns {*}
 */

export const listStaffProfileList = (query?: StaffProfileListQuery): AxiosPromise<StaffProfileListVO[]> => {
  return request({
    url: '/staff/staffProfile/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询教工信息管理详细
 * @param userId
 */
export const getStaffProfileList = (userId: string | number): AxiosPromise<StaffProfileListVO> => {
  return request({
    url: '/staff/staffProfileList/' + userId,
    method: 'get'
  });
};

/**
 * 新增教工信息管理
 * @param data
 */
export const addStaffProfileList = (data: StaffProfileListForm) => {
  return request({
    url: '/staff/staffProfileList',
    method: 'post',
    data: data
  });
};

/**
 * 修改教工信息管理
 * @param data
 */
export const updateStaffProfileList = (data: StaffProfileListForm) => {
  return request({
    url: '/staff/staffProfileList',
    method: 'put',
    data: data
  });
};

/**
 * 删除教工信息管理
 * @param userId
 */
export const delStaffProfileList = (userId: string | number | Array<string | number>) => {
  return request({
    url: '/staff/staffProfile/' + userId,
    method: 'delete'
  });
};
