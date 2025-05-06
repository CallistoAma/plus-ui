<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave"> </transition>

    <el-card shadow="hover">
      <template #header>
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

      <el-table v-loading="loading" :data="otherListids" @selection-change="handleSelectionChange">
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
        <el-table-column label="附件" align="center" prop="attachment" />
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />

      <!--      <el-row style="display: flex; justify-content: flex-end;">-->
      <!--        <el-button type="primary" @click="handleSyncAppointment">保存</el-button>-->
      <!--      </el-row>-->
    </el-card>

    <!-- 添加或修改岗位对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1000px" append-to-body>
      <el-table ref="tableRef" v-loading="loading" :data="otherList" @selection-change="handleSelectionChange">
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
        <el-table-column label="附件" align="center" prop="attachment" />
      </el-table>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary"@click="handleConfirmSelect">确 定</el-button>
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
import { OtherVO } from '@/api/achievement/other/types';
import { getOtherDatas, listOther } from '@/api/achievement/other';
import { AwardVO } from "@/api/achievement/award/types";

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const tableRef = ref(null);
const appointmentList = ref<AppointmentVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const tenantFormRef = ref<ElFormInstance>();
const otherList = ref<OtherVO[]>([]);
const otherListids = ref<OtherVO[]>([]);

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

const { queryParams, form, rules } = toRefs(data);

const handleAwardSelectionChange = (selection: OtherVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const handleConfirmSelect = async (row?: OtherVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  // await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  proxy?.$modal.msgSuccess('添加成功');
  dialog.visible = false;

  await getListByids();
};

/** 查询其他教学工作列表 */
const getList = async () => {
  loading.value = true;
  const res = await listOther(queryParams.value);
  otherList.value = res.rows;
  for (const row of otherList.value) {
    row.fileName = await getFileName(row.attachment);
  }
  total.value = res.total;
  loading.value = false;
};

const getFileName = (name: string) => {
  // 如果是url那么取最后的名字 如果不是直接返回
  if (name.lastIndexOf('/') > -1) {
    return name.slice(name.lastIndexOf('/') + 1);
  } else {
    return name;
  }
};
const getListByids = async (row?: OtherVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  loading.value = true;
  // 过滤出匹配 ID 的数据
  const itemsToAdd = otherList.value.filter((item) => _ids.includes(item.id));

  itemsToAdd.forEach((item) => {
    if (!otherListids.value.some((existing) => existing.id === item.id)) {
      otherListids.value.push(item);
    }
  });
  loading.value = false;

  sendDataToParent(_ids);
};

const clearSelectedRowsByIds = (ids) => {
  if (tableRef.value) {
    ids.forEach((id) => {
      const row = otherList.value.find((item) => item.id === id);
      if (row) {
        tableRef.value.toggleRowSelection(row, false);
      }
    });
  }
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
const handleSelectionChange = (selection: OtherVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '选择';
};

/** 删除按钮操作 */
const handleDelete = async (row?: OtherVO) => {
  // 处理从表格中删除
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除岗位id为"' + _ids + '"的数据项？');
  // loading.value = true;
  // await delAward(_ids).finally(() => (loading.value = false));
  if (Array.isArray(_ids)) {
    otherListids.value = otherListids.value.filter((item) => !_ids.includes(item.id));
  } else {
    otherListids.value = otherListids.value.filter((item) => item.id !== _ids);
  }
  ids.value = ids.value.filter((id) => id !== _ids);
  sendDataToParent(_ids);
  clearSelectedRowsByIds(_ids);
  // proxy?.$modal.msgSuccess('删除成功');
};

/** 同步租户套餐按钮操作 */
const handleSyncAward = async (row: AwardVO) => {
  // 构建目标路由路径
  const targetPath = `/system/award/positionInfo/index/${row.id}`;
  // 使用路由实例的 push 方法进行跳转
  router.push(targetPath);
};

onMounted(() => {
  getList();
});

const emits = defineEmits(['sendData']);

// 触发自定义事件并传递数据
const sendDataToParent = (_ids: (string | number)[]) => {
  const data = {
    index: 3,
    ids: _ids
  };
  console.log('发送子组件的数据:', data);
  emits('sendData', data);
};
</script>
