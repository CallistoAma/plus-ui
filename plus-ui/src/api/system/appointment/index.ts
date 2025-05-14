import request from '@/utils/request';
import { AppointmentForm, AppointmentQuery, AppointmentVO } from './types';
import { AxiosPromise } from 'axios';

// 查询列表
export function listAppointment(query: AppointmentQuery): AxiosPromise<AppointmentVO[]> {
  return request({
    url: '/appointment/positions/list',
    method: 'get',
    params: query
  });
}

// 查询详情
export function getAppointment(id: string | number): AxiosPromise<AppointmentVO> {
  return request({
    url: '/appointment/positions/' + id,
    method: 'get'
  });
}

// 新增
export function addAppointment(data: AppointmentForm) {
  return request({
    url: '/appointment/positions/save',
    method: 'post',
    headers: {
      isEncrypt: true,
      repeatSubmit: false
    },
    data: data
  });
}

export function checkAppointment(data: number) {
  return request({
    url: '/appointment/appointmentTable/saveCheck?positionId=' + data,
    method: 'get'
  });
}

// 修改租户
export function updateAppointment(data: AppointmentForm) {
  return request({
    url: '/appointment/positions',
    method: 'put',
    data: data
  });
}

// 租户状态修改
export function changeAppointmentStatus(id: string | number, tenantId: string | number, status: string) {
  const data = {
    id,
    tenantId,
    status
  };
  return request({
    url: '/appointment/positions/changeStatus',
    method: 'put',
    data: data
  });
}

// 删除租户
export function delAppointment(id: string | number | Array<string | number>) {
  return request({
    url: '/appointment/positions/' + id,
    method: 'delete'
  });
}

// 动态切换租户
export function dynamicAppointment(tenantId: string | number) {
  return request({
    url: '/appointment/positions/dynamic/' + tenantId,
    method: 'get'
  });
}

// 清除动态租户
export function dynamicClear() {
  return request({
    url: '/appointment/positions/dynamic/clear',
    method: 'get'
  });
}

// 同步租户套餐
export function syncAppointmentPackage(tenantId: string | number, packageId: string | number) {
  const data = {
    tenantId,
    packageId
  };
  return request({
    url: '/system/tenant/syncAppointmentPackage',
    method: 'get',
    params: data
  });
}

// 同步租户字典
export function syncAppointmentDict() {
  return request({
    url: '/system/tenant/syncAppointmentDict',
    method: 'get',
  });
}
