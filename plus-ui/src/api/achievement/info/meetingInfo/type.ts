/**
 * 会议信息查询参数类型
 */
export interface MeetingInfoQuery extends PageQuery {
  meetingName?: string;
  meetingType?: string;
  locationCountry?: string; // 地点（国家）
  locationCity?: string; // 地点（城市）
  isInternational?: boolean | string;
  meetingMode?:string;
}

/**
 * 会议信息数据类型
 */
export interface MeetingInfoVO {
  id?: number;
  meetingName: string; // 会议名称
  meetingTime: string; // 会议时间
  locationCountry: string; // 地点（国家）
  locationCity: string; // 地点（城市）
  isInternational: boolean; // 是否国际会议
  meetingType: string; // 会议类型（主办、承办、协办、参会）
  organizer?: string; // 主办单位
  undertaker?: string; // 承办单位
  participantsNumber?: number; // 参会人数
  attendeeName?: string; // 姓名（参会时）
  reportTitle?: string; // 报告题目（参会时）
  remarks?: string; // 备注
  coOrganizer?:string;
  claimState:number;
  filler?:string;
  meetingMode: string; // 会议模式
}
