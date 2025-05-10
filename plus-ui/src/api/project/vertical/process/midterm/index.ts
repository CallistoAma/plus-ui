import request from '@/utils/request';
import {AxiosPromise} from 'axios';


export const addMidterm = (data: any) => {
  return request({
    url: '/vertical/midterm',
    method: 'post',
    data: data
  });
};

export function listMidterm(query?: any) {
  return request({
    url: '/vertical/midterm/list',
    params: query,
    method: 'get',
  });
};

export const updateMidterm = (data: any) => {
  return request({
    url: '/vertical/midterm',
    method: 'put',
    data: data
  });
};

export const getMidtermInfo = (id: string | number) =>{
  return request({
    url: '/vertical/midterm/' + id,
    method: 'get'
  });
};


export const delMidterm = (id: string | number | Array<string | number>) => {
  return request({
    url: '/vertical/midterm/' + id,
    method: 'delete'
  });
};
