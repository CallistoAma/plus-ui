<template>
  <div class="p-2">
    <el-table :data="fullTableData" :empty-text="''" :row-class-name="tableRowClassName" border>
      <el-table-column label="公共服务内容" align="center" prop="publicServiceContent" />
      <el-table-column label="归口行政部门" align="center" prop="responsibleDept" />
      <el-table-column label="个人统计工作量" align="center" prop="selfWorkload" />
      <el-table-column label="学院核定工作量" align="center" prop="collegeReview" />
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
          <el-col :span="12">
            <el-form-item label="公共服务内容" prop="publicServiceContent" label-position="top">
              <el-input
                v-model="formData.publicServiceContent"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入公共服务内容"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="归口行政部门" prop="responsibleDept" label-position="top">
              <el-input
                v-model="formData.responsibleDept"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入归口行政部门"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="个人统计工作量" prop="selfWorkload" label-position="top">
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
import { PublicService, TextbookWriting } from "@/api/annualAssess/detail/types";

const classFormRef = ref<ElFormInstance>();
const isEdited = ref(false);

const exampleData = ref<PublicService[]>([
  {
    publicServiceContent: '范例：课程监考、临床医学专业水平测试、本科毕业论文答辩等',
    responsibleDept: '医学院教务办',
    selfWorkload: 30
  }
]);

const realData = ref<PublicService[]>([]);
// 拼接在一起显示的完整数据（computed 也可以，这里简单处理）
const fullTableData = computed(() => {
  if (props.submitButtonShow) {
    return [...exampleData.value, ...realData.value];
  } else {
    return [...realData.value];
  }
});
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const initFormData: PublicService = {
  publicServiceContent: undefined,
  responsibleDept: undefined,
  collegeReview: undefined,
  selfWorkload: undefined
};

const formData = ref<PublicService>([
  {
    publicServiceContent: undefined,
    responsibleDept: undefined,
    collegeReview: undefined,
    selfWorkload: undefined
  }
]);

const rules = {
  publicServiceContent: [{ required: true, message: '请输入公共服务内容', trigger: 'blur' }],
  responsibleDept: [{ required: true, message: '请输入归口行政部门', trigger: 'blur' }],
  selfWorkload: [{ required: true, message: '请输入个人统计工作量', trigger: 'blur' }]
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

const handleDelete = async (row: PublicService) => {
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

const handleUpdate = (row: PublicService) => {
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

onMounted(() => {});
const props = defineProps<{
  submitButtonShow: string;
  data: PublicService[];
}>();

watch(
  () => props.data,
  (newData) => {
    if (newData) {
      realData.value = JSON.parse(newData);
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
