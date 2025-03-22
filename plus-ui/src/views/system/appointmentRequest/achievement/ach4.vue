<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">

    </transition>


    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col><h4 class="panel-title">获奖成果</h4></el-col>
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
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="awardListids" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="颁奖日期111" align="center" prop="awardDate" />
        <el-table-column label="奖项等级" align="center" prop="level" />
        <el-table-column label="奖项类型" align="center" prop="type" />
        <el-table-column label="项目编号" align="center" prop="projectCode" />
        <el-table-column label="项目名称" align="center" width="300" prop="projectName" />
        <el-table-column label="所有完成人" align="center" width="400" prop="primaryContributors" />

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
<!--      <pagination v-show="total2 > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total2" />-->
    </el-card>

    <!-- 添加或修改岗位对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1000px" append-to-body>
      <el-table v-loading="loading" :data="awardList" @selection-change="handleAwardSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="颁奖日期" align="center" prop="awardDate" />
        <el-table-column label="奖项等级" align="center" prop="level" />
        <el-table-column label="奖项类型" align="center"  prop="type" />
        <el-table-column label="项目编号" align="center" prop="projectCode" />
        <el-table-column label="项目名称" align="center" width="300" prop="projectName" />
<!--        <el-table-column label="所有完成人" align="center" width="400" prop="primaryContributors" />-->
        <!--        <el-table-column label="推荐单位" align="center" width="250" prop="recommendOrganization" />-->
      </el-table>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="handleConfirmSelect()">确 定</el-button>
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
import { ref } from "vue";
import { AwardQuery, AwardVO } from "@/api/achievement/award/types";
import { getAwardDatas, listAward } from "@/api/achievement/award";

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const appointmentList = ref<AppointmentVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const total2 = ref(0);

const queryFormRef = ref<ElFormInstance>();
const tenantFormRef = ref<ElFormInstance>();
const awardList = ref<AwardVO[]>([]);
const awardListids = ref<AwardVO[]>([]);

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

const queryParams = ref<AwardQuery>({
  awardDate: '',
  level: '',
  type: '',
  projectName: '',
  primaryContributors: '',
  recommendOrganization: '',
  pageSize: 10,
  pageNum: 1,
  claimState: undefined
});

const {form, rules } = toRefs(data);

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
  // loading.value = true;
  await delAppointment(_ids).finally(() => (loading.value = false));
  await getList();
  proxy?.$modal.msgSuccess('删除成功');
};

/** 同步租户套餐按钮操作 */
const handleSyncAppointment = async (row: AppointmentVO) => {
  // 构建目标路由路径
  const targetPath = `/system/appointment/positionInfo/index/${row.positionId}`;
  // 使用路由实例的 push 方法进行跳转
  router.push(targetPath);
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
