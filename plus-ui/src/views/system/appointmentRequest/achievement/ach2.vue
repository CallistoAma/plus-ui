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
          <!--          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>-->
        </el-row>
      </template>

      <el-table v-loading="loading" :data="guidelineListids" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="指南论文名称" align="center" prop="name" />
        <el-table-column label="期刊" align="center" prop="periodical" />
        <el-table-column label="署名作者" align="center" prop="namedAuthor" />
        <el-table-column label="一级学会" align="center" prop="primarySocietyr" />
        <el-table-column label="发表年份" align="center" width="300" prop="year" />
<!--        <el-table-column label="所有完成人" align="center" width="400" prop="primaryContributors" />-->

        <!--        <el-table-column width="150" label="操作" align="center" fixed="right" class-name="small-padding fixed-width">-->
        <!--          <template #default="scope">-->
        <!--            <el-tooltip content="修改" placement="top">-->
        <!--              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>-->
        <!--            </el-tooltip>-->
        <!--            <el-tooltip content="查看投递情况" placement="top">-->
        <!--              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Refresh" @click="handleSyncGuideline(scope.row)"> </el-button>-->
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
      <el-table ref="tableRef" v-loading="loading" :data="guidelineList" @selection-change="handleGuidelineSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="指南论文名称" align="center" prop="name" />
        <el-table-column label="期刊" align="center" prop="periodical" />
        <el-table-column label="署名作者" align="center" prop="namedAuthor" />
        <el-table-column label="一级学会" align="center" prop="primarySocietyr" />
        <el-table-column label="发表年份" align="center" width="300" prop="year" />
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
import { GuidelineForm, GuidelineQuery, GuidelineVO } from '@/api/achievement/guideline/types';
import { getGuidelineDatas, listGuideline } from '@/api/achievement/guideline';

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
const guidelineList = ref<GuidelineVO[]>([]);
const guidelineListids = ref<GuidelineVO[]>([]);

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: GuidelineForm = {
  author: '',
  authorJson: '',
  claimState: undefined,
  file: undefined,
  name: '',
  namedAuthor: '',
  organization: '',
  periodical: '',
  primarySocietyr: '',
  replacedName: '',
  replacedYear: '',
  researchGroup: '',
  secondarySociety: '',
  type: '',
  url: '',
  year: '',
  id: 0
};
// 定义本地数据源映射
const positionMap = {
  1: '教授',
  2: '副教授'
};
const data = reactive<PageData<GuidelineForm, GuidelineQuery>>({
  form: { ...initFormData },
  rules: {
    guidelineId: [{ required: false, true: '', trigger: 'blur' }],
    unitName: [{ required: true, message: '', trigger: 'blur' }],
    jobCategory: [{ required: true, message: '', trigger: 'blur' }],
    jobName: [{ required: true, message: '', trigger: 'blur' }],
    discipline: [
      { required: true, message: '', trigger: 'blur' },
      { min: 0, max: 20, message: '', trigger: 'blur' }
    ]
  }
});

const queryParams = ref<GuidelineQuery>({
  author: '',
  claimState: undefined,
  name: '',
  namedAuthor: '',
  organization: '',
  pageNum: 1,
  pageSize: 10,
  periodical: '',
  type: '',
  year: ''
});

const { form, rules } = toRefs(data);
const tableRef = ref(null);
const handleGuidelineSelectionChange = (selection: GuidelineVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const handleConfirmSelect = async (row?: GuidelineVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  // await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  await getGuidelineDatas(_ids);
  proxy?.$modal.msgSuccess('添加成功');
  dialog.visible = false;
  await getListByids();
};
/** 查询租户列表 */
const getList = async () => {
  loading.value = true;
  const res = await listGuideline(queryParams.value);
  guidelineList.value = res.data.records;
  total.value = res.data.total;
  loading.value = false;
};
const getAllList = async (row?: GuidelineVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  loading.value = true;
  const res = await getGuidelineDatas(_ids);
  // guidelineListids.value = res.data.records;
  // total.value = res.data.total;
  loading.value = false;
};

const getListByids = async (row?: GuidelineVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  loading.value = true;
  // const res = await getGuidelineDatas(_ids);
  // guidelineListids.value = res.data;
  // // total2.value = res.data.total;
  // loading.value = false;
  // 过滤出匹配 ID 的数据
  const itemsToAdd = guidelineList.value.filter((item) => _ids.includes(item.id));

  itemsToAdd.forEach((item) => {
    if (!guidelineListids.value.some((existing) => existing.id === item.id)) {
      guidelineListids.value.push(item);
    }
  });
  sendDataToParent(_ids);
  loading.value = false;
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
const handleSelectionChange = (selection: GuidelineVO[]) => {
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
const handleDelete = async (row?: GuidelineVO) => {
  // 处理从表格中删除
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除岗位id为"' + _ids + '"的数据项？');
  // loading.value = true;
  // await delGuideline(_ids).finally(() => (loading.value = false));
  if (Array.isArray(_ids)) {
    guidelineListids.value = guidelineListids.value.filter((item) => !_ids.includes(item.id));
  } else {
    guidelineListids.value = guidelineListids.value.filter((item) => item.id !== _ids);
  }
  ids.value = ids.value.filter((id) => id !== _ids);
  sendDataToParent(_ids);
  clearSelectedRowsByIds(_ids);
};
const clearSelectedRowsByIds = (ids) => {
  if (tableRef.value) {
    ids.forEach((id) => {
      const row = guidelineListids.value.find((item) => item.id === id);
      if (row) {
        tableRef.value.toggleRowSelection(row, false);
      }
    });
  }
};

onMounted(() => {
  getList();
});

const emits = defineEmits(['sendData']);

// 触发自定义事件并传递数据
const sendDataToParent = (_ids: (string | number)[]) => {
  const data = {
    index: 2,
    ids: _ids
  };
  console.log('发送子组件的数据:', data);
  emits('sendData', data);
};
</script>
