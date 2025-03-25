<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="受聘职称" prop="assessType">
              <el-select v-model="queryParams.assessType" placeholder="请选择受聘职称" clearable>
                <el-option v-for="dict in assess_type" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
              <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
            <el-button style="float: right" @click="goBack()">返回</el-button>
          </el-form>
        </el-card>
      </div>
    </transition>

    <el-card shadow="never">
      <el-table v-loading="loading" :data="assessDetailList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="true" label="单位" align="center" prop="organization" />
        <el-table-column label="教工编号" align="center" prop="staffId" />
        <el-table-column label="姓名" align="center" prop="name" />
        <el-table-column label="性别" align="center" prop="gender">
          <template #default="scope">
            <dict-tag :options="sys_user_sex" :value="scope.row.gender" />
          </template>
        </el-table-column>
        <el-table-column label="受聘职称" align="center" prop="teachingPosition" />
        <el-table-column label="考核状态" align="center" prop="assessStatus">
          <template #default="scope">
            <dict-tag :options="assess_state" :value="scope.row.assessStatus" />
          </template>
          <!--          <template #default="scope">-->
          <!--            <el-tag :type="'info'">-->
          <!--              {{ scope.row.assessState }}-->
          <!--            </el-tag>-->
          <!--          </template>-->
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="查看" placement="top">
              <el-button v-hasPermi="['assess:manage:remove']" link type="primary" icon="View" @click="handleSyncAssessment(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="审核" placement="top">
              <el-button v-hasPermi="['assess:manage:remove']" link type="primary" icon="Document" @click="handleView(scope.row)"></el-button>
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
import { getAssessUser } from '@/api/assess/detail';
import { useRoute } from 'vue-router';
import { AssessUserVO } from '@/api/assess/detail/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { sys_user_sex } = toRefs<any>(proxy?.useDict('sys_user_sex'));
const { assess_state } = toRefs<any>(proxy?.useDict('assess_state'));

const assessDetailList = ref<AssessUserVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const router = useRoute();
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

const deadData = ref<assessDetailVO[]>([
  {
    organization: '厦门大学附属成功医院',
    staffId: 2124124,
    name: '疯狂的狮子Li',
    gender: '男',
    jobTitle: '教授',
    assessState: '未填写'
  },
  {
    organization: '厦门大学附属成功医院',
    staffId: 2122134,
    name: '本部门及以下 密码666666',
    gender: '男',
    jobTitle: '教授',
    assessState: '未填写'
  },
  {
    organization: '厦门大学附属成功医院',
    staffId: 2124124,
    name: '仅本人 密码666666',
    gender: '女',
    jobTitle: '教授',
    assessState: '未填写'
  }
]);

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

//获取该考核下的所有用户信息
const getList = async () => {
  loading.value = true;
  const res = await getAssessUser(router.query.id, queryParams);
  console.log(res.rows);
  assessDetailList.value = res.rows;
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
const handleSelectionChange = (selection: AssessUserVO[]) => {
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

onMounted(() => {
  getList();
});
</script>
