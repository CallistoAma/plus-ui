<template>
  <div class="p-2">
    <el-table :data="fullTableData" :empty-text="''" :row-class-name="tableRowClassName" border>
      <el-table-column label="赛事名称" align="center" prop="competitionName" />
      <el-table-column label="指导学生姓名" align="center" prop="studentName" />
      <el-table-column label="指导教师（按序）" align="center" prop="advisors" />
      <el-table-column label="赛事等级" align="center" prop="competitionLevel" />
      <el-table-column label="大赛时间" align="center" prop="competitionDate" />
      <el-table-column label="指导补贴工作量" align="center" prop="advisingWorkload" />
      <el-table-column label="是否获奖" align="center" prop="isAwarded" />
      <el-table-column label="获奖等级" align="center" prop="awardLevel" />
      <el-table-column label="获奖补贴工作量" align="center" prop="awardWorkload" />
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
            <el-form-item label="赛事名称" prop="competitionName" label-position="top">
              <el-input
                v-model="formData.competitionName"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入赛事名称"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="指导学生姓名" prop="studentName" label-position="top">
              <el-input
                v-model="formData.studentName"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入指导学生姓名"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="指导教师（按序）" prop="advisors" label-position="top">
              <el-input
                v-model="formData.advisors"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入指导教师（按序）"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="赛事等级" prop="competitionLevel" label-position="top">
              <el-input
                v-model="formData.competitionLevel"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入赛事等级"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="大赛时间" prop="competitionDate" label-position="top">
              <el-date-picker v-model="formData.competitionDate" type="date" value-format="YYYY-MM-DD" placeholder="请选择大赛时间"> </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="指导补贴工作量" prop="advisingWorkload" label-position="top">
              <el-input-number v-model="formData.advisingWorkload" :min="0" :step="1" style="width: 75%" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="是否获奖" prop="isAwarded" label-position="top">
              <el-radio-group v-model="formData.isAwarded">
                <el-radio label="是">是</el-radio>
                <el-radio label="否">否</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="获奖等级" prop="awardLevel" label-position="top">
              <el-input
                v-model="formData.awardLevel"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入获奖等级"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="获奖补贴工作量" prop="awardWorkload" label-position="top">
              <el-input-number v-model="formData.awardWorkload" :min="0" :step="1" style="width: 75%" />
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
    <pre style="margin-top: 10px; color: #000000; font-size: 14px">
      备注：国家级以上项目参照学校教务处发布的《厦门大学学业竞赛项目库》相关标准，如涉及部分竞赛项目未纳入竞赛项目库，则由学院教学相关部门提供认定意见并经学院聘委会予以审定。
教学获奖、项目和竞赛组织及指导等，团队根据完成排序，第一负责人可占1/2分值（独立完成占全分值），其他合作者由第一负责人根据工作量分配剩余分值并报教学部门备案，一经确认，不得更改。
    </pre>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue';
import { CompetitionGuidance, TeachingProject } from "@/api/annualAssess/detail/types";

const classFormRef = ref<ElFormInstance>();
const isEdited = ref(false);

const exampleData = ref<CompetitionGuidance[]>([
  {
    competitionName: '范例：xxx',
    studentName: 'xxx，xxx，xxx',
    advisors: '张xx 李xx',
    competitionLevel: '国家级',
    competitionDate: '2023.11',
    advisingWorkload: 300,
    isAwarded: '是',
    awardLevel: '国家级一等',
    awardWorkload: 50,
    selfWorkload: 350,
    isExample: true
  }
]);

const realData = ref<CompetitionGuidance[]>([]);
// 拼接在一起显示的完整数据（computed 也可以，这里简单处理）
const fullTableData = computed(() => {
  if (props.submitButtonShow) {
    return [...exampleData.value, ...realData.value];
  } else {
    return [...realData.value];
  }
});
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const initFormData: CompetitionGuidance = {
  competitionName: undefined,
  studentName: undefined,
  advisors: undefined,
  competitionLevel: undefined,
  competitionDate: undefined,
  advisingWorkload: undefined,
  isAwarded: undefined,
  awardLevel: undefined,
  awardWorkload: undefined,
  selfWorkload: undefined
};

const formData = ref<CompetitionGuidance>([
  {
    competitionName: undefined,
    studentName: undefined,
    advisors: undefined,
    competitionLevel: undefined,
    competitionDate: undefined,
    advisingWorkload: undefined,
    isAwarded: undefined,
    awardLevel: undefined,
    awardWorkload: undefined,
    selfWorkload: undefined
  }
]);

const rules = {
  competitionName: [{ required: true, message: '请输入赛事名称', trigger: 'blur' }],
  studentName: [{ required: true, message: '请输入指导学生姓名', trigger: 'blur' }],
  advisors: [{ required: true, message: '请输入指导教师（按序）', trigger: 'blur' }],
  competitionLevel: [{ required: true, message: '请输入赛事等级', trigger: 'blur' }],
  competitionDate: [{ required: true, message: '请选择大赛时间', trigger: 'change' }],
  advisingWorkload: [{ required: true, message: '请输入指导补贴工作量', trigger: 'blur' }],
  isAwarded: [{ required: true, message: '请选择是否获奖', trigger: 'change' }],
  awardLevel: [{ required: true, message: '请输入获奖等级', trigger: 'blur' }],
  awardWorkload: [{ required: true, message: '请输入获奖补贴工作量', trigger: 'blur' }]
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

const handleDelete = async (row: CompetitionGuidance) => {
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

const handleUpdate = (row: CompetitionGuidance) => {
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

watch([() => formData.value.advisingWorkload, () => formData.value.awardWorkload], ([newApplication, newApproval]) => {
  formData.value.selfWorkload = (newApplication || 0) + (newApproval || 0);
});
onMounted(() => {});
const props = defineProps<{
  submitButtonShow: string;
  data: CompetitionGuidance[];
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
