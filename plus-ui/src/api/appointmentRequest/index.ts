import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AppointmentTableForm, AppointmentTableVO } from '@/api/appointmentRequest/types';

export function listAppointmentTable(query: AppointmentTableForm): AxiosPromise<any> {
  return request({
    url: `/appointment/appointmentRequest/list`,
    method: 'get',
    params: query,
  });
}

export const getAppointmentTableDetail = (id: string | number): AxiosPromise<AppointmentTableVO> =>  {
  return request({
    url: '/appointment/appointmentRequest/' + id,
    method: 'get'
  });
}

export const addAppointmentTableData = (data: AppointmentTableVO) => {
  return request({
    url: '/appointment/appointmentRequest/save',
    method: 'post',
    data: data
  });
}

export const updateAppointmentTableData = (data: AppointmentTableVO) => {
  return request({
    url: '/appointment/appointmentRequest/update',
    method: 'put',
    data: data
  });
}


export function delAppointmentTableData(ids: any): AxiosPromise<any> {
  return request({
    url: '/appointment/appointmentRequest/delete',
    data: ids,
    method: 'delete'
  });
}
