import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ProductVO, ProductForm, ProductQuery } from '@/api/achievement/product/types';

/**
 * 查询教学成果列表
 * @param query
 * @returns {*}
 */

export const listProduct = (query?: ProductQuery): AxiosPromise<ProductVO[]> => {
  return request({
    url: '/achievement/product/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询教学成果详细
 * @param id
 */
export const getProduct = (id: string | number): AxiosPromise<ProductVO> => {
  return request({
    url: '/achievement/product/' + id,
    method: 'get'
  });
};

/**
 * 新增教学成果
 * @param data
 */
export const addProduct = (data: ProductForm) => {
  return request({
    url: '/achievement/product',
    method: 'post',
    data: data
  });
};

/**
 * 修改教学成果
 * @param data
 */
export const updateProduct = (data: ProductForm) => {
  return request({
    url: '/achievement/product',
    method: 'put',
    data: data
  });
};

/**
 * 删除教学成果
 * @param id
 */
export const delProduct = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/product/' + id,
    method: 'delete'
  });
};

/**
 * 提交审核
 */
export const submitProduct = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/product/' + id + '/submit',
    method: 'put'
  });
};
/**
 * 不通过审核
 */
export const auditFailProduct = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/product/' + id + '/auditFail',
    method: 'put'
  });
};

/**
 * 通过审核
 */
export const auditPassProduct = (id: string | number | Array<string | number>) => {
  return request({
    url: '/achievement/product/' + id + '/auditPass',
    method: 'put'
  });
};
