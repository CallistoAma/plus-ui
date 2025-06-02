<template>
  <div class="p-2">
    <el-table :data="fullTableData" :empty-text="''" :row-class-name="tableRowClassName" border>
      <el-table-column label="会议名称（含报告名称）" align="center" prop="conferenceTitle" />
      <el-table-column label="会议级别" align="center" prop="conferenceLevel" />
      <el-table-column label="主办/参加" align="center" prop="participationType" />
      <el-table-column label="主办单位	" align="center" prop="organizer" />
      <el-table-column label="时间	" align="center" prop="date" />
      <el-table-column label="地点" align="center" prop="location" />
      <el-table-column label="报告类别	" align="center" prop="reportType" />
      <el-table-column label="补贴工作量	" align="center" prop="selfWorkload" />
      <el-table-column width="150" label="操作" align="center" fixed="right">
        <template #default="scope">
          <el-tooltip content="修改" placement="top">
            <el-button
              v-hasPermi="['system:tenant:edit']"
              link
              type="primary"
              icon="Edit"
              :disabled="scope.row.isExample"
              @click="handleUpdate(scope.row)"
            ></el-button>
          </el-tooltip>
          <el-tooltip content="删除" placement="top">
            <el-button
              v-hasPermi="['system:tenant:remove']"
              link
              type="primary"
              icon="Delete"
              :disabled="scope.row.isExample"
              @click="handleDelete(scope.row)"
            ></el-button>
          </el-tooltip>
        </template>
      </el-table-column>
      <template #empty><div style="height: 0; padding: 0; margin: 0"></div></template>
    </el-table>
    <div style="display: flex; justify-content: flex-start; gap: 10px">
      <el-button v-if="!isEdited && submitButtonShow" type="primary" style="margin: 10px 10px; width: 200px" @click="addRow">
        <el-icon><CirclePlus /></el-icon> 新增
      </el-button>
    </div>
    <el-card v-if="isEdited" shadow="never" style="margin-top: 20px">
      <el-form ref="classFormRef" :model="formData" label-width="120px" :rules="rules" style="margin-top: 20px">
        <el-row :gutter="20">
          <!-- 第一行 -->
          <el-col :span="8">
            <el-form-item label="会议名称（含报告名称）" prop="conferenceTitle" label-position="top">
              <el-input
                v-model="formData.conferenceTitle"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入会议名称（含报告名称）"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="会议级别" prop="conferenceLevel" label-position="top">
              <el-input
                v-model="formData.conferenceLevel"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入会议级别"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="主办/参加" prop="participationType" label-position="top">
              <el-radio-group v-model="formData.participationType">
                <el-radio label="主办">主办</el-radio>
                <el-radio label="参加">参加</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="主办单位" prop="organizer" label-position="top">
              <el-input
                v-model="formData.organizer"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入主办单位"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="时间" prop="date" label-position="top">
              <el-date-picker v-model="formData.date" type="date" value-format="YYYY-MM-DD" placeholder="请选择时间"> </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="地点" prop="location" label-position="top">
              <el-input
                v-model="formData.location"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入地点"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="报告类别" prop="reportType" label-position="top">
              <el-select v-model="formData.reportType" placeholder="请选择课程性质" style="width: 75%">
                <el-option label="大会主题报告" value="大会主题报告" />
                <el-option label="特邀报告" value="特邀报告" />
                <el-option label="一般报告" value="一般报告" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="补贴工作量" prop="selfWorkload" label-position="top">
              <el-input-number v-model="formData.selfWorkload" :min="0" :step="1" style="width: 75%" />
            </el-form-item>
          </el-col>
        </el-row>
        <div style="display: flex; justify-content: flex-end; gap: 10px">
          <el-button style="width: 100px" @click="goBack">返回</el-button>
          <el-button type="primary" style="width: 100px" @click="save">保存</el-button>
        </div>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue';
import { AcademicActivity, IntellectualProperty } from "@/api/annualAssess/detail/types";

const classFormRef = ref<ElFormInstance>();
const isEdited = ref(false);

const exampleData = ref<AcademicActivity[]>([
  {
    conferenceTitle: '会议名称：xxX,报告主题：xxx',
    conferenceLevel: '国家级以上',
    reportType: '（大会主题报告、特邀报告、一般报告）',
    isExample: true
  }
]);

const realData = ref<AcademicActivity[]>([]);
// 拼接在一起显示的完整数据（computed 也可以，这里简单处理）
const fullTableData = computed(() => {
  if (props.submitButtonShow) {
    return [...exampleData.value, ...realData.value];
  } else {
    return [...realData.value];
  }
});
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const initFormData: AcademicActivity = {
  conferenceTitle: undefined,
  conferenceLevel: undefined,
  participationType: undefined,
  organizer: undefined,
  date: undefined,
  location: undefined,
  reportType: undefined,
  selfWorkload: undefined
};

const formData = ref<AcademicActivity>([
  {
    conferenceTitle: undefined,
    conferenceLevel: undefined,
    participationType: undefined,
    organizer: undefined,
    date: undefined,
    location: undefined,
    reportType: undefined,
    selfWorkload: undefined
  }
]);

const rules = {
  conferenceTitle: [{ required: true, message: '会议名称（含报告名称）', trigger: 'blur' }],
  conferenceLevel: [{ required: true, message: '会议级别', trigger: 'blur' }],
  participationType: [{ required: true, message: '请选择主办/参加', trigger: 'blur' }],
  organizer: [{ required: true, message: '请输入主办单位', trigger: 'blur' }],
  date: [{ required: true, message: '请选择时间', trigger: 'change' }],
  location: [{ required: true, message: '请输入地点', trigger: 'blur' }],
  reportType: [{ required: true, message: '请选择报告类别', trigger: 'change' }],
  selfWorkload: [{ required: true, message: '请输入补贴工作量', trigger: 'blur' }]
};

const tableRowClassName = ({ row, rowIndex }) => {
  // 前两行加上类名
  if (rowIndex < 1 && props.submitButtonShow) {
    return 'example-row'; // 自定义的类名
  }
  return '';
};

const addRow = () => {
  reset();
  isEdited.value = true;
};

/** 表单重置 */
const reset = () => {
  formData.value = { ...initFormData };
  classFormRef.value?.resetFields();
};

const handleDelete = async (row: AcademicActivity) => {
  const realIndex = realData.value.findIndex((item) => item === row);
  if (realIndex !== -1) {
    await proxy?.$modal
      .confirm('是否确认删除该项')
      .then(() => {
        // 只有点了确定，才执行删除
        realData.value.splice(realIndex, 1);
      })
      .catch(() => {
        // 点了取消，就什么也不做
        console.log('用户取消了删除');
      });
  } else {
    ElMessage.warning('示例数据不能删除哦～');
  }
};

const handleUpdate = (row: AcademicActivity) => {
  const realIndex = realData.value.findIndex((item) => item === row);
  formData.value = JSON.parse(JSON.stringify(realData.value.at(realIndex)));
  formData.value._editIndex = realIndex; // 记录一下原来的位置，方便保存时替换
  isEdited.value = true;
};

const goBack = () => {
  isEdited.value = false;
  reset();
};

const save = () => {
  classFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      if (formData.value._editIndex !== undefined) {
        realData.value[formData.value._editIndex] = JSON.parse(JSON.stringify(formData.value));
        delete realData.value[formData.value._editIndex]._editIndex; // 保存完删掉这个临时字段
      } else {
        realData.value.push({ ...formData.value, isExample: false });
      }
      isEdited.value = false;
      reset();
    }
  });
};

defineExpose({ realData });

watch([() => formData.value.approvalWorkload, () => formData.value.completionWorkload], ([newApplication, newApproval]) => {
  formData.value.selfWorkload = (newApplication || 0) + (newApproval || 0);
});
onMounted(() => {});
const props = defineProps<{
  submitButtonShow: string;
  data: AcademicActivity[];
}>();

watch(
  () => props.data,
  (newData) => {
    if (newData) {
      realData.value = [...newData];
    }
  },
  { immediate: true, deep: true }
);
</script>

<style scoped>
::v-deep(.example-row) {
  color: red;
  font-size: small;
}

.my-textarea ::v-deep(.el-textarea__inner) {
  font-size: small !important;
  white-space: pre-wrap;
  word-break: break-word;
  line-height: 1.5;
  border: none;
  box-shadow: none;
}

::v-deep(.my-select) {
  margin-top: 10px;
  font-size: small;
}
</style>
