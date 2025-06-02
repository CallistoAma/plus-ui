<template>
  <div class="p-2">
    <el-table :data="fullTableData" :empty-text="''" :row-class-name="tableRowClassName" border>
      <el-table-column label="研究生论文名称" align="center" prop="thesisTitle" />
      <el-table-column label="指导研究生姓名" align="center" prop="studentName" />
      <el-table-column label="获奖名称" align="center" prop="awardTitle" />
      <el-table-column label="获奖时间" align="center" prop="awardDate" />
      <el-table-column label="补贴工作量" align="center" prop="selfWorkload" />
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
            <el-form-item label="研究生论文名称" prop="thesisTitle" label-position="top">
              <el-input
                v-model="formData.thesisTitle"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入研究生论文名称"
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
            <el-form-item label="获奖名称" prop="awardTitle" label-position="top">
              <el-input
                v-model="formData.awardTitle"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入获奖名称"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="获奖时间" prop="awardDate" label-position="top">
              <el-date-picker v-model="formData.awardDate" type="date" value-format="YYYY-MM-DD" placeholder="请选择获奖时间"> </el-date-picker>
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
    <div shadow="hover" style="margin-top: 20px">
      <el-form :disabled="!submitButtonShow" :model="accidentData" label-width="120px">
        <el-form-item label="是否有指导研究生因学术不端受到处分情况" label-position="top">
          <el-radio-group v-model="accidentData.academicMisconductSituation">
            <el-radio :label="true">是</el-radio>
            <el-radio :label="false">否</el-radio>
          </el-radio-group>
        </el-form-item>
        <template v-if="accidentData.academicMisconductSituation">
          <el-row :gutter="20" style="padding: 5px 60px">
            <el-col :span="12">
              <el-form-item label="学生姓名" label-position="top">
                <el-input
                  v-model="accidentData.student1"
                  type="textarea"
                  :autosize="{ minRows: 1, maxRows: 4 }"
                  resize="none"
                  placeholder="请输入学生姓名"
                  style="width: 75%"
                />
              </el-form-item>
            </el-col>

            <el-col :span="12">
              <el-form-item label="扣减工作量" label-position="top">
                <el-input-number v-model="accidentData.deductWorkload1" :max="0" />
              </el-form-item>
            </el-col>
          </el-row>
        </template>
        <el-form-item label="是否有指导研究生因学术不端受到处分情况" label-position="top">
          <el-radio-group v-model="accidentData.problematicThesisCheckResult">
            <el-radio :label="true">是</el-radio>
            <el-radio :label="false">否</el-radio>
          </el-radio-group>
        </el-form-item>

        <template v-if="accidentData.problematicThesisCheckResult">
          <el-row :gutter="20" style="padding: 5px 60px">
            <el-col :span="12">
              <el-form-item label="学生姓名" label-position="top">
                <el-input
                  v-model="accidentData.student2"
                  type="textarea"
                  :autosize="{ minRows: 1, maxRows: 4 }"
                  resize="none"
                  placeholder="请输入学生姓名"
                  style="width: 75%"
                />
              </el-form-item>
            </el-col>

            <el-col :span="12">
              <el-form-item label="扣减工作量" label-position="top">
                <el-input-number v-model="accidentData.deductWorkload2" :max="0" />
              </el-form-item>
            </el-col>
          </el-row>
        </template>
      </el-form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue';
import { AccidentData1, GraduateAward, TeachingProject } from '@/api/annualAssess/detail/types';

const classFormRef = ref<ElFormInstance>();
const isEdited = ref(false);

const exampleData = ref<GraduateAward[]>([
  {
    thesisTitle: '范例：xxx',
    studentName: 'xxx',
    awardTitle: '省优秀博士生论文',
    awardDate: '2023.11',
    selfWorkload: 300,
    isExample: true
  }
]);

const realData = ref<GraduateAward[]>([]);
// 拼接在一起显示的完整数据（computed 也可以，这里简单处理）
const fullTableData = computed(() => {
  if (props.submitButtonShow) {
    return [...exampleData.value, ...realData.value];
  } else {
    return [...realData.value];
  }
});
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const initFormData: GraduateAward = {
  thesisTitle: undefined,
  studentName: undefined,
  awardTitle: undefined,
  awardDate: undefined,
  selfWorkload: undefined
};

const formData = ref<GraduateAward>([
  {
    thesisTitle: undefined,
    studentName: undefined,
    awardTitle: undefined,
    awardDate: undefined,
    selfWorkload: undefined
  }
]);

const accidentData = reactive({
  academicMisconductSituation: false, // 指导研究生因学术不端受到处分情况
  student1: '',
  deductWorkload1: 0,
  problematicThesisCheckResult: false, // 学位论文在省级及以上抽检中被认定为存在问题的情况
  student2: '',
  deductWorkload2: 0
});

const rules = {
  thesisTitle: [{ required: true, message: '请输入研究生论文名称', trigger: 'blur' }],
  studentName: [{ required: true, message: '请输入指导学生姓名', trigger: 'blur' }],
  awardTitle: [{ required: true, message: '请输入获奖名称', trigger: 'blur' }],
  awardDate: [{ required: true, message: '请选择获奖时间', trigger: 'change' }],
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

const handleDelete = async (row: GraduateAward) => {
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

const handleUpdate = (row: GraduateAward) => {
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
const collectData = () => ({
  part1: JSON.parse(JSON.stringify(realData.value)),
  part2: JSON.parse(JSON.stringify(accidentData))
});

defineExpose({ collectData });

watch([() => formData.value.advisingWorkload, () => formData.value.awardWorkload], ([newApplication, newApproval]) => {
  formData.value.selfWorkload = (newApplication || 0) + (newApproval || 0);
});
onMounted(() => {});
const props = defineProps<{
  submitButtonShow: string;
  data: {
    part1: GraduateAward[];
    part2: AccidentData2;
  };
}>();

watch(
  () => props.data,
  (newData) => {
    if (newData) {
      const parsedData ={ ...newData };
      realData.value = parsedData.part1;
      Object.assign(accidentData, parsedData.part2);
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
