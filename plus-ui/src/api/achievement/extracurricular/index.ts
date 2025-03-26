import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ExtracurricularVO, ExtracurricularForm, ExtracurricularQuery } from '@/api/achievement/extracurricular/types';

/**
 * 查询课外教学列表
 * @param query
 * @returns {*}
 */

export const listExtracurricular = (query?: ExtracurricularQuery): AxiosPromise<ExtracurricularVO[]> => {
  return request({
    url: '/achievement/extracurricular/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询课外教学详细
 * @param id
 */
export const getExtracurricular = (id: string | number): AxiosPromise<ExtracurricularVO> => {
  return request({
    url: '/achievement/extracurricular/' + id,
    method: 'get'
  });
};

/**
 * 新增课外教学
 * @param data
 */
export const addExtracurricular = (data: ExtracurricularForm) => {
  return request({
    url: '/achievement/extracurricular',
    method: 'post',
    data: data
  });
};

/**
 * 修改课外教学
 * @param data
 */
export const updateExtracurricular = (data: ExtracurricularForm) => {
  return request({
    url: '/achievement/extracurricular',
    method: 'put',
    data: data
  });
};

/**
 * 删除课外教学
 * @param id
 */
export const delExtracurricular = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/extracurricular/' + id,
    method: 'delete'
  });
};

/**
 * 提交审核
 */
export const submitExtracurricular = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/extracurricular/' + id + '/submit',
    method: 'put'
  });
};
/**
 * 不通过审核
 */
export const auditFailExtracurricular = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/extracurricular/' + id + '/auditFail',
    method: 'put'
  });
};

/**
 * 通过审核
 */
export const auditPassExtracurricular = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/extracurricular/' + id + '/auditPass',
    method: 'put'
  });
};
export function getextracurricularmDatas(ids: any): AxiosPromise<any> {
  return request({
    url: '/achievement/extracurricular/listByIds',
    data: ids,
    method: 'post'
  });
}

