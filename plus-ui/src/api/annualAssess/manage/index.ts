import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ManageVO, ManageForm, ManageQuery } from '@/api/assess/manage/types';
import { AssessVO } from '@/api/annualAssess/manage/types';

/**
 * 查询考核列表
 * @param query
 * @returns {*}
 */

export const listAssess = (query?: ManageQuery): AxiosPromise<ManageVO[]> => {
  return request({
    url: '/annualAssess/manage/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询考核详细
 * @param id
 */
export const getAssess = (id: string | number): AxiosPromise<ManageVO> => {
  return request({
    url: '/annualAssess/manage/' + id,
    method: 'get'
  });
};

/**
 * 查询部门下拉树结构
 */
export const assessTreeSelect = (): AxiosPromise<ManageVO[]> => {
  return request({
    url: '/annualAssess/manage/assessTree',
    method: 'get'
  });
};

/**
 * 新增考核
 * @param data
 */
export const addAssess = (data: ManageForm) => {
  return request({
    url: '/annualAssess/manage',
    method: 'post',
    data: data
  });
};

/**
 * 发布考核
 * @param query
 * @returns {*}
 */

export const issueAnnualAssess = (assessId: string | number, userIds: string | number | Array<string | number>) => {
  return request({
    url: '/annualAssess/manage/issue/' + assessId + '/' + userIds,
    method: 'put'
  });
};

/**
 * 修改考核
 * @param data
 */
export const updateAssess = (data: ManageForm) => {
  return request({
    url: '/annualAssess/manage',
    method: 'put',
    data: data
  });
};

/**
 * 删除考核
 * @param id
 */
export const delAssess = (id: string | number | Array<string | number>) => {
  return request({
    url: '/annualAssess/manage/' + id,
    method: 'delete'
  });
};
