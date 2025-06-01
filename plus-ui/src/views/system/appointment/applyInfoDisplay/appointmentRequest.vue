<template>
  <div class="flex">
    <div class="p-2 w-3/4">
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
      <div v-if="true" shadow="hover" class="tab-content">
        <keep-alive>
          <component :is="getComponent(activeTab)" :form-data="appointmentTableVo.value" :apply-data="applyData" @send-data="handleReceivedData" />
        </keep-alive>
      </div>
      <el-row style="display: flex; justify-content: flex-end">
        <!--        <el-button type="primary" @click="handleSyncSubmit">提交</el-button>-->
      </el-row>
    </div>
    <div class="w-1/4">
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
              <p>状 态 ：<el-tag :type="getStatusTagType(item.flowStatus)">{{ getStatusText(item.flowStatus) }}</el-tag></p>
              <p v-if="item.message">
                评审意见：
                {{ item.message }}
              </p>
            </el-card>
          </el-timeline-item>
        </el-timeline>
      </el-card>
      <el-card>
<!--        <el-input v-model="form.positionName" type="textarea" placeholder="请输入评审意见" :rows="4" />-->
        <el-button v-if="approvalButtonShow" :loading="buttonLoading" type="primary" @click="approvalVerifyOpen">审批</el-button>
        <el-button v-if="form" type="primary" @click="handleApprovalRecord">全部流程</el-button>
        <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
        <approvalRecord ref="approvalRecordRef" />
      </el-card>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance } from 'vue';
import { useRoute } from 'vue-router';
import { AppointmentTableForm, AppointmentTableVO } from '@/api/appointmentRequest/types';
import { TenantPkgVO } from '@/api/system/tenantPackage/types';

const { proxy } = getCurrentInstance() as any;
const route = useRoute();

const packageList = ref<TenantPkgVO[]>([]);
let appointmentTableVo = ref<AppointmentTableVO>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const applyData = ref({});
const queryFormRef = ref<ElFormInstance>();
const tenantFormRef = ref<ElFormInstance>();
const taskVariables = ref<Record<string, any>>({});
const { wf_task_status } = toRefs<any>(proxy?.useDict('wf_task_status'));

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
import { addAppointmentTableData, applyInfo, getAppointmentTableDetail } from '@/api/appointmentRequest';
import { listAppointment } from '@/api/system/appointment';
import { Reading } from '@element-plus/icons-vue';
import { UserInfoAuthVo, UserInfoAuthQuery, UserInfoAuditForm } from '@/api/resume/apply/types';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import { getUserApply } from "@/api/resume/apply";
import { flowImage } from "@/api/workflow/instance";
import { listByIds } from "@/api/system/oss";
const submitCallback = async () => {
  await proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
interface PageData<T, Q> {
  formData: T;
  queryParams: Q;
  rules: Record<string, any>;
}
const initFormData2: UserInfoAuthVo = {
  id: undefined,
  userVo: undefined,
  status: '',
  userId: ''
};

const data2 = reactive<PageData<UserInfoAuthVo, UserInfoAuthQuery>>({
  formData: { ...initFormData2 },
  queryParams: {
    pageNum: 1,
    pageSize: 10
  },
  rules: {
    id: [{ required: true, message: '主键不能为空', trigger: 'blur' }]
  }
});

const { formData } = toRefs(data2);

// 定义当前激活的标签页
const activeTab = ref('tab1');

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
      return personInfo;
  }
};
const { form, rules } = toRefs(data);

// 表单重置
const reset = () => {
  form.value = { ...initFormData };
  tenantFormRef.value?.resetFields();
};
const getInfo = async () => {
  loading.value = true;
  const res = await getAppointmentTableDetail(form.value.appointmentId);
  appointmentTableVo.value = res.data;
  console.log('111' + appointmentTableVo.value);
  loading.value = false;
};

const getApplyInfo = async () => {
  const id = route.query.appointmentId;
  console.log('id:' + id);
  const res = await applyInfo(Number(id));
  applyData.value = res.data;
  console.info(applyData.value);
};

onMounted(() => {
  console.log('appointmentRequest' + form.value.appointmentId);
  form.value.appointmentId = Number(route.query.appointmentId as string);
  console.log('appointmentRequest' + route.query.appointmentId);
  getInfo();
  getApplyInfo();
  nextTick(async () => {
    routeParams.value = proxy.$route.query;
    reset();
    loading.value = false;
    init(routeParams.value.id);
    if (routeParams.value.type === 'update' || routeParams.value.type === 'view' || routeParams.value.type === 'approval') {
      // getAuditInfo();
    }
  });
});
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
const historyList = ref<Array<any>>([]);
const tabActiveName = ref('image');
const imgUrl = ref('');
const getIds = async (ids: string | number) => {
  const res = await listByIds(ids);
  return res;
};
const reversedHistoryList = computed(() => [...historyList.value].reverse());
//初始化查询审批记录
const init = async (businessId: string | number) => {
  loading.value = true;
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
      loading.value = false;
    }
  });
};
const routeParams = ref<Record<string, any>>({});
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
const checkInfoItemState = (list) => {
  return new Promise((resolve) => {
    // console.log('checkInfoItemState->', JSON.stringify(list));
    if (!list || list.length == 0) {
      // 未审核的信息项无需审核
      resolve(true);
    } else {
      const arr = list?.map((item) => (item.status === 1 ? false : true));
      const flag = arr?.every((item) => item === true);
      if (flag) {
        resolve(true);
      } else {
        resolve(false);
      }
    }
  });
};
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();
const handleApprovalRecord = () => {
  approvalRecordRef.value.init(routeParams.value.id);
};
const getInfoItemState = (list) => {
  if (!list) {
    return [];
  }
  return list?.map((item) => (item.status === 3 ? false : true));
};
// 认证状态是否存在失败
const checkInfoItemStateIsExist = () => {
  let list = [];
  list = list.concat(getInfoItemState(formData.value.userInfoAuthDetailMap?.eduExperience));
  list = list.concat(getInfoItemState(formData.value.userInfoAuthDetailMap?.workExperience));
  list = list.concat(getInfoItemState(formData.value.userInfoAuthDetailMap?.clinicalExperience));
  list = list.concat(getInfoItemState(formData.value.userInfoAuthDetailMap?.award));
  list = list.concat(getInfoItemState(formData.value.userInfoAuthDetailMap?.academicPosition));

  console.log('checkInfoItemStateIsExist->', list);

  // const arr = list?.map((item) => (item.status === 3 ? false : true));
  const flag = list?.every((item) => item === true);
  return flag;
};
const approvalVerifyOpen = async () => {
  let p1 = checkInfoItemState(formData.value.userInfoAuthDetailMap?.eduExperience);
  let p2 = checkInfoItemState(formData.value.userInfoAuthDetailMap?.workExperience);
  let p3 = checkInfoItemState(formData.value.userInfoAuthDetailMap?.clinicalExperience);
  let p4 = checkInfoItemState(formData.value.userInfoAuthDetailMap?.award);
  let p5 = checkInfoItemState(formData.value.userInfoAuthDetailMap?.academicPosition);
  var res = (await Promise.all([p1, p2, p3, p4, p5])).map((p) => p);
  console.log('res->', res);
  const isValid = res.every((result) => result === true); // 只要有一个验证未通过，立即返回false;
  console.log('isValid->', isValid);
  if (!isValid) {
    proxy?.$modal.msgError('请完成信息的认证操作');
    return;
  }
  let taskId = routeParams.value.taskId;
  if (!checkInfoItemStateIsExist()) {
    console.log('调用驳回！！！！！');
    submitVerifyRef.value.openBackDialog(taskId);
    return;
  }
  submitVerifyRef.value.openDialog(taskId);
};
const getAuditInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getUserApply(routeParams.value.id);
    // const res = await getUserApply('1913984384687345666');
    console.log('getUserApply->', res);
    Object.assign(formData.value, res.data);
    loading.value = false;
    buttonLoading.value = false;
  });
};

//校验审批按钮是否显示
const approvalButtonShow = computed(() => {
  // return true;
  // return routeParams.value.type === 'approval' && formData.value.status && formData.value.status === 'waiting';
  return routeParams.value.type === 'approval';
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
  padding: 10px 60px 0px;
}
</style>
