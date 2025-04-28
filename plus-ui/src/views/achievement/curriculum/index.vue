<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="课程名称" prop="courseName">
              <el-input v-model="queryParams.courseName" placeholder="请输入课程名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="授课学期" prop="courseSemester">
              <el-select v-model="queryParams.courseSemester" placeholder="请选择授课学期" clearable @change="handleQuery">
                <el-option label="2020-2021学年第一学期" value="2020-2021学年第一学期"></el-option>
                <el-option label="2021-2022学年第一学期" value="2021-2022学年第一学期"></el-option>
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
            <el-button v-hasPermi="['achievement:curriculum:add']" type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:curriculum:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              >修改</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:curriculum:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              >删除</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:curriculum:export']" type="warning" plain icon="refresh" @click="handleExport">更新</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="curriculumList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="课程名称" align="center" prop="courseName" />
        <el-table-column label="授课对象" align="center" prop="courseStudent" />
        <el-table-column label="授课专业" align="center" prop="courseMajor" />
        <el-table-column label="课程类型" align="center" prop="courseType" />
        <el-table-column label="课程性质" align="center" prop="courseNature" />
        <el-table-column label="授课学期" align="center" prop="courseSemester" />
        <el-table-column label="具体日期" align="center" prop="courseDate" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.courseDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="授课人数" align="center" prop="courseEnrollment" />
        <el-table-column label="授课质量" align="center" prop="courseQuality" />
        <el-table-column label="授课学时" align="center" prop="courseHour" />
        <el-table-column label="备注" align="center" prop="courseRemark" />
        <el-table-column label="附件" align="center" prop="attachment">
          <template #default="{ row }">
            <el-tooltip content="下载" placement="top">
              <el-button link type="primary" @click="handleDownload(row)">
                {{ row.attachmentName }}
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
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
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
              <el-button v-hasPermi="['achievement:curriculum:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button
                v-hasPermi="['achievement:curriculum:remove']"
                link
                type="primary"
                icon="Delete"
                @click="handleDelete(scope.row)"
              ></el-button>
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
    <!-- 添加或修改课堂教学对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="curriculumFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="课程名称" prop="courseName">
          <el-input v-model="form.courseName" placeholder="请输入课程名称" />
        </el-form-item>
        <el-form-item label="授课对象" prop="courseStudent">
          <el-select v-model="form.courseStudent" placeholder="请选择授课对象">
            <el-option label="本科生" value="本科生"></el-option>
            <el-option label="研究生" value="研究生"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="授课专业" prop="courseMajor">
          <el-select v-model="form.courseMajor" placeholder="请选择授课专业">
            <el-option label="临床医学" value="临床医学"></el-option>
            <el-option label="内科学" value="内科学"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="课程类型" prop="courseType">
          <el-select v-model="form.courseType" placeholder="请选择课程类型">
            <el-option label="理论课" value="理论课"></el-option>
            <el-option label="见习课" value="见习课"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="课程性质" prop="courseNature">
          <el-select v-model="form.courseNature" placeholder="请选择课程性质">
            <el-option label="必修课" value="必修课"></el-option>
            <el-option label="选修课" value="选修课"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="授课学期" prop="courseSemester">
          <el-select v-model="form.courseSemester" placeholder="请选择授课学期">
            <el-option label="2020-2021学年第一学期" value="2020-2021学年第一学期"></el-option>
            <el-option label="2021-2022学年第一学期" value="2021-2022学年第一学期"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="具体日期" prop="courseDate">
          <el-date-picker v-model="form.courseDate" clearable type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择具体日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="授课人数" prop="courseEnrollment">
          <el-input v-model="form.courseEnrollment" placeholder="请输入授课人数" />
        </el-form-item>
        <el-form-item label="课程质量" prop="courseQuality">
          <el-input v-model="form.courseQuality" placeholder="请输入课程质量" />
        </el-form-item>
        <el-form-item label="授课学时" prop="courseHour">
          <el-input v-model="form.courseHour" placeholder="请输入授课学时" />
        </el-form-item>
        <el-form-item label="附件" prop="attachment">
          <file-upload v-model="form.attachment" />
        </el-form-item>
        <el-form-item label="备注" prop="courseRemark">
          <el-input v-model="form.courseRemark" placeholder="请输入备注" />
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

<script setup name="Curriculum" lang="ts">
import {
  listCurriculum,
  getCurriculum,
  delCurriculum,
  addCurriculum,
  updateCurriculum,
  submitCurriculum,
  auditFailCurriculum,
  auditPassCurriculum
} from '@/api/achievement/curriculum';
import { CurriculumVO, CurriculumQuery, CurriculumForm } from '@/api/achievement/curriculum/types';
import { State } from '@/enums/achievement/State';
import { listByIds } from '@/api/system/oss';
import { parseTime } from '../../../utils/ruoyi';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const curriculumList = ref<CurriculumVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const curriculumFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const auditIds = ref<string | number | (string | number)[]>([]);

const auditDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: CurriculumForm = {
  id: undefined,
  courseName: undefined,
  courseStudent: undefined,
  courseMajor: undefined,
  courseType: undefined,
  courseSemester: undefined,
  courseDate: undefined,
  courseHour: undefined,
  courseNature: undefined,
  courseEnrollment: undefined,
  courseQuality: undefined,
  courseRemark: undefined,
  attachment: undefined,
  attachmentName: undefined,
  state: undefined
};
const data = reactive<PageData<CurriculumForm, CurriculumQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    courseName: undefined,
    courseMajor: undefined,
    courseType: undefined,
    courseSemester: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '序号不能为空', trigger: 'blur' }],
    courseName: [{ required: true, message: '课程名称不能为空', trigger: 'blur' }],
    courseStudent: [{ required: true, message: '授课对象不能为空', trigger: 'change' }],
    courseMajor: [{ required: true, message: '授课专业不能为空', trigger: 'change' }],
    courseType: [{ required: true, message: '课程类型不能为空', trigger: 'change' }],
    courseNature: [{ required: true, message: '课程性质不能为空', trigger: 'change' }],
    courseEnrollment: [{ required: true, message: '授课人数不能为空', trigger: 'change' }],
    courseQuality: [{ required: true, message: '课程质量不能为空', trigger: 'blur' }],
    courseSemester: [{ required: true, message: '授课学期不能为空', trigger: 'change' }],
    courseDate: [{ required: true, message: '具体日期不能为空', trigger: 'blur' }],
    courseHour: [{ required: true, message: '授课学时不能为空', trigger: 'blur' }],
    attachment: [{ required: true, message: '附件不能为空', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询课堂教学列表 */
const getList = async () => {
  loading.value = true;
  const res = await listCurriculum(queryParams.value);
  curriculumList.value = res.rows;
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
  curriculumFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: CurriculumVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加课堂教学';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: CurriculumVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getCurriculum(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改课堂教学';
};

/** 提交按钮 */
const submitForm = () => {
  curriculumFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      buttonLoading.value = true;
      form.value.attachmentName = await getFileName(form.value.attachment);
      if (form.value.id) {
        await updateCurriculum(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addCurriculum(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: CurriculumVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除该教学工作量').finally(() => (loading.value = false));
  await delCurriculum(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

/** 按钮操作(不可修改) */
const submitAchievement = async (row?: CurriculumVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认提交课堂教学编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await submitCurriculum(_ids);
  proxy?.$modal.msgSuccess('提交成功');
  await getList();
};

/** 审核按钮操作 */
const handleAudit = async (row?: CurriculumVO) => {
  const _ids = row?.id || ids.value;
  auditIds.value = _ids;
  auditDialog.visible = true;
  auditDialog.title = '审核课堂教学';
};

/** 审核不通过按钮操作 */
const auditFail = async (id: string | number | (string | number)[]) => {
  await auditFailCurriculum(id);
  proxy?.$modal.msgSuccess('审核成功');
  await getList();
  auditDialog.visible = false;
};

/** 审核通过按钮操作 */
const auditPass = async (id: string | number | (string | number)[]) => {
  await auditPassCurriculum(id);
  proxy?.$modal.msgSuccess('审核成功');
  await getList();
  auditDialog.visible = false;
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'achievement/curriculum/export',
    {
      ...queryParams.value
    },
    `curriculum_${new Date().getTime()}.xlsx`
  );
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
      return 'info';
    case State.AUDITING:
      return 'primary';
    case State.SUSPEND:
      return 'danger';
    case State.AUDITED:
      return 'success';
  }
};

/** 下载按钮操作 */
const handleDownload = (row: CurriculumVO) => {
  proxy?.$download.oss(row.attachment);
};

/** 查询OSS对象名字 */
const getFileName = async (row: string | number) => {
  const response = await listByIds(row);
  //console.log(response.data);
  return response.data.at(0).originalName;
};

onMounted(() => {
  getList();
});
</script>
