<template>
  <!--  <el-card v-loading="loading" style="margin: 10px 10px; padding: 20px 20px; flex: 1">-->
  <div class="p-2">
    <div v-if="true" shadow="hover">
      <div class="tab-nav">
        <button :class="{ active: activeTab === 'ach1' }" @click="activeTab = 'ach1'">论文成果</button>
        <button :class="{ active: activeTab === 'ach2' }" @click="activeTab = 'ach2'">项目课题</button>
        <button :class="{ active: activeTab === 'ach3' }" @click="activeTab = 'ach3'">著作成果</button>
        <button :class="{ active: activeTab === 'ach4' }" @click="activeTab = 'ach4'">获奖成果</button>
        <button :class="{ active: activeTab === 'ach5' }" @click="activeTab = 'ach5'">知识产权</button>
      </div>
      <div class="container">
        <div class="component-wrapper">
          <keep-alive>
            <component :is="getComponent(activeTab)" :ref="setRefs(activeTab)" />
          </keep-alive>
        </div>
      </div>
    </div>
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
// import Pagination from '@/components/Pagination.vue'; // 假设 Pagination 组件路径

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

import ach1 from './achievement/ach1.vue';
import ach2 from './achievement/ach2.vue';
import ach3 from './achievement/ach3.vue';
import ach4 from './achievement/ach4.vue';
import ach5 from './achievement/ach5.vue';
import { AchievementVO } from '@/api/assess/detail/types';

// 定义当前激活的标签页
const activeTab = ref('psersonInfo');
const ach1Ref = ref();
const ach2Ref = ref();
const ach3Ref = ref();
const ach4Ref = ref();
const ach5Ref = ref();

const componentRefs = reactive<Record<string, any>>({
  'ach1': ach1Ref,
  'ach2': ach2Ref,
  'ach3': ach3Ref,
  'ach4': ach4Ref,
  'ach5': ach5Ref
});

const setRefs = (name: string) => (el: any) => {
  if (el) componentRefs[name] = el;
};

const achievement = ref<AchievementVO>();
// 根据激活的标签页返回对应的组件
const getComponent = (tab) => {
  switch (tab) {
    case 'ach1':
      return ach1;
    case 'ach2':
      return ach2;
    case 'ach3':
      return ach3;
    case 'ach4':
      return ach4;
    case 'ach5':
      return ach5;
    default:
      return ach1;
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

/** 修改按钮操作 */
const handleUpdate = async (row?: AppointmentVO) => {
  reset();
  const _id = row?.positionId || ids.value[0];
  const res = await getAppointment(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改岗位信息';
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

const allAch = ref<AchievementVO>();

const getData = () => {
  allAch.value = {
    paper: ach1Ref.value?.getData(),
    book: ach3Ref.value?.getData(),
    award: ach4Ref.value?.getData(),
    patent: ach5Ref.value?.getData()
  };
};
defineExpose({ getData });

onMounted(() => {
  getList();
});
</script>

<style scoped>
.tab-nav {
  padding: 10px 8px 0px;
}

.tab-nav button {
  padding: 10px 30px;
  gap: 8px;
  border: none;
  background-color: #f0f0f0;
  cursor: pointer;
}

.tab-nav button.active {
  background-color: #007bff;
  color: white;
}

.container {
  display: flex;
  flex-direction: column; /* 竖直排列 */
  gap: 20px; /* 组件之间的间距 */
  align-items: center; /* 居中对齐 */
}

.component-wrapper {
  width: 100%;
}
</style>
