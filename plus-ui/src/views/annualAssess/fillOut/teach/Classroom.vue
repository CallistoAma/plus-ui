<template>
  <div class="p-2">
    <el-table :data="fullTableData" :empty-text="''" :row-class-name="tableRowClassName">
      <el-table-column label="课程名称" align="center" prop="courseName" />
      <el-table-column label="授课信息" align="center">
        <el-table-column label="授课学期" align="center" prop="courseSemester" />
        <el-table-column label="授课专业" align="center" prop="courseMajor" />
        <el-table-column label="授课对象" align="center" prop="courseStudent" />
      </el-table-column>
      <el-table-column label="课程类型" align="center" prop="courseType" />
      <el-table-column label="课程性质" align="center" prop="courseNature" />
      <el-table-column align="center" prop="courseEnrollment">
        <template #header>
          <span>
            授课人数
            <el-tooltip content="含特殊教学方法课时" placement="top">
              <el-icon><InfoFilled /></el-icon>
            </el-tooltip>
          </span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="courseRemark" />
      <el-table-column label="课程学时" align="center" prop="courseHour" />
      <el-table-column label="课程累积系数R" align="center">
        <el-table-column label="课程系数R1" align="center" width="55" prop="R1" />
        <el-table-column label="课程类型系数R2" align="center" width="55" prop="R2" />
        <el-table-column label="超标准班系数R3" align="center" width="55" prop="R3" />
        <el-table-column label="特殊补贴系数R4" align="center" width="55" prop="R4" />
      </el-table-column>
      <el-table-column label="课程质量" align="center">
        <el-table-column label="学生测评分值" align="center" width="55" prop="courseQuality" />
        <el-table-column label="系数Q" align="center" width="55" prop="courseQuality" />
      </el-table-column>
      <el-table-column label="课堂教学工作量T1" align="center" prop="selfWorkload" />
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
              <el-input v-model="formData.courseName" placeholder="请输入课程名称" style="width: 75%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="授课学期" prop="courseSemester" label-position="top">
              <el-select v-model="formData.courseSemester" placeholder="请选择授课学期" style="width: 75%">
                <el-option label="第一学期" value="第一学期" />
                <el-option label="第二学期" value="第二学期" />
                <el-option label="第三学期" value="第三学期" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="授课专业" prop="courseMajor" label-position="top">
              <el-input v-model="formData.courseMajor" placeholder="请输入授课专业" style="width: 75%" />
            </el-form-item>
          </el-col>

          <!-- 第二行 -->
          <el-col :span="8">
            <el-form-item label="授课对象" prop="courseStudent" label-position="top">
              <el-cascader v-model="formData.courseStudent" :options="option1" :props="{ emitPath: false }" placeholder="请选择授课对象" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="课程类型" prop="courseType" label-position="top">
              <el-select v-model="formData.courseType" placeholder="请选择课程类型" style="width: 75%">
                <el-option label="必修课" value="必修课" />
                <el-option label="院选课" value="院选课" />
                <el-option label="校选课" value="校选课" />
                <el-option label="马来西亚分校必修课" value="马来西亚分校必修课" />
                <el-option label="马来西亚分校选修课" value="马来西亚分校选修课" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="课程性质" prop="courseNature" label-position="top">
              <el-select v-model="formData.courseNature" placeholder="请选择课程性质" style="width: 75%">
                <el-option label="理论课" value="理论课" />
                <el-option label="实验课" value="实验课" />
                <el-option label="见习课" value="见习课" />
                <el-option label="理实一体化" value="理实一体化" />
              </el-select>
            </el-form-item>
          </el-col>

          <!-- 第三行 -->
          <el-col :span="8">
            <el-form-item label="备注" prop="courseRemark" label-position="top">
              <el-input
                v-model="formData.courseRemark"
                type="textarea"
                :autosize="{ minRows: 1, maxRows: 4 }"
                resize="none"
                placeholder="请输入备注"
                style="width: 75%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="授课人数" prop="courseEnrollment" label-position="top">
              <el-input-number v-model="formData.courseEnrollment" :min="0" :step="1" style="width: 75%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="授课学时" prop="courseHour" label-position="top">
              <el-input-number v-model="formData.courseHour" :min="0" :step="1" style="width: 75%" />
            </el-form-item>
          </el-col>

          <!-- 第四行 -->
          <el-col :span="5">
            <el-form-item label="R1" prop="R1" label-position="top">
              <el-input-number v-model="formData.R1" :disabled="true" :min="0" :step="0.1" style="width: 75%" />
            </el-form-item>
          </el-col>
          <el-col :span="5">
            <el-form-item label="R2" prop="R2" label-position="top">
              <el-input-number v-model="formData.R2" :disabled="true" :min="0" :step="0.1" style="width: 75%" />
            </el-form-item>
          </el-col>
          <el-col :span="5">
            <el-form-item label="R3" prop="R3" label-position="top">
              <el-input-number v-model="formData.R3" :disabled="true" :min="0" :step="0.1" style="width: 75%" />
            </el-form-item>
          </el-col>
          <el-col :span="5">
            <el-form-item label="R4" prop="R4" label-position="top">
              <el-input-number v-model="formData.R4" :min="0" :step="0.1" style="width: 75%" />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="课程质量" prop="courseQuality" label-position="top">
              <el-input-number v-model="formData.courseQuality" :min="0" :precision="1" :step="0.1" style="width: 75%" />
            </el-form-item>
          </el-col>

          <!-- 第五行 -->
          <el-col :span="5">
            <el-form-item label="课堂教学工作量T1" prop="selfWorkload" label-position="top" style="width: 75%">
              <el-input v-model="formData.selfWorkload" :disabled="true" />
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
      <el-form :model="accidentData" label-width="120px" :disabled="!submitButtonShow">
        <el-form-item label="是否有教学事故">
          <el-radio-group v-model="accidentData.hasAccident">
            <el-radio :label="true">是</el-radio>
            <el-radio :label="false">否</el-radio>
          </el-radio-group>
        </el-form-item>

        <!-- 只有当有教学事故时，才显示下面的输入框 -->
        <template v-if="accidentData.hasAccident">
          <el-row :gutter="20" style="padding: 5px 60px">
            <el-col :span="5">
              <el-form-item label="一级教学事故次数" label-position="top">
                <el-input-number v-model="accidentData.levelOneAccident" :min="0" />
              </el-form-item>
            </el-col>

            <el-col :span="5">
              <el-form-item label="二级教学事故次数" label-position="top">
                <el-input-number v-model="accidentData.levelTwoAccident" :min="0" />
              </el-form-item>
            </el-col>

            <el-col :span="5">
              <el-form-item label="三级教学事故次数" label-position="top">
                <el-input-number v-model="accidentData.levelThreeAccident" :min="0" />
              </el-form-item>
            </el-col>

            <el-col :span="5">
              <el-form-item label="提交学院党政联席会认定的情况次数" label-position="top">
                <el-input-number v-model="accidentData.submitCount" :min="0" />
              </el-form-item>
            </el-col>
          </el-row>
        </template>
      </el-form>
    </div>
    <pre style="margin-top: 10px; color: #000000; font-size: 14px">
      备注： T1= 实际课时×R×Q； R=（R1+R2+R3+R4)；
      理实一体化课程R=？+R4（授课人数≤20人，R=1.3+R4；授课人数21~29人，R=1.4+R4；授课人数30~39人，R=1.5+R4；授课人数40~49人，R=1.6+R4；授课人数≥50人，R=1.7+R4）；
      R1:必修课程为0.5，院系选修课程为0.2，全校性选修课程为0.1；马来西亚分校必修课程为0.7，选修课程为0.4；
      R2:理论课程为1.2，实验、见习课程为0.5；
      R3:R3=N×(授课人数-标准班人数)/标准班人数；理论课标准班40人，N=0.5，实验课标准班15人，N=0.3；
      R4:全英授课：专业课程为1（不包含语言类课程）；大医班授课为1，不与特殊教学方法重复计算；新开必修课程（院内从未开设过的课程）为0.3。
    </pre>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue';
import { AccidentData1, Classroom, TeachingVO } from "@/api/annualAssess/detail/types";

const classFormRef = ref<ElFormInstance>();
const isEdited = ref(false);

const inputRefs = ref([]);

const option1 = ref([
  {
    value: '2021级',
    label: '2021级',
    children: [
      { value: '2021级本科生', label: '本科生' },
      { value: '2021级研究生', label: '研究生' },
      { value: '2021级博士生', label: '博士生' }
    ]
  },
  {
    value: '2022级',
    label: '2022级',
    children: [
      { value: '2022级本科生', label: '本科生' },
      { value: '2022级研究生', label: '研究生' },
      { value: '2022级博士生', label: '博士生' }
    ]
  }
]);

const exampleData = ref<Classroom[]>([
  {
    courseName: '例：免疫学',
    courseSemester: '第一学期',
    courseMajor: '临床医学',
    courseStudent: '2021级本科生',
    courseType: '必修课',
    courseNature: '理论课',
    courseEnrollment: 40,
    courseRemark: '全英授课（PBL1次，2学时*3=6学时）',
    courseHour: 20,
    courseQuality: 1.2,
    selfWorkload: 40.8,
    R1: 0.5,
    R2: 1.2,
    R3: 0,
    R4: 0,
    isExample: true
  }
]);

const realData = ref<Classroom[]>([]);
// 拼接在一起显示的完整数据（computed 也可以，这里简单处理）
const fullTableData = computed(() => {
  if (props.submitButtonShow) {
    return [...exampleData.value, ...realData.value];
  } else {
    return [...realData.value];
  }
});

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const initFormData: Classroom = {
  courseName: undefined,
  courseSemester: undefined,
  courseMajor: undefined,
  courseStudent: undefined,
  courseType: undefined,
  courseNature: undefined,
  courseEnrollment: undefined,
  courseRemark: undefined,
  courseHour: undefined,
  courseQuality: undefined,
  selfWorkload: undefined,
  R1: undefined,
  R2: undefined,
  R3: undefined,
  R4: undefined
};

const formData = ref<Classroom>([
  {
    courseName: '',
    courseSemester: '',
    courseMajor: '',
    courseStudent: '',
    courseType: '',
    courseNature: '',
    courseEnrollment: 0,
    courseRemark: '',
    courseHour: 0,
    courseQuality: 0,
    selfWorkload: 0,
    R1: 0,
    R2: 0,
    R3: 0,
    R4: 0
  }
]);

const accidentData = reactive({
  hasAccident: false, // 是否有教学事故，默认否
  levelOneAccident: 0, // 一级事故次数
  levelTwoAccident: 0, // 二级事故次数
  levelThreeAccident: 0, // 三级事故次数
  submitCount: 0 // 提交认定次数
});

const rules = {
  courseName: [{ required: true, message: '请输入课程名称', trigger: 'blur' }],
  courseSemester: [{ required: true, message: '请选择授课学期', trigger: 'change' }],
  courseMajor: [{ required: true, message: '请输入授课专业', trigger: 'blur' }],
  courseStudent: [{ required: true, message: '请选择授课对象', trigger: 'change' }],
  courseType: [{ required: true, message: '请选择课程类型', trigger: 'change' }],
  courseNature: [{ required: true, message: '请选择课程性质', trigger: 'change' }],
  courseEnrollment: [{ required: true, message: '请输入授课人数', trigger: 'blur' }],
  courseQuality: [{ required: true, message: '请输入课程质量', trigger: 'blur' }],
  courseHour: [
    { required: true, message: '请输入授课学时', trigger: 'blur' },
    { type: 'number', min: 1, message: '授课学时必须大于0', trigger: 'blur' }
  ]
};

const tableRowClassName = ({ rowIndex }) => {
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

const handleDelete = async (row: Classroom) => {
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

const handleUpdate = (row: Classroom) => {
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

const calculateValues = () => {
  const data = formData.value;

  // 计算R1
  let R1 = 0;
  if (data.courseType === '必修课') R1 = 0.5;
  else if (data.courseType === '院选课') R1 = 0.2;
  else if (data.courseType === '校选课') R1 = 0.1;
  else if (data.courseType === '马来西亚分校必修课') R1 = 0.7;
  else if (data.courseType === '马来西亚分校选修课') R1 = 0.4;

  // 计算R2
  let R2 = 0;
  if (data.courseNature === '理论课') R2 = 1.2;
  else if (data.courseNature === '实验课' || data.courseNature === '见习课') R2 = 0.5;

  // 计算R3
  let R3 = 0;
  const enrollment = data.courseEnrollment || 0;
  if (data.courseNature === '理论课') {
    R3 = 0.5 * ((enrollment - 40) / 40);
  } else if (data.courseNature === '实验课') {
    R3 = 0.3 * ((enrollment - 15) / 15);
  }

  // R4直接拿已有的
  const R4 = data.R4 || 0;

  // 计算总R
  let R = R1 + R2 + R3 + R4;

  // 特殊情况：理实一体化
  if (data.courseNature === '理实一体化') {
    if (enrollment <= 20) R = 1.3 + R4;
    else if (enrollment <= 29) R = 1.4 + R4;
    else if (enrollment <= 39) R = 1.5 + R4;
    else if (enrollment <= 49) R = 1.6 + R4;
    else R = 1.7 + R4;
  }

  // 最后计算T1
  const courseHour = data.courseHour || 0;
  const courseQuality = data.courseQuality || 0;
  const T1 = courseHour * R * courseQuality;

  // 更新到表单
  formData.value.R1 = R1;
  formData.value.R2 = R2;
  formData.value.R3 = R3.toFixed(1);
  formData.value.R4 = R4;
  formData.value.courseQuality = courseQuality;
  formData.value.selfWorkload = T1.toFixed(1); // 保留1位小数
};

const collectData = () => ({
  part1: JSON.parse(JSON.stringify(realData.value)),
  part2: JSON.parse(JSON.stringify(accidentData))
});

watch(
  [
    () => formData.value.courseType,
    () => formData.value.courseNature,
    () => formData.value.courseEnrollment,
    () => formData.value.courseStudent,
    () => formData.value.R4,
    () => formData.value.courseHour,
    () => formData.value.courseQuality
  ],
  () => {
    calculateValues();
  },
  { immediate: true }
);

onMounted(() => {});

const props = defineProps<{
  submitButtonShow: string;
  data: {
    part1: Classroom[];
    part2: AccidentData1;
  };
}>();

watch(
  () => props.data,
  (newData) => {
    if (newData) {
      console.log('✅ newData:', newData);
      const parsedData = JSON.parse(newData);
      console.log('✅ newData:', parsedData);
      realData.value = parsedData.part1;
      Object.assign(accidentData, parsedData.part2);
    }
  },
  { immediate: true, deep: true }
);

defineExpose({ collectData });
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
