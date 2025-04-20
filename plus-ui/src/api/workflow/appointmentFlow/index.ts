import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AppointmentFlowVO, AppointmentFlowQuery, AppointmentFlowForm } from '@/api/workflow/appointmentFlow/types';

/**
 * 查询请假列表
 * @param query
 * @returns {*}
 */

export const listAppointmentFlow = (query?: AppointmentFlowQuery): AxiosPromise<AppointmentFlowVO[]> => {
  return request({
    url: '/workflow/appointmentFlow/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询请假详细
 * @param id
 */
export const getAppointmentFlow = (id: string | number): AxiosPromise<AppointmentFlowVO> => {
  return request({
    url: '/workflow/appointmentFlow/' + id,
    method: 'get'
  });
};

/**
 * 新增请假
 * @param data
 */
export const addAppointmentFlow = (data: AppointmentFlowForm): AxiosPromise<AppointmentFlowVO> => {
  return request({
    url: '/workflow/appointmentFlow',
    method: 'post',
    data: data
  });
};

/**
 * 修改请假
 * @param data
 */
export const updateAppointmentFlow = (data: AppointmentFlowForm): AxiosPromise<AppointmentFlowVO> => {
  return request({
    url: '/workflow/appointmentFlow',
    method: 'put',
    data: data
  });
};

/**
 * 删除请假
 * @param id
 */
export const delAppointmentFlow = (id: string | number | Array<string | number>) => {
  return request({
    url: '/workflow/appointmentFlow/' + id,
    method: 'delete'
  });
};
