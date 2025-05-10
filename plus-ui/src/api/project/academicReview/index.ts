import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ProjectInfoVo, pageQuery } from '@/api/project/projectList/types';
import { webSecretaryVerdictVo, academicVerdictListVo, applyQuery, docAuditQuery, acceptApplyInfo } from '@/api/project/academicReview/types'
import { dataScope } from '@/api/system/role';
import { EstablishVo,countQuery, countForm } from '@/api/project/academicReview/types';
export function getApplyList(data: applyQuery, query: pageQuery): AxiosPromise<any> {
    return request({
        url: `/project/apply/list`,
        method: 'post',
        params: query,
        data: data
    });
}
//受理
export const acceptApply = (applyId: number): AxiosPromise<any> => {
    return request({
        url: `/project/apply/${applyId}/accept/`,
        method: 'post'
    });
}
//送审:快审
export const acceptApplyAudit = (applyId: number | string, data: acceptApplyInfo): AxiosPromise<any> => {
    return request({
        url: `/project/apply/${applyId}/audit`,
        method: 'post',
        data: data
    });
}
//添加到会议列表
export const addToMeeting = (applyIds: (number | string)[]): AxiosPromise<any> => {
    return request({
        url: `/project/apply/addToMeeting`,
        method: 'post',
        data: { applyIds }
    });
}
//获取会审列表
export function getMeetingList(data: applyQuery, query: pageQuery): AxiosPromise<any> {
    return request({
        url: `/project/apply/list/meeting`,
        method: 'post',
        params: query,
        data: data
    });
}
//批量审查：会审
export function getMeetingBatch(data: acceptApplyInfo): AxiosPromise<any> {
    return request({
        url: `/project/apply/audit/batch`,
        method: 'post',
        data: data
    });
}
//获取附件列表
export const getApplyDoc = (applyId: number): AxiosPromise<any> => {
    return request({
        url: `/project/apply/${applyId}/doc`,
        method: 'get'
    });
}
//附件形审
export const docAudit = (data: docAuditQuery) => {
    return request({
        url: '/project/doc/audit',
        method: 'post',
        data: data
    });
}
//获取审查信息
export const getApplyData = (applyId: number): AxiosPromise<any> => {
    return request({
        url: `/project/apply/${applyId}`,
        method: 'get'
    });
}
//提交会议讨论
export const transferMeeting = (applyId: number): AxiosPromise<any> => {
    return request({
        url: `/project/apply/${applyId}/transferMeeting`,
        method: 'post'
    });
}
//秘书提交意见
export const secretaryCommit = (applyId: number, data: webSecretaryVerdictVo): AxiosPromise<any> => {
    return request({
        url: `/project/apply/${applyId}/secretaryCommit`,
        method: 'post',
        data: data
    });
}
//学术委员审查关联表信息
export const getCensorInfo = (applyId: number): AxiosPromise<any> => {
    return request({
        url: '/project/censor/getInfo',
        method: 'get',
        params: { applyId }
    });
}
//学术委员提交意见
export const academicCommit = (applyId: number, data: academicVerdictListVo): AxiosPromise<any> => {
    return request({
        url: `/project/apply/${applyId}/academicCommit`,
        method: 'post',
        data: data
    });
}
//获取最终决定
export const getFinalVerdict = (applyId: number): AxiosPromise<any> => {
    return request({
        url: `/project/apply/${applyId}/finalVerdict`,
        method: 'get'
    });
}
//退回
export const reverseApply = (applyId: string | number) => {
    return request({
        url: '/project/apply/reverse',
        method: 'post',
        params: { applyId }
    });
}

export const getApplyLog = (applyId: string | number) => {
    return request({
        url: `/project/apply/${applyId}/log`,
        method: 'get'
    });
}
export const uploadDirector = (applyId: string | number, data: any) => {
    return request({
        url: `/project/apply/${applyId}/uploadDirector`,
        method: 'post',
        params: { applyId },
        data: data
    });
}

export const getEstablish = (applyId: string | number) => {
    return request({
        url: `/project/doc/getEstablish/${applyId}`,
        method: 'get'
    });
}
export const commitEstablish = (data: EstablishVo) => {
    return request({
        url: `/project/doc/commitEstablish`,
        method: 'post',
        data: data
    });
}
//统计学术委员审查次数
export function getCountList(data: countForm, query: countQuery): AxiosPromise<any> {
    return request({
        url: `/project/academic/statistics`,
        method: 'post',
        params: query,
        data: data
    });
}
