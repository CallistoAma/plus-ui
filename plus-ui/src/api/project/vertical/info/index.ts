import request from '@/utils/request';
import {AxiosPromise} from 'axios';
import {ProjectInfoForm, ProjectInfoQuery, ProjectInfoVO} from "@/api/project/vertical/info/type";

export function listProject(query?: ProjectInfoQuery): AxiosPromise<ProjectInfoVO[]> {
  return request({
    url: '/vertical/project/list',
    params: query,
    method: 'get',
  });
};

export function allProject(): AxiosPromise<ProjectInfoVO[]> {
  return request({
    url: '/vertical/project/all',
    method: 'get',
  });
};


export const getProjectInfo = (id: string | number): AxiosPromise<ProjectInfoVO[]> => {
  return request({
    url: '/vertical/project/' + id,
    method: 'get'
  });
};


export const addProject = (data: ProjectInfoVO) => {
  return request({
    url: '/vertical/project',
    method: 'post',
    data: data
  });
};


export const updateProject = (data: ProjectInfoVO) => {
  return request({
    url: '/vertical/project',
    method: 'put',
    data: data
  });
};


export const delProject = (id: string | number | Array<string | number>) => {
  return request({
    url: '/vertical/project/' + id,
    method: 'delete'
  });
};
