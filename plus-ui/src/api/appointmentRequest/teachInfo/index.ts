import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import {TeachInfoQuery, TeachInfoVO} from '@/api/appointmentRequest/teachInfo/types';

export function listTeachInfo(query: TeachInfoQuery): AxiosPromise<any> {
  return request({
    url: `/appointment/teachInfo/list`,
    method: 'get',
    params: query,
  });
}

export const getTeachInfoDetail = (id: string | number): AxiosPromise<TeachInfoVO> =>  {
  return request({
    url: '/appointment/teachInfo/' + id,
    method: 'get'
  });
}

export const addTeachInfoData = (data: TeachInfoVO) => {
  return request({
    url: '/appointment/teachInfo/save',
    method: 'post',
    data: data
  });
}

export const updateTeachInfoData = (data: TeachInfoVO) => {
  return request({
    url: '/appointment/teachInfo/update',
    method: 'put',
    data: data
  });
}


export function delTeachInfoData(ids: any): AxiosPromise<any> {
  return request({
    url: '/appointment/teachInfo/delete',
    data: ids,
    method: 'delete'
  });
}
