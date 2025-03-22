import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import {AchievementInfoQuery, AchievementInfoVO} from '@/api/appointmentRequest/achievementInfo/types';

export function listAchievementInfo(query: AchievementInfoQuery): AxiosPromise<any> {
  return request({
    url: `/appointment/achievementinfo/list`,
    method: 'get',
    params: query,
  });
}

export const getAchievementInfoDetail = (id: string | number): AxiosPromise<AchievementInfoVO> =>  {
  return request({
    url: '/appointment/achievementinfo/' + id,
    method: 'get'
  });
}

export const addAchievementInfoData = (data: AchievementInfoVO) => {
  return request({
    url: '/appointment/achievementinfo/save',
    method: 'post',
    data: data
  });
}

export const updateAchievementInfoData = (data: AchievementInfoVO) => {
  return request({
    url: '/appointment/achievementinfo/update',
    method: 'put',
    data: data
  });
}


export function delAchievementInfoData(ids: any): AxiosPromise<any> {
  return request({
    url: '/appointment/achievementinfo/delete',
    data: ids,
    method: 'delete'
  });
}
