import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { GuidelineVO} from '@/api/achievement/guideline/types';

export function listGuideline(query: pageQuery): AxiosPromise<any> {
  return request({
    url: `/ach/guideline/list`,
    method: 'get',
    params: query,
  });
}

export const getGuidelineDetail = (id: string | number): AxiosPromise<GuidelineVO> =>  {
  return request({
    url: '/ach/guideline/' + id,
    method: 'get'
  });
}

export const addGuidelineData = (data: GuidelineVO) => {
  return request({
    url: '/ach/guideline/save',
    method: 'post',
    data: data
  });
}

export const updateGuidelineData = (data: GuidelineVO) => {
  return request({
    url: '/ach/guideline/update',
    method: 'put',
    data: data
  });
}

export function delGuidelineData(ids: any): AxiosPromise<any> {
  return request({
    url: '/ach/guideline/delete',
    data: ids,
    method: 'delete'
  });
}
