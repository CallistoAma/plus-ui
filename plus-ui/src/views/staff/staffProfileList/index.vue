<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="教工号" prop="staffNumber">
              <el-input v-model="queryParams.staffNumber" placeholder="请输入教工号" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="姓名" prop="name">
              <el-input v-model="queryParams.name" placeholder="请输入姓名" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="科室" prop="department">
              <el-select v-model="queryParams.department" placeholder="请选择科室" clearable @keyup.enter="handleQuery">
                <el-option label="耳鼻咽喉科" value="耳鼻咽喉科" />
                <el-option label="皮肤科" value="皮肤科" />
              </el-select>
            </el-form-item>

            <el-form-item>
              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
              <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </div>
    </transition>

    <el-card shadow="never">
      <template #header>
        <el-tabs v-model="activeTab" class="mb-[20px]" @tab-click="handleTabChange">
          <el-tab-pane label="我的待审批列表" :disabled="loading" name="approving"></el-tab-pane>
          <el-tab-pane label="已通过审批列表" :disabled="loading" name="finished"></el-tab-pane>
        </el-tabs>
      </template>
      <el-row v-if="activeTab === 'finished'" :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button v-hasPermi="['staff:staffProfileList:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
            >删除</el-button
          >
        </el-col>
        <el-col :span="1.5">
          <el-button v-hasPermi="['staff:staffProfileList:export']" type="warning" plain icon="Download" @click="handleExport">导出</el-button>
        </el-col>
        <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
      </el-row>
      <el-table v-loading="loading" :data="staffProfileListList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="教工号" align="center" prop="staffNumber" />
        <el-table-column v-if="false" label="用户id" align="center" prop="userId" />
        <el-table-column label="教工名称" align="center" prop="name" />
        <el-table-column label="性别" align="center" prop="sex" />
        <el-table-column label="科室" align="center" prop="department" />
        <el-table-column label="联系电话" align="center" prop="phone" />
        <el-table-column label="电子邮箱" align="center" prop="email" />
        <el-table-column label="通讯地址" align="center" prop="contactAddress" />
        <el-table-column label="照片" align="center" prop="pictureUrl" width="100">
          <template #default="scope">
            <image-preview :src="scope.row.pictureUrl" :width="50" :height="50" />
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip :content="activeTab === 'finished' ? '查看详情' : '审批'" placement="top">
              <el-button
                link
                type="primary"
                :icon="activeTab === 'finished' ? 'View' : 'Edit'"
                @click="handleView(scope.row)"
              ></el-button>
            </el-tooltip>
            <el-tooltip v-if="activeTab === 'finished'" content="删除" placement="top">
              <el-button
                v-hasPermi="['staff:staffProfileList:remove']"
                link
                type="primary"
                icon="Delete"
                @click="handleDelete(scope.row)"
              ></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
    <!-- 添加或修改教工信息管理对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="staffProfileListFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="照片" prop="picture">
          <image-upload v-model="form.picture" />
        </el-form-item>
        <el-form-item label="教工号" prop="staffNumber">
          <el-input v-model="form.staffNumber" placeholder="请输入教工号" />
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

<script setup name="StaffProfileList" lang="ts">
import {
  listStaffProfileList,
  getStaffProfileList,
  delStaffProfileList,
  addStaffProfileList,
  updateStaffProfileList
} from '@/api/staff/staffProfileList';
import { StaffProfileListVO, StaffProfileListQuery, StaffProfileListForm } from '@/api/staff/staffProfileList/types';
import { pageByTaskWait } from '@/api/workflow/task';
import { getStaffProfileFlowByIds, getTaskIdByBusinessId } from '@/api/workflow/staffProfileFlow';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const staffProfileListList = ref<StaffProfileListVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const activeTab = ref('approving'); // 默认选中“审批中”

const queryFormRef = ref<ElFormInstance>();
const staffProfileListFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: StaffProfileListForm = {
  name: undefined,
  sex: undefined,
  region: undefined,
  birthDay: undefined,
  nationality: undefined,
  nativePlace: undefined,
  phone: undefined,
  email: undefined,
  department: undefined,
  maritalStatus: undefined,
  contactAddress: undefined,
  insider: undefined,
  picture: undefined,
  status: undefined,
  staffNumber: undefined
};
const data = reactive<PageData<StaffProfileListForm, StaffProfileListQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    name: undefined,
    phone: undefined,
    email: undefined,
    department: undefined,
    status: undefined,
    staffNumber: undefined,
    flowCode: undefined,
    params: {}
  },
  rules: {
    name: [{ required: true, message: '申请人名称不能为空', trigger: 'blur' }],
    sex: [{ required: true, message: '性别不能为空', trigger: 'blur' }],
    region: [{ required: true, message: '国籍/地区不能为空', trigger: 'blur' }],
    birthDay: [{ required: true, message: '出生日期不能为空', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询教工信息管理列表 */
const getList = async () => {
  loading.value = true;
  // const res = await listStaffProfileList(queryParams.value);
  // staffProfileListList.value = res.rows;
  // total.value = res.total;
  queryParams.value.flowCode = 'staffProfile';
  //调用ruoyi框架提供的pageByTaskWait方法，找到当前用户有权审核且流程编码为staffProfile的工作流
  const res = await pageByTaskWait(queryParams.value);
  const ids = res.rows.map((item) => item.businessId);
  const res2 = await getStaffProfileFlowByIds(ids);
  staffProfileListList.value = res2.rows;
  total.value = res2.total;
  loading.value = false;
};

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  staffProfileListFormRef.value?.resetFields();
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

/** 多选框选中数据 */
const handleSelectionChange = (selection: StaffProfileListVO[]) => {
  ids.value = selection.map((item) => item.userId);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加教工信息管理';
};

const handleTabChange = async (tab: any) => {
  activeTab.value = tab.paneName;
  if (tab.paneName === 'approving') {
    loading.value = true;
    //查询流程编码为staffProfile的工作流
    queryParams.value.flowCode = 'staffProfile';
    try {
      //调用ruoyi框架提供的pageByTaskWait方法，找到当前用户有权审核且流程编码为staffProfile的工作流
      const res = await pageByTaskWait(queryParams.value);
      const ids = res.rows.map((item) => item.businessId);
      const res2 = await getStaffProfileFlowByIds(ids);
      staffProfileListList.value = res2.rows;
      total.value = res2.total;
    } catch (error) {
      console.error('请求出错:', error);
    } finally {
      loading.value = false;
    }
  } else if (tab.paneName === 'finished') {
    console.log('finished');
    loading.value = true;

    try {
      queryParams.value.pageNum = 1;
      const res = await listStaffProfileList(queryParams.value);

      staffProfileListList.value = res.rows;
      total.value = res.total;
    } finally {
      loading.value = false;
    }
  }
};

/** 修改按钮操作 */
const handleUpdate = async (row?: StaffProfileListVO) => {
  reset();
  const _userId = row?.userId || ids.value[0];
  const res = await getStaffProfileList(_userId);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改教工信息管理';
};

/** 提交按钮 */
const submitForm = () => {
  staffProfileListFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.userId) {
        await updateStaffProfileList(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addStaffProfileList(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: StaffProfileListVO) => {
  const _userIds = row?.userId || ids.value;
  await proxy?.$modal.confirm('是否确认删除教工信息管理编号为"' + _userIds + '"的数据项？').finally(() => (loading.value = false));
  await delStaffProfileList(_userIds);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 查看详情按钮操作 */
const handleView = async (row?: StaffProfileListVO) => {
  const _userIds = row?.userId || ids.value;
  console.log(row);
  if (activeTab.value === 'finished') {
    proxy.$router.push({
      path: '/staff/staffProfile',
      query: {
        userId: _userIds
      }
    });
  } else if (activeTab.value === 'approving') {
    console.log('approving');
    const res = await getTaskIdByBusinessId(row.id);
    console.log('res', res);
    proxy.$router.push({
      path: '/staff/review/index',
      query: {
        id: row.id,
        type: 'approval',
        taskId: res.msg
      }
    });
  }
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'staff/staffProfile/export',
    {
      ...queryParams.value
    },
    `staffProfileList_${new Date().getTime()}.xlsx`
  );
};

onMounted(() => {
  getList();
});
</script>
