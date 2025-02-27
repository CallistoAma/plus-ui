import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AssistantProfessorRecruitVO, AssistantProfessorRecruitForm, AssistantProfessorRecruitQuery } from '@/api/todolist/assistantProfessorRecruit/types';

/**
 * 查询助理教授聘任申请列表
 * @param query
 * @returns {*}
 */

export const listAssistantProfessorRecruit = (query?: AssistantProfessorRecruitQuery): AxiosPromise<AssistantProfessorRecruitVO[]> => {
  return request({
    url: '/todolist/assistantProfessorRecruit/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询助理教授聘任申请详细
 * @param id
 */
export const getAssistantProfessorRecruit = (id: string | number): AxiosPromise<AssistantProfessorRecruitVO> => {
  return request({
    url: '/todolist/assistantProfessorRecruit/' + id,
    method: 'get'
  });
};

/**
 * 新增助理教授聘任申请
 * @param data
 */
export const addAssistantProfessorRecruit = (data: AssistantProfessorRecruitForm) => {
  return request({
    url: '/todolist/assistantProfessorRecruit',
    method: 'post',
    data: data
  });
};

/**
 * 修改助理教授聘任申请
 * @param data
 */
export const updateAssistantProfessorRecruit = (data: AssistantProfessorRecruitForm) => {
  return request({
    url: '/todolist/assistantProfessorRecruit',
    method: 'put',
    data: data
  });
};

/**
 * 删除助理教授聘任申请
 * @param id
 */
export const delAssistantProfessorRecruit = (id: string | number | Array<string | number>) => {
  return request({
    url: '/todolist/assistantProfessorRecruit/' + id,
    method: 'delete'
  });
};
