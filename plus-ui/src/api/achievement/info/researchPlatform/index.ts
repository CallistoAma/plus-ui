import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import {
  ResearchPlatformDTO,
  ResearchPlatformQuery,
  ResearchPlatformVO
} from "@/api/achievement/info/researchPlatform/type";

// 查询科研平台列表
export function getResearchPlatformList(query: ResearchPlatformQuery): AxiosPromise<any> {
  return request({
    url: '/ach/research/platform/list',
    method: 'get',
    params: query
  });
}

// 查询科研平台详情
export function getResearchPlatformDetail(id: number): AxiosPromise<ResearchPlatformVO> {
  return request({
    url: `/ach/research/platform/${id}`,
    method: 'get'
  });
}

// 新增科研平台
export function addResearchPlatform(data: ResearchPlatformDTO): AxiosPromise<void> {
  return request({
    url: '/ach/research/platform',
    method: 'post',
    data
  });
}

// 修改科研平台
export function updateResearchPlatform(data: ResearchPlatformDTO): AxiosPromise<void> {
  return request({
    url: '/ach/research/platform',
    method: 'put',
    data
  });
}

// 删除科研平台
export function deleteResearchPlatform(ids: any|number[]): AxiosPromise<void> {
  return request({
    url: `/ach/research/platform`,
    method: 'delete',
    data: ids
  });
}



