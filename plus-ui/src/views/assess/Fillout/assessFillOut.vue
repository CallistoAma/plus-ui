<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave"> </transition>
    <div class="container">
      <div class="tab-nav">
        <button :class="{ active: activeTab === 'personInfo' }" @click="activeTab = 'personInfo'">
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
    <el-divider></el-divider>
    <div v-if="true" class="tab-content">
      <keep-alive>
        <component :is="getComponent(activeTab)" />
      </keep-alive>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <div class="submit">
          <el-button v-if="activeTab !== 'personInfo'" style="width: 100px" @click="goToPreviousStep">上一步</el-button>
          <el-button v-if="activeTab !== 'selfEvaluation'" type="primary" style="width: 100px" @click="goToNextStep">下一步</el-button>
          <el-button v-if="activeTab === 'selfEvaluation'" type="primary" style="width: 100px" @click="submitForm">提交</el-button>
        </div>
      </div>
    </div>

    <!-- 添加或修改岗位对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="tenantFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="单位名称" prop="unitName">
          <el-input v-model="form.unitName" placeholder="请输入单位名称" />
        </el-form-item>
        <el-form-item label="职位类别" prop="jobCategory">
          <el-input v-model="form.jobCategory" placeholder="请输入职位类别" />
        </el-form-item>
        <el-form-item label="职位名称" prop="jobName">
          <el-input v-model="form.jobName" placeholder="请输入职位类别" />
        </el-form-item>
        <el-form-item label="职位类型" prop="positionName">
          <el-select v-model="queryParams.positionName" filterable clearable placeholder="请选择/输入数据源名称">
            <el-option key="" label="全部" value="" />
            <el-option v-for="(label, value) in positionMap" :key="value" :label="label" :value="value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="人才计划" prop="talentProgram">
          <el-input v-model="form.talentProgram" placeholder="请输入人才计划" />
        </el-form-item>
        <el-form-item label="设岗学科" prop="discipline">
          <el-input v-model="form.discipline" placeholder="请输入设岗学科" />
        </el-form-item>
        <el-form-item label="岗位要求" prop="jobRequirements">
          <el-input v-model="form.jobRequirements" placeholder="岗位要求" />
        </el-form-item>
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="请输入联系人" />
        </el-form-item>
        <el-form-item label="联系电话" prop="contactInfo">
          <el-input v-model="form.contactInfo" placeholder="请输入联系电话" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance } from 'vue';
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
import { AppointmentForm, AppointmentQuery, AppointmentVO } from '@/api/system/appointment/types';
import { TenantPkgVO } from '@/api/system/tenantPackage/types';
import Pagination from '@/components/Pagination.vue'; // 假设 Pagination 组件路径

const { proxy } = getCurrentInstance() as any;

const appointmentList = ref<AppointmentVO[]>([]);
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

const initFormData: AppointmentForm = {
  positionId: undefined,
  unitName: undefined,
  jobCategory: undefined,
  jobName: undefined,
  deptId: undefined,
  positionName: undefined,
  talentProgram: undefined,
  discipline: undefined,
  contactPerson: undefined,
  contactInfo: undefined,
  creationTime: undefined,
  deadline: undefined,
  jobRequirements: undefined
};
// 定义本地数据源映射
const positionMap = {
  1: '教授',
  2: '副教授'
};
const data = reactive<{
  form: AppointmentForm;
  queryParams: AppointmentQuery;
  rules: Record<string, any>;
}>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    positionId: undefined,
    unitName: undefined,
    jobCategory: undefined,
    jobName: undefined,
    discipline: undefined,
    positionName: undefined,
    talentProgram: undefined
  },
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

import personInfo from './resumeInfo.vue';
import achievement from './achievement.vue';
import teaching from './teaching.vue';
import selfEvaluation from './selfEvaluation.vue';
import { Reading } from '@element-plus/icons-vue';

// 定义当前激活的标签页
const activeTab = ref('personInfo');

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
const { queryParams, form, rules } = toRefs(data);

/** 查询所有租户套餐 */
const getTenantPackage = async () => {
  const res = await selectTenantPackage();
  packageList.value = res.data;
};

/** 查询租户列表 */
const getList = async () => {
  loading.value = true;
  const res = await listAppointment(queryParams.value);
  appointmentList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
const getPlaceholder = () => {
  const selectedValue = queryParams.value.positionName;
  if (selectedValue === 0) {
    return '请选择/输入数据源名称';
  }
  return positionMap[selectedValue] || '未知职位';
};
// 租户套餐状态修改
const handleStatusChange = async (row: AppointmentVO) => {
  // let text = row.status === '0' ? '启用' : '停用';
  // try {
  //   await proxy?.$modal.confirm('确认要"' + text + '""' + row.companyName + '"租户吗？');
  //   await changeTenantStatus(row.id, row.tenantId, row.status);
  //   proxy?.$modal.msgSuccess(text + '成功');
  // } catch {
  //   row.status = row.status === '0' ? '1' : '0';
  // }
};

// 取消按钮
const cancel = () => {
  reset();
  dialog.visible = false;
};

// 表单重置
const reset = () => {
  form.value = { ...initFormData };
  tenantFormRef.value?.resetFields();
};

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

// 多选框选中数据
const handleSelectionChange = (selection: AppointmentVO[]) => {
  ids.value = selection.map((item) => item.positionId);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加岗位';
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

/** 提交按钮 */
const submitForm = () => {
  tenantFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.positionId) {
        await updateAppointment(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addAppointment(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: AppointmentVO) => {
  const _ids = row?.positionId || ids.value;
  await proxy?.$modal.confirm('是否确认删除岗位id为"' + _ids + '"的数据项？');
  loading.value = true;
  await delAppointment(_ids).finally(() => (loading.value = false));
  await getList();
  proxy?.$modal.msgSuccess('删除成功');
};

/** 同步租户套餐按钮操作 */
const handleSyncTenantPackage = async (row: AppointmentVO) => {
  try {
    await proxy?.$modal.confirm('是否确认同步租户套餐租户编号为"' + row.positionId + '"的数据项？');
    loading.value = true;
    // await syncTenantPackage(row.positionIdId, row.packageId);
    await getList();
    proxy?.$modal.msgSuccess('同步成功');
  } catch {
    return;
  } finally {
    loading.value = false;
  }
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'system/tenant/export',
    {
      ...queryParams.value
    },
    `tenant_${new Date().getTime()}.xlsx`
  );
};
const getPositionLabel = (positionValue) => {
  return positionMap[positionValue] || '未知职位';
};
onMounted(() => {
  getList();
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

.el-divider {
  margin-top: 0; /* 确保 divider 贴合按钮 */
  width: 100%;
}
</style>
