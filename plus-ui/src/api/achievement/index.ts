import {AxiosPromise} from "axios";
import request from "@/utils/request";

export function getPaperClaimDataList(query?:any): AxiosPromise<any> {
  return request({
    url: 'ach/claim/list',
    method: 'get',
    params: query
  });
}

export function getAchHistoryLastByAchId(id:number,query:any): AxiosPromise<any> {
  return request({
    url: '/ach/history/last/'+id,
    method: 'get',
    params: query
  });
}

export function getAchHistoryList(query:any): AxiosPromise<any> {
  return request({
    url: '/ach/history/retrieval',
    method: 'get',
    params: query
  });
}

export function getAchHistorySelfList(query:any): AxiosPromise<any> {
  return request({
    url: '/ach/history/myself',
    method: 'get',
    params: query
  });
}

// 获取成果用户权限列表
export function getAchUserList(query?: any): AxiosPromise<any> {
  return request({
    url: '/ach/user/list',
    method: 'get',
    params: query
  });
}
export function getAchUser(dataId: any,achType:any): AxiosPromise<any> {
  return request({
    url: '/ach/user/'+dataId+'/'+achType,
    method: 'get',
  });
}
// 分配新的成果用户权限
export function updateAchUser(data: any): AxiosPromise<any> {
  return request({
    url: '/ach/user/update',
    method: 'put',
    data: data
  });
}
// 分配新的成果用户权限
export function addAchUser(data: any): AxiosPromise<any> {
  return request({
    url: '/ach/user/add',
    method: 'post',
    data: data
  });
}
// 分配新的用户的成果权限
export function analyseAchUsers(data: any): AxiosPromise<any> {
  return request({
    url: '/ach/user/analyse',
    method: 'post',
    data: data
  });
}

