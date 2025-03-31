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
      <el-table v-loading="loading" :data="assessList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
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
            <el-tooltip content="填写" placement="top">
              <el-button
                v-hasPermi="['assess:manage:remove']"
                link
                type="primary"
                icon="document-checked"
                @click="handleSyncAssessment(scope.row)"
              ></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
  </div>
</template>

<script setup name="Manage" lang="ts">
import { listManage, getManage, delManage, addManage, updateManage, issueAssessManage } from '@/api/assess/manage';
import { ManageVO, ManageQuery, ManageForm, assessDetailVO } from '@/api/assess/manage/types';
import router from '@/router';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { assess_type } = toRefs<any>(proxy?.useDict('assess_type'));
const { assess_state } = toRefs<any>(proxy?.useDict('assess_state'));

const assessList = ref<ManageVO[]>([]);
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

const assessIds = ref<string | number | (string | number)[]>([]);

const issueDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: ManageForm = {
  id: undefined,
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
  assessList.value = res.rows;
  total.value = true;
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

//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};

const handleSyncAssessment = async (row: ManageVO) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/assess/fillOut/index`,
    query: {
      id: row.id,
      type: 'view'
    }
  });
};

// /** 查看按钮操作 */
// const handleView = (row?: ManageVO) => {
//   proxy.$tab.closePage(proxy.$route);
//   proxy.$router.push({
//     path: `/assess/users/index`,
//     query: {
//       id: row.id,
//       type: 'view'
//     }
//   });
// };

// /** 查看按钮操作 */
// const handleView = (row?: ManageVO) => {
//   proxy.$tab.closePage(proxy.$route);
//   proxy.$router.push({
//     path: `/assess/users/index`,
//     query: {
//       id: row.id,
//       type: 'view'
//     }
//   });
// };

onMounted(() => {
  getList();
});
</script>
