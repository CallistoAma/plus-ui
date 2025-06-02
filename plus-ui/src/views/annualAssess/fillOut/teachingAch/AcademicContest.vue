<template>
  <div class="p-2">
    <el-table :data="fullTableData" :empty-text="''" :row-class-name="tableRowClassName" border>
      <el-table-column label="学业竞赛名称" align="center" prop="competitionName" />
      <el-table-column label="竞赛级别" align="center" prop="competitionLevel" />
      <el-table-column label="负责人" align="center" prop="leader" />
      <el-table-column label="立项时间" align="center" prop="approvalDate" />
      <el-table-column label="立项补贴工作量" align="center" prop="approvalWorkload" />
      <el-table-column label="组织者名单（按序）" align="center" prop="organizers" />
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
            <el-form-item label="比赛名称" prop="competitionName" label-position="top">
              <el-input
                v-model="formData.competitionName"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入比赛名称"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="竞赛级别" prop="competitionLevel" label-position="top">
              <el-input
                v-model="formData.competitionLevel"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入竞赛级别"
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
            <el-form-item label="组织者名单（按序）" prop="organizers" label-position="top">
              <el-input
                v-model="formData.organizers"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入组织者名单（按序）"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="项目补贴工作量" prop="selfWorkload" label-position="top">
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
import { AcademicContest, TeachingProject } from "@/api/annualAssess/detail/types";

const classFormRef = ref<ElFormInstance>();
const isEdited = ref(false);

const exampleData = ref<AcademicContest[]>([
  {
    competitionName: '范例：xxxx',
    competitionLevel: '国家级',
    leader: 'xx',
    approvalDate: '2023.11',
    approvalWorkload: 300,
    selfWorkload: 60,
    isExample: true
  }
]);

const realData = ref<AcademicContest[]>([]);
// 拼接在一起显示的完整数据（computed 也可以，这里简单处理）
const fullTableData = computed(() => {
  if (props.submitButtonShow) {
    return [...exampleData.value, ...realData.value];
  } else {
    return [...realData.value];
  }
});
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const initFormData: AcademicContest = {
  competitionName: undefined,
  competitionLevel: undefined,
  leader: undefined,
  approvalDate: undefined,
  approvalWorkload: undefined,
  organizers: undefined,
  selfWorkload: undefined
};

const formData = ref<AcademicContest>([
  {
    competitionName: undefined,
    competitionLevel: undefined,
    leader: undefined,
    approvalDate: undefined,
    approvalWorkload: undefined,
    organizers: undefined,
    selfWorkload: undefined
  }
]);

const rules = {
  competitionName: [{ required: true, message: '请输入学业竞赛名称', trigger: 'blur' }],
  competitionLevel: [{ required: true, message: '请输入竞赛级别', trigger: 'blur' }],
  leader: [{ required: true, message: '请输入负责人', trigger: 'blur' }],
  approvalDate: [{ required: true, message: '请选择立项时间', trigger: 'change' }],
  organizers: [{ required: true, message: '请输入组织者名单（按序）', trigger: 'blur' }],
  approvalWorkload: [{ required: true, message: '请输入立项补贴工作量', trigger: 'blur' }]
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

const handleDelete = async (row: AcademicContest) => {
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

const handleUpdate = (row: AcademicContest) => {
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

watch([() => formData.value.participationWorkload, () => formData.value.awardWorkload], ([newApplication, newApproval]) => {
  formData.value.selfWorkload = (newApplication || 0) + (newApproval || 0);
});
onMounted(() => {});
const props = defineProps<{
  submitButtonShow: string;
  data: AcademicContest[];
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
