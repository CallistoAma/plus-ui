import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ProfessorRecruitVO, ProfessorRecruitForm, ProfessorRecruitQuery } from '@/api/todolist/professorRecruit/types';

/**
 * 查询教授聘任申请列表
 * @param query
 * @returns {*}
 */

export const listProfessorRecruit = (query?: ProfessorRecruitQuery): AxiosPromise<ProfessorRecruitVO[]> => {
  return request({
    url: '/todolist/professorRecruit/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询教授聘任申请详细
 * @param id
 */
export const getProfessorRecruit = (id: string | number): AxiosPromise<ProfessorRecruitVO> => {
  return request({
    url: '/todolist/professorRecruit/' + id,
    method: 'get'
  });
};

/**
 * 新增教授聘任申请
 * @param data
 */
export const addProfessorRecruit = (data: ProfessorRecruitForm) => {
  return request({
    url: '/todolist/professorRecruit',
    method: 'post',
    data: data
  });
};

/**
 * 修改教授聘任申请
 * @param data
 */
export const updateProfessorRecruit = (data: ProfessorRecruitForm) => {
  return request({
    url: '/todolist/professorRecruit',
    method: 'put',
    data: data
  });
};

/**
 * 删除教授聘任申请
 * @param id
 */
export const delProfessorRecruit = (id: string | number | Array<string | number>) => {
  return request({
    url: '/todolist/professorRecruit/' + id,
    method: 'delete'
  });
};
