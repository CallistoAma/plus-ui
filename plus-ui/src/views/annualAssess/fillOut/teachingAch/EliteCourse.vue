<template>
  <div class="p-2">
    <el-table :data="fullTableData" :empty-text="''" :row-class-name="tableRowClassName" border>
      <el-table-column label="课程名称" align="center" prop="courseName" />
      <el-table-column label="课程形式" align="center" prop="courseType" />
      <el-table-column label="负责人" align="center" prop="leader" />
      <el-table-column label="个人排名" align="center" prop="personalRanking" />
      <el-table-column label="申报时间" align="center" prop="applicationDate" />
      <el-table-column label="申报补贴工作量" align="center" prop="applicationWorkload" />
      <el-table-column label="立项时间" align="center" prop="approvalDate" />
      <el-table-column label="立项补贴工作量" align="center" prop="approvalWorkload" />
      <el-table-column label="所有参与者名单（按序）" align="center" prop="participants" />
      <el-table-column label="项目补贴工作量" align="center" prop="selfWorkload" />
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
            <el-form-item label="课程名称" prop="courseName" label-position="top">
              <el-input
                v-model="formData.courseName"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入课程名称"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="课程形式" prop="courseType" label-position="top">
              <el-input
                v-model="formData.courseType"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入课程形式"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="负责人" prop="leader" label-position="top">
              <el-input
                v-model="formData.leader"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入负责人"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="个人排名" prop="personalRanking" label-position="top">
              <el-input
                v-model="formData.personalRanking"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入个人排名"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="申报时间" prop="applicationDate" label-position="top">
              <el-date-picker v-model="formData.applicationDate" type="date" value-format="YYYY-MM-DD" placeholder="请选择申报时间"> </el-date-picker>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="申报补贴工作量" prop="applicationWorkload" label-position="top">
              <el-input-number v-model="formData.applicationWorkload" :min="0" :step="1" style="width: 75%" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="立项时间" prop="approvalDate" label-position="top">
              <el-date-picker v-model="formData.approvalDate" type="date" value-format="YYYY-MM-DD" placeholder="请选择立项时间"> </el-date-picker>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="立项补贴工作量" prop="approvalWorkload" label-position="top">
              <el-input-number v-model="formData.approvalWorkload" :min="0" :step="1" style="width: 75%" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="所有参与者名单（按序）" prop="participants" label-position="top">
              <el-input
                v-model="formData.participants"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入所有参与者名单（按序）"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="项目补贴工作量" prop="selfWorkload" label-position="top">
              <el-input-number v-model="formData.selfWorkload" :disabled="true" :min="0" :step="1" style="width: 75%" />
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
import { EliteCourse, TeachingProject } from "@/api/annualAssess/detail/types";

const classFormRef = ref<ElFormInstance>();
const isEdited = ref(false);

const exampleData = ref<EliteCourse[]>([
  {
    courseName: '范例：xxxx',
    courseType: '线上线下混合式',
    leader: 'xx',
    personalRanking: '第一',
    applicationDate: '2023.9',
    applicationWorkload: 5,
    approvalDate: '2023.12',
    approvalWorkload: 0,
    selfWorkload: 5,
    isExample: true
  }
]);

const realData = ref<EliteCourse[]>([]);
// 拼接在一起显示的完整数据（computed 也可以，这里简单处理）
const fullTableData = computed(() => {
  if (props.submitButtonShow) {
    return [...exampleData.value, ...realData.value];
  } else {
    return [...realData.value];
  }
});
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const initFormData: EliteCourse = {
  courseName: undefined,
  courseType: undefined,
  leader: undefined,
  personalRanking: undefined,
  applicationDate: undefined,
  applicationWorkload: undefined,
  approvalDate: undefined,
  approvalWorkload: undefined,
  participants: undefined,
  selfWorkload: undefined
};

const formData = ref<EliteCourse>([
  {
    courseName: undefined,
    courseType: undefined,
    leader: undefined,
    personalRanking: undefined,
    applicationDate: undefined,
    applicationWorkload: undefined,
    approvalDate: undefined,
    approvalWorkload: undefined,
    participants: undefined,
    selfWorkload: undefined
  }
]);

const rules = {
  courseName: [{ required: true, message: '请输入课程名称', trigger: 'blur' }],
  courseType: [{ required: true, message: '请输入课程形式', trigger: 'blur' }],
  leader: [{ required: true, message: '请输入负责人', trigger: 'blur' }],
  personalRanking: [{ required: true, message: '请输入个人排名', trigger: 'blur' }],
  applicationDate: [{ required: true, message: '请选择申报时间', trigger: 'change' }],
  applicationWorkload: [{ required: true, message: '请输入申报补贴工作量', trigger: 'blur' }],
  approvalDate: [{ required: true, message: '请选择立项时间', trigger: 'change' }],
  approvalWorkload: [{ required: true, message: '请输入立项补贴工作量', trigger: 'blur' }],
  participants: [{ required: true, message: '请输入所有参与者名单（按序）', trigger: 'blur' }]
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

const handleDelete = async (row: EliteCourse) => {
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

const handleUpdate = (row: EliteCourse) => {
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

watch([() => formData.value.applicationWorkload, () => formData.value.approvalWorkload], ([newApplication, newApproval]) => {
  formData.value.selfWorkload = (newApplication || 0) + (newApproval || 0);
});
onMounted(() => {});
const props = defineProps<{
  submitButtonShow: string;
  data: EliteCourse[];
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
