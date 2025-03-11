<template>
  <div class="p-2">
<!--    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">-->
<!--      <div v-show="showSearch" class="mb-[10px]">-->
<!--        <el-card shadow="hover">-->
<!--          <el-form ref="queryFormRef" :model="queryParams" :inline="true">-->
<!--            <el-form-item>-->
<!--              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>-->
<!--              <el-button icon="Refresh" @click="resetQuery">重置</el-button>-->
<!--            </el-form-item>-->
<!--          </el-form>-->
<!--        </el-card>-->
<!--      </div>-->
<!--    </transition>-->

    <el-card shadow="never">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['todolist:recruitType:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['todolist:recruitType:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['todolist:recruitType:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['todolist:recruitType:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="recruitTypeList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
<!--        <el-table-column label="序号" align="center" prop="id" v-if="true" />-->
        <el-table-column label="聘任类别" align="center" prop="recruitType" />
        <el-table-column label="未处理数量" align="center" prop="pendingCount" />
        <el-table-column label="更新时间" align="center" prop="updateTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['todolist:recruitType:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['todolist:recruitType:remove']"></el-button>
            </el-tooltip>
            <el-tooltip content="查看详情" placement="top">
              <el-button link type="primary" icon="view" @click="handleDetail(scope.row)" v-hasPermi="['todolist:recruitType:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改聘任类型对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="recruitTypeFormRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="聘任类别" prop="recruitType">
          <el-input v-model="form.recruitType" placeholder="聘任类别" />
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

<script setup name="RecruitType" lang="ts">
import { listRecruitType, getRecruitType, delRecruitType, addRecruitType, updateRecruitType } from '@/api/todolist/recruitType';
import { RecruitTypeVO, RecruitTypeQuery, RecruitTypeForm } from '@/api/todolist/recruitType/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const recruitTypeList = ref<RecruitTypeVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const recruitTypeFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: RecruitTypeForm = {
  id: undefined,
  recruitType: undefined,
  pendingCount: undefined,
}
const data = reactive<PageData<RecruitTypeForm, RecruitTypeQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键不能为空", trigger: "blur" }
    ],
    recruitType: [
      { required: true, message: "聘任类别不能为空", trigger: "change" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询聘任类型列表 */
const getList = async () => {
  loading.value = true;
  const res = await listRecruitType(queryParams.value);
  recruitTypeList.value = res.rows;
  total.value = res.total;
  loading.value = false;
}

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
}

/** 表单重置 */
const reset = () => {
  form.value = {...initFormData};
  recruitTypeFormRef.value?.resetFields();
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
}

/** 多选框选中数据 */
const handleSelectionChange = (selection: RecruitTypeVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加聘任类型";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: RecruitTypeVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getRecruitType(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改聘任类型";
}

/** 提交按钮 */
const submitForm = () => {
  recruitTypeFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      form.value.pendingCount = 0;
      form.value.createTime = new Date().getTime();
      buttonLoading.value = true;
      if (form.value.id) {
        await updateRecruitType(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addRecruitType(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: RecruitTypeVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除聘任类型编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delRecruitType(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 跳转招聘列表 */
const handleDetail = async (row?: RecruitTypeVO) => {
  // 关闭当前页面
  proxy.$tab.closePage(proxy.$route);

  // 根据 recruitType 跳转到不同的页面
  let path = '';
  switch (row?.recruitType) {
    case '教授':
      path = '/todolist/professorRecruit';
      break;
    case '副教授':
      path = '/todolist/viceProfessorRecruit';
      break;
    case '助理教授':
      path = '/todolist/assistantProfessorRecruit';
      break;
    default:
      // 如果 recruitType 不匹配任何条件，可以跳转到默认页面或提示错误
      proxy?.$modal.msgError('未知的聘任类型');
      return;
  }

  // 跳转到目标页面
  proxy.$router.push({
    path: path,
  });
};


/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('todolist/recruitType/export', {
    ...queryParams.value
  }, `recruitType_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
