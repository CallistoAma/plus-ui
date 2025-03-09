import { editQuery, editVo } from '@/api/achievement/paper/paperEdit/types';
import request from '@/utils/request';
import { AxiosPromise } from 'axios';

// 查询修改记录列表
export function listEditData(query: editQuery): any {
    return request({
      url: '/paper-edit-history/retrievalByTable',
      method: 'get',
      params: query
    });
  }

// 查询修改记录详细
export function getEditDetail(id: number): AxiosPromise<any> {
  return request({
    url: '/paper-edit-history/getLastEdit/' + id,
    method: 'get'
  });
}
// 查询论文标题
export function getPaperName(id: number): AxiosPromise<any> {
  return request({
    url: '/paper/data/getTitle/' + id,
    method: 'get'
  });
}
// 查询专利标题
export function getPatentName(id: number): AxiosPromise<any> {
  return request({
    url: '/patent-data/getTitle/' + id,
    method: 'get'
  });
}
