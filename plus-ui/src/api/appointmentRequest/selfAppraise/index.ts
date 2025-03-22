import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import {SelfAppraiseQuery, SelfAppraiseVO} from '@/api/appointmentRequest/selfAppraise/types';

export function listSelfAppraise(query: SelfAppraiseQuery): AxiosPromise<any> {
  return request({
    url: `/appointment/selfappraise/list`,
    method: 'get',
    params: query,
  });
}

export const getSelfAppraiseDetail = (id: string | number): AxiosPromise<SelfAppraiseVO> =>  {
  return request({
    url: '/appointment/selfappraise/' + id,
    method: 'get'
  });
}

export const addSelfAppraiseData = (data: SelfAppraiseVO) => {
  return request({
    url: '/appointment/selfappraise/save',
    method: 'post',
    data: data
  });
}

export const updateSelfAppraiseData = (data: SelfAppraiseVO) => {
  return request({
    url: '/appointment/selfappraise/update',
    method: 'put',
    data: data
  });
}


export function delSelfAppraiseData(ids: any): AxiosPromise<any> {
  return request({
    url: '/appointment/selfappraise/delete',
    data: ids,
    method: 'delete'
  });
}
