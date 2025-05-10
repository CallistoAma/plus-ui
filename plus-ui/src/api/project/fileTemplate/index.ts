import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TemplateVo, pageQuery } from '@/api/project/fileTemplate/types'

export function getTemplateList(dto: TemplateVo, pageQuery: pageQuery): AxiosPromise<any> {
    return request({
        url: `/project/template/list/page`,
        method: 'get',
        params: {
            ...dto,
            ...pageQuery
        }
    });
}

export const addTemplateData = (data: TemplateVo) => {
    return request({
        url: '/project/template/save',
        method: 'post',
        data: data
    });
};

export const updateTemplateData = (data: TemplateVo) => {
    return request({
        url: '/project/template/update',
        method: 'put',
        data: data
    });
};

export function delTemplateData(id?: number | Array<string | number>) {
    return request({
        url: '/project/template/' + id,
        method: 'delete'
    });
}