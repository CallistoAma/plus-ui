import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import {AwardQuery, AwardVO} from '@/api/achievement/award/types';

export function listAward(query: AwardQuery): AxiosPromise<any> {
  return request({
    url: `/ach/award/list`,
    method: 'get',
    params: query,
  });
}

export const getAwardDetail = (id: string | number): AxiosPromise<AwardVO> =>  {
  return request({
    url: '/ach/award/' + id,
    method: 'get'
  });
}

export const addAwardData = (data: AwardVO) => {
  return request({
    url: '/ach/award/save',
    method: 'post',
    data: data
  });
}

export const updateAwardData = (data: AwardVO) => {
  return request({
    url: '/ach/award/update',
    method: 'put',
    data: data
  });
};

export function delAwardData(ids: any): AxiosPromise<any> {
  return request({
    url: '/ach/award/delete',
    data: ids,
    method: 'delete'
  });
}

export function getAwardDatas(ids: any): AxiosPromise<any> {
  return request({
    url: '/ach/award/listByIds',
    data: ids,
    method: 'post'
  });
}
