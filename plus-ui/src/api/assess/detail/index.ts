import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AssessUserPageQuery, AssessUserVO, TenureAssessmentVO } from '@/api/assess/detail/types';
import { ManageQuery, ManageVO } from '@/api/assess/manage/types';
/**
 * 查询该考核所有用户
 * @param id
 */
export const getAssessUser = (assessId: string | number, query?: AssessUserPageQuery): AxiosPromise<AssessUserVO> => {
  return request({
    url: '/assess/detail/list/users/' + assessId,
    method: 'get',
    params: query
  });
};

export const fillOutAssess = (data: TenureAssessmentVO) => {
  return request({
    url: '/assess/detail',
    method: 'post',
    data: data
  });
};

export const listMyAssess = (userId: string | number, query?: ManageQuery): AxiosPromise<ManageVO[]> => {
  return request({
    url: '/assess/detail/list/assessments/' + userId,
    method: 'get',
    params: query
  });
};
export const getDetail = (id: string | number): AxiosPromise<TenureAssessmentVO> => {
  return request({
    url: '/assess/detail/' + id,
    method: 'get'
  });
};
