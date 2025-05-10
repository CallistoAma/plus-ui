import { validAlphabets } from "@/utils/validate";

export enum ApplyTypeEnum {
  REAPPLY = 0,                // 复审
  INITIAL_REVIEW = 1,            // 初始审查
  AMENDMENT_REVIEW = 2         //修正案审查
}
export enum ApplyStatusEnum {
  FINISH = 1,                // 审查完成
  NOT_COMMIT = 2,            // 未提交
  COMMIT = 3,                // 已提交
  AUDIT = 4,                 // 审查受理中
  REVERSE = 5,               // 形式审查不通过
  SUBMIT_CENSONRSHIP = 6     // 送审中
}
export const ApplyStatusConfig = {
  [ApplyStatusEnum.FINISH]: { description: '审查完成', tagType: 'success' },
  [ApplyStatusEnum.NOT_COMMIT]: { description: '未提交', tagType: 'info' },
  [ApplyStatusEnum.COMMIT]: { description: '已提交', tagType: 'primary' },
  [ApplyStatusEnum.AUDIT]: { description: '审查受理中', tagType: 'warning' },
  [ApplyStatusEnum.REVERSE]: { description: '形式审查不通过', tagType: 'danger' },
  [ApplyStatusEnum.SUBMIT_CENSONRSHIP]: { description: '送审中', tagType: 'warning' }
}
//学术委员审查状态
export enum AcademicAuditStatusEnum {
  NO = 0,            // 未提交
  YES = 1,           // 已提交
  AVOID = 2,         // 回避
}
export const AcademicStatusConfig = {
  [AcademicAuditStatusEnum.NO]: { description: '未提交', tagType: 'warning' },
  [AcademicAuditStatusEnum.YES]: { description: '已提交', tagType: 'success' },
  [AcademicAuditStatusEnum.AVOID]: { description: '回避', tagType: 'info' }
}
export const ApplyResultEnum = {
  DISAGREE: { value: '0', label: '不同意开展本项研究' },
  AGREE: { value: '1', label: '同意按此临床研究方案开展本项研究' },
  AGREED_REVISION: { value: '2', label: '作必要的修正后同意开展本项研究' },
  REVISED_RETRIAL: { value: '3', label: '作必要的修正后重新审查' }
};
export enum AuditTypeEnum {
  MEETING = 0,         //会审
  FAST = 1             //快审
}
export const AuditTypeEnumConfig = {
  [AuditTypeEnum.MEETING]: { description: '会审' },
  [AuditTypeEnum.FAST]: { description: '快审' }
}
export enum YesOrNoEnum {
  No = 0,         //否
  Yes = 1         //是
}
export enum GetDocTypeEnum {
  RESEARCHER = 0,
  ACADEMIC = 1
}
export const RecordstatusEnum = {
  FAIL: { value: 0, label: '不通过' },
  SUCCESS: { value: 1, label: '通过' },
  APPLY: { value: 2, label: '已备案' }
}
export const StatusConfig = {
  ["cancel"]: { description: '已撤销', tagType: 'danger' },
  ["draft"]: { description: '草稿', tagType: 'info' },
  ["waiting"]: { description: '待审核', tagType: 'warning' },
  ["finish"]: { description: '已完成', tagType: 'success' },
  ["invalid"]: { description: '已作废', tagType: 'danger' },
  ["back"]: { description: '已退回', tagType: 'warning' },
  ["termination"]: { description: '已终止', tagType: 'danger' }
};