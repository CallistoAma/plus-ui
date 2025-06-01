import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import {StandardVO,  StandardQuery} from '@/api/achievement/standard/types';

export function listStandard(query:StandardQuery): AxiosPromise<any> {
  return request({
    url: `ach/standard/list`,
    method: 'get',
    params: query,
  });
}

export const getStandardDetail = (id: string | number): AxiosPromise<StandardVO> =>  {
  return request({
    url: 'ach/standard/' + id,
    method: 'get'
  });
}

export const addStandardData = (data: StandardVO) => {
  return request({
    url: 'ach/standard/save',
    method: 'post',
    data: data
  });
}

export const updateStandardData = (data: StandardVO) => {
  return request({
    url: 'ach/standard/update',
    method: 'put',
    data: data
  });
}


export function delStandardData(ids: any): AxiosPromise<any> {
  return request({
    url: 'ach/standard/delete',
    data: ids,
    method: 'delete'
  });
}

export function checkStandardCodeUnique(code: string,id:any): AxiosPromise<any> {
  return request({
    url: 'ach/standard/checkCodeUnique',
    params: {
      code:code,
      id:id
    },
    method: 'get'
  });
}

export function getStandardDatas(ids: any): AxiosPromise<any> {
  return request({
    url: '/ach/standard/listByIds',
    data: ids,
    method: 'post'
  });
}

