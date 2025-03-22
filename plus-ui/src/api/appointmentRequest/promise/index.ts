import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import {PromiseQuery, PromiseVO} from '@/api/appointmentRequest/promise/types';

export function listPromise(query: PromiseQuery): AxiosPromise<any> {
  return request({
    url: `/appointment/promise/list`,
    method: 'get',
    params: query,
  });
}

export const getPromiseDetail = (id: string | number): AxiosPromise<PromiseVO> =>  {
  return request({
    url: '/appointment/promise/' + id,
    method: 'get'
  });
}

export const addPromiseData = (data: PromiseVO) => {
  return request({
    url: '/appointment/promise/save',
    method: 'post',
    data: data
  });
}

export const updatePromiseData = (data: PromiseVO) => {
  return request({
    url: '/appointment/promise/update',
    method: 'put',
    data: data
  });
}


export function delPromiseData(ids: any): AxiosPromise<any> {
  return request({
    url: '/appointment/promise/delete',
    data: ids,
    method: 'delete'
  });
}
