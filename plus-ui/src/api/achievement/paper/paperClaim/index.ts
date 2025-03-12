import request from '@/utils/request';
import { AxiosPromise } from 'axios';

// 查询成果类型列表
export function getOriginDataList(query?): any{
  return request({
    url: '/paper/data/origin',
    method: 'get',
    params: query
  });
}

//查询修改记录
export function getEditDataDetail(id:number, tableName?: string): AxiosPromise<any> {
  const params = tableName !== undefined ? { tableName } : {};
  return request({
    url: `/paper-edit-history/getLastEdit/` + id,
    method: 'get',
    params
  });
}

