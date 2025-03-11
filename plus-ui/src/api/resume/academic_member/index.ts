import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { academicMemberVO, pageQuery, memberQuery } from '@/api/resume/academic_member/types';

export function listMember(data: memberQuery, query: pageQuery): AxiosPromise<any> {
    return request({
        url: `/academic/member/list`,
        method: 'post',
        params: query,
        data: data
    });
}

export function listMemberForProject(data: academicMemberVO): AxiosPromise<any> {
  return request({
    url: `/project/censor/academicMember/list/`,
    method: 'get',
    data: data
  });
}

export const addMemberData = (data: academicMemberVO) => {
    return request({
      url: '/academic/member/save',
      method: 'post',
      data: data
    });
  }

export const updateMemberData = (data: academicMemberVO) => {
    return request({
      url: '/academic/member/update',
      method: 'put',
      data: data
    });
  }


  export function delMemberData(id: string | number): AxiosPromise<any> {
    return request({
      url: '/academic/member/' + id,
      method: 'delete'
    });
  }
