import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { OtherVO, OtherForm, OtherQuery } from '@/api/achievement/other/types';

/**
 * 查询其他教学工作列表
 * @param query
 * @returns {*}
 */

export const listOther = (query?: OtherQuery): AxiosPromise<OtherVO[]> => {
  return request({
    url: '/achievement/other/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询其他教学工作详细
 * @param id
 */
export const getOther = (id: string | number): AxiosPromise<OtherVO> => {
  return request({
    url: '/achievement/other/' + id,
    method: 'get'
  });
};

/**
 * 新增其他教学工作
 * @param data
 */
export const addOther = (data: OtherForm) => {
  return request({
    url: '/achievement/other',
    method: 'post',
    data: data
  });
};

/**
 * 修改其他教学工作
 * @param data
 */
export const updateOther = (data: OtherForm) => {
  return request({
    url: '/achievement/other',
    method: 'put',
    data: data
  });
};

/**
 * 删除其他教学工作
 * @param id
 */
export const delOther = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/other/' + id,
    method: 'delete'
  });
};

/**
 * 提交审核
 */
export const submitOther = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/other/' + id + '/submit',
    method: 'put'
  });
};
/**
 * 不通过审核
 */
export const auditFailOther = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/other/' + id + '/auditFail',
    method: 'put'
  });
};

/**
 * 通过审核
 */
export const auditPassOther = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/other/' + id + '/auditPass',
    method: 'put'
  });
};

export function getOtherDatas(ids: any): AxiosPromise<any> {
  return request({
    url: '/achievement/other/listByIds',
    data: ids,
    method: 'post'
  });
}
