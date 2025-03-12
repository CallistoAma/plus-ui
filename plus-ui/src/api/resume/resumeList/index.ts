import request from '@/utils/request';
import {AxiosPromise} from 'axios';
import {ResumeVO, pageQuery} from "@/api/resume/resumeList/types";
import { OssVO } from '@/api/system/oss/types';

export function listResume(data: any, query: pageQuery): AxiosPromise<any> {
  return request({
    url: '/resume/list',
    method: 'post',
    params: query,
    data: data
  });
};


export const getResumeById = (id: string | number): AxiosPromise<ResumeVO> => {
  return request({
    url: '/resume/' + id,
    method: 'get'
  });
};

export const getResumeByUserId = (userId: string | number): AxiosPromise<ResumeVO> => {
  return request({
    url: '/resume/user/' + userId,
    method: 'get'
  });
};

export const addResume = (data: ResumeVO) => {
  return request({
    url: '/resume/save',
    method: 'post',
    data: data
  });
};


export const updateResume = (data: ResumeVO) => {
  return request({
    url: '/resume/update',
    method: 'put',
    data: data
  });
};

// 查询OSS对象基于id串
export function listByIds(ossId: string | number): AxiosPromise<OssVO[]> {
  return request({
    url: '/resource/oss/listByIds/' + ossId,
    method: 'get'
  });
}
// 更新OSS对象
export function uploadOss(ossId: string | number): AxiosPromise<OssVO[]> {
  return request({
    url: '/resource/oss/upload_new/' + ossId,
    method: 'get'
  });
}