import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ViceProfessorRecruitVO, ViceProfessorRecruitForm, ViceProfessorRecruitQuery } from '@/api/todolist/viceProfessorRecruit/types';

/**
 * 查询副教授聘任申请列表
 * @param query
 * @returns {*}
 */

export const listViceProfessorRecruit = (query?: ViceProfessorRecruitQuery): AxiosPromise<ViceProfessorRecruitVO[]> => {
  return request({
    url: '/todolist/viceProfessorRecruit/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询副教授聘任申请详细
 * @param id
 */
export const getViceProfessorRecruit = (id: string | number): AxiosPromise<ViceProfessorRecruitVO> => {
  return request({
    url: '/todolist/viceProfessorRecruit/' + id,
    method: 'get'
  });
};

/**
 * 新增副教授聘任申请
 * @param data
 */
export const addViceProfessorRecruit = (data: ViceProfessorRecruitForm) => {
  return request({
    url: '/todolist/viceProfessorRecruit',
    method: 'post',
    data: data
  });
};

/**
 * 修改副教授聘任申请
 * @param data
 */
export const updateViceProfessorRecruit = (data: ViceProfessorRecruitForm) => {
  return request({
    url: '/todolist/viceProfessorRecruit',
    method: 'put',
    data: data
  });
};

/**
 * 删除副教授聘任申请
 * @param id
 */
export const delViceProfessorRecruit = (id: string | number | Array<string | number>) => {
  return request({
    url: '/todolist/viceProfessorRecruit/' + id,
    method: 'delete'
  });
};
