
/**
 * 项目附件_临床研究受理申请表
 */
export interface ClinicalApplyVo {
  name: string;//项目名称
  acceptCode: string;//受理号
  acceptDate: string;//受理日期
  researchType: number[];//研究类型
  expectedTime: string[];//试验预期时间
  multiCenter?: MulticenterVo[]; // 多中心
  humanGeneticResources: number;//人类遗传资源
  humanGeneticResourcesDetails: string;//人类遗传资源说明
  fundingType: string//研究资助类型
  fundingSource: string//资助方
  medicalItems: string[]//资助药品
  fundingFree: string//资助设备
  discountDetails: string//药品/器械说明
  nofundingOssId: string//无资助说明
  noSelfDeclaration: string//其他资助项目
  resercherSignDate: string;//签署日期
  deptOpinion: string;//科室意见
  cro: string;//cro
  researcher: string;//发起人
  researcherPhone: string;//发起人电话
  dept: string;//科室
  leaderOrganization: string;//发起单位
  projectContact: string;//项目联系人
  phone: string;//联系电话
  remark: string;//备注
}

export interface MulticenterVo {
  multiCenter: number; // 多中心
  isInitiateSelf: number;//是否我院
  center0: number;//预计中心数
  center1: number;//预计中心数
  group0: number;//预计入组数
  group1: number;//预计入组数
  group2: number;//预计入组数
}