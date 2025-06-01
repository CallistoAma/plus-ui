<template>
  <div class="p-2" style="display: flex; flex-direction: column; min-height: 90vh;">
    <el-card shadow="never">
      <div style="display: flex; justify-content: space-between">
        <div>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="info" @click="submitForm('draft')">暂存
          </el-button>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="primary" @click="submitForm('submit')">提交
          </el-button>
          <el-button v-if="approvalButtonShow" :loading="buttonLoading" type="primary" @click="approvalVerifyOpen">
            审批
          </el-button>
          <el-button v-if="form && form.id && form.claimState && form.claimState!==0"
                     type="primary" @click="handleApprovalRecord">流程进度
          </el-button>
        </div>
        <div>
          <el-button style="float: right" @click="goBack()">返回</el-button>
        </div>
      </div>
    </el-card>
    <el-card shadow="never" v-if="routeParams.type !== 'add'">
      <b style="font-size: 18px">关联信息</b>
      <el-form :model="achUserForm" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="所属个人:">
              <el-input v-model="achUserForm.userNames" readonly>
                <el-tag
                  v-for="(userName, index) in achUserForm.userNames"
                  :key="index"
                  type="success"
                  size="small"
                  style="margin: 2px;"
                >
                  {{ userName }}
                </el-tag>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门:">
              <el-input v-model="achUserForm.deptNames" readonly>
                <el-tag
                  v-for="(deptName, index) in achUserForm.deptNames"
                  :key="index"
                  type="warning"
                  size="small"
                  style="margin: 2px;"
                >
                  {{ deptName }}
                </el-tag>
              </el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
    <el-card shadow="never">
      <b style="font-size: 18px">会议信息</b>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="会议名称" prop="meetingName">
              <el-input v-model="form.meetingName" placeholder="请输入会议名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="会议时间" prop="meetingTime">
              <el-date-picker v-model="form.meetingTime" type="date" value-format="YYYY-MM-DD"
                              placeholder="请选择会议时间"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="地点（国家）" prop="locationCountry">
              <el-input v-model="form.locationCountry" placeholder="请输入国家"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="地点（城市）" prop="locationCity">
              <el-input v-model="form.locationCity" placeholder="请输入城市"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="是否国际会议" prop="isInternational">
              <el-select v-model="form.isInternational" placeholder="请选择">
                <el-option label="是" :value="1"/>
                <el-option label="否" :value="0"/>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="会议模式" prop="meetingMode">
              <el-select v-model="form.meetingMode" placeholder="请选择">
                <el-option
                  v-for="option in meetingCodeOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="会议类型" prop="meetingType">
              <el-select
                v-model="form.meetingType"
                placeholder="请选择会议类型"
                clearable
              >
                <el-option
                  v-for="option in meetingTypeOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item v-if="form.meetingType !== '参会'" label="主办单位" prop="organizer">
              <el-input v-model="form.organizer" placeholder="请输入主办单位"/>
            </el-form-item>
            <el-form-item v-if="form.meetingType === '参会'" label="参会人" prop="attendeeName">
              <el-input v-model="form.attendeeName" placeholder="请输入参会人"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item v-if="form.meetingType !== '参会'" label="承办单位" prop="undertaker">
              <el-input v-model="form.undertaker" placeholder="请输入承办单位"/>
            </el-form-item>
            <el-form-item v-if="form.meetingType === '参会'" label="报告题目" prop="reportTitle">
              <el-input v-model="form.reportTitle" placeholder="请输入报告题目"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item v-if="form.meetingType !== '参会'" label="参会人数" prop="participantsNumber">
              <el-input-number v-model="form.participantsNumber" placeholder="请输入参会人数" style="width: 200px"/>
            </el-form-item>
            <el-form-item v-if="form.meetingType === '参会'" label="备注" prop="remarks">
              <el-input v-model="form.remarks" type="textarea" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item v-if="form.meetingType !== '参会'" label="填写人" prop="filler">
              <el-input v-model="form.filler" placeholder="请输入填写人" style="width: 200px"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item v-if="form.meetingType === '协办'" label="协办单位" prop="coOrganizer">
              <el-input v-model="form.coOrganizer"  placeholder="请输入协办单位"/>
            </el-form-item>
            <el-form-item v-if="form.meetingType !== '参会'&&form.meetingType !== '协办'" label="备注" prop="remarks">
              <el-input v-model="form.remarks" type="textarea" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item v-if="form.meetingType === '协办'" label="备注" prop="remarks">
              <el-input v-model="form.remarks" type="textarea" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
    <!-- 提交组件 -->
    <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
    <!-- 审批记录 -->
    <approvalRecord ref="approvalRecordRef" />

  </div>
</template>

<script setup lang="ts" name="PlatformClaimComponent">
import { ElButton, ElCol, ElDatePicker, ElForm, ElFormItem, ElInput, ElRow } from 'element-plus';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import { ComponentInternalInstance, nextTick, ref } from 'vue';
import { startWorkFlow } from '@/api/workflow/task';
import { getUserProfile } from '@/api/system/user';
import { AxiosResponse } from 'axios';
import { getAchHistoryLastByAchId, getAchUser } from '@/api/achievement';
import { AchievementTypeEnum, TableNameEnum } from '@/api/achievement/type';
import useUserStore from "@/store/modules/user";
import {ResearchPlatformVO} from "@/api/achievement/info/researchPlatform/type";
import {
  addResearchPlatform,
  getResearchPlatformDetail,
  updateResearchPlatform
} from "@/api/achievement/info/researchPlatform";
import {MeetingInfoVO} from "@/api/achievement/info/meetingInfo/type";
import {addMeetingInfo, getMeetingInfo, updateMeetingInfo} from "@/api/achievement/info/meetingInfo";
import {getDicts} from "@/api/system/dict/data";

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const buttonLoading = ref(false);
const loading = ref(true);
const formRef = ref<ElFormInstance>();
const achUserForm = ref({
  userNames: undefined,
  deptNames: undefined
});

//路由参数
const routeParams = ref<Record<string, any>>({});
//提交流程数据
const submitFormData = ref<StartProcessBo>({
  businessId: '',
  flowCode: '',
  variables: {}
});
const getRelation = async () => {
  const res = await getAchUser(routeParams.value.id, AchievementTypeEnum.PR_REGISTRATION);
  Object.assign(achUserForm.value, res.data);
};
const taskVariables = ref<Record<string, any>>({});
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
//审批记录组件
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();

const initFormData: MeetingInfoVO = {
  id: null,
  meetingName: '',
  meetingTime: '',
  locationCountry: '', // 地点（国家）
  locationCity: '', // 地点（城市）
  isInternational: undefined,
  meetingType: '',
  organizer: '',
  undertaker: '',
  participantsNumber: null,
  attendeeName: '',
  reportTitle: '',
  remarks: '',
  meetingMode: '',
  coOrganizer: '',
  claimState: null,
  filler: ''
};
const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值

const form = ref<MeetingInfoVO>(initFormData);

const meetingTypeOptions = ref([]);
const meetingCodeOptions = ref([]);
const validateOrganizerFields = (rule, value, callback) => {
  if (form.value.meetingType !== '参会' && !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};

const validateParticipantFields = (rule, value, callback) => {
  if (form.value.meetingType === '参会' && !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
const validateCoFields = (rule, value, callback) => {
  if (form.value.meetingType === '协办' && !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
const rules = {
  meetingName: [{required: true, message: '会议名称不能为空', trigger: 'blur'}],
  meetingTime: [{required: true, message: '会议时间不能为空', trigger: 'blur'}],
  meetingType: [{required: true, message: '会议类型不能为空', trigger: 'change'}],
  locationCountry: [{required: true, message: '地点（国家）不能为空', trigger: 'blur'}],
  locationCity: [{required: true, message: '地点（城市）不能为空', trigger: 'blur'}],
  isInternational: [{required: true, message: '是否国际会议不能为空', trigger: 'change'}],
  meetingMode: [{required: true, message: '会议模式不能为空', trigger: 'change'}],
  filler: [{required: true, validator: validateOrganizerFields, message: '填写人不能为空', trigger: 'blur'}],
  organizer: [{required: true, validator: validateOrganizerFields, message: '主办单位不能为空', trigger: 'blur'}],
  coOrganizer: [{required: true, validator: validateCoFields, message: '协办单位不能为空', trigger: 'blur'}],
  undertaker: [{required: true, validator: validateOrganizerFields, message: '承办单位不能为空', trigger: 'blur'}],
  participantsNumber: [{
    required: true,
    validator: validateOrganizerFields,
    message: '参会人数不能为空',
    trigger: 'blur'
  }],
  attendeeName: [{required: true, validator: validateParticipantFields, message: '参会人不能为空', trigger: 'blur'}],
  reportTitle: [{required: true, validator: validateParticipantFields, message: '报告题目不能为空', trigger: 'blur'}],
};
/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getMeetingInfo(routeParams.value.id);
    Object.assign(form.value, res.data);
    loading.value = false;
    buttonLoading.value = false;
  });

  getAchHistoryLastByAchId(routeParams.value.id, { tableName: TableNameEnum.ACH_MEETING_INFO }).then(res => {
    if (res.data.changedData) {
      changedData.value = JSON.parse(res.data.changedData);
    }
  });
};
// 获取修改前的值
const getOldValue = (key: string) => {
  if (changedData.value[key] && changedData.value[key].includes('->')) {
    return changedData.value[key].split('->')[0].trim(); // 获取修改前的值
  }
  return null;
};

const isFieldChanged = (key: string) => {
  return !!changedData.value[key]; // 检查字段是否被修改
};
/** 表单重置 */
const reset = () => {
  form.value = initFormData;
};
/* 认领按钮 */
const submitForm = async (status: string) => {
  const valid = await new Promise<boolean>((resolve) => {
    formRef.value?.validate((valid: boolean) => resolve(valid));
  });
  if (!valid) return;

  buttonLoading.value = true;
  try {
    let res: AxiosResponse;

    if (form.value.id) {
      await updateMeetingInfo(form.value);
    } else {
      res = await addMeetingInfo(form.value);
      form.value.id = res.data.id;
    }
    if (status === 'draft') {
      proxy?.$modal.msgSuccess('暂存成功');
      proxy.$tab.closePage(proxy.$route);
      proxy.$router.go(-1);
    } else {
      await handleStartWorkFlow(form.value);
    }
  } catch (err) {
    proxy?.$modal.msgError('提交失败，请检查数据或接口');
    console.error(err);
  } finally {
    buttonLoading.value = false;
  }
};

const deptId: any = ref(useUserStore().deptId)?.value;

//发起流程
const handleStartWorkFlow = async (data: any) => {
  try {
    submitFormData.value.businessId = data.id;
    //流程变量
    taskVariables.value = {
      entity: data,
      deptId: deptId
    };
    submitFormData.value.variables = taskVariables.value;

    const resp = await startWorkFlow(submitFormData.value);
    if (submitVerifyRef.value) {
      buttonLoading.value = false;
      submitVerifyRef.value.openDialog(resp.data.taskId);
    }
  } finally {
    buttonLoading.value = false;
  }
};

// 查询用户信息 获取到当前用户所属角色
const getUserRoleKey = async () => {    //判断用户权限 发起单位认领 /个人认领流程
  const res = await getUserProfile();
  const roleTableMap = {
    'achunit': '_uclaim',  // 成果部门认领
    'achperson': '_claim'    // 成果个人认领
  };
  const roles = res.data?.user?.roles || [];
  // 默认表名为空
  let tableName = '';
  // let achName = 'meeting';
  let achName = 'ach';
  // 如果有多个角色 优先检查 'achunit' 角色 多个情况下会默认走单位认领流程
  if (roles.some(item => item.roleKey === 'superadmin')) {
    tableName = achName + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achunit')) {
    tableName = achName + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achperson')) {
    tableName = achName + roleTableMap['achperson'];
  }
  // 设置表名
  submitFormData.value.flowCode = tableName;
};

//审批
const approvalVerifyOpen = async () => {
  submitVerifyRef.value.openDialog(routeParams.value.taskId);
};

//审批记录
const handleApprovalRecord = () => {
  approvalRecordRef.value.init(form.value.id);
};
//提交回调
const submitCallback = async () => {
  await proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
//校验认领按钮是否显示
const submitButtonShow = computed(() => {
  return (
    routeParams.value.type === 'claim' || routeParams.value.type === 'add' ||
    (routeParams.value.type === 'update' &&
      form.value.claimState &&
      (form.value.claimState === 0 || form.value.claimState === 5 || form.value.claimState === 4))
  );
});

//校验审批按钮是否显示
const approvalButtonShow = computed(() => {
  return routeParams.value.type === 'approval' && form.value.claimState && form.value.claimState === 1;
});

const typeDisabled = computed(()=>{
  return routeParams.value.type !== 'add';
})

//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
const initDictData = async () => {
  getDicts("meeting_info_code").then(res => {
    meetingCodeOptions.value = res.data;
  });
  getDicts("meeting_info_type").then(res => {
    meetingTypeOptions.value = res.data;
  });
};
onMounted(() => {
  getUserRoleKey();
  initDictData();
  nextTick(async () => {
    routeParams.value = proxy.$route.query;
    reset();
    loading.value = false;
    if (routeParams.value.type === 'claim' || routeParams.value.type === 'approval'
      || routeParams.value.type === 'view' || routeParams.value.type === 'update') {
      getInfo();
      await getRelation();
    }
  });
});
</script>
<style scoped lang="scss">

</style>
