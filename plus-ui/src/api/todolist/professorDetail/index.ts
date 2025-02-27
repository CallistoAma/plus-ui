import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ProfessorDetailVO, ProfessorDetailForm, ProfessorDetailQuery } from '@/api/todolist/professorDetail/types';

/**
 * 查询教授聘任详细信息列表
 * @param query
 * @returns {*}
 */

export const listProfessorDetail = (query?: ProfessorDetailQuery): AxiosPromise<ProfessorDetailVO[]> => {
  return request({
    url: '/todolist/professorDetail/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询教授聘任详细信息详细
 * @param id
 */
export const getProfessorDetail = (id: string | number): AxiosPromise<ProfessorDetailVO> => {
  return request({
    url: '/todolist/professorDetail/' + id,
    method: 'get'
  });
};

/**
 * 新增教授聘任详细信息
 * @param data
 */
export const addProfessorDetail = (data: ProfessorDetailForm) => {
  return request({
    url: '/todolist/professorDetail',
    method: 'post',
    data: data
  });
};

/**
 * 修改教授聘任详细信息
 * @param data
 */
export const updateProfessorDetail = (data: ProfessorDetailForm) => {
  return request({
    url: '/todolist/professorDetail',
    method: 'put',
    data: data
  });
};

/**
 * 删除教授聘任详细信息
 * @param id
 */
export const delProfessorDetail = (id: string | number | Array<string | number>) => {
  return request({
    url: '/todolist/professorDetail/' + id,
    method: 'delete'
  });
};
