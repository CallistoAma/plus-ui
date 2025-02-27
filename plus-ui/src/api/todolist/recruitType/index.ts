import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RecruitTypeVO, RecruitTypeForm, RecruitTypeQuery } from '@/api/todolist/recruitType/types';

/**
 * 查询聘任类型列表
 * @param query
 * @returns {*}
 */

export const listRecruitType = (query?: RecruitTypeQuery): AxiosPromise<RecruitTypeVO[]> => {
  return request({
    url: '/todolist/recruitType/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询聘任类型详细
 * @param id
 */
export const getRecruitType = (id: string | number): AxiosPromise<RecruitTypeVO> => {
  return request({
    url: '/todolist/recruitType/' + id,
    method: 'get'
  });
};

/**
 * 新增聘任类型
 * @param data
 */
export const addRecruitType = (data: RecruitTypeForm) => {
  return request({
    url: '/todolist/recruitType',
    method: 'post',
    data: data
  });
};

/**
 * 修改聘任类型
 * @param data
 */
export const updateRecruitType = (data: RecruitTypeForm) => {
  return request({
    url: '/todolist/recruitType',
    method: 'put',
    data: data
  });
};

/**
 * 删除聘任类型
 * @param id
 */
export const delRecruitType = (id: string | number | Array<string | number>) => {
  return request({
    url: '/todolist/recruitType/' + id,
    method: 'delete'
  });
};
