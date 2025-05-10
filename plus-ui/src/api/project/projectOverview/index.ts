import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { defenseVo } from '@/api/project/projectOverview/types'
export function getProjectApplyList(projectId:number): AxiosPromise<any> {
  return request({
    url: '/project/' +projectId +'/apply/list',
    method: 'get',
    params: {projectId},
  });
}

export const addDefendantData = (applyId: number,data: defenseVo) => {
  return request({
    url: `/project/apply/${applyId}/defense`,
    method: 'post',
    data: data
  });
};

//复审
export const reApplyData = (applyId: number) => {
  return request({
    url: '/project/reapply',
    method: 'post',
    params: { applyId }
  });
};


export const revokeApply = (applyId: string | number)  => {
  return request({
    url: '/project/doc/revoke/' + applyId,
    method: 'post'
  });
};
export const rollBackApply = (applyId: string | number) => {  
  return request({  
    url: '/project/apply/rollback',  
    method: 'post',  
    params: { applyId } 
  });  
}
