import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { StaffProfileVO, StaffProfileForm, StaffProfileQuery } from '@/api/staff/staffProfile/types';

/**
 * 查询教工卡信息列表
 * @param query
 * @returns {*}
 */

export const listStaffProfile = (query?: StaffProfileQuery): AxiosPromise<StaffProfileVO[]> => {
  return request({
    url: '/staff/staffProfile/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询教工卡信息详细
 * @param userId
 */
export const getStaffProfile = (userId: string | number): AxiosPromise<StaffProfileVO> => {
  return request({
    url: '/staff/staffProfile/' + userId,
    method: 'get'
  });
};

/**
 * 新增教工卡信息
 * @param data
 */
export const addStaffProfile = (data: StaffProfileForm) => {
  return request({
    url: '/staff/staffProfile',
    method: 'post',
    data: data
  });
};

/**
 * 修改教工卡信息
 * @param data
 */
export const updateStaffProfile = (data: StaffProfileForm) => {
  return request({
    url: '/staff/staffProfile',
    method: 'put',
    data: data
  });
};

/**
 * 删除教工卡信息
 * @param userId
 */
export const delStaffProfile = (userId: string | number | Array<string | number>) => {
  return request({
    url: '/staff/staffProfile/' + userId,
    method: 'delete'
  });
};
