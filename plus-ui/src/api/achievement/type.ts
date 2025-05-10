export enum ClaimStateEnum {
  DRAFT = 0,         // 草稿
  WAITING = 1,       // 待审核
  FINISH = 2,        // 已完成
  INVALID = 3,       // 已作废
  BACK = 4,          // 已退回
  CANCEL = 5,        // 已撤销
  TERMINATION = 6,    // 已终止
  ADMIN = 7,         // 管理员导入
}

export const ClaimStateConfig = {
  [ClaimStateEnum.CANCEL]: { description: '已撤销', tagType: 'danger' },
  [ClaimStateEnum.DRAFT]: { description: '未认领', tagType: 'info' },
  [ClaimStateEnum.WAITING]: { description: '待审核', tagType: 'warning' },
  [ClaimStateEnum.FINISH]: { description: '已完成', tagType: 'success' },
  [ClaimStateEnum.INVALID]: { description: '已作废', tagType: 'danger' },
  [ClaimStateEnum.BACK]: { description: '已退回', tagType: 'warning' },
  [ClaimStateEnum.TERMINATION]: { description: '已终止', tagType: 'danger' },
  [ClaimStateEnum.ADMIN]: { description: '管理员导入', tagType: 'success' }
};
export const StatusConfig = {
  ["cancel"]: { description: '已撤销', tagType: 'danger' },
  ["draft"]: { description: '草稿', tagType: 'info' },
  ["waiting"]: { description: '待审核', tagType: 'warning' },
  ["finish"]: { description: '已完成', tagType: 'success' },
  ["invalid"]: { description: '已作废', tagType: 'danger' },
  ["back"]: { description: '已退回', tagType: 'warning' },
  ["termination"]: { description: '已终止', tagType: 'danger' },
  ["admin"]: { description: '管理员导入', tagType: 'success' }
};

export enum AchievementTypeEnum {
  PAPER = 0,   // 论文
  STANDARD = 1, // 标准
  PATENT = 2,   // 专利
  AWARD = 3,    // 获奖
  GUIDELINE = 4,     // 指南
  BOOK = 5,     // 书籍
  PR_REGISTRATION = 6,     // 项目登记
  SOCIAL_POSITION = 7,
  RESEARCH_PLATFORM = 8,
  MEETING_INFO = 9,
}

// AchievementTypeEnglish 映射类型码到英文小写名称
export const AchievementTypeEnglish = {
  [AchievementTypeEnum.PAPER]: 'paper',
  [AchievementTypeEnum.STANDARD]: 'standard',
  [AchievementTypeEnum.PATENT]: 'patent',
  [AchievementTypeEnum.AWARD]: 'award',
  [AchievementTypeEnum.GUIDELINE]: 'guideline',
  [AchievementTypeEnum.BOOK]: 'book',
  [AchievementTypeEnum.PR_REGISTRATION]: 'pr_registration',
  [AchievementTypeEnum.SOCIAL_POSITION]: 'social_position',
  [AchievementTypeEnum.RESEARCH_PLATFORM]: 'research_platform',
  [AchievementTypeEnum.MEETING_INFO]: 'meeting_info',
};
export const AchievementTypeChinese = {
  [AchievementTypeEnum.PAPER]: '论文',
  [AchievementTypeEnum.STANDARD]: '标准',
  [AchievementTypeEnum.PATENT]: '专利',
  [AchievementTypeEnum.AWARD]: '获奖',
  [AchievementTypeEnum.GUIDELINE]: '指南',
  [AchievementTypeEnum.BOOK]: '专著',
  [AchievementTypeEnum.PR_REGISTRATION]: '项目登记',
  [AchievementTypeEnum.SOCIAL_POSITION]: '社会任职',
  [AchievementTypeEnum.RESEARCH_PLATFORM]: '科研平台',
  [AchievementTypeEnum.MEETING_INFO]: '会议信息',
};
// 根据码获取对应的英文名称
export function getAchievementTypeEnglishByCode(code: number): string {
  return AchievementTypeEnglish[code] || 'unknown';
}
export function getAchievementTypeChineseByCode(code: number): string {
  return AchievementTypeChinese[code] || 'unknown';
}


// 表名和成果类型的映射
export const TableNameToAchievementType = {
  'ach_paper_handle': AchievementTypeEnum.PAPER,
  'ach_standard': AchievementTypeEnum.STANDARD,
  'ach_patent': AchievementTypeEnum.PATENT,
  'ach_award': AchievementTypeEnum.AWARD,
  'ach_guideline': AchievementTypeEnum.GUIDELINE,
  'ach_book_info': AchievementTypeEnum.BOOK,
  'ach_pr_registration': AchievementTypeEnum.PR_REGISTRATION,
  'ach_social_positions': AchievementTypeEnum.SOCIAL_POSITION,
  'ach_research_platform': AchievementTypeEnum.RESEARCH_PLATFORM,
  'ach_meeting_info': AchievementTypeEnum.MEETING_INFO
};

// 根据表名获取对应的成果类型中文名称
export function getAchievementTypeChineseByTableName(tableName: string): string {
  const typeCode = TableNameToAchievementType[tableName];
  return getAchievementTypeChineseByCode(typeCode);
}

// 根据表名获取对应的成果类型英文名称
export function getAchievementTypeEnglishByTableName(tableName: string): string {
  const typeCode = TableNameToAchievementType[tableName];
  return getAchievementTypeEnglishByCode(typeCode);
}

export enum TableNameEnum {
  ACH_PAPER = 'ach_paper_handle',       // 论文表
  ACH_STANDARD = 'ach_standard',        // 标准表
  ACH_PATENT = 'ach_patent',            // 专利表
  ACH_AWARD = 'ach_award',              // 获奖表
  ACH_GUIDELINE = 'ach_guideline',      // 指南表
  ACH_BOOK = 'ach_book_info',            // 专著表
  ACH_PR_REGISTRATION = 'ach_pr_registration',
  ACH_SOCIAL_POSITION = 'ach_social_positions',
  ACH_RESEARCH_PLATFORM = 'ach_research_platform',
  ACH_MEETING_INFO = 'ach_meeting_info',
}
