<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave"> </transition>

    <el-card shadow="hover">
      <el-row :gutter="10" class="mb8">
        <!--        <el-col :span="1.5">-->
        <!--          <el-button v-hasPermi="['system:tenant:add']" type="primary" plain icon="Plus" @click="handleAdd">选择</el-button>-->
        <!--        </el-col>-->
        <!--          <el-col :span="1.5" >-->
        <!--            <el-button v-hasPermi="['system:tenant:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"-->
        <!--            >选择</el-button-->
        <!--            >-->
        <!--          </el-col>-->
        <!--        <el-col :span="1.5">-->
        <!--          <el-button v-hasPermi="['system:tenant:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()">-->
        <!--            删除-->
        <!--          </el-button>-->
        <!--        </el-col>-->
        <!--          <el-col :span="1.5">-->
        <!--            <el-button v-hasPermi="['system:tenant:export']" type="warning" plain icon="Download" @click="handleExport">导出</el-button>-->
        <!--          </el-col>-->
        <!--          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>-->
      </el-row>

      <el-table v-loading="loading" :data="standardListids" @selection-change="handleSelectionChange" :disabled="true">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="类型" align="center" prop="type" />
        <el-table-column label="标准号" align="center" prop="code" />
        <el-table-column label="标准名" align="center" prop="name" />
        <el-table-column label="起草人" align="center" prop="draftsman" />
        <el-table-column label="起草单位" align="center" width="300" prop="organization" />
        <el-table-column label="发布日期" align="center" width="400" prop="publishDate" />

        <!--        <el-table-column width="150" label="操作" align="center" fixed="right" class-name="small-padding fixed-width">-->
        <!--          <template #default="scope">-->
        <!--            <el-tooltip content="修改" placement="top">-->
        <!--              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>-->
        <!--            </el-tooltip>-->
        <!--            <el-tooltip content="查看投递情况" placement="top">-->
        <!--              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Refresh" @click="handleSyncStandard(scope.row)"> </el-button>-->
        <!--            </el-tooltip>-->
        <!--            <el-tooltip content="删除" placement="top">-->
        <!--              <el-button v-hasPermi="['system:tenant:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>-->
        <!--            </el-tooltip>-->
        <!--          </template>-->
        <!--        </el-table-column>-->
      </el-table>
      <!--      <pagination v-show="total2 > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total2" />-->
    </el-card>

    <!-- 添加或修改岗位对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1000px" append-to-body>
      <el-table v-loading="loading" :data="standardList" @selection-change="handleStandardSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="类型" align="center" prop="type" />
        <el-table-column label="标准号" align="center" prop="code" />
        <el-table-column label="标准名" align="center" prop="name" />
        <el-table-column label="起草人" align="center" prop="draftsman" />
        <el-table-column label="起草单位" align="center" width="300" prop="organization" />
        <el-table-column label="发布日期" align="center" width="400" prop="publishDate" />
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
import router from '@/router';
import { ref } from 'vue';
import { StandardForm, StandardQuery, StandardVO } from '@/api/achievement/standard/types';
import { getStandardDatas, listStandard } from '@/api/achievement/standard';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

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
const standardList = ref<StandardVO[]>([]);
const standardListids = ref<StandardVO[]>([]);

const props = defineProps({
  applyData: {
    type: Object,
    required: false
  }
});

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: StandardForm = {
  standardDate: undefined,
  category: undefined,
  claimState: undefined,
  completionUnit: undefined,
  file: undefined,
  id: undefined,
  level: undefined,
  organization: undefined,
  primaryContributors: undefined,
  primaryContributorsJson: undefined,
  projectCode: undefined,
  projectName: undefined,
  recommendOrganization: undefined,
  type: undefined
};
// 定义本地数据源映射
const positionMap = {
  1: '教授',
  2: '副教授'
};
const data = reactive<PageData<StandardForm, StandardQuery>>({
  form: { ...initFormData },
  rules: {
    standardId: [{ required: false, true: '', trigger: 'blur' }],
    unitName: [{ required: true, message: '', trigger: 'blur' }],
    jobCategory: [{ required: true, message: '', trigger: 'blur' }],
    jobName: [{ required: true, message: '', trigger: 'blur' }],
    discipline: [
      { required: true, message: '', trigger: 'blur' },
      { min: 0, max: 20, message: '', trigger: 'blur' }
    ]
  }
});

const queryParams = ref<StandardQuery>({
  standardDate: '',
  level: '',
  type: '',
  projectName: '',
  primaryContributors: '',
  recommendOrganization: '',
  pageSize: 10,
  pageNum: 1,
  claimState: undefined
});

const { form, rules } = toRefs(data);

const handleStandardSelectionChange = (selection: StandardVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const handleConfirmSelect = async (row?: StandardVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  // await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  await getStandardDatas(_ids);
  proxy?.$modal.msgSuccess('添加成功');
  dialog.visible = false;
  await getListByids();
};
/** 查询租户列表 */
const getList = async () => {
  loading.value = true;
  const res = await listStandard(queryParams.value);
  standardList.value = res.data.records;
  total.value = res.data.total;
  loading.value = false;
};
const getAllList = async (row?: StandardVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  loading.value = true;
  const res = await getStandardDatas(_ids);
  // standardListids.value = res.data.records;
  // total.value = res.data.total;
  loading.value = false;
};

const getListByids = async (row?: StandardVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  loading.value = true;
  const res = await getStandardDatas(_ids);
  standardListids.value = res.data;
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
const handleSelectionChange = (selection: StandardVO[]) => {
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
const handleDelete = async (row?: StandardVO) => {
  // 处理从表格中删除
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除岗位id为"' + _ids + '"的数据项？');
  // loading.value = true;
  // await delStandard(_ids).finally(() => (loading.value = false));
  ids.value = ids.value.filter((id) => id !== _ids);
  await getListByids();
  proxy?.$modal.msgSuccess('删除成功');
};

onMounted(() => {
  console.log('tab4' + props.applyData.standardPoList);
  if (props.applyData && props.applyData.standardPoList) {
    standardListids.value = props.applyData.standardPoList;
    total.value = props.applyData.standardPoList.length;
    console.info(standardList.value);
    loading.value = false;
  } else {
    getList();
  }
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
