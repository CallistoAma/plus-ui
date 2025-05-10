export interface MeetingInfoVo {
    auditType: number;//审查类型
    meetingInfoList: meetingInfoListVo[];
    academicMemberList: academicMemberListVo[];
}
export interface meetingInfoListVo {
    academicId: number;
    academicName: string;
    role: number;
}
export interface academicMemberListVo {
    applyId: number;
    date: string;
    startTime: string;
    endTime: string;
    place: string;
}
export interface MeetingQuery {
    projectName?: string;
    type?: number;
    status?: number;
    verdict?: number;
}