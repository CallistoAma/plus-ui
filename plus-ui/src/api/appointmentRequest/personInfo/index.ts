import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PersonInfoQuery, PersonInfoVO} from '@/api/appointmentRequest/personInfo/types';

export function listPersonInfo(query: PersonInfoQuery): AxiosPromise<any> {
  return request({
    url: `/appointment/personinfo/list`,
    method: 'get',
    params: query
  });
}

export const getPersonInfoDetail = (id: string | number): AxiosPromise<PersonInfoVO> =>  {
  return request({
    url: '/appointment/personinfo/' + id,
    method: 'get'
  });
}

export function addPersonInfoData(data: PersonInfoVO): AxiosPromise<any>  {
  return request({
    url: '/appointment/personinfo/save',
    method: 'post',
    data: data
  });
}

export const updatePersonInfoData = (data: PersonInfoVO) => {
  return request({
    url: '/appointment/personinfo/update',
    method: 'put',
    data: data
  });
}


export function delPersonInfoData(ids: any): AxiosPromise<any> {
  return request({
    url: '/appointment/personinfo/delete',
    data: ids,
    method: 'delete'
  });
}
