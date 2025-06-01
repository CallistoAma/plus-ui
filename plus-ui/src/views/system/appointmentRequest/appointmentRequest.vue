<template>
  <div class="p-2">
    <div class="container">
      <div class="tab-nav">
        <button :class="{ active: activeTab === 'personInfo' }" @click="activeTab = 'personInfo'">
          <el-icon><UserFilled /></el-icon>
          基本信息
        </button>
        <button :class="{ active: activeTab === 'tab1' }" @click="activeTab = 'tab1'">
          <el-icon><DataBoard /></el-icon>
          个人业绩
        </button>
        <button :class="{ active: activeTab === 'tab2' }" @click="activeTab = 'tab2'">
          <el-icon><Reading /></el-icon>
          教学工作
        </button>
        <button :class="{ active: activeTab === 'tab3' }" @click="activeTab = 'tab3'">
          <el-icon><Comment /></el-icon>
          自我评价
        </button>
        <button :class="{ active: activeTab === 'promise' }" @click="activeTab = 'promise'">
          <el-icon><Check /></el-icon>
          申请人承诺
        </button>
      </div>
    </div>
    <el-divider style="margin-top: 0px; margin-bottom: 0px"></el-divider>
    <div v-if="true" class="tab-content">
      <keep-alive>
        <component :is="getComponent(activeTab)" :achievement-data="form.positionId" @send-data="handleReceivedData" />
      </keep-alive>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <div class="submit">
          <el-button v-if="activeTab !== 'personInfo'" style="width: 100px" @click="goToPreviousStep">上一步</el-button>
          <el-button v-if="activeTab !== 'promise'" type="primary" style="width: 100px" @click="goToNextStep">下一步</el-button>
          <el-button v-if="activeTab === 'promise'" type="primary" style="width: 100px" @click="handleSyncSubmit">提交</el-button>
<!--          <el-button v-if="activeTab === 'promise'" type="primary" style="width: 100px" @click="testExport">测试</el-button>-->
          <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance } from 'vue';

import router from '@/router/index.js';
import { useRoute } from 'vue-router';
import { AppointmentTableForm, AppointmentTableVO } from '@/api/appointmentRequest/types';
import { TenantPkgVO } from '@/api/system/tenantPackage/types';
import { ElFormInstance } from 'element-plus';
import Pagination from '@/components/Pagination.vue'; // 假设 Pagination 组件路径

const { proxy } = getCurrentInstance() as any;
const route = useRoute();

const packageList = ref<TenantPkgVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(false);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const tenantFormRef = ref<ElFormInstance>();

const dialog = reactive<{ visible: boolean; title: string }>({
  visible: false,
  title: ''
});

const initFormData: AppointmentTableForm = {
  appointmentId: undefined, // 主键（创建时不需要传）
  positionId: undefined, // 申请的职位id
  positionName: undefined, // 职位名称
  appointmentType: undefined, // 聘任类型
  positionmentType: undefined,
  userId: undefined, // 用户id
  userName: undefined, // 用户名
  teachingWorkloadId: undefined,
  achievementId: undefined,
  selfEvaluationId: undefined,
  applicantCommitmentId: undefined,
  hospitalQualificationReviewId: undefined,
  teachingAffairsReviewId: undefined,
  hospitalRecommendationId: undefined,
  status: undefined, // 状态
  standby1: undefined, // 备用字段1
  standby2: undefined, // 备用字段2
  reservedField: undefined // 预留字段
};
const data = reactive<{
  form: AppointmentTableForm;
  rules: Record<string, any>;
}>({
  form: { ...initFormData }
});

import personInfo from './personInfo.vue';
import Tab1 from './achievement.vue';
import Tab2 from './teaching.vue';
import promise from './promise.vue';
import selfAppraise from './selfAppraise.vue';
import defaultvue from './empty.vue';
import {
  addAppointmentTableData,
  getAppointmentTableDetail,
  testAppointmentExport,
  updateAppointmentTableData
} from "@/api/appointmentRequest";
import { Reading } from '@element-plus/icons-vue';
import { AxiosResponse } from 'axios/index';
import { AppointmentFlowForm, AppointmentFlowQuery, AppointmentFlowVO } from '@/api/workflow/appointmentFlow/types';
import { addAppointmentFlow, getAppointmentFlow, updateAppointmentFlow } from '@/api/workflow/appointmentFlow';
import { startWorkFlow } from '@/api/workflow/task';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';

// 定义当前激活的标签页
const activeTab = ref('defaultvue');

// 根据激活的标签页返回对应的组件
const getComponent = (tab) => {
  switch (tab) {
    case 'personInfo':
      return personInfo;
    case 'tab1':
      return Tab1;
    case 'tab2':
      return Tab2;
    case 'tab3':
      return selfAppraise;
    case 'promise':
      return promise;
    default:
      return defaultvue;
  }
};
const { form, rules } = toRefs(data);

const goToPreviousStep = () => {
  switch (activeTab.value) {
    case 'tab1':
      activeTab.value = 'personInfo';
      break;
    case 'tab2':
      activeTab.value = 'tab1';
      break;
    case 'tab3':
      activeTab.value = 'tab2';
      break;
    case 'promise':
      activeTab.value = 'tab3';
      break;
    default:
      return personInfo;
  }
};

const goToNextStep = () => {
  switch (activeTab.value) {
    case 'personInfo':
      activeTab.value = 'tab1';
      break;
    case 'tab1':
      activeTab.value = 'tab2';
      break;
    case 'tab2':
      activeTab.value = 'tab3';
      break;
    case 'tab3':
      activeTab.value = 'promise';
      break;
    default:
      return personInfo;
  }
};

onMounted(() => {
  form.value.positionId = route.query.positionId;
  form.value.positionName = route.query.positionId;
  form.value.appointmentType = '新聘';
  form.value.positionmentType = '教授';

  console.log(route.query.param1); // "value1"
  console.log(route.query.param2); // "value2"
});

const testExport = async () => {
  proxy?.download(
    '/appointment/appointmentTable/export2', // 接口路径
    {}, // 请求参数（根据实际情况调整）
    `商品出库单_${new Date().getTime()}.xlsx` // 文件名（使用docx扩展名）
  );
};
const handleSyncSubmit = async () => {
  const loadingInstance = ElLoading.service({
    lock: true,
    text: '正在处理，请稍候...',
    background: 'rgba(0, 0, 0, 0.7)'
  });
  try {
    await proxy?.$modal.confirm('是否确认提交？');
    // 执行所有异步操作
    const res = await addAppointmentTableData(form.value);
    const res2 = await getAppointmentTableDetail(res.data);
    form.value = res2.data;
    await submitFlowForm('submit', res.data);
    dialog.visible = false;

    // 隐藏加载状态
    loadingInstance.close();
  } catch (error) {
    console.error('提交失败:', error);
    loadingInstance?.close();
  }
};

const appointmentFlowTime = ref<Array<string>>([]);
const appointmentFlowFormRef = ref<ElFormInstance>();
const flowCode = ref<string>('');
const flowCodeOptions = [
  {
    value: 'appointment',
    label: '聘任'
  }
];
const routeParams = ref<Record<string, any>>({});
const dialogVisible = reactive<DialogOption>({
  visible: false,
  title: '流程定义'
});
let flowFormData: AppointmentFlowForm = {
  id: undefined,
  appointmentFlowType: undefined,
  startDate: undefined,
  endDate: undefined,
  appointmentFlowDays: undefined,
  remark: undefined,
  status: undefined
};
// 'submit'
const submitFlowForm = async (status: string, appointmentId: number) => {
  try {
    flowFormData.startDate = '2021-01-02';
    flowFormData.endDate = '2021-01-03';
    flowFormData.appointmentFlowDays = appointmentId;
    flowFormData.appointmentFlowType = String(appointmentId);
    buttonLoading.value = true;
    let res: AxiosResponse<AppointmentFlowVO>;
    if (flowFormData.id) {
      res = await updateAppointmentFlow(flowFormData);
    } else {
      res = await addAppointmentFlow(flowFormData);
    }
    flowFormData = res.data;
    if (status === 'draft') {
      buttonLoading.value = false;
      proxy?.$modal.msgSuccess('暂存成功');
      proxy.$tab.closePage(proxy.$route);
      proxy.$router.go(-1);
    } else {
      flowCode.value = flowCodeOptions[0].value;
      dialogVisible.visible = true;
      await handleStartWorkFlow(res.data);
    }
  } finally {
    buttonLoading.value = false;
  }
  // proxy?.$modal.msgSuccess('操作成功');
};
const submitFormData = ref<StartProcessBo>({
  businessId: '',
  flowCode: '',
  variables: {}
});
const taskVariables = ref<Record<string, any>>({});
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
//审批记录组件
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();
const handleStartWorkFlow = async (data: AppointmentFlowForm) => {
  try {
    submitFormData.value.flowCode = flowCode.value;
    submitFormData.value.businessId = data.id;
    //流程变量
    taskVariables.value = {
      appointmentFlowDays: data.appointmentFlowDays
    };
    submitFormData.value.variables = taskVariables.value;
    const resp = await startWorkFlow(submitFormData.value);
    form.value.standby2 = String(data.id);
    // 更新standby2
    const result = updateAppointmentTableData(form.value);
    buttonLoading.value = false;
    submitVerifyRef.value.openDialog(resp.data.taskId);
  } finally {
    buttonLoading.value = false;
  }
};
const handleReceivedData = (data) => {
  console.log('接收到子组件的数据:', data);
  if (data.index === 1) {
    form.value.standby1 = data.id;
  } else if (data.index === 2) {
    form.value.achievementId = data.id;
  } else if (data.index === 3) {
    form.value.teachingWorkloadId = data.id;
  } else if (data.index === 4) {
    form.value.selfEvaluationId = data.id;
  } else if (data.index === 5) {
    form.value.applicantCommitmentId = data.id;
  }
};
</script>

<style scoped>
.container {
  display: flex; /* 让子元素水平排列 */
  align-items: flex-start; /* 顶部对齐 */
  flex-direction: column; /* 让按钮垂直排列 */
}

.tab-nav {
  display: flex;
  align-items: center; /* 让按钮居中 */
  justify-content: center; /* 让按钮整体居中 */
  column-gap: 20px;
  padding: 10px 60px 0px;
  margin-bottom: 0;
}

.tab-nav button {
  font-size: 1.1em;
  font-weight: 530;
  display: flex;
  place-items: flex-end; /* 让文字居中 */
  align-items: center;
  gap: 8px;
  height: 70px;
  flex-grow: 1.5;
  padding: 8px 12px;
  border: none;
  background-color: inherit;
  cursor: pointer;
  text-align: left;
}

.tab-nav button.active {
  color: rgb(20 100 240 / 70%);
  padding-bottom: 20px;
  border-bottom: 2px solid rgb(20 100 240 / 70%);
}

.tab-content {
  padding: 0px 60px 0px;
}
</style>
