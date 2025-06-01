import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import {BookQuery, BookVO} from "@/api/achievement/book/type";

// 查询书籍列表
export function listBookData(query: BookQuery): AxiosPromise<any> {
  return request({
    url: '/ach/book/list',
    method: 'get',
    params: query
  });
}

// 查询书籍详情
export function getBookDetail(id: number | string): AxiosPromise<any> {
  return request({
    url: '/ach/book/' + id,
    method: 'get'
  });
}

// 新增书籍数据
export function addBookData(data: BookVO): AxiosPromise<any> {
  return request({
    url: '/ach/book/save',
    method: 'post',
    data: data
  });
}

// 修改书籍数据
export function updateBookData(data: BookVO): AxiosPromise<any> {
  return request({
    url: '/ach/book/update',
    method: 'put',
    data: data
  });
}

// 删除书籍数据
export function delBookData(ids: number[] | string[]): AxiosPromise<any> {
  return request({
    url: '/ach/book/delete',
    method: 'delete',
    data: ids
  });
}

export function getBookDatas(ids: any): AxiosPromise<any> {
  return request({
    url: '/ach/book/listByIds',
    data: ids,
    method: 'post'
  });
}
