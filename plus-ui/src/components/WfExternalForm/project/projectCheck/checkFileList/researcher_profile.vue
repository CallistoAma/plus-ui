<template>
  <div class="p-2">
    <el-card v-loading="loading" style="margin: 10px 10px; padding: 20px 50px; flex: 1">
      <h3 style="text-align: center">主要研究者简历</h3>
      <el-collapse v-model="activeNames" @change="handleChange">
        <!-- 基本信息 -->
        <el-collapse-item name="1">
          <template #title>
            <b style="font-size: 18px">基本信息</b>
          </template>
          <el-form
            ref="basicInfoFormRef"
            :model="basicInfo.projectDocInfo"
            :rules="rules.basicInfoRules"
            label-width="auto"
            :disabled="disabled"
            style="padding: 20px 50px"
          >
            <el-row :gutter="20">
              <el-col :span="8">
                <el-form-item label="姓名" prop="researcherName">
                  <el-input v-model="basicInfo.projectDocInfo.researcherName" placeholder="请填写姓名" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="性别" prop="gender">
                  <el-select v-model="basicInfo.projectDocInfo.gender" placeholder="请填写性别" clearable>
                    <el-option v-for="dict in sys_user_sex" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="出生年月" prop="birth">
                  <el-date-picker
                    v-model="basicInfo.projectDocInfo.birth"
                    type="month"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    placeholder="请选择出生年月"
                    :style="{ width: '300px' }"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="单位" prop="organization">
                  <el-input v-model="basicInfo.projectDocInfo.organization" placeholder="请填写现工作单位" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="部门" prop="department">
                  <el-input v-model="basicInfo.projectDocInfo.department" placeholder="请填写现工作部门" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="地址" prop="address">
                  <el-input v-model="basicInfo.projectDocInfo.address" placeholder="请填写地址" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="邮编" prop="postcode">
                  <el-input v-model="basicInfo.projectDocInfo.postcode" placeholder="请填写邮编" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="职务" prop="position">
                  <el-input v-model="basicInfo.projectDocInfo.position" placeholder="请填写职务" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="职称" prop="title">
                  <el-select v-model="basicInfo.projectDocInfo.title" placeholder="请填写职称" clearable>
                    <el-option v-for="dict in resume_position_title" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="电话" prop="telephone">
                  <el-input v-model="basicInfo.projectDocInfo.telephone" placeholder="请填写电话" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="邮箱" prop="email">
                  <el-input v-model="basicInfo.projectDocInfo.email" placeholder="请填写邮箱" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="是否获得GCP证书" prop="isGcp">
                  <el-select v-model="basicInfo.projectDocInfo.isGcp" placeholder="是否参加GCP知识培训">
                    <el-option v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item v-if="basicInfo.projectDocInfo.isGcp === 1" label="GCP知识培训情况" prop="gcp_train_type">
                  <el-select v-model="basicInfo.projectDocInfo.gcpTrainType" placeholder="GCP知识培训情况">
                    <el-option v-for="dict in resume_gcp_train_type" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-collapse-item>

        <!-- 教育经历 -->
        <el-collapse-item name="2">
          <template #title>
            <b style="font-size: 18px">教育经历</b>
          </template>
          <el-form
            ref="eduForm"
            :model="basicInfo.projectDocInfo.educationExperience"
            :rules="rules.basicInfoRules"
            label-width="auto"
            :disabled="disabled"
            style="padding: 20px 50px"
          >
            <el-row :gutter="20">
              <el-col :span="8">
                <el-form-item label="学校名称" prop="schoolName">
                  <el-input v-model="basicInfo.projectDocInfo.educationExperience.schoolName" placeholder="学校名称" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="学位" prop="academicDegee">
                  <el-select v-model="basicInfo.projectDocInfo.educationExperience.academicDegee" placeholder="学位" clearable>
                    <el-option v-for="dict in resume_degee" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="获取时间" prop="time">
                  <el-date-picker
                    v-model="basicInfo.projectDocInfo.educationExperience.time"
                    type="month"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    placeholder="获取时间"
                    :style="{ width: '300px' }"
                  />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-collapse-item>

        <!-- 工作经历 -->
        <el-collapse-item name="3">
          <template #title>
            <b style="font-size: 18px">工作经历</b>
          </template>
          <el-form
            ref="workForm"
            :model="basicInfo.projectDocInfo.workExperience"
            :rules="rules"
            label-width="auto"
            :disabled="disabled"
            style="margin: 10px"
          >
            <el-row v-for="(work, index) in basicInfo.projectDocInfo.workExperience" :key="index" align="middle" class="mb-2">
              <el-col :span="5">
                <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
                  <el-date-picker
                    v-model="work.beginDate"
                    type="month"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    @change="(value) => handleStartDateChange(value, 'workExperience', index)"
                    placeholder="选择月份"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="5">
                <el-form-item label="结束时间" :prop="`[${index}].endDate`">
                  <el-date-picker
                    v-model="work.endDate"
                    type="month"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    :disabled-date="(time) => disabledDate(time, 'workExperience', index)"
                    placeholder="选择月份"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="5">
                <el-form-item label="单位" :prop="`[${index}].organization`">
                  <el-input v-model="work.organization" placeholder="请填写单位" />
                </el-form-item>
              </el-col>

              <el-col :span="5">
                <el-form-item label="职务" :prop="`[${index}].position`">
                  <el-input v-model="work.position" placeholder="请填写职务" />
                </el-form-item>
              </el-col>
              <el-col :span="1">
                <el-form-item style="margin-left: 6px">
                  <el-button type="primary" icon="Plus" @click="addWorkExperienceAtIndex(index)"></el-button>
                </el-form-item>
              </el-col>
              <el-col :span="1">
                <el-form-item>
                  <el-button type="danger" icon="Delete" @click="removeWorkExperience(index)"></el-button>
                </el-form-item>
              </el-col>
              <el-divider border-style="dashed" />
            </el-row>
          </el-form>
        </el-collapse-item>

        <!-- 临床研究经验 -->
        <el-collapse-item name="4">
          <template #title>
            <b style="font-size: 18px">临床研究经验</b>
          </template>
          <el-form
            ref="researchForm"
            :model="basicInfo.projectDocInfo.clinicalExperience"
            :rules="rules"
            label-width="auto"
            :disabled="disabled"
            style="margin: 10px"
          >
            <el-row v-for="(research, index) in basicInfo.projectDocInfo.clinicalExperience" :key="index" align="middle" class="mb-2">
              <el-col :span="5">
                <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
                  <el-date-picker
                    v-model="research.beginDate"
                    type="month"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    @change="(value) => handleStartDateChange(value, 'clinicalExperience', index)"
                    placeholder="选择月份"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="5">
                <el-form-item label="结束时间" :prop="`[${index}].endDate`">
                  <el-date-picker
                    v-model="research.endDate"
                    type="month"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    :disabled-date="(time) => disabledDate(time, 'clinicalExperience', index)"
                    placeholder="选择月份"
                  />
                </el-form-item>
              </el-col>
              <!-- 研究内容单独占一行 -->
              <el-col :span="12">
                <el-form-item label="研究内容" :prop="`[${index}].content`">
                  <el-input type="textarea" :rows="2" v-model="research.content" placeholder="请填写研究内容" />
                </el-form-item>
              </el-col>

              <el-col :span="0.5" style="margin-left: 6px">
                <el-form-item>
                  <el-button type="primary" icon="Plus" @click="addResearchAtIndex(index)"></el-button>
                </el-form-item>
              </el-col>
              <el-col :span="0.5" style="margin-left: 3px">
                <el-form-item>
                  <el-button type="danger" icon="Delete" @click="removeResearch(index)"></el-button>
                </el-form-item>
              </el-col>
              <el-divider border-style="dashed" />
            </el-row>
          </el-form>
        </el-collapse-item>
      </el-collapse>
      <div class="dialog-footer" style="text-align: center; width: 100%; margin: 20px">
        <el-button type="primary" :disabled="disabled" style="width: 100px" @click="handleSubmit"> 提交 </el-button>
        <el-button :disabled="disabled" style="width: 100px" @click="handleCancel"> 取消 </el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { docQuery, ProjectData, ProjectInfoVo } from '@/api/project/projectCheck/fileList/types';
import { commit, getDoc } from '@/api/project/projectCheck/fileList';
import { ClinicalExperienceVo, ResumeVo, WorkExperienceVo } from '@/api/project/projectCheck/checkFileList/researcher_profile/types';
const basicInfoFormRef = ref<ElFormInstance>();
const eduForm = ref<ElFormInstance>();
const workForm = ref<ElFormInstance>();
const researchForm = ref<ElFormInstance>();
const loading = ref(true);
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const disabled = ref(false);
// 引入字典
const { sys_user_sex } = toRefs<any>(proxy?.useDict('sys_user_sex')); //性别
const { resume_gcp_train_type } = toRefs<any>(proxy?.useDict('resume_gcp_train_type')); //是否
const { resume_degee } = toRefs<any>(proxy?.useDict('resume_degee')); //学位
const { member_yes_no } = toRefs<any>(proxy?.useDict('member_yes_no')); //是否
const { resume_position_title } = toRefs<any>(proxy?.useDict('resume_position_title')); //职称

// 使用 ResumeVO 作为表单的基础数据结构
const queryData = proxy.$route.query as docQuery;
const getDocData = async () => {
  loading.value = true;
  const res = await getDoc(queryData);
  projectData.value = res.data;
  if (projectData.value.projectDocInfo != null) {
    basicInfo.value.projectDocInfo = projectData.value.projectDocInfo;
  }
  basicInfo.value.projectInfo = projectData.value.projectInfo;
  loading.value = false;
};

const projectInfo = ref<ProjectInfoVo>({
  name: '', //"测试项目"
  researchType: [], //研究类型
  dept: '', //"科室"
  researcher: '' //"研究人员"
});
const projectDocInfo = ref<ResumeVo>({
  researcherName: '', // 姓名，必须
  gender: '', // 姓名，必须
  birth: '', // 出生年月，必须
  position: '', // 职务，必须
  title: '', // 职务，必须
  organization: '', // 单位，必须
  department: '', // 科室，必须
  telephone: '', // 电话，必须
  email: '', // 邮箱，必须
  address: '', // 地址，必须
  postcode: '', // 邮编，必须
  isGcp: undefined, // 是否获得GCP证书，必须
  isGcpTrain: undefined, // 是否获GCP知识培训，必须: undefined,                          // 是否获得GCP证书，必须
  gcpTrainType: undefined, // GCP知识培训情况，必须
  educationExperience: {
    schoolName: '', // 学校名称，必须
    academicDegee: '', // 学位，必须
    time: '' // 获取时间，必须
  }, //教育经历
  workExperience: [
    {
      date: [], // 开始时间，必须
      organization: '', // 单位，必须
      department: '', // 科室，必须
      position: ''
    }
  ], // 工作经历列表，必须
  clinicalExperience: [
    {
      date: [], // 开始时间，必须
      title: '', // 标题，必须
      content: '' // 内容，必须
    }
  ] // 工作经历列表，必须
});
const basicInfo = ref({
  projectDocInfo: projectDocInfo,
  projectInfo: projectInfo
});
const projectData = reactive<ProjectData>({
  id: '',
  projectId: '',
  applyId: '',
  type: '', // 或 'TYPE_2' 或 'TYPE_3'，取决于默认情况
  ossId: '',
  data: '',
  version: '',
  versionDate: null,
  editRemark: '',
  reviewRemark: '',
  status: '',
  projectInfo: projectInfo,
  projectDocInfo: projectDocInfo
});
const parseDate = (dateString) => {
  // 检查是否是有效字符串
  if (typeof dateString !== 'string') {
    return null;
  }
  // 使用正则匹配 'YYYY年MM月' 格式
  const parts = dateString.match(/(\d{4})年(\d{1,2})月/);
  if (parts) {
    const year = parseInt(parts[1], 10);
    const month = parseInt(parts[2], 10) - 1;
    return new Date(year, month, 1);
  }

  return null; // 匹配失败则返回 null
};

// 通用禁用日期方法，检查结束日期是否早于开始日期
const disabledDate = (time, listName, index) => {
  const beginDate = parseDate(basicInfo.value.projectDocInfo[listName][index].beginDate);
  return beginDate ? time.getTime() < beginDate.getTime() : false;
};

const handleStartDateChange = (value, listName, index) => {
  const startDate = parseDate(value);
  const endDate = parseDate(basicInfo.value.projectDocInfo[listName][index].beginDate);

  // 如果结束日期在新开始日期之前，则重置结束日期
  if (startDate && endDate && endDate.getTime() < startDate.getTime()) {
    basicInfo.value.projectDocInfo[listName][index].beginDate = ''; // 重置结束日期
  }
};
const rules = computed(() => {
  const workRules = {};
  basicInfo.value.projectDocInfo.workExperience.forEach((work, index) => {
    workRules[`[${index}].beginDate`] = [{ required: true, message: '开始时间必填', trigger: 'change' }];
    workRules[`[${index}].endDate`] = [{ required: true, message: '结束时间必填', trigger: 'change' }];
    workRules[`[${index}].organization`] = [{ required: true, message: '单位必填', trigger: 'blur' }];
    workRules[`[${index}].department`] = [{ required: true, message: '科室必填', trigger: 'blur' }];
    workRules[`[${index}].position`] = [{ required: true, message: '职务必填', trigger: 'blur' }];
  });

  const researchRules = {};
  basicInfo.value.projectDocInfo.clinicalExperience.forEach((research, index) => {
    researchRules[`[${index}].beginDate`] = [{ required: true, message: '开始时间必填', trigger: 'change' }];
    researchRules[`[${index}].endDate`] = [{ required: true, message: '结束时间必填', trigger: 'change' }];
    researchRules[`[${index}].title`] = [{ required: true, message: '研究主题必填', trigger: 'blur' }];
    researchRules[`[${index}].content`] = [{ required: true, message: '研究内容必填', trigger: 'blur' }];
  });
  return {
    basicInfoRules: {
      researcherName: [{ required: true, message: '姓名必填', trigger: 'blur' }],
      gender: [{ required: true, message: '性别必填', trigger: 'blur' }],
      birth: [{ required: true, message: '出生年月必填', trigger: 'change' }],
      organization: [{ required: true, message: '单位必填', trigger: 'blur' }],
      position: [{ required: true, message: '职务必填', trigger: 'blur' }],
      title: [{ required: true, message: '职位必填', trigger: 'blur' }],
      telephone: [
        { required: true, message: '电话必填', trigger: 'blur' },
        { pattern: /^[0-9\-]{7,15}$/, message: '请输入有效的电话', trigger: ['blur', 'change'] }
      ],
      postcode: [{ pattern: /^[0-9]{6}$/, message: '请输入有效的邮编', trigger: ['blur', 'change'] }],
      schoolName: [{ required: true, message: '学校名称必填', trigger: 'blur' }],
      academicDegee: [{ required: true, message: '学位必填', trigger: 'blur' }],
      time: [{ required: true, message: '获取时间必填', trigger: 'blur' }],
      email: [
        { required: true, message: '邮箱必填', trigger: 'blur' },
        { type: 'email', message: '请输入有效的邮箱', trigger: ['blur', 'change'] }
      ],
      isGcp: [{ required: true, message: '是否获得GCP证书必填', trigger: 'blur' }]
    },
    ...workRules,
    ...researchRules
  };
});
const activeNames = ref(['1', '2', '3', '4']);
const handleChange = (val: string[]) => {
  // 处理折叠面板的状态变化
};

const addWorkExperienceAtIndex = (index: number) => {
  basicInfo.value.projectDocInfo.workExperience.splice(
    index + 1,
    0,
    reactive<WorkExperienceVo>({
      beginDate: '',
      endDate: '',
      organization: '',
      department: '',
      position: ''
    })
  );
};

const removeWorkExperience = async (index: number) => {
  if (basicInfo.value.projectDocInfo.workExperience.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该工作经历？`);
    basicInfo.value.projectDocInfo.workExperience.splice(index, 1);
  }
};

const addResearchAtIndex = (index: number) => {
  basicInfo.value.projectDocInfo.clinicalExperience.splice(
    index + 1,
    0,
    reactive<ClinicalExperienceVo>({
      beginDate: '',
      endDate: '',
      title: '',
      content: ''
    })
  );
};

const removeResearch = async (index: number) => {
  if (basicInfo.value.projectDocInfo.clinicalExperience.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该经验？`);
    basicInfo.value.projectDocInfo.clinicalExperience.splice(index, 1);
  }
};

async function handleSubmit() {
  loading.value = true;
  const validatePromises = [
    basicInfoFormRef.value?.validate(),
    workForm.value?.validate(),
    eduForm.value?.validate(),
    researchForm.value?.validate()
  ];
  try {
    const results = await Promise.all(validatePromises.map((p) => p.catch(() => false)));
    const isValid = results.every((result) => result === true);
    if (!isValid) {
      proxy?.$modal.msgError('请检查表单信息！');
      loading.value = false;
      return; // 直接退出，不再提交表单
    }
    projectData.value.projectDocInfo = basicInfo.value.projectDocInfo;
    await proxy?.$modal.confirm('是否确认提交研究者简历表？').finally(() => (loading.value = false));
    const res = await commit(projectData.value);
    proxy.$tab.closePage(proxy.$route);
    proxy.$router.go(-1);
    proxy?.$modal.msgSuccess('提交成功');
  } finally {
    loading.value = false; // 确保加载状态关闭
  }
}
const handleCancel = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};

onMounted(() => {
  loading.value = false;
  getDocData();
});
</script>

<style scoped lang="scss">
.mb-2 {
  margin-bottom: 20px;
}
</style>