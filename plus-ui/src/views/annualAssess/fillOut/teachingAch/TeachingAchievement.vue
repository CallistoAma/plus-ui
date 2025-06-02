<template>
  <div class="p-2">
    <el-table :data="fullTableData" :empty-text="''" :row-class-name="tableRowClassName" border>
      <el-table-column label="教学成果名称" align="center" prop="achievementTitle" />
      <el-table-column label="申报等级" align="center" prop="applicationLevel" />
      <el-table-column label="申报时间" align="center" prop="applicationDate" />
      <el-table-column label="申报补贴工作量" align="center" prop="applicationWorkload" />
      <el-table-column label="申获等级" align="center" prop="awardedLevel" />
      <el-table-column label="申获时间" align="center" prop="awardDate" />
      <el-table-column label="申获补贴工作量" align="center" prop="awardWorkload" />
      <el-table-column label="教学成果补贴工作量" align="center" prop="selfWorkload" />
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
            <el-form-item label="教学成果名称" prop="achievementTitle" label-position="top">
              <el-input
                v-model="formData.achievementTitle"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入教学成果名称"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="申报等级" prop="applicationLevel" label-position="top">
              <el-input
                v-model="formData.applicationLevel"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入申报等级"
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
            <el-form-item label="申获等级" prop="awardedLevel" label-position="top">
              <el-input
                v-model="formData.awardedLevel"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入申获等级"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="申获时间" prop="awardDate" label-position="top">
              <el-date-picker v-model="formData.awardDate" type="date" value-format="YYYY-MM-DD" placeholder="请选择申获时间"> </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="申获补贴工作量" prop="awardWorkload" label-position="top">
              <el-input-number v-model="formData.awardWorkload" :min="0" :step="1" style="width: 75%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="教学成果补贴工作量" prop="selfWorkload" label-position="top">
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
import { TeachingAchievement, TeachingProject } from "@/api/annualAssess/detail/types";

const classFormRef = ref<ElFormInstance>();
const isEdited = ref(false);

const exampleData = ref<TeachingAchievement[]>([
  {
    achievementTitle: '范例：xxxx',
    applicationLevel: '省级',
    applicationDate: '2023.9',
    applicationWorkload: 10,
    awardedLevel: '省级一等',
    awardDate: '2023.12',
    awardWorkload: 250,
    selfWorkload: 250,
    isExample: true
  }
]);

const realData = ref<TeachingAchievement[]>([]);
// 拼接在一起显示的完整数据（computed 也可以，这里简单处理）
const fullTableData = computed(() => {
  if (props.submitButtonShow) {
    return [...exampleData.value, ...realData.value];
  } else {
    return [...realData.value];
  }
});
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const initFormData: TeachingAchievement = {
  achievementTitle: undefined,
  applicationLevel: undefined,
  applicationDate: undefined,
  applicationWorkload: undefined,
  awardedLevel: undefined,
  awardDate: undefined,
  awardWorkload: undefined,
  selfWorkload: undefined
};

const formData = ref<TeachingAchievement>([
  {
    achievementTitle: undefined,
    applicationLevel: undefined,
    applicationDate: undefined,
    applicationWorkload: undefined,
    awardedLevel: undefined,
    awardDate: undefined,
    awardWorkload: undefined,
    selfWorkload: undefined
  }
]);

const rules = {
  achievementTitle: [{ required: true, message: '请输入教学成果名称', trigger: 'blur' }],
  applicationLevel: [{ required: true, message: '请输入申报等级', trigger: 'blur' }],
  applicationDate: [{ required: true, message: '请选择申报时间', trigger: 'change' }],
  applicationWorkload: [{ required: true, message: '请输入申报补贴工作量', trigger: 'blur' }],
  awardedLevel: [{ required: true, message: '请输入申获等级', trigger: 'blur' }],
  awardDate: [{ required: true, message: '请选择申获时间', trigger: 'change' }],
  awardWorkload: [{ required: true, message: '请输入申获补贴工作量', trigger: 'blur' }],
  selfWorkload: [{ required: true, message: '请输入教学成果补贴工作量', trigger: 'blur' }]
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

const handleDelete = async (row: TeachingAchievement) => {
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

const handleUpdate = (row: TeachingAchievement) => {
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
  data: TeachingAchievement[];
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
