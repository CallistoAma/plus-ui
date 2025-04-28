import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AssessUserPageQuery, AssessUserVO } from '@/api/assess/detail/types';
import { ManageQuery, ManageVO } from '@/api/assess/manage/types';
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

export const listMyAssess = (userId: string | number, query?: ManageQuery): AxiosPromise<ManageVO[]> => {
  return request({
    url: '/annualAssess/detail/list/assessments/' + userId,
    method: 'get',
    params: query
  });
};
