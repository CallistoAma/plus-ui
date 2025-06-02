import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TenureAssessFlowVO, TenureAssessFlowForm } from '@/api/workflow/TenureAssessFlow/types';

export const getTenureAssessFlow = (id: string | number): AxiosPromise<TenureAssessFlowVO> => {
  return request({
    url: '/workflow/tenureAssessFlow/' + id,
    method: 'get'
  });
};

export const addTenureAssessFlow = (data: TenureAssessFlowForm): AxiosPromise<TenureAssessFlowVO> => {
  return request({
    url: '/workflow/tenureAssessFlow',
    method: 'post',
    data: data
  });
};

export const updateTenureAssessFlow = (data: TenureAssessFlowForm): AxiosPromise<TenureAssessFlowVO> => {
  return request({
    url: '/workflow/tenureAssessFlow',
    method: 'put',
    data: data
  });
};

export const delTenureAssessFlow = (id: string | number | Array<string | number>) => {
  return request({
    url: '/workflow/tenureAssessFlow/' + id,
    method: 'delete'
  });
};

export const getFlowByDetailId = (detailId: string | number): AxiosPromise<TenureAssessFlowVO> => {
  return request({
    url: '/workflow/tenureAssessFlow/detail/' + detailId,
    method: 'get'
  });
};

/**
 * 根据BusinessId获得TaskId
 * @param data
 */
export const getTaskIdByBusinessId = (businessId: string): AxiosPromise<string> => {
  return request({
    url: '/workflow/tenureAssessFlow/getTaskId/' + businessId,
    method: 'get'
  });
};
