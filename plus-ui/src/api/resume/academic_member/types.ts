export interface academicMemberVO {
    id: number;  //学术委员id
    userId: number;  //用户id
    organization: string;  //单位
    dept: string;  //科室
    name: string;  //姓名
    telephone?: string;  //电话
    email?: string;  //邮箱
}

export interface memberQuery {
    organization: string;  //单位
    dept: string;  //科室
    name: string;  //姓名
}

export interface pageQuery {
    pageSize: number;
    pageNum: number;
    orderByColumn: string;
    isAsc: string;
}