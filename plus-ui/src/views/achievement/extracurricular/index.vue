<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="工作内容" prop="jobContent">
              <el-input v-model="queryParams.jobContent" placeholder="请输入工作内容" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="工作类型" prop="jobType">
              <el-select v-model="queryParams.jobType" placeholder="请选择工作类型" clearable @change="handleQuery">
                <el-option label="指导本科生实习" value="指导本科生实习"></el-option>
                <el-option label="指导大学生创新创业训练计划项目" value="指导大学生创新创业训练计划项目"></el-option>
                <el-option label="指导本科生、专业硕士研究生毕业论文（或项目）" value="指导本科生、专业硕士研究生毕业论文（或项目）"></el-option>
                <el-option label="指导学生参加学业竞赛" value="指导学生参加学业竞赛"></el-option>
                <el-option label="开设讲座（实习讲座除外）" value="开设讲座（实习讲座除外）"></el-option>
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
            <el-button v-hasPermi="['achievement:extracurricular:add']" type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:extracurricular:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              >修改</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button
              v-hasPermi="['achievement:extracurricular:remove']"
              type="danger"
              plain
              icon="Delete"
              :disabled="multiple"
              @click="handleDelete()"
              >删除</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:extracurricular:export']" type="warning" plain icon="refresh" @click="handleExport">更新</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="extracurricularList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="true" label="序号" align="center" prop="id" />
        <el-table-column label="工作内容" align="center" prop="jobContent" />
        <el-table-column label="工作类型" align="center" prop="jobType" />
        <el-table-column label="指导学生专业、姓名及人数" align="center" prop="student" />
        <el-table-column label="周数、级别、项目数、场数" align="center" prop="jobMeasure" />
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
                v-hasPermi="['achievement:extracurricular:submit']"
                link
                type="primary"
                icon="Upload"
                @click="submitAchievement(scope.row)"
              ></el-button>
            </el-tooltip>
            <el-tooltip content="修改" placement="top">
              <el-button
                v-hasPermi="['achievement:extracurricular:edit']"
                link
                type="primary"
                icon="Edit"
                @click="handleUpdate(scope.row)"
              ></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button
                v-hasPermi="['achievement:extracurricular:remove']"
                link
                type="primary"
                icon="Delete"
                @click="handleDelete(scope.row)"
              ></el-button>
            </el-tooltip>
            <el-tooltip content="审核" placement="top">
              <el-button
                v-hasPermi="['achievement:extracurricular:audit']"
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
    <!-- 添加或修改课外教学对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="extracurricularFormRef" :model="form" :rules="rules" label-width="80px" class="custom-form">
        <el-form-item label="工作内容" prop="jobContent">
          <el-input v-model="form.jobContent" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="工作类型" prop="jobType">
          <el-select v-model="form.jobType" placeholder="请选择工作类型">
            <el-option label="指导本科生实习" value="指导本科生实习"></el-option>
            <el-option label="指导大学生创新创业训练计划项目" value="指导大学生创新创业训练计划项目"></el-option>
            <el-option label="指导本科生、专业硕士研究生毕业论文（或项目）" value="指导本科生、专业硕士研究生毕业论文（或项目）"></el-option>
            <el-option label="指导学生参加学业竞赛" value="指导学生参加学业竞赛"></el-option>
            <el-option label="开设讲座（实习讲座除外）" value="开设讲座（实习讲座除外）"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="指导学生" prop="student">
          <el-input v-model="form.student" placeholder="请输入指导学生专业、姓名及人数" />
        </el-form-item>
        <el-form-item label="数量/等级" prop="jobMeasure">
          <el-input v-model="form.jobMeasure" placeholder="请输入周数、级别、项目数、场数" />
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

<script setup name="Extracurricular" lang="ts">
import {
  listExtracurricular,
  getExtracurricular,
  delExtracurricular,
  addExtracurricular,
  updateExtracurricular,
  auditPassExtracurricular,
  auditFailExtracurricular,
  submitExtracurricular
} from '@/api/achievement/extracurricular';
import { ExtracurricularVO, ExtracurricularQuery, ExtracurricularForm } from '@/api/achievement/extracurricular/types';
import { State } from '@/enums/achievement/State';
import { listByIds } from '@/api/system/oss';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const extracurricularList = ref<ExtracurricularVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const auditIds = ref<string | number | (string | number)[]>([]);

const queryFormRef = ref<ElFormInstance>();
const extracurricularFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const auditDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: ExtracurricularForm = {
  id: undefined,
  jobContent: undefined,
  jobType: undefined,
  student: undefined,
  jobMeasure: undefined,
  jobHour: undefined,
  attachment: undefined,
  state: undefined
};
const data = reactive<PageData<ExtracurricularForm, ExtracurricularQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    jobContent: undefined,
    jobType: undefined,
    attachment: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '序号不能为空', trigger: 'blur' }],
    jobContent: [{ required: true, message: '工作内容不能为空', trigger: 'blur' }],
    jobType: [{ required: true, message: '工作类型不能为空', trigger: 'change' }],
    student: [{ required: true, message: '指导学生专业、姓名及人数不能为空', trigger: 'blur' }],
    jobMeasure: [{ required: true, message: '周数、级别、项目数、场数不能为空', trigger: 'blur' }],
    jobHour: [{ required: true, message: '折算学时不能为空', trigger: 'blur' }],
    attachment: [{ required: true, message: '附件不能为空', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询课外教学列表 */
const getList = async () => {
  loading.value = true;
  const res = await listExtracurricular(queryParams.value);
  extracurricularList.value = res.rows;
  for (const row of extracurricularList.value) {
    row.fileName = await getFileName(row.attachment);
  }
  total.value = res.total;
  loading.value = false;
  console.log(extracurricularList);
};

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  extracurricularFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: ExtracurricularVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加课外教学';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: ExtracurricularVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getExtracurricular(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改课外教学';
};

/** 提交按钮 */
const submitForm = () => {
  extracurricularFormRef.value?.validate(async (valid: boolean) => {
    console.log(form);
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateExtracurricular(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addExtracurricular(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: ExtracurricularVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除课外教学编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delExtracurricular(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'achievement/extracurricular/export',
    {
      ...queryParams.value
    },
    `extracurricular_${new Date().getTime()}.xlsx`
  );
};

/** 按钮操作(不可修改) */
const submitAchievement = async (row?: ExtracurricularVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认提交课堂教学编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await submitExtracurricular(_ids);
  proxy?.$modal.msgSuccess('提交成功');
  await getList();
};

/** 审核按钮操作 */
const handleAudit = async (row?: ExtracurricularVO) => {
  const _ids = row?.id || ids.value;
  auditIds.value = _ids;
  auditDialog.visible = true;
  auditDialog.title = '审核课堂教学';
};

/** 审核不通过按钮操作 */
const auditFail = async (id: string | number | (string | number)[]) => {
  await auditFailExtracurricular(id);
  proxy?.$modal.msgSuccess('审核成功');
  await getList();
  auditDialog.visible = false;
};

/** 审核通过按钮操作 */
const auditPass = async (id: string | number | (string | number)[]) => {
  await auditPassExtracurricular(id);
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
const handleDownload = (row: ExtracurricularVO) => {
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
