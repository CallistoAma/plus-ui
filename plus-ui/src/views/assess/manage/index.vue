<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="考核类型" prop="assessType">
              <el-select v-model="queryParams.assessType" placeholder="请选择考核类型" clearable>
                <el-option v-for="dict in assess_type" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
            <el-form-item label="开始日期" prop="startDate">
              <el-date-picker v-model="queryParams.startDate" clearable type="date" value-format="YYYY-MM-DD" placeholder="请选择开始日期" />
            </el-form-item>
            <el-form-item label="截止日期" prop="endDate">
              <el-date-picker v-model="queryParams.endDate" clearable type="date" value-format="YYYY-MM-DD" placeholder="请选择截止日期" />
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
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button v-hasPermi="['assess:manage:add']" type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['assess:manage:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              >修改</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['assess:manage:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              >删除</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['assess:manage:export']" type="warning" plain icon="Download" @click="handleExport">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="manageList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="40" align="center" />
        <el-table-column label="考核名称" align="center" prop="assessName" />
        <el-table-column label="考核描述" min-width="250" align="left" prop="assessDescription">
          <template #default="{ row }">
            <div style="white-space: pre-line">
              {{ row.assessDescription }}
            </div>
          </template>
        </el-table-column>
        <el-table-column label="考核类型" align="center" prop="assessType">
          <template #default="scope">
            <dict-tag :options="assess_type" :value="scope.row.assessType" />
          </template>
        </el-table-column>
        <el-table-column label="开始日期" align="center" prop="startDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.startDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="截止日期" align="center" prop="endDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.endDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="考核状态" align="center" prop="assessType">
          <template #default="scope">
            <dict-tag :options="assess_state" :value="scope.row.assessState" />
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="发布" placement="top">
              <el-button v-hasPermi="['assess:manage:issue']" link type="primary" icon="Upload" @click="handleIssue(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="修改" placement="top">
              <el-button v-hasPermi="['assess:manage:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button v-hasPermi="['assess:manage:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="查看" placement="top">
              <el-button v-hasPermi="['assess:manage:remove']" link type="primary" icon="View" @click="handleView(scope.row)"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
    <!-- 添加或修改考核对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="manageFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="考核名称" prop="assessName">
          <el-input v-model="form.assessName" placeholder="请输入考核名称" />
        </el-form-item>
        <el-form-item label="考核描述" prop="assessDescription">
          <el-input v-model="form.assessDescription" type="textarea" placeholder="请输入考核名称" />
        </el-form-item>
        <el-form-item label="考核类型" prop="assessType">
          <el-select v-model="form.assessType" placeholder="请选择考核类型">
            <el-option v-for="dict in assess_type" :key="dict.value" :label="dict.label" :value="parseInt(dict.value)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="开始日期" prop="startDate">
          <el-date-picker v-model="form.startDate" clearable type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择开始日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="截止日期" prop="endDate">
          <el-date-picker v-model="form.endDate" clearable type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择截止日期">
          </el-date-picker>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 发布考核对话框 -->
    <el-dialog v-model="issueDialog.visible" :title="issueDialog.title" width="1000px" append-to-body>
      <el-form class="dialog-form">
        <!-- 顶部标题 -->
        <div class="dialog-header">请选择你要发布的对象</div>
        <!-- 选项列表，垂直排列 -->
        <el-form-item class="options-container" prop="userId">
          <el-checkbox-group v-model="selectedOptions" @change="handleCheckedChange">
            <el-checkbox v-for="user in userOptions" :key="user.userId" :label="user.nickName" :value="user" class="option-item">
              {{ user.nickName }}
            </el-checkbox>
          </el-checkbox-group>
        </el-form-item>

        <!-- 全选按钮 -->
        <el-form-item class="check-all">
          <el-checkbox v-model="checkAll" @change="handleCheckAllChange">全选</el-checkbox>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="issueDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="issueAssess(assessIds, selectedUserIds)">确认</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Manage" lang="ts">
import { listManage, getManage, delManage, addManage, updateManage, issueAssessManage } from '@/api/assess/manage';
import { ManageVO, ManageQuery, ManageForm } from '@/api/assess/manage/types';
import { UserVO } from '@/api/system/user/types';
import api from '@/api/system/user';
import { getAssessUser } from '@/api/assess/detail';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { assess_type } = toRefs<any>(proxy?.useDict('assess_type'));
const { assess_state } = toRefs<any>(proxy?.useDict('assess_state'));

const manageList = ref<ManageVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const manageFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const checkAll = ref(false);
const selectedOptions = ref<UserVO[]>([]);
const selectedUserIds = computed(() => selectedOptions.value.map((user) => user.userId));
const userOptions = ref<UserVO[]>([]);

const assessIds = ref<string | number | (string | number)[]>([]);

const issueDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: ManageForm = {
  id: undefined,
  assessName: undefined,
  assessDescription: undefined,
  assessType: undefined,
  startDate: undefined,
  endDate: undefined
};
const data = reactive<PageData<ManageForm, ManageQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    assessType: undefined,
    startDate: undefined,
    endDate: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '序号不能为空', trigger: 'blur' }],
    assessName: [{ required: true, message: '考核名称不能为空', trigger: 'blur' }],
    assessDescription: [{ required: true, message: '考核描述不能为空', trigger: 'blur' }],
    assessType: [{ required: true, message: '考核类型不能为空', trigger: 'change' }],
    startDate: [{ required: true, message: '开始日期不能为空', trigger: 'blur' }],
    endDate: [{ required: true, message: '截止日期不能为空', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询考核列表 */
const getList = async () => {
  loading.value = true;
  const res = await listManage(queryParams.value);
  manageList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
  issueDialog.visible = false;
};

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  manageFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: ManageVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

//全选操作
const handleCheckAllChange = (val) => {
  selectedOptions.value = val ? userOptions.value.map((user) => user.userId) : [];
};

//全选监视
const handleCheckedChange = () => {
  checkAll.value = selectedOptions.value.length === userOptions.value.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加考核';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: ManageVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getManage(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改考核';
};

/** 发布考核按钮操作 */
const handleIssue = async (row?: ManageVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getManage(_id);
  Object.assign(form.value, res.data);
  getUserSelect();
  assessIds.value = _id;
  issueDialog.visible = true;
  issueDialog.title = '发布考核';
};

const issueAssess = async (assessId: string | number, userIds: string | number | (string | number)[]) => {
  await issueAssessManage(assessId, userIds);
  proxy?.$modal.msgSuccess('操作成功');
  await getList();
  issueDialog.visible = false;
};

/** 提交按钮 */
const submitForm = () => {
  manageFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateManage(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addManage(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 查看按钮操作 */
const handleView = (row?: ManageVO) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/assess/users/index`,
    query: {
      id: row.id,
      type: 'view'
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: ManageVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除该考核').finally(() => (loading.value = false));
  await delManage(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

//获取用户列表
const getUserSelect = async () => {
  const res = await api.listUser();
  userOptions.value = res.rows;
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'assess/manage/export',
    {
      ...queryParams.value
    },
    `manage_${new Date().getTime()}.xlsx`
  );
};

onMounted(() => {
  getList();
});
</script>

<style>
.dialog-form {
  display: flex;
  flex-direction: column;
  height: 100%;
}

/* 标题样式 */
.dialog-header {
  font-size: 16px;
  font-weight: bold;
  text-align: start;
  margin-bottom: 10px;
}

/* 全选按钮 */
.check-all {
  text-align: center;
  border-bottom: 1px solid #e0e0e0;
  padding: 10px 0;
}

/* 选项区域：加深背景色 */
.options-container {
  flex: 1;
  overflow-y: auto;
  padding: 10px;
  background-color: #f5f5f5; /* 浅灰色背景 */
  border-radius: 5px; /* 圆角 */
}

/* 选项样式 */
.option-item {
  display: flex;
  align-items: center;
  padding: 10px;
  margin: 5px 0;
  border-radius: 5px;
  transition: background 0.3s;
}

/* 选项 hover 效果 */
.option-item:hover {
  background-color: #e0e0e0;
}
</style>
