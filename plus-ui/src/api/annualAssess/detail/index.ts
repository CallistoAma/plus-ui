import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AssessUserPageQuery, AssessUserVO, AnnualAssessmentVO } from '@/api/annualAssess/detail/types';
import { AssessQuery, AssessVO } from '@/api/annualAssess/manage/types';
/**
 * 查询该考核所有用户
 * @param id
 */
export const getAssessUser = (assessId: string | number, query?: AssessUserPageQuery): AxiosPromise<AssessUserVO> => {
  return request({
    url: '/annualAssess/detail/list/users/' + assessId,
    method: 'get',
    params: query
  });
};

export const listMyAssess = (userId: string | number, query?: AssessQuery): AxiosPromise<AssessVO[]> => {
  return request({
    url: '/annualAssess/detail/list/assessments/' + userId,
    method: 'get',
    params: query
  });
};

export const fillOutAssess = (data: AnnualAssessmentVO) => {
  return request({
    url: '/annualAssess/detail',
    method: 'post',
    data: data
  });
};

export const getDetail = (id: string | number): AxiosPromise<AnnualAssessmentVO> => {
  return request({
    url: '/annualAssess/detail/' + id,
    method: 'get'
  });
};
