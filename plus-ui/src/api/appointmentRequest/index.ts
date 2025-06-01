import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AppointmentTableForm, AppointmentTableVO } from '@/api/appointmentRequest/types';

export function listAppointmentTable(query: AppointmentTableForm): AxiosPromise<any> {
  return request({
    url: `/appointment/appointmentTable/list`,
    method: 'get',
    params: query
  });
}

export function applyInfo(appointmentId: string | number): AxiosPromise<any> {
  return request({
    url: `/appointment/appointmentTable/apply-info?appointmentId=` + appointmentId,
    method: 'get'
  });
}

export function listAppointmentTableByPostionId(id: string | number): AxiosPromise<any> {
  return request({
    url: `/appointment/appointmentTable/listByPostionId?positionId=` + id,
    method: 'get'
  });
}

export const getAppointmentTableDetail = (id: string | number): AxiosPromise<AppointmentTableVO> => {
  return request({
    url: '/appointment/appointmentTable/' + id,
    method: 'get'
  });
};

export const addAppointmentTableData = (data: AppointmentTableVO) => {
  return request({
    url: '/appointment/appointmentTable/save',
    method: 'post',
    data: data
  });
};

export const testAppointmentExport = () => {
  return request({
    url: '/appointment/appointmentTable/export',
    method: 'get',
    responseType: 'blob' // 关键：指定响应类型为二进制流
  }).then((response) => {
    // 创建Blob对象
    const blob = new Blob([response.data], {
      type: 'application/vnd.openxmlformats-officedocument.wordprocessingml.document'
      // 若导出Excel，改为：'application/vnd.ms-excel'
    });

    // 从响应头获取文件名（如果后端设置了Content-Disposition）
    const contentDisposition = response.headers['content-disposition'];
    let fileName = 'export.docx';
    if (contentDisposition) {
      const fileNameMatch = contentDisposition.match(/filename="?([^"]+)"?/);
      if (fileNameMatch && fileNameMatch[1]) {
        fileName = decodeURIComponent(fileNameMatch[1]);
      }
    }

    // 创建下载链接并触发下载
    const link = document.createElement('a');
    link.href = URL.createObjectURL(blob);
    link.setAttribute('download', fileName);
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  });
};
export const updateAppointmentTableData = (data: AppointmentTableVO) => {
  return request({
    url: '/appointment/appointmentTable/update',
    method: 'put',
    data: data
  });
};

export function delAppointmentTableData(ids: any): AxiosPromise<any> {
  return request({
    url: '/appointment/appointmentTable/delete',
    data: ids,
    method: 'delete'
  });
}

export function delAppointmentTableDataById(id: number): Promise<any> {
  return request({
    url: `/appointment/appointmentTable/delete?appointmentId=` + id,
    method: 'delete'
  });
}
