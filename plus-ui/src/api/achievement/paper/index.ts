import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { pageQuery } from "@/api/resume/achList/types";

// 查询数据列表
export function getPaperOriginDataList(query?:any): any {
  return request({
    url: 'ach/paper/origin/list',
    method: 'get',
    params: query
  });
}

// 查询论文根据论文标题模糊
export function getPaperOriginDataByPaperTitle(paperTitle: string): AxiosPromise<any> {
  return request({
    url: 'ach/paper/origin/search',
    method: 'get',
    params: { paperTitle }
  });
}
// 查询论文原始数据详细
export function getPaperOriginDataById(id: number): AxiosPromise<any> {
  return request({
    url: 'ach/paper/origin/' + id,
    method: 'get'
  });
}


export function addPaperOriginData(data:any): AxiosPromise<any> {
  return request({
    url: 'ach/paper/origin',
    method: 'post',
    data: data
  });
}

export function deletePaperOriginData(id:any): AxiosPromise<any> {
  return request({
    url: 'ach/paper/origin/' + id,
    method: 'delete',
  });
}

export function getPaperHandleDataById(id: number|string): AxiosPromise<any> {
  return request({
    url: 'ach/paper/handle/' + id,
    method: 'get'
  });
}

export function updatePaperHandleData(data:any): AxiosPromise<any> {
  return request({
    url: 'ach/paper/handle/edit',
    method: 'put',
    data: data
  });
}

export function getPaperHandleDataList(query?:any): AxiosPromise<any> {
  return request({
    url: 'ach/paper/handle/list',
    method: 'get',
    params: query
  });
}
export function getPaperOriginDatas(ids: any): AxiosPromise<any> {
  return request({
    url: '/ach/paper/listByIds',
    data: ids,
    method: 'post'
  });
}
