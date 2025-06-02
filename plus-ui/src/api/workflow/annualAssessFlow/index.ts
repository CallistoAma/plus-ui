import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AnnualAssessFlowVO, AnnualAssessFlowForm } from '@/api/workflow/AnnualAssessFlow/types';

export const getAnnualAssessFlow = (id: string | number): AxiosPromise<AnnualAssessFlowVO> => {
  return request({
    url: '/workflow/annualAssessFlow/' + id,
    method: 'get'
  });
};

export const addAnnualAssessFlow = (data: AnnualAssessFlowForm): AxiosPromise<AnnualAssessFlowVO> => {
  return request({
    url: '/workflow/annualAssessFlow',
    method: 'post',
    data: data
  });
};

export const updateAnnualAssessFlow = (data: AnnualAssessFlowForm): AxiosPromise<AnnualAssessFlowVO> => {
  return request({
    url: '/workflow/annualAssessFlow',
    method: 'put',
    data: data
  });
};

export const delAnnualAssessFlow = (id: string | number | Array<string | number>) => {
  return request({
    url: '/workflow/annualAssessFlow/' + id,
    method: 'delete'
  });
};

export const getFlowByDetailId = (detailId: string | number): AxiosPromise<AnnualAssessFlowVO> => {
  return request({
    url: '/workflow/annualAssessFlow/detail/' + detailId,
    method: 'get'
  });
};

/**
 * 根据BusinessId获得TaskId
 * @param data
 */
export const getTaskIdByBusinessId = (businessId: string): AxiosPromise<string> => {
  return request({
    url: '/workflow/annualAssessFlow/getTaskId/' + businessId,
    method: 'get'
  });
};
