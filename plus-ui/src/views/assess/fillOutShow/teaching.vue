<template>
  <div class="p-2">
    <div v-if="true" shadow="hover" class="tab-content">
      <div class="tab-nav">
        <button :class="{ active: activeTab === 'tch1' }" @click="activeTab = 'tch1'">课堂教学</button>
        <button :class="{ active: activeTab === 'tch2' }" @click="activeTab = 'tch2'">课堂外教学</button>
        <button :class="{ active: activeTab === 'tch3' }" @click="activeTab = 'tch3'">其他教学工作</button>
      </div>
      <div class="container">
        <div class="component-wrapper">
          <keep-alive>
            <component
              :is="getComponent(tab)"
              v-for="tab in Object.keys(componentRefs)"
              v-show="activeTab === tab"
              :key="tab"
              :ref="setRefs(tab)"
              :tch-data="dataMap[tab]"
            />
          </keep-alive>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance, watch } from 'vue';
import { listAppointment, getAppointment, delAppointment } from '@/api/system/appointment';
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
const isAllView = ref(true);

const queryFormRef = ref<ElFormInstance>();
const tenantFormRef = ref<ElFormInstance>();

const tch1Data = ref<CurriculumVO>();
const tch2Data = ref<ExtracurricularVO>();
const tch3Data = ref<OtherVO>();

const dataMap = reactive({
  tch1: tch1Data,
  tch2: tch2Data,
  tch3: tch3Data
});

const tch = ref<TeachingVO>();

const props = defineProps<{
  assessData: TeachingVO;
}>();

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

import tch1 from './teaching/tch1.vue';
import tch2 from './teaching/tch2.vue';
import tch3 from './teaching/tch3.vue';
import { ResumeInfoVO, TeachingVO } from '@/api/assess/detail/types';
import { CurriculumVO } from '@/api/achievement/curriculum/types';
import { OtherVO } from '@/api/achievement/other/types';
import { ExtracurricularVO } from '@/api/achievement/extracurricular/types';

// 定义当前激活的标签页
const activeTab = ref('tch1');

const tch1Ref = ref();
const tch2Ref = ref();
const tch3Ref = ref();

const componentRefs = reactive<Record<string, any>>({
  'tch1': tch1Ref,
  'tch2': tch2Ref,
  'tch3': tch3Ref
});

const setRefs = (name: string) => (el: any) => {
  if (el) componentRefs[name] = el;
};
// 根据激活的标签页返回对应的组件
const getComponent = (tab) => {
  switch (tab) {
    case 'tch1':
      return tch1;
    case 'tch2':
      return tch2;
    case 'tch3':
      return tch3;
    default:
      return tch1;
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
const allTeach = ref<TeachingVO>({} as TeachingVO);
const getData = () => {
  allTeach.value = {
    curriculum: tch1Ref.value?.getData(),
    extra: tch2Ref.value?.getData(),
    other: tch3Ref.value?.getData()
  };
  return allTeach.value;
};

watch(
  () => props.assessData,
  (newVal) => {
    if (newVal) {
      tch.value = { ...newVal };
      tch1Data.value = tch.value.curriculum;
      tch2Data.value = tch.value.extra;
      tch3Data.value = tch.value.other;
      console.log(tch.value);
      console.log(tch1Data.value);
      console.log(tch2Data.value);
      console.log(tch3Data.value);
    }
  },
  { immediate: true }
);
defineExpose({ getData });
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

.tab-content {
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
