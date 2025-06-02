<template>
  <div class="flex">
    <div :class="['p-2', submitButtonShow ? 'w-full' : 'w-3/4']">
      <div class="container">
        <div class="tab-nav">
          <button :class="{ active: activeTab === 'teach' }" @click="activeTab = 'teach'">
            <el-icon><Notebook /></el-icon>
            教学工作量
          </button>
          <button :class="{ active: activeTab === 'teachingAch' }" @click="activeTab = 'teachingAch'">
            <el-icon><Medal /></el-icon>
            教学成果
          </button>
          <button :class="{ active: activeTab === 'research' }" @click="activeTab = 'research'">
            <el-icon><DocumentChecked /></el-icon>
            科研成果
          </button>
          <button :class="{ active: activeTab === 'platformAndProgram' }" @click="activeTab = 'platformAndProgram'">
            <el-icon><Connection /></el-icon>
            平台建设及人才计划
          </button>
          <button :class="{ active: activeTab === 'publicService' }" @click="activeTab = 'publicService'">
            <el-icon><UserFilled /></el-icon>
            公共服务
          </button>
        </div>
      </div>
      <el-divider style="margin-top: 0px; margin-bottom: 0px"></el-divider>
      <div v-if="true" class="tab-content">
        <keep-alive>
          <component
            :is="getComponent(tab)"
            v-for="tab in Object.keys(componentRefs)"
            v-show="activeTab === tab"
            :key="tab"
            :ref="setRefs(tab)"
            :assess-data="dataMap[tab]"
            :submitButtonShow="submitButtonShow"
          />
        </keep-alive>
        <div style="display: flex; justify-content: flex-end; gap: 10px">
          <div class="submit">
            <el-button v-if="activeTab !== 'teach'" style="width: 100px" @click="goToPreviousStep">上一页</el-button>
            <el-button v-if="activeTab !== 'publicService'" type="primary" style="width: 100px" @click="goToNextStep">下一页</el-button>
            <el-button v-if="activeTab === 'publicService' && submitButtonShow" type="primary" style="width: 100px" @click="submitAssess"
              >提交</el-button
            >
          </div>
        </div>
      </div>
    </div>
    <div v-if="!submitButtonShow" :class="['p-2', submitButtonShow ? '' : 'w-1/4']">
      <el-card>
        <el-timeline style="max-width: 600px">
          <el-timeline-item v-for="(item, index) in reversedHistoryList" :key="index" :timestamp="item.createTime" placement="top">
            <el-card>
              节 点 ： <el-tag type="success">{{ item.nodeName }}</el-tag>
              <p>
                办理人：
                <template v-if="item.approveName">
                  <el-tag v-for="(name, tagIndex) in item.approveName.split(',')" :key="tagIndex" type="success">{{ name }}</el-tag>
                </template>
                <template v-else> <el-tag type="success">无</el-tag></template>
              </p>
              <p>
                状 态 ：<el-tag :type="getStatusTagType(item.flowStatus)">{{ getStatusText(item.flowStatus) }}</el-tag>
              </p>
            </el-card>
          </el-timeline-item>
        </el-timeline>
      </el-card>
      <el-card>
        <!--        <el-input v-model="form.positionName" type="textarea" placeholder="请输入评审意见" :rows="4" />-->
        <el-button v-if="approvalButtonShow" type="primary" @click="approvalVerifyOpen">审批</el-button>
        <el-button type="primary" @click="handleApprovalRecord">全部流程</el-button>
        <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
        <approvalRecord ref="approvalRecordRef" />
      </el-card>
    </div>
  </div>
  <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue';
import teach from './teach.vue';
import teachingAch from './teachingAch.vue';
import research from './research.vue';
import platformAndProgram from './platformAndProgram.vue';
import publicService from './publicService.vue';
import { Connection, DocumentChecked, Reading } from '@element-plus/icons-vue';
import { fillOutAssess } from '@/api/annualAssess/detail';
import { getDetail } from '@/api/annualAssess/detail';
import { useRouter } from 'vue-router';
import { AnnualAssessmentVO, PlatformVO, ResearchVO, ServiceVO, TeachingAchVO, TeachingVO } from '@/api/annualAssess/detail/types';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import { listByIds } from "@/api/system/oss";
import { flowImage } from "@/api/workflow/instance";
import { AxiosResponse } from "axios";
import {
  addAnnualAssessFlow,
  getFlowByDetailId,
  getTaskIdByBusinessId,
  updateAnnualAssessFlow
} from "@/api/workflow/annualAssessFlow";
import { StartProcessBo } from "@/api/workflow/workflowCommon/types";
import { startWorkFlow } from "@/api/workflow/task";

const router = useRouter();
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
// 定义当前激活的标签页
const activeTab = ref('teach');
const teachRef = ref();
const teachingAchRef = ref();
const researchRef = ref();
const platformAndProgramRef = ref();
const publicServiceRef = ref();

const detailId = ref<string | number>();
const detail = ref<AnnualAssessmentVO>();
const routeParams = ref<Record<string, any>>({});

const teachData = ref<TeachingVO>();
const teachingAchData = ref<TeachingAchVO>();
const researchData = ref<ResearchVO>();
const platformAndProgramData = ref<PlatformVO>();
const publicServiceData = ref<ServiceVO>();

const dataMap = reactive({
  teach: teachData,
  teachingAch: teachingAchData,
  research: researchData,
  platformAndProgram: platformAndProgramData,
  publicService: publicServiceData
});

const componentRefs = reactive<Record<string, any>>({
  'teach': teachRef,
  'teachingAch': teachingAchRef,
  'research': researchRef,
  'platformAndProgram': platformAndProgramRef,
  'publicService': publicServiceRef
});

const setRefs = (name: string) => (el: any) => {
  if (el) {
    componentRefs[name] = el;
  }
};

const flowCode = ref<string>('annualAssess');
const bussinessId = ref<number>();
const taskVariables = ref<Record<string, any>>({});
const historyList = ref<Array<any>>([]);
const tabActiveName = ref('image');
const imgUrl = ref('');
const getIds = async (ids: string | number) => {
  const res = await listByIds(ids);
  return res;
};
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
const approvalVerifyOpen = async () => {
  const res = await getTaskIdByBusinessId(bussinessId.value);
  submitVerifyRef.value.openDialog(res.msg);
};
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();
const submitCallback = async () => {
  await proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
const handleApprovalRecord = () => {
  approvalRecordRef.value.init(bussinessId.value);
};
const reversedHistoryList = computed(() => [...historyList.value].reverse());
//初始化查询审批记录
const init = async (businessId: string | number) => {
  tabActiveName.value = 'image';
  historyList.value = [];
  flowImage(businessId).then((resp) => {
    if (resp.data) {
      historyList.value = resp.data.list;
      imgUrl.value = 'data:image/gif;base64,' + resp.data.image;
      if (historyList.value.length > 0) {
        historyList.value.forEach((item) => {
          if (item.ext) {
            getIds(item.ext).then((res) => {
              item.attachmentList = res.data;
            });
          } else {
            item.attachmentList = [];
          }
        });
      }
    }
  });
};

let flowFormData: AnnualAssessFlowForm = {
  id: undefined,
  detailId: undefined,
  selfReview: undefined,
  facultyReview: undefined,
  collegeReview: undefined,
  status: undefined
};

// 根据激活的标签页返回对应的组件
const getComponent = (tab) => {
  switch (tab) {
    case 'teach':
      return teach;
    case 'teachingAch':
      return teachingAch;
    case 'research':
      return research;
    case 'platformAndProgram':
      return platformAndProgram;
    case 'publicService':
      return publicService;
    default:
      return teach;
  }
};

const goToPreviousStep = () => {
  switch (activeTab.value) {
    case 'teachingAch':
      activeTab.value = 'teach';
      break;
    case 'research':
      activeTab.value = 'teachingAch';
      break;
    case 'platformAndProgram':
      activeTab.value = 'research';
      break;
    case 'publicService':
      activeTab.value = 'platformAndProgram';
      break;
    default:
      return teach;
  }
};

const goToNextStep = () => {
  switch (activeTab.value) {
    case 'teach':
      activeTab.value = 'teachingAch';
      break;
    case 'teachingAch':
      activeTab.value = 'research';
      break;
    case 'research':
      activeTab.value = 'platformAndProgram';
      break;
    case 'platformAndProgram':
      activeTab.value = 'publicService';
      break;
    default:
      return teach;
  }
};

const getStatusTagType = (status) => {
  switch (status) {
    case 'pass':
      return 'primary';
    case 'waiting':
      return 'warning';
    case 'refuse':
      return 'danger';
    default:
      return 'info';
  }
};

const getStatusText = (status) => {
  switch (status) {
    case 'pass':
      return '通过';
    case 'waiting':
      return '审核中';
    case 'refuse':
      return '未通过';
    default:
      return status;
  }
};

const submitAssess = async () => {
  const data = {
    id: detailId.value,
    assessId: detail.value.assessId,
    userId: detail.value.userId,
    teaching: toRaw(teachRef.value?.collectData()),
    teachingAch: toRaw(teachingAchRef.value?.collectData()),
    research: toRaw(researchRef.value?.collectData()),
    platform: toRaw(platformAndProgramRef.value?.collectData()),
    service: toRaw(publicServiceRef.value?.collectData())
  };
  try {
  await fillOutAssess(data);
  await submitFlowForm('submit', detailId.value);
}   catch (error) {
      // 失败时提示错误或处理其他逻辑
      proxy?.$modal.msgError('操作失败，请稍后重试');
      console.error(error);
    }
};

const submitFlowForm = async (status: string, detailId: number) => {
  flowFormData.detailId = detailId;
  let res: AxiosResponse<AnnualAssessFlowVO>;
  if (flowFormData.id) {
    res = await updateAnnualAssessFlow(flowFormData);
  } else {
    res = await addAnnualAssessFlow(flowFormData);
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
const handleStartWorkFlow = async (data: AnnualAssessFlowVO) => {
  try {
    submitFormData.value.flowCode = flowCode.value;
    submitFormData.value.businessId = data.id;
    submitFormData.value.variables = taskVariables.value;
    const resp = await startWorkFlow(submitFormData.value);
    submitVerifyRef.value.openDialog(resp.data.taskId);
  } finally {
  }
};

const getInfo = async () => {
  const res = await getDetail(detailId.value);
  detail.value = res.data;
  teachData.value = detail.value.teaching;
  teachingAchData.value = detail.value.teachingAch;
  researchData.value = detail.value.research;
  platformAndProgramData.value = detail.value.platform;
  publicServiceData.value = detail.value.service;
  const res2 = await getFlowByDetailId(detailId.value);
  bussinessId.value = res2.data.id;
  init(bussinessId.value);
};

const approvalButtonShow = computed(() => {
  return route.query.type === 'approval';
});

const submitButtonShow = computed(() => {
  return route.query.type === 'add';
});

onMounted(() => {
  detailId.value = route.query.detailId;
  nextTick(async () => {
    routeParams.value = proxy.$route.query;
    getInfo();
    if (routeParams.value.type === 'view' || routeParams.value.type === 'approval') {
    }
  });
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
  padding: 0px 10px 0px;
}
</style>
