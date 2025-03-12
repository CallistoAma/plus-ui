import request from '@/utils/request';
import { AxiosPromise } from 'axios';

/**
 * 查询项目登记列表
 * @param {Object} query - 查询参数
 * @returns {AxiosPromise}
 */
export function getProjectRegistrationList(query?: any): AxiosPromise<any> {
  return request({
    url: '/ach/project/registration/list',
    method: 'get',
    params: query
  });
}

/**
 * 导出项目登记列表
 * @param {Object} query - 查询参数
 * @returns {void}
 */
export function exportProjectRegistrationList(query?: any): AxiosPromise<any> {
  return request({
    url: '/ach/project/registration/export',
    method: 'post',
    data: query,
  });
}

/**
 * 获取项目登记详细信息
 * @param {number} id - 项目登记ID
 * @returns {AxiosPromise}
 */
export function getProjectRegistrationById(id: number): AxiosPromise<any> {
  return request({
    url: `/ach/project/registration/${id}`,
    method: 'get'
  });
}

/**
 * 新增项目登记
 * @param {Object} data - 项目登记数据
 * @returns {AxiosPromise}
 */
export function addProjectRegistration(data: any): AxiosPromise<any> {
  return request({
    url: '/ach/project/registration',
    method: 'post',
    data: data
  });
}

/**
 * 修改项目登记
 * @param {Object} data - 项目登记数据
 * @returns {AxiosPromise}
 */
export function editProjectRegistration(data: any): AxiosPromise<any> {
  return request({
    url: '/ach/project/registration',
    method: 'put',
    data: data
  });
}

export function deleteProjectRegistration(ids: any): AxiosPromise<any> {
  return request({
    url: `/ach/project/registration`,
    method: 'delete',
    data:ids,
  });
}
