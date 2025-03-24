<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">

    </transition>
    <div class="tab-nav">
      <button
          :class="{ active: activeTab === 'personInfo' }"
          @click="activeTab = 'personInfo'"
      >
        基本信息
      </button>
      <button
          :class="{ active: activeTab === 'tab1' }"
          @click="activeTab = 'tab1'"
      >
        个人业绩
      </button>
      <button
          :class="{ active: activeTab === 'tab2' }"
          @click="activeTab = 'tab2'"
      >
        教学工作
      </button>
      <button
          :class="{ active: activeTab === 'tab3' }"
          @click="activeTab = 'tab3'"
      >
        自我评价
      </button>
      <button
          :class="{ active: activeTab === 'promise' }"
          @click="activeTab = 'promise'"
      >
        申请人承诺
      </button>
    </div>
    <el-card shadow="hover" class="tab-content" v-if="true" >
      <keep-alive>
        <component :is="getComponent(activeTab)" @sendData="handleReceivedData" />
      </keep-alive>
    </el-card>
    <el-row style="display: flex; justify-content: flex-end;">
      <el-button type="primary" @click="handleSyncSubmit">提交</el-button>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import {
  ref,
  reactive,
  onMounted,
  toRefs,
  getCurrentInstance
} from 'vue';
import {
  listAppointment,
  getAppointment,
  delAppointment,
  addAppointment,
  updateAppointment,
  changeAppointmentStatus,
  syncAppointmentPackage
} from '@/api/system/appointment';
import { selectTenantPackage } from '@/api/system/tenantPackage';
import { AppointmentTableForm,  AppointmentTableVO } from '@/api/appointmentRequest/types';
import { TenantPkgVO } from '@/api/system/tenantPackage/types';
import { ElFormInstance } from 'element-plus';
import Pagination from '@/components/Pagination.vue'; // 假设 Pagination 组件路径

const { proxy } = getCurrentInstance() as any;

const appointmentList = ref<AppointmentRequestVO[]>([]);
const packageList = ref<TenantPkgVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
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
  appointmentId: undefined,   // 主键（创建时不需要传）
  positionId: undefined,      // 申请的职位id
  positionName: undefined,    // 职位名称
  appointmentType: undefined, // 聘任类型
  positionmentType: undefined,
  userId: undefined,          // 用户id
  userName: undefined,        // 用户名
  teachingWorkloadId: undefined,
  achievementId: undefined,
  selfEvaluationId: undefined,
  applicantCommitmentId: undefined,
  hospitalQualificationReviewId: undefined,
  teachingAffairsReviewId: undefined,
  hospitalRecommendationId: undefined,
  status: undefined,          // 状态
  standby1: undefined,        // 备用字段1
  standby2: undefined,        // 备用字段2
  reservedField: undefined    // 预留字段

};
const data = reactive<{
  form: AppointmentTableForm;
  rules: Record<string, any>;
}>({
  form: { ...initFormData },
  rules: {
    appointmentId: [{ required: false, message: '租户编号不能为空', trigger: 'blur' }],
    unitName: [{ required: true, message: '联系人不能为空', trigger: 'blur' }],
    jobCategory: [{ required: true, message: '联系电话不能为空', trigger: 'blur' }],
    jobName: [{ required: true, message: '企业名称不能为空', trigger: 'blur' }],
    discipline: [
      { required: true, message: '用户名不能为空', trigger: 'blur' },
      { min: 2, max: 20, message: '用户名称长度必须介于 2 和 20 之间', trigger: 'blur' }
    ]
  }
});

import personInfo from './personInfo.vue';
import Tab1 from './achievement.vue';
import Tab2 from './teaching.vue';
import promise from './promise.vue';
import selfAppraise from "./selfAppraise.vue";
import { addAppointmentRequestData } from '@/api/appointmentRequest';

// 定义当前激活的标签页
const activeTab = ref('psersonInfo');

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

const handleSyncSubmit = async () => {
  const res = await addAppointmentRequestData(form.value);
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
.tab-nav button {
  margin-right: 10px;
  padding: 8px 16px;
  border: none;
  background-color: #f0f0f0;
  cursor: pointer;
}

.tab-nav button.active {
  background-color: #007bff;
  color: white;
}

.tab-content {
  margin-top: 20px;
  padding: 20px;
  border: 1px solid #ccc;
}
</style>
