export interface TemplateVo {
    id: number;
    ossId: number;
    typeKey: string;
    typeName: string;
    name: string;
    description: string;
    status: number;
}
export interface pageQuery {
    pageSize: number;
    pageNum: number;
    orderByColumn: string;
    isAsc: string;
}