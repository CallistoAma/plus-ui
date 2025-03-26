<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">

    </transition>


    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col><h4 class="panel-title">知识产权</h4></el-col>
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
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:export']" type="warning" plain icon="Download" @click="handleExport">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList">

          </right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="patentList" @selection-change="handlePatentSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="专利号" align="center" prop="publishId" width="150" />
        <el-table-column label="专利标题" align="center" width="300" prop="title" />
        <el-table-column label="发明人" align="center" width="350" prop="authorFullNames" />
        <el-table-column label="首次公开日期" align="center" width="150" prop="firstPubDate" />
        <!--        <el-table-column label="专利摘要" align="center" width="600" prop="summary" />-->
        <el-table-column label="专利码" align="center" prop="code" />
        <el-table-column label="专利类型" align="center" prop="type" />
        <!--        <el-table-column label="IPC" align="center" width="250" prop="ipc" />-->
        <!--        <el-table-column label="法律状态" align="center" width="250" prop="legalStatus" />-->
        <!--        <el-table-column label="价值估算" align="center" width="150" prop="worth" />-->
        <!--        <el-table-column label="受理机构" align="center" width="150" prop="office" />-->
        <el-table-column label="认领状态" align="center" width="100" prop="claimState">

        <el-table-column width="150" label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="查看投递情况" placement="top">
              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Refresh" @click="handleSyncAppointment(scope.row)">
              </el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button v-hasPermi="['system:tenant:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
    <el-row style="display: flex; justify-content: flex-end;">
      <el-button type="primary" @click="handleSyncAppointment">保存</el-button>
    </el-row>

    <!-- 添加或修改岗位对话框 -->
    <el-table v-loading="loading" :data="patentList" @selection-change="handlePatentSelectionChange">
      <el-table-column type="selection" width="55" align="center" fixed />
      <el-table-column label="专利号" align="center" prop="publishId" width="150" />
      <el-table-column label="专利标题" align="center" width="300" prop="title" />
      <el-table-column label="发明人" align="center" width="350" prop="authorFullNames" />
      <el-table-column label="首次公开日期" align="center" width="150" prop="firstPubDate" />
      <el-table-column label="专利码" align="center" prop="code" />
      <el-table-column label="专利类型" align="center" prop="type" />
      <el-table-column label="认领状态" align="center" width="100" prop="claimState">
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
  syncAppointmentPackage,
} from '@/api/system/appointment';
import { AppointmentForm, AppointmentQuery, AppointmentVO } from '@/api/system/appointment/types';
import router from "@/router";
import { PatentVO } from '@/api/achievement/patent/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const appointmentList = ref<AppointmentVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const patentList = ref<PatentVO[]>([]);

const queryFormRef = ref<ElFormInstance>();
const tenantFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: AppointmentForm = {
  positionId: undefined,
  unitName : undefined,
  jobCategory : undefined,
  jobName: undefined,
  deptId: undefined,
  positionName: undefined,
  talentProgram: undefined,
  discipline: undefined,
  contactPerson: undefined,
  contactInfo: undefined,
  creationTime: undefined,
  deadline: undefined,
  jobRequirements: undefined,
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
    talentProgram: undefined,
  },
  rules: {
    appointmentId: [{ required: false, true: '', trigger: 'blur' }],
    unitName: [{ required: true, message: '', trigger: 'blur' }],
    jobCategory: [{ required: true, message: '', trigger: 'blur' }],
    jobName: [{ required: true, message: '', trigger: 'blur' }],
    discipline:[
      { required: true, message: '', trigger: 'blur' },
      { min: 0, max: 20, message: '', trigger: 'blur' }
    ],

  }
});

const { form, rules } = toRefs(data);

const handleAwardSelectionChange = (selection: AwardVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const handleConfirmSelect = async (row?: AwardVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  // await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  await getAwardDatas(_ids);
  proxy?.$modal.msgSuccess('添加成功');
  dialog.visible = false;
  await getListByids();
};
/** 查询租户列表 */
const getList = async () => {
  loading.value = true;
  const res = await listAward(queryParams.value);
  awardList.value = res.data.records;
  total.value = res.data.total;
  loading.value = false;
};
const getAllList = async (row?: AwardVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  loading.value = true;
  const res = await getAwardDatas(_ids);
  // awardListids.value = res.data.records;
  // total.value = res.data.total;
  loading.value = false;
};

const getListByids = async (row?: AwardVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  loading.value = true;
  const res = await getAwardDatas(_ids);
  awardListids.value = res.data;
  // total2.value = res.data.total;
  loading.value = false;

  sendDataToParent(_ids);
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
const handleSelectionChange = (selection: AwardVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加岗位';
};

/** 删除按钮操作 */
const handleDelete = async (row?: AwardVO) => {
  // 处理从表格中删除
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除岗位id为"' + _ids + '"的数据项？');
  // loading.value = true;
  // await delAward(_ids).finally(() => (loading.value = false));
  ids.value = ids.value.filter((id) => id !== _ids);
  await getListByids();
  proxy?.$modal.msgSuccess('删除成功');
};


onMounted(() => {
  getList();
});

//多选框选中数据
const handlePatentSelectionChange = (selection: PatentVO[]) => {
  ids.value = selection.map((item) => item.id);
  console.log(ids.value);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const emits = defineEmits(['sendData']);

// 触发自定义事件并传递数据
const sendDataToParent = (_ids: (string | number)[]) => {
  const data = {
    index: 4,
    ids: _ids
  };
  console.log('发送子组件的数据:', data);
  emits('sendData', data);
};
</script>
