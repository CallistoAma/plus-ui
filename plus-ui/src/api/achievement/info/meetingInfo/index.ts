import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { MeetingInfoQuery, MeetingInfoVO } from './type';

/**
 * 查询会议信息列表
 */
export function listMeetingInfo(query: MeetingInfoQuery): AxiosPromise<any> {
  return request({
    url: '/ach/meeting/info/list',
    method: 'get',
    params: query
  });
}

/**
 * 查询会议信息详情
 */
export function getMeetingInfo(id: number | string): AxiosPromise<any> {
  return request({
    url: `/ach/meeting/info/${id}`,
    method: 'get'
  });
}

/**
 * 新增会议信息
 */
export function addMeetingInfo(data: MeetingInfoVO): AxiosPromise<any> {
  return request({
    url: '/ach/meeting/info/add',
    method: 'post',
    data: data
  });
}

/**
 * 修改会议信息
 */
export function updateMeetingInfo(data: MeetingInfoVO): AxiosPromise<any> {
  return request({
    url: '/ach/meeting/info/update',
    method: 'put',
    data: data
  });
}

/**
 * 删除会议信息
 */
export function deleteMeetingInfo(ids: number[]|any): AxiosPromise<any> {
  return request({
    url: '/ach/meeting/info/delete',
    method: 'delete',
    data: ids
  });
}
