import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { pageQuery } from '@/api/resume/resumeList/types';
// 查询个人的标准数据
export function queryStandardListByUser(data: any, query: pageQuery): AxiosPromise<any> {
  return request({
    url: '/ach/user/standard/list',
    method: 'post',
    params: query,
    data: data
  });
}

// 查询个人的标准数据
export function queryPatentListByUser(data: any, query: pageQuery): AxiosPromise<any> {
  return request({
    url: '/ach/user/patent/list',
    method: 'post',
    params: query,
    data: data
  });
}

// 查询个人的指南数据
export function queryGuidelineListByUser(data: any, query: pageQuery): AxiosPromise<any> {
  return request({
    url: '/ach/user/guideline/list',
    method: 'post',
    params: query,
    data: data
  });
}

// 查询个人的论文数据
export function queryPaperListByUser(data: any, query: pageQuery): AxiosPromise<any> {
  return request({
    url: '/ach/user/paper/list',
    method: 'post',
    params: query,
    data: data
  });
}

// 查询个人的获奖数据
export function queryAwardListByUser(data: any, query: pageQuery): AxiosPromise<any> {
  return request({
    url: '/ach/user/award/list',
    method: 'post',
    params: query,
    data: data
  });
}

// 查询个人的专著数据
export function queryBookListByUser(data: any, query: pageQuery): AxiosPromise<any> {
  return request({
    url: '/ach/user/book/list',
    method: 'post',
    params: query,
    data: data
  });
}

// 查询所有人员信息
export function queryInfoList(data: any, query: pageQuery): AxiosPromise<any> {
  return request({
    url: '/user/manage/list',
    method: 'post',
    params: query,
    data: data
  });
}

// 个人信息维护->个人成果->统计数
export function getAchCountMap(userId: any): AxiosPromise<any> {
  return request({
    url: '/ach/user/count/' + userId,
    method: 'get'
  });
}
