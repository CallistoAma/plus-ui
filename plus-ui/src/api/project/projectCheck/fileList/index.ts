import { AxiosPromise } from "axios";
import request from "@/utils/request";
import {
  AuditVo, docQuery, ProjectData, UploadFileDto,
} from "@/api/project/projectCheck/fileList/types";

export function getDoc(data: docQuery): AxiosPromise<any> {
  return request({
    url: `/project/doc/getDoc`,
    method: 'post',
    data: data
  });
}

export function commit(data: ProjectData): AxiosPromise<any> {
  return request({
    url: `/project/doc/commit`,
    method: 'post',
    data: data
  });
}

export function audit(data: AuditVo): AxiosPromise<any> {
  return request({
    url: `/project/doc/audit`,
    method: 'post',
    data: data
  });
}

export const getNofunding = (applyId: string | number): AxiosPromise<any> => {
  return request({
    url: '/project/doc/build/nofunding',
    method: 'post',
    params: { applyId }
  });
};
export const getDocList = (applyId: string | number, type: string | number): AxiosPromise<ProjectData> => {
  return request({
    url: '/project/doc/getDocList/' + applyId + '/' + type, // 在applyId和type之间添加'/'
    method: 'get'
  });
};




// export const submitApply = (applyId: string | number): AxiosPromise<ProjectData> => {
//   return request({
//     url: '/project/doc/submit/' + applyId,
//     method: 'post'
//   });
// };

export const submitApply = (applyId: string | number): AxiosPromise<any> => {
  return request({
    url: '/project/apply/commit',
    method: 'post',
    params: { applyId }
  });
};


export const uploadFileSubmit = (data: UploadFileDto): AxiosPromise<any> => {
  return request({
    url: '/project/doc/upload/submit',
    method: 'post',
    data: data
  });
}




