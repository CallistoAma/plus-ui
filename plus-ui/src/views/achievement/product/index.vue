<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="成果内容" prop="productContent">
              <el-input v-model="queryParams.productContent" placeholder="请输入成果内容" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="成果类型" prop="productType">
              <el-select v-model="queryParams.productType" placeholder="请选择成果类型" clearable @change="handleQuery">
                <el-option label="项目类" value="项目类"></el-option>
                <el-option label="课程类" value="课程类"></el-option>
                <el-option label="论文类" value="论文类"></el-option>
                <el-option label="教材类" value="教材类"></el-option>
                <el-option label="获奖类" value="获奖类"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="认定等级" prop="productLevel">
              <el-select v-model="queryParams.productLevel" placeholder="请选择成果类型" clearable @change="handleQuery">
                <el-option label="A" value="A"></el-option>
                <el-option label="B" value="B"></el-option>
                <el-option label="C" value="C"></el-option>
                <el-option label="D" value="D"></el-option>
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
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:product:add']" type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:product:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              >修改</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:product:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              >删除</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:product:export']" type="warning" plain icon="refresh" @click="handleExport">更新</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="true" label="序号" align="center" prop="id" />
        <el-table-column label="成果内容" align="center" prop="productContent" />
        <el-table-column label="成果类型" align="center" prop="productType" />
        <el-table-column label="具体描述" align="center" prop="productDecription" />
        <el-table-column label="获得时间" align="center" prop="productTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.productTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="认定等级" align="center" prop="productLevel" />
        <el-table-column label="附件" align="center" prop="attachment">
          <template #default="scope">
            <el-tooltip content="下载" placement="top">
              <el-button link type="primary" @click="handleDownload(scope.row)">
                {{ scope.row.fileName }}
              </el-button>
            </el-tooltip>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" prop="state" :formatter="stateFormatter">
          <template #default="{ row }">
            <el-tag :type="getTagType(row.state)">
              {{ stateFormatter(row.state) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="提交" placement="top">
              <el-button
                v-hasPermi="['achievement:curriculum:submit']"
                link
                type="primary"
                icon="Upload"
                @click="submitAchievement(scope.row)"
              ></el-button>
            </el-tooltip>
            <el-tooltip content="修改" placement="top">
              <el-button v-hasPermi="['achievement:product:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button v-hasPermi="['achievement:product:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="审核" placement="top">
              <el-button
                v-hasPermi="['achievement:curriculum:audit']"
                link
                type="primary"
                icon="DocumentChecked"
                @click="handleAudit(scope.row)"
              ></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
    <!-- 添加或修改教学成果对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="productFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="成果内容" prop="productContent">
          <el-input v-model="form.productContent" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="成果类型" prop="productType">
          <el-select v-model="form.productType" placeholder="请选择成果类型">
            <el-option label="项目类" value="项目类"></el-option>
            <el-option label="课程类" value="课程类"></el-option>
            <el-option label="论文类" value="论文类"></el-option>
            <el-option label="教材类" value="教材类"></el-option>
            <el-option label="获奖类" value="获奖类"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="具体描述" prop="productDecription">
          <el-input v-model="form.productDecription" placeholder="请输入具体描述" />
        </el-form-item>
        <el-form-item label="获得时间" prop="productTime">
          <el-date-picker v-model="form.productTime" clearable type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择获得时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="认定等级" prop="productLevel">
          <el-select v-model="form.productLevel" placeholder="请选择成果类型">
            <el-option label="A" value="A"></el-option>
            <el-option label="B" value="B"></el-option>
            <el-option label="C" value="C"></el-option>
            <el-option label="D" value="D"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="附件" prop="attachment">
          <file-upload v-model="form.attachment" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 审核课堂教学对话框 -->
    <el-dialog v-model="auditDialog.visible" :title="auditDialog.title" width="500px" append-to-body>
      <div style="text-align: center; font-size: 16px; margin-bottom: 20px">请确认是否通过审核</div>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="danger" @click="auditFail(auditIds)">不通过</el-button>
          <el-button :loading="buttonLoading" type="success" @click="auditPass(auditIds)">通过</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Product" lang="ts">
import {
  listProduct,
  getProduct,
  delProduct,
  addProduct,
  updateProduct,
  submitProduct,
  auditFailProduct,
  auditPassProduct
} from '@/api/achievement/product';
import { ProductVO, ProductQuery, ProductForm } from '@/api/achievement/product/types';
import { State } from '@/enums/achievement/State';
import { listByIds } from '@/api/system/oss';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const productList = ref<ProductVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const productFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const auditIds = ref<string | number | (string | number)[]>([]);

const auditDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: ProductForm = {
  id: undefined,
  productContent: undefined,
  productType: undefined,
  productDecription: undefined,
  productTime: undefined,
  productLevel: undefined,
  attachment: undefined,
  state: undefined
};
const data = reactive<PageData<ProductForm, ProductQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    productContent: undefined,
    productType: undefined,
    productLevel: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '序号不能为空', trigger: 'blur' }],
    productContent: [{ required: true, message: '成果内容不能为空', trigger: 'blur' }],
    productType: [{ required: true, message: '成果类型不能为空', trigger: 'change' }],
    productDecription: [{ required: true, message: '具体描述不能为空', trigger: 'blur' }],
    productTime: [{ required: true, message: '获得时间不能为空', trigger: 'blur' }],
    productLevel: [{ required: true, message: '认定等级不能为空', trigger: 'change' }],
    attachment: [{ required: true, message: '附件不能为空', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询教学成果列表 */
const getList = async () => {
  loading.value = true;
  const res = await listProduct(queryParams.value);
  productList.value = res.rows;
  for (const row of productList.value) {
    row.fileName = await getFileName(row.attachment);
  }
  total.value = res.total;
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
  productFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: ProductVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加教学成果';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: ProductVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getProduct(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改教学成果';
};

/** 提交按钮 */
const submitForm = () => {
  productFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateProduct(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addProduct(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: ProductVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除教学成果编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delProduct(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'achievement/product/export',
    {
      ...queryParams.value
    },
    `product_${new Date().getTime()}.xlsx`
  );
};

/** 按钮操作(不可修改) */
const submitAchievement = async (row?: ProductVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认提交课堂教学编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await submitProduct(_ids);
  proxy?.$modal.msgSuccess('提交成功');
  await getList();
};

/** 审核按钮操作 */
const handleAudit = async (row?: ProductVO) => {
  const _ids = row?.id || ids.value;
  auditIds.value = _ids;
  auditDialog.visible = true;
  auditDialog.title = '审核课堂教学';
};

/** 审核不通过按钮操作 */
const auditFail = async (id: string | number | (string | number)[]) => {
  await auditFailProduct(id);
  proxy?.$modal.msgSuccess('审核成功');
  await getList();
  auditDialog.visible = false;
};

/** 审核通过按钮操作 */
const auditPass = async (id: string | number | (string | number)[]) => {
  await auditPassProduct(id);
  proxy?.$modal.msgSuccess('审核成功');
  await getList();
  auditDialog.visible = false;
};

const stateFormatter = (cellValue: any) => {
  switch (cellValue) {
    case State.UNSUBMITTED:
      return '待提交';
    case State.AUDITING:
      return '审核中';
    case State.SUSPEND:
      return '不通过';
    case State.AUDITED:
      return '已审核';
  }
};

// 根据状态值返回对应的 tag 类型
const getTagType = (state: number) => {
  switch (state) {
    case State.UNSUBMITTED:
      return 'info'; // 未递交
    case State.AUDITING:
      return 'primary';
    case State.SUSPEND:
      return 'danger';
    case State.AUDITED:
      return 'success'; // 默认
  }
};

/** 下载按钮操作 */
const handleDownload = (row: ProductVO) => {
  proxy?.$download.oss(row.attachment);
};

/** 查询OSS对象名字 */
const getFileName = async (row: string | number) => {
  const response = await listByIds(row);
  console.log(response.data.at(0).originalName);
  return response.data.at(0).originalName;
};

onMounted(() => {
  getList();
});
</script>
