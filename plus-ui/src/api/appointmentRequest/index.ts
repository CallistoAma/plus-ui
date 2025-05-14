import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AppointmentTableForm, AppointmentTableVO } from '@/api/appointmentRequest/types';

export function listAppointmentTable(query: AppointmentTableForm): AxiosPromise<any> {
  return request({
    url: `/appointment/appointmentTable/list`,
    method: 'get',
    params: query
  });
}

export function applyInfo(appointmentId: string | number): AxiosPromise<any> {
  return request({
    url: `/appointment/appointmentTable/apply-info?appointmentId=` + appointmentId,
    method: 'get'
  });
}

export function listAppointmentTableByPostionId(id: string | number): AxiosPromise<any> {
  return request({
    url: `/appointment/appointmentTable/listByPostionId?positionId=` + id,
    method: 'get'
  });
}

export const getAppointmentTableDetail = (id: string | number): AxiosPromise<AppointmentTableVO> => {
  return request({
    url: '/appointment/appointmentTable/' + id,
    method: 'get'
  });
};

export const addAppointmentTableData = (data: AppointmentTableVO) => {
  return request({
    url: '/appointment/appointmentTable/save',
    method: 'post',
    data: data
  });
};

export const updateAppointmentTableData = (data: AppointmentTableVO) => {
  return request({
    url: '/appointment/appointmentTable/update',
    method: 'put',
    data: data
  });
};

export function delAppointmentTableData(ids: any): AxiosPromise<any> {
  return request({
    url: '/appointment/appointmentTable/delete',
    data: ids,
    method: 'delete'
  });
}

export function delAppointmentTableDataById(id: number): Promise<any> {
  return request({
    url: `/appointment/appointmentTable/delete?appointmentId=` + id,
    method: 'delete'
  });
}
