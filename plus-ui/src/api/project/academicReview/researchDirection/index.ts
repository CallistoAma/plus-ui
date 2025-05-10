import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import {ResearchDirectionVo} from "@/api/project/academicReview/researchDirection/types";


//学术委员提交审查工作表
export const setDirection = (applyId: number,data: ResearchDirectionVo): AxiosPromise<any> => {
  return request({
    url: `/project/censor/setDirection/${applyId}`,
    method: 'post',
    data: data
  });
}

