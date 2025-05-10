import request from '@/utils/request';
import {AxiosPromise} from 'axios';


export const addConclusion = (data: any) => {
  return request({
    url: '/vertical/conclusion',
    method: 'post',
    data: data
  });
};

export function listConclusion(query?: any) {
  return request({
    url: '/vertical/conclusion/list',
    params: query,
    method: 'get',
  });
};

export const updateConclusion = (data: any) => {
  return request({
    url: '/vertical/conclusion',
    method: 'put',
    data: data
  });
};

export const getConclusionInfo = (id: string | number) =>{
  return request({
    url: '/vertical/conclusion/' + id,
    method: 'get'
  });
};

export const delConclusion = (id: string | number | Array<string | number>) => {
  return request({
    url: '/vertical/conclusion/' + id,
    method: 'delete'
  });
};
