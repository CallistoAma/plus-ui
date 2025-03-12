import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { SocialPositionQuery, SocialPositionVO } from '@/api/achievement/info/socialPosition/type';

// 查询社会任职列表
export function listSocialPositions(query: SocialPositionQuery): AxiosPromise<any> {
  return request({
    url: '/ach/social/position/list',
    method: 'get',
    params: query,
  });
}

// 查询社会任职详情
export function getSocialPositionDetail(id: number | string): AxiosPromise<any> {
  return request({
    url: `/ach/social/position/${id}`,
    method: 'get',
  });
}

// 新增社会任职
export function addSocialPosition(data: SocialPositionVO): AxiosPromise<any> {
  return request({
    url: '/ach/social/position/add',
    method: 'post',
    data,
  });
}

// 更新社会任职
export function updateSocialPosition(data: SocialPositionVO): AxiosPromise<any> {
  return request({
    url: '/ach/social/position/update',
    method: 'put',
    data,
  });
}

// 删除社会任职
export function deleteSocialPositions(ids: any): AxiosPromise<any> {
  return request({
    url: '/ach/social/position/delete',
    method: 'delete',
    data: ids,
  });
}
