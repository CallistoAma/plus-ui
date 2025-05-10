import request from '@/utils/request';
import {AxiosPromise} from 'axios';


export const addChange = (data: any) => {
  return request({
    url: '/vertical/change',
    method: 'post',
    data: data
  });
};

export function listChange(query?: any) {
  return request({
    url: '/vertical/change/list',
    params: query,
    method: 'get',
  });
};

export const updateChange = (data: any) => {
  return request({
    url: '/vertical/change',
    method: 'put',
    data: data
  });
};

export const getChangeInfo = (id: string | number) =>{
  return request({
    url: '/vertical/change/' + id,
    method: 'get'
  });
};

export const delChange = (id: string | number | Array<string | number>) => {
  return request({
    url: '/vertical/change/' + id,
    method: 'delete'
  });
};


