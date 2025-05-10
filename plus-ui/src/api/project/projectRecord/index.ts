import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RecordVo, RecordQuery, pageQuery, ApproveVo } from '@/api/project/projectRecord/types'

export function getRecordList(listRecordDto: RecordQuery, pageQuery: pageQuery): AxiosPromise<any> {
    return request({
        url: `/project/record/list`,
        method: 'post',
        data: {
            ...listRecordDto,
            ...pageQuery
        }
    });
}


export const addRecordData = (data: RecordVo) => {
    return request({
        url: '/project/record/save',
        method: 'post',
        data: data
    });
};

export const updateRecordData = (data: RecordVo) => {
    return request({
        url: '/project/record/update',
        method: 'post',
        data: data
    });
};

export function delRecordData(id?: number | Array<string | number>) {
    return request({
        url: '/project/record/detele/' + id,
        method: 'delete'
    });
}
export function getRecordIfo(applyId?: number | Array<string | number>) {
    return request({
        url: `/project/apply${applyId}/record`,
        method: 'get'
    });
}
export function ApproveRecordData(data: ApproveVo) {
    return request({
        url: '/project/approve',
        method: 'post',
        data: data
    });
}