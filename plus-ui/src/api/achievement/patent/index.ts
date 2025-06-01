import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PatentQuery, PatentVO} from "@/api/achievement/patent/types";

// 查询专利列表
export function listPatentData(query: PatentQuery){
  return request({
    url: '/ach/patent/list',
    method: 'get',
    params: query
  });
}

//查询专利详情
export function getPatentDetail(id: number |string): AxiosPromise<any> {
  return request({
    url: '/ach/patent/' + id,
    method: 'get'
  });
}
// 新增专利数据
export function addPatentData(data:PatentVO)  {
  return request({
    url: '/ach/patent/save',
    method: 'post',
    data: data
  });
}
// 修改专利数据
export function updatePatentData(data: PatentVO) {
  return request({
    url: '/ach/patent/update',
    method: 'put',
    data: data
  });
}

//删除专利数据
export function delPatentData(ids: number[] | string[]): AxiosPromise<any> {
  return request({
    url: '/ach/patent/delete',
    data: ids,
    method: 'delete'
  });
}

export function getPatentDatas(ids: any): AxiosPromise<any> {
  return request({
    url: '/ach/patent/listByIds',
    data: ids,
    method: 'post'
  });
}
