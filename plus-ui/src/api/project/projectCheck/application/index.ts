import { projectApplyVO } from '@/api/project/projectCheck/application/types';
import request from '@/utils/request';
import { AxiosPromise } from 'axios';

// 新增申请审查
export function addProjectApply(data: projectApplyVO): AxiosPromise<any> {
  return request({
    url: '/project/apply',
    method: 'post',
    data: data
  });
}
