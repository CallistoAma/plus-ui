import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ManageVO, ManageForm, ManageQuery } from '@/api/assess/manage/types';

/**
 * 查询考核列表
 * @param query
 * @returns {*}
 */

export const listManage = (query?: ManageQuery): AxiosPromise<ManageVO[]> => {
  return request({
    url: '/assess/manage/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询考核详细
 * @param id
 */
export const getManage = (id: string | number): AxiosPromise<ManageVO> => {
  return request({
    url: '/assess/manage/' + id,
    method: 'get'
  });
};

/**
 * 查询部门下拉树结构
 */
export const assessTreeSelect = (): AxiosPromise<ManageVO[]> => {
  return request({
    url: '/assess/manage/assessTree',
    method: 'get'
  });
};

/**
 * 新增考核
 * @param data
 */
export const addManage = (data: ManageForm) => {
  return request({
    url: '/assess/manage',
    method: 'post',
    data: data
  });
};

/**
 * 发布考核
 * @param query
 * @returns {*}
 */

export const issueAssessManage = (assessId: string | number, userIds: string | number | Array<string | number>) => {
  return request({
    url: '/assess/manage/issue/' + assessId + '/' + userIds,
    method: 'put'
  });
};

/**
 * 修改考核
 * @param data
 */
export const updateManage = (data: ManageForm) => {
  return request({
    url: '/assess/manage',
    method: 'put',
    data: data
  });
};

/**
 * 删除考核
 * @param id
 */
export const delManage = (id: string | number | Array<string | number>) => {
  return request({
    url: '/assess/manage/' + id,
    method: 'delete'
  });
};
