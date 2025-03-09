import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UserInfoAuthVo, UserInfoAuthQuery, UserInfoAuthForm, UserInfoAuditForm } from '@/api/resume/apply/types';

/**
 * 接口位置：个人信息认证菜单
 * 查询个人信息认证申请
 * @param query
 * @returns {*}
 */

export const listUserApply = (query?: UserInfoAuthQuery): AxiosPromise<UserInfoAuthVo[]> => {
  return request({
    url: '/user/info/auth/list',
    method: 'get',
    params: query
  });
};

/**
 * 接口位置：个人信息维护->去认证
 * 获取待审和认证失败的人员信息项
 * @param id
 * @returns
 */
export const getUserApplyTodo = (id: string | number): AxiosPromise<UserInfoAuthVo> => {
  return request({
    url: '/user/info/auth/todo/' + id,
    method: 'get'
  });
};

/**
 * 接口位置：工作流中的办理功能
 * 审核页面显示待认证的用户信息
 * @param id
 */
export const getUserApply = (id: string | number): AxiosPromise<UserInfoAuthVo> => {
  return request({
    url: '/user/info/auth/' + id,
    method: 'get'
  });
};

/**
 * 接口位置：个人信息维护页面
 * 显示人员信息项的状态
 * @param id
 */
export const getUserInfoStatus = (id: string | number): AxiosPromise<UserInfoAuthVo> => {
  return request({
    url: '/user/info/auth/status/' + id,
    method: 'get'
  });
};

/**
 * 接口位置：个人信息维护->去认证
 * 添加已勾选的个人信息认证项（教育经历、工作经历、临床研究经历、获奖、学术任职）
 * @param data
 */
export const addUserApply = (data: UserInfoAuthForm[]): AxiosPromise<UserInfoAuthVo> => {
  return request({
    url: '/user/info/auth/save',
    method: 'post',
    data: data
  });
};

/**
 * 修改请假
 * @param data
 */
export const updateUserApply = (data: UserInfoAuthForm): AxiosPromise<UserInfoAuthVo> => {
  return request({
    url: '/user/info/auth',
    method: 'put',
    data: data
  });
};

/**
 * 删除个人信息认证申请
 * 接口位置：个人信息认证菜单
 * @param id
 */
export const delUserApply = (id: string | number | Array<string | number>) => {
  return request({
    url: '/user/info/auth/' + id,
    method: 'delete'
  });
};

/**
 * 接口位置：工作流中的办理功能
 * 对一条或多条个人信息进行认证通过或不通过操作
 * @param data
 */
export const auditUserApply = (data: UserInfoAuditForm[]): AxiosPromise<UserInfoAuthVo> => {
  return request({
    url: '/user/info/auth/audit',
    method: 'post',
    data: data
  });
};
