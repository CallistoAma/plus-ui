<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave"> </transition>

    <el-card shadow="hover">
      <el-table v-loading="loading" :data="otherList" @selection-change="handleSelectionChange">
        <el-table-column label="工作类型" align="center" prop="jobType" />
        <el-table-column label="具体内容" align="center" prop="jobContent" />
        <el-table-column label="起止时间" align="center" prop="jobTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.jobTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="履职情况" align="center" prop="jobContition" />
        <el-table-column label="折算学时" align="center" prop="jobHour" />
        <el-table-column label="附件" align="center" prop="attachment">
          <template #default="{ row }">
            <el-tooltip content="下载" placement="top">
              <el-button link type="primary" @click="handleDownload(row)">
                {{ row.attachmentName }}
              </el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
  </div>
</template>

<script setup name="Tenant" lang="ts">
import {
  listAppointment,
  getAppointment,
  delAppointment,
  addAppointment,
  updateAppointment,
  changeAppointmentStatus,
  syncAppointmentPackage
} from '@/api/system/appointment';
import { AppointmentForm, AppointmentQuery, AppointmentVO } from '@/api/system/appointment/types';
import router from '@/router';
import { listOther } from '@/api/achievement/other';
import { OtherVO } from '@/api/achievement/other/types';
import { CurriculumVO } from '@/api/achievement/curriculum/types';
import { watch } from 'vue';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const appointmentList = ref<AppointmentVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(false);
const allLoading = ref(true);

const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const otherList = ref<OtherVO[]>([]);
const otherAllList = ref<OtherVO[]>([]);
const otherSelectedList = ref<OtherVO[]>([]);

const queryFormRef = ref<ElFormInstance>();
const tenantFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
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
const data = reactive<PageData<AppointmentForm, AppointmentQuery>>({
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
    appointmentId: [{ required: false, true: '', trigger: 'blur' }],
    unitName: [{ required: true, message: '', trigger: 'blur' }],
    jobCategory: [{ required: true, message: '', trigger: 'blur' }],
    jobName: [{ required: true, message: '', trigger: 'blur' }],
    discipline: [
      { required: true, message: '', trigger: 'blur' },
      { min: 0, max: 20, message: '', trigger: 'blur' }
    ]
  }
});

const props = defineProps<{
  tchData: CurriculumVO[];
  isAllView: boolean;
}>();

const { queryParams, form, rules } = toRefs(data);

watch(
  () => props.tchData,
  (newVal) => {
    if (Array.isArray(newVal)) {
      otherList.value = [...newVal];
    } else {
      otherList.value = []; // 或者给个默认空数组
    }
  },
  { immediate: false }
);

const getList = async () => {
  allLoading.value = true;
  const res = await listOther(queryParams.value);
  otherAllList.value = res.rows;
  total.value = res.total;
  allLoading.value = false;
};
const getData = () => {
  const list = otherList.value.map((item) => toRaw(item)); // 深度脱响应
  return list;
};
defineExpose({ getData });

onMounted(() => {
  getList();
});
</script>
