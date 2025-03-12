import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AnnouncementVO, AnnouncementForm, AnnouncementQuery } from '@/api/todolist/announcement/types';

/**
 * 查询公告列表
 * @param query
 * @returns {*}
 */

export const listAnnouncement = (query?: AnnouncementQuery): AxiosPromise<AnnouncementVO[]> => {
  return request({
    url: '/todolist/announcement/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公告详细
 * @param id
 */
export const getAnnouncement = (id: string | number): AxiosPromise<AnnouncementVO> => {
  return request({
    url: '/todolist/announcement/' + id,
    method: 'get'
  });
};

/**
 * 新增公告
 * @param data
 */
export const addAnnouncement = (data: AnnouncementForm) => {
  return request({
    url: '/todolist/announcement',
    method: 'post',
    data: data
  });
};

/**
 * 修改公告
 * @param data
 */
export const updateAnnouncement = (data: AnnouncementForm) => {
  return request({
    url: '/todolist/announcement',
    method: 'put',
    data: data
  });
};

/**
 * 删除公告
 * @param id
 */
export const delAnnouncement = (id: string | number | Array<string | number>) => {
  return request({
    url: '/todolist/announcement/' + id,
    method: 'delete'
  });
};
