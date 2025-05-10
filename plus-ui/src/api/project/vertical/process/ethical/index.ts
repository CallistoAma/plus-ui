import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import {ProjectInfoVO} from "@/api/project/vertical/info/type";

export interface EthicalQuery extends PageQuery {
  projectName?: string ;
  projectType?: string | number;
  projectManager?: string;
  projectStatus?: string | number;
  projectNum?:string | number;
  department?:string;
  approvalType?:string|number; //审查类型
  approvalStatus?:string|number;//审核状态
  approvalTime?:string;//审核时间
}

/**
 * 查询所有项目生物伦理审查状态
 * @param query
 */
export function listEthicalStatusInfo (query?: EthicalQuery): AxiosPromise<ProjectInfoVO[]> {
  return request({
    url: '/project/process/ethical/list',
    params: query,
    method: 'get',
  });
};
