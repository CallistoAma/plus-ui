import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AssessUserPageQuery, AssessUserVO } from '@/api/assess/detail/types';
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
