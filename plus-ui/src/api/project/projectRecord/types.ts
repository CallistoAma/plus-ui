export interface RecordDataVo {
    id: number;  //id
    projectId: number;  //项目id
    applyId: number;  //申请id
    recordOssId: number;  //备案图片ossId
    recordCode: string;   //备案号
    recordDate: string;   //备案日期
    nct: string;   //科技量值NCT
}
export interface RecordQuery {
    name: string;  //项目名称
    auditType: string;  //审查类型
    status: string; //备案状态
}

export interface pageQuery {
    pageSize: number;
    pageNum: number;
    orderByColumn: string;
    isAsc: string;
}
export interface ApproveVo {
    id: number;
    status: number;
    remark: string;
}
export interface RecordVo {
    id: number;
    projectId: number;
    applyId: number;
    name: string;
    dept: string;
    acceptCode: string;
    auditType: string;
    recordOssId: number;
    recordOssUrl: string;
    recordCode: string;
    recordDate: string;
    nct: string;
    remark: string;
    status: number;
  
  }
