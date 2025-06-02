<template>
  <div class="p-2">
    <div class="container">
      <div class="tab-nav">
        <button key="personInfo" :class="{ active: activeTab === 'personInfo' }" @click="activeTab = 'personInfo'">
          <el-icon><UserFilled /></el-icon>
          基本信息
        </button>
        <button :class="{ active: activeTab === 'achievement' }" @click="activeTab = 'achievement'">
          <el-icon><DataBoard /></el-icon>
          个人业绩
        </button>
        <button :class="{ active: activeTab === 'teaching' }" @click="activeTab = 'teaching'">
          <el-icon><Reading /></el-icon>
          教学工作
        </button>
        <button :class="{ active: activeTab === 'selfEvaluation' }" @click="activeTab = 'selfEvaluation'">
          <el-icon><Check /></el-icon>
          自我评价及承诺
        </button>
      </div>
    </div>
    <el-divider style="margin-top: 0px; margin-bottom: 0px"></el-divider>
    <div v-if="true" class="tab-content">
      <keep-alive>
        <component :is="getComponent(tab)" v-for="tab in Object.keys(componentRefs)" v-show="activeTab === tab" :key="tab" :ref="setRefs(tab)" />
      </keep-alive>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <div class="submit">
          <el-button v-if="activeTab !== 'personInfo'" style="width: 100px" @click="goToPreviousStep">上一步</el-button>
          <el-button v-if="activeTab !== 'selfEvaluation'" type="primary" style="width: 100px" @click="goToNextStep">下一步</el-button>
          <el-button v-if="activeTab === 'selfEvaluation'" type="primary" style="width: 100px" @click="submitAssess">提交</el-button>
          <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue';
import personInfo from './resumeInfo.vue';
import achievement from './achievement.vue';
import teaching from './teaching.vue';
import selfEvaluation from './selfEvaluation.vue';
import { Reading } from '@element-plus/icons-vue';
import { AchievementVO, ResumeInfoVO, SelfEvaluationVO, TeachingVO, TenureAssessmentVO } from '@/api/assess/detail/types';
import { fillOutAssess, getDetail } from '@/api/assess/detail';
import { useRouter } from 'vue-router';
import { getUserProfile } from '@/api/system/user';
import { AxiosResponse } from 'axios';
import { AppointmentFlowForm, AppointmentFlowVO } from '@/api/workflow/appointmentFlow/types';
import { addAppointmentFlow, updateAppointmentFlow } from '@/api/workflow/appointmentFlow';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import { startWorkFlow } from '@/api/workflow/task';
import { updateAppointmentTableData } from '@/api/appointmentRequest';
import { TenureAssessFlowForm, TenureAssessFlowVO } from '@/api/workflow/tenureAssessFlow/types';
import { addTenureAssessFlow, updateTenureAssessFlow } from '@/api/workflow/tenureAssessFlow';

const router = useRouter();
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
// 定义当前激活的标签页
const activeTab = ref('personInfo');
const personInfoRef = ref();
const achievementRef = ref();
const teachingRef = ref();
const selfEvaluationRef = ref();

const flowCode = ref<string>('tenureAssess');
const detailId = ref<string | number>();
const detail = ref<TenureAssessmentVO>();
const componentRefs = reactive<Record<string, any>>({
  'personInfo': personInfoRef,
  'achievement': achievementRef,
  'teaching': teachingRef,
  'selfEvaluation': selfEvaluationRef
});

const setRefs = (name: string) => (el: any) => {
  if (el) {
    componentRefs[name] = el;
  }
};

// 根据激活的标签页返回对应的组件
const getComponent = (tab) => {
  switch (tab) {
    case 'personInfo':
      return personInfo;
    case 'achievement':
      return achievement;
    case 'teaching':
      return teaching;
    case 'selfEvaluation':
      return selfEvaluation;
    default:
      return personInfo;
  }
};

const goToPreviousStep = () => {
  switch (activeTab.value) {
    case 'achievement':
      activeTab.value = 'personInfo';
      break;
    case 'teaching':
      activeTab.value = 'achievement';
      break;
    case 'selfEvaluation':
      activeTab.value = 'teaching';
      break;
    default:
      return personInfo;
  }
};

const goToNextStep = () => {
  switch (activeTab.value) {
    case 'personInfo':
      activeTab.value = 'achievement';
      break;
    case 'achievement':
      activeTab.value = 'teaching';
      break;
    case 'teaching':
      activeTab.value = 'selfEvaluation';
      break;
    default:
      return personInfo;
  }
};

const submitAssess = async () => {
  const data = {
    id: detailId.value,
    assessId: detail.value.assessId,
    userId: detail.value.userId,
    personInfoBo: toRaw(personInfoRef.value?.getData()),
    achievementBo: toRaw(achievementRef.value?.getData()),
    teachBo: toRaw(teachingRef.value?.getData()),
    assessSelfAppraiseBo: toRaw(selfEvaluationRef.value?.getData())
  };
  try {
    await fillOutAssess(data);
    await submitFlowForm('submit', detailId.value);
  } catch (error) {
    proxy?.$modal.msgError('操作失败，请稍后重试');
    console.error(error);
  }
};

let flowFormData: TenureAssessFlowForm = {
  id: undefined,
  detailId: undefined,
  selfReview: undefined,
  hospitalReview: undefined,
  collegeReview: undefined,
  schoolReview: undefined,
  status: undefined
};

const submitFlowForm = async (status: string, detailId: number) => {
  flowFormData.detailId = detailId;
  let res: AxiosResponse<TenureAssessFlowVO>;
  if (flowFormData.id) {
    res = await updateTenureAssessFlow(flowFormData);
  } else {
    res = await addTenureAssessFlow(flowFormData);
  }
  flowFormData = res.data;
  dialogVisible.visible = true;
  await handleStartWorkFlow(res.data);
};

const dialogVisible = reactive<DialogOption>({
  visible: false,
  title: '流程定义'
});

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
const handleStartWorkFlow = async (data: TenureAssessFlowVO) => {
  try {
    submitFormData.value.flowCode = flowCode.value;
    submitFormData.value.businessId = data.id;
    submitFormData.value.variables = taskVariables.value;
    const resp = await startWorkFlow(submitFormData.value);
    submitVerifyRef.value.openDialog(resp.data.taskId);
  } finally {
  }
};

//提交回调
const submitCallback = async () => {
  await proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};

const getInfo = async () => {
  const res = await getDetail(detailId.value);
  detail.value = res.data;
};

onMounted(() => {
  detailId.value = route.query.detailId;
  getInfo();
});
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
