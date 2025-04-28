<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave"> </transition>

    <el-card shadow="hover">
      <template v-if="!isAllView" #header>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:add']" type="primary" plain icon="Plus" @click="handleAdd">选择</el-button>
          </el-col>
          <!--          <el-col :span="1.5" >-->
          <!--            <el-button v-hasPermi="['system:tenant:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"-->
          <!--            >选择</el-button-->
          <!--            >-->
          <!--          </el-col>-->
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()">
              删除
            </el-button>
          </el-col>
          <!--          <el-col :span="1.5">-->
          <!--            <el-button v-hasPermi="['system:tenant:export']" type="warning" plain icon="Download" @click="handleExport">导出</el-button>-->
          <!--          </el-col>-->
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"> </right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="otherList" @selection-change="handleSelectionChange">
        <el-table-column v-if="!isAllView" type="selection" width="55" align="center" />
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

    <!-- 添加或修改岗位对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1000px" append-to-body>
      <el-table v-loading="allLoading" :data="otherAllList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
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
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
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

watch(
  () => props.tchData,
  (newVal) => {
    otherList.value = [...newVal];
  },
  { immediate: false }
);

const { queryParams, form, rules } = toRefs(data);

/** 查询租户列表 */
const getList = async () => {
  allLoading.value = true;
  const res = await listOther(queryParams.value);
  otherAllList.value = res.rows;
  total.value = res.total;
  allLoading.value = false;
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
  otherSelectedList.value = selection;
  ids.value = selection.map((item) => item.positionId);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加其他教学工作';
};

/** 下载按钮操作 */
const handleDownload = (row: OtherVO) => {
  proxy?.$download.oss(row.attachment);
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

/** 提交按钮 */
const submitForm = () => {
  dialog.visible = false;
  loading.value = true;
  otherList.value = otherSelectedList.value;
  loading.value = false;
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
const getData = () => {
  const list = otherList.value.map((item) => toRaw(item)); // 深度脱响应
  return list;
};
defineExpose({ getData });

onMounted(() => {
  getList();
});
</script>
