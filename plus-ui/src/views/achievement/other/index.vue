<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="具体内容" prop="jobContent">
              <el-input v-model="queryParams.jobContent" placeholder="请输入具体内容" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="工作类型" prop="jobType">
              <el-select v-model="queryParams.jobType" placeholder="请选择工作类型" clearable @change="handleQuery">
                <el-option label="担任本科生导师" value="担任本科生导师"></el-option>
                <el-option label="担任教研室秘书" value="担任教研室秘书"></el-option>
                <el-option label="担任教学督导" value="担任教学督导"></el-option>
                <el-option label="担任学院各专业委员会委员" value="担任学院各专业委员会委员"></el-option>
                <el-option label="其他" value="其他"></el-option>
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
            <el-button v-hasPermi="['achievement:other:add']" type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:other:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              >修改</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:other:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              >删除</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:other:export']" type="warning" plain icon="refresh" @click="handleExport">更新</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="otherList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="true" label="序号" align="center" prop="id" />
        <el-table-column label="工作类型" align="center" prop="jobType" />
        <el-table-column label="具体内容" align="center" prop="jobContent" />
        <el-table-column label="起止时间" align="center" prop="jobTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.jobTime, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="履职情况" align="center" prop="jobContition" />
        <el-table-column label="折算学时" align="center" prop="jobHour" />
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
              <el-button v-hasPermi="['achievement:other:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button v-hasPermi="['achievement:other:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>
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
    <!-- 添加或修改其他教学工作对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="otherFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="具体内容" prop="jobContent">
          <el-input v-model="form.jobContent" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="工作类型" prop="jobType">
          <el-select v-model="form.jobType" placeholder="请选择工作类型">
            <el-option label="担任本科生导师" value="担任本科生导师"></el-option>
            <el-option label="担任教研室秘书" value="担任教研室秘书"></el-option>
            <el-option label="担任教学督导" value="担任教学督导"></el-option>
            <el-option label="担任学院各专业委员会委员" value="担任学院各专业委员会委员"></el-option>
            <el-option label="其他" value="其他"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="起止时间" prop="jobTime">
          <el-date-picker v-model="form.jobTime" clearable type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择起止时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="履职情况" prop="jobContition">
          <el-input v-model="form.jobContition" placeholder="请输入履职情况" />
        </el-form-item>
        <el-form-item label="折算学时" prop="jobHour">
          <el-input v-model="form.jobHour" placeholder="请输入折算学时" />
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

<script setup name="Other" lang="ts">
import { listOther, getOther, delOther, addOther, updateOther, auditPassOther, auditFailOther, submitOther } from '@/api/achievement/other';
import { OtherVO, OtherQuery, OtherForm } from '@/api/achievement/other/types';
import { State } from '@/enums/achievement/State';
import { listByIds } from '@/api/system/oss';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const otherList = ref<OtherVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const otherFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const auditIds = ref<string | number | (string | number)[]>([]);

const auditDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: OtherForm = {
  id: undefined,
  jobType: undefined,
  jobContent: undefined,
  jobTime: undefined,
  jobContition: undefined,
  jobHour: undefined,
  attachment: undefined,
  state: undefined
};
const data = reactive<PageData<OtherForm, OtherQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    jobType: undefined,
    jobContent: undefined,
    attachment: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '序号不能为空', trigger: 'blur' }],
    jobType: [{ required: true, message: '工作类型不能为空', trigger: 'change' }],
    jobContent: [{ required: true, message: '具体内容不能为空', trigger: 'blur' }],
    jobTime: [{ required: true, message: '起止时间不能为空', trigger: 'blur' }],
    jobContition: [{ required: true, message: '履职情况不能为空', trigger: 'blur' }],
    jobHour: [{ required: true, message: '折算学时不能为空', trigger: 'blur' }],
    attachment: [{ required: true, message: '附件不能为空', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询其他教学工作列表 */
const getList = async () => {
  loading.value = true;
  const res = await listOther(queryParams.value);
  otherList.value = res.rows;
  for (const row of otherList.value) {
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
  otherFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: OtherVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加其他教学工作';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: OtherVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getOther(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改其他教学工作';
};

/** 提交按钮 */
const submitForm = () => {
  otherFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateOther(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addOther(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: OtherVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除其他教学工作编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delOther(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'achievement/other/export',
    {
      ...queryParams.value
    },
    `other_${new Date().getTime()}.xlsx`
  );
};

/** 按钮操作(不可修改) */
const submitAchievement = async (row?: OtherVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认提交课堂教学编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await submitOther(_ids);
  proxy?.$modal.msgSuccess('提交成功');
  await getList();
};

/** 审核按钮操作 */
const handleAudit = async (row?: OtherVO) => {
  const _ids = row?.id || ids.value;
  auditIds.value = _ids;
  auditDialog.visible = true;
  auditDialog.title = '审核课堂教学';
};

/** 审核不通过按钮操作 */
const auditFail = async (id: string | number | (string | number)[]) => {
  await auditFailOther(id);
  proxy?.$modal.msgSuccess('审核成功');
  await getList();
  auditDialog.visible = false;
};

/** 审核通过按钮操作 */
const auditPass = async (id: string | number | (string | number)[]) => {
  await auditPassOther(id);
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
      return 'info'; // 启用
    case State.AUDITING:
      return 'primary';
    case State.SUSPEND:
      return 'danger';
    case State.AUDITED:
      return 'success'; // 默认
  }
};

/** 下载按钮操作 */
const handleDownload = (row: OtherVO) => {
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
