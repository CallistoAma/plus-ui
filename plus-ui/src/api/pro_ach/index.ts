
import { AxiosPromise } from 'axios';
import request from '@/utils/request';

export function getAchCount(userId: Number, businessModule: Number,businessId:Number): AxiosPromise<any> {
  return request({
    url: `/output/count/${userId}/${businessModule}/${businessId}`,
    method: 'get',
  });
}

export function getAchClaimed(data:achInfo): AxiosPromise<achVo[]> {
  return request({
    url: `/output/ach/list`,
    method: 'post',
    data: data
  });
}

export function getBusinessAchList(data:any): AxiosPromise<any> {
  return request({
    url: `/output/business/ach/list`,
    method: 'post',
    data: data
  });
}


export function bindBusinessAch(data:any): AxiosPromise<any> {
  return request({
    url: `/project/output/bind/`,
    method: 'post',
    data: data
  });
}

export function deleteBusinessAch(userId:string,businessModule:number,businessId:string,achType:number,originalId:string): AxiosPromise<any> {
  return request({
    url: `/output/delete/${userId}/${businessModule}/${businessId}/${achType}/${originalId}`,
    method: 'delete',
  });
}

export function getAchBusiness(data:any): AxiosPromise<any> {
  return request({
    url: `/output/business/list`,
    method: 'post',
    data:data
  });
}

export interface achInfo{
  userId: string;
  businessModule:number,
  businessId:string,
  achType?: number;
  achTitle?: string;
}

export interface achVo{
  id: number;
  achType: string;
  achTitle: string;
  outputId: number;
}


export enum BussinessModuleEnum {
  HORIZONTAL_PROJECT = 0,   // 横向
  VERTICAL_PROJECT = 1, // 纵向
}
export const BusinessModuleMap = {
  [BussinessModuleEnum.HORIZONTAL_PROJECT]: '横向项目',
  [BussinessModuleEnum.VERTICAL_PROJECT]: '纵向项目',
}
