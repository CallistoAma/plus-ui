import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ProjectInfoVo, ProjectQuery,pageQuery, inviteQuery } from '@/api/project/projectList/types';
import { UserVO, UserQuery} from '@/api/system/user/types';
import { MemberVO } from '@/api/resume/academic_member/types';

export function getProjectList(data: ProjectQuery,query: pageQuery): AxiosPromise<any> {
  return request({
    url: `/project/list`,
    method: 'post',
    params: query,
    data: data
  });
}

export const addProjectData = (data: ProjectInfoVo) => {
  return request({
    url: '/project/save',
    method: 'post',
    data: data
  });
};
//删除项目
export function delProjectData(id?: number | Array<string | number>) {
  return request({
    url: '/project/' + id,
    method: 'delete'
  });
}

export const updateProjectData = (data: ProjectInfoVo) => {
  return request({
    url: '/project/update',
    method: 'put',
    data: data
  });
};
export const updateMemberData = (data: ProjectInfoVo) => {
  return request({
    url: '/project/member/update',
    method: 'post',
    data: data
  });
};

//获取项目
export function getProjectData(id: number): AxiosPromise<any>{
  return request({
    url: '/project/id/' + id,
    method: 'get'
  });
}
//获取成员
export function getMemberData(projectId: number): AxiosPromise<any> {
  return request({
    url: `/project/member/list`,
    method: 'get',
    params: { projectId }
  });
}
export const dealInvitation = (data: inviteQuery) => {
  return request({
    url: '/project/member/dealInvitation',
    method: 'post',
    data: data
  });
};
export const addMemberData = (data: MemberVO) => {
  return request({
    url: '/project/member/invite',
    method: 'post',
    data: data
  });
};
//删除成员
export function delMemberData(projectId?: number, memberId?: string | number | Array<string | number>) {
  return request({
    url: `/project/${projectId}/member/${memberId}`,
      method: 'delete'
  });
}

//获取申请列表
export function getProjectApplyList(projectId: number): AxiosPromise<any> {
  return request({
    url: '/project/' + projectId + '/apply/list',
    method: 'get',
    params: { projectId }
  });
}
// 获取用户列表
export const getInfo = (query: UserQuery, nickName: string): AxiosPromise<any> => {
  return request({
    url: '/system/user/list',
    method: 'get',
    params: {...query,nickName}
  });
}

// 获取用户详细信息
export const getInfoByRole = (query: UserQuery, nickName: string,roleIds: string[]): AxiosPromise<any> => {
  return request({
    url: '/system/user/list',
    method: 'get',
    params: {...query,nickName,roleIds}
  });
}


// 获取角色id串
export const getRoleIds = (roleNames: string): AxiosPromise<any> => {
  return request({
    url: '/system/role/getRoleIds',
    method: 'get',
    params: {
      roleNames
    }
  });
}

