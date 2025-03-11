export enum FlowStateEnum {
  DRAFT = 0,         // 草稿
  WAITING = 1,       // 待审核
  FINISHED =2,        // 已完成
  INVALID = 3,       // 已作废
  BACK = 4,          // 已退回
  CANCEL = 5,        // 已撤销
  TERMINATION = 6,    // 终止
  ADMIN = 7,         // 管理员导入
}
export const FlowStateConfig = {
  [FlowStateEnum.CANCEL]: { description: '已撤销', tagType: 'danger' },
  [FlowStateEnum.WAITING]: { description: '待审核', tagType: 'warning' },
  [FlowStateEnum.FINISHED]: { description: '已完成', tagType: 'success' },
  [FlowStateEnum.INVALID]: { description: '已作废', tagType: 'danger' },
  [FlowStateEnum.BACK]: { description: '已退回', tagType: 'warning' },
  [FlowStateEnum.TERMINATION]: { description: '已终止', tagType: 'danger' },
  [FlowStateEnum.ADMIN]: { description: '管理员导入', tagType: 'success' }
};
