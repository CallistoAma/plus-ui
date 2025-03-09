import { UserVO } from '../achList/types';

export interface UserInfoAuthVo {
  id: string | number;
  userVo: UserVO;
  status: string;
  userId: string;
  userInfoAuthDetailMap?: object;
}

export interface UserInfoAuthForm extends BaseEntity {
  id?: string | number;
  infoType?: string;
  infoItem?: object;
}
/**
 * 审核信息
 */
export interface UserInfoAuditForm {
  id?: string | number;
  status?: number;
  reason?: string;
}

export interface UserInfoAuthQuery extends PageQuery {
  startCreateTime?: number;
  endCreateTime?: number;
}
