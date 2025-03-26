import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { CurriculumVO, CurriculumForm, CurriculumQuery } from '@/api/achievement/curriculum/types';

/**
 * 查询课堂教学列表
 * @param query
 * @returns {*}
 */

export const listCurriculum = (query?: CurriculumQuery): AxiosPromise<CurriculumVO[]> => {
  return request({
    url: '/achievement/curriculum/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询课堂教学详细
 * @param id
 */
export const getCurriculum = (id: string | number): AxiosPromise<CurriculumVO> => {
  return request({
    url: '/achievement/curriculum/' + id,
    method: 'get'
  });
};

/**
 * 新增课堂教学
 * @param data
 */
export const addCurriculum = (data: CurriculumForm) => {
  return request({
    url: '/achievement/curriculum',
    method: 'post',
    data: data
  });
};

/**
 * 修改课堂教学
 * @param data
 */
export const updateCurriculum = (data: CurriculumForm) => {
  return request({
    url: '/achievement/curriculum',
    method: 'put',
    data: data
  });
};

/**
 * 删除课堂教学
 * @param id
 */
export const delCurriculum = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/curriculum/' + id,
    method: 'delete'
  });
};

/**
 * 提交审核
 */
export const submitCurriculum = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/curriculum/' + id + '/submit',
    method: 'put'
  });
};
/**
 * 不通过审核
 */
export const auditFailCurriculum = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/curriculum/' + id + '/auditFail',
    method: 'put'
  });
};

/**
 * 通过审核
 */
export const auditPassCurriculum = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/curriculum/' + id + '/auditPass',
    method: 'put'
  });
};

export function getCurriculumDatas(ids: any): AxiosPromise<any> {
  return request({
    url: '/achievement/curriculum/listByIds',
    data: ids,
    method: 'post'
  });
}
