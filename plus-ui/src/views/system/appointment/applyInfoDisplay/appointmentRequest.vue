<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave"> </transition>
    <div class="container">
      <div class="tab-nav">
        <button :class="{ active: activeTab === 'personInfo' }" @click="activeTab = 'personInfo'">基本信息</button>
        <button :class="{ active: activeTab === 'tab1' }" @click="activeTab = 'tab1'">个人业绩</button>
        <button :class="{ active: activeTab === 'tab2' }" @click="activeTab = 'tab2'">教学工作</button>
        <button :class="{ active: activeTab === 'tab3' }" @click="activeTab = 'tab3'">自我评价</button>
        <button :class="{ active: activeTab === 'promise' }" @click="activeTab = 'promise'">申请人承诺</button>
      </div>
      <el-card v-if="true" shadow="hover" class="tab-content">
        <keep-alive>
          <component :is="getComponent(activeTab)" :formData="appointmentTableVo.value"  :applyData="applyData" @send-data="handleReceivedData" />
        </keep-alive>
      </el-card>
      <el-row style="display: flex; justify-content: flex-end">
<!--        <el-button type="primary" @click="handleSyncSubmit">提交</el-button>-->
      </el-row>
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
import {addAppointmentTableData, applyInfo, getAppointmentTableDetail} from "@/api/appointmentRequest";
import { listAppointment } from "@/api/system/appointment";

// 定义当前激活的标签页
const activeTab = ref('promise');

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
});

const handleSyncSubmit = async () => {
  const res = await addAppointmentTableData(form.value);
  proxy?.$modal.msgSuccess('操作成功');
  dialog.visible = false;
  // 是否要跳转到列表页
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
  gap: 20px; /* 左右间距 */
}

.tab-nav {
  width: 100px; /* 设置左侧导航栏的宽度 */
  display: flex;
  flex-direction: column; /* 让按钮垂直排列 */
  gap: 10px; /* 按钮间距 */
}

.tab-nav button {
  font-size: 1em;
  display: grid;
  place-items: center; /* 让文字居中 */
  height: 70px;
  width: 100px;
  padding: 10px;
  border: none;
  background-color: #f0f0f0;
  cursor: pointer;
  text-align: left;
  border-radius: 5px;
}

.tab-nav button.active {
  background-color: #409eff;
  color: white;
}

.tab-content {
  flex-grow: 1; /* 右侧内容区域自动填充剩余空间 */
  padding: 20px;
}
</style>
