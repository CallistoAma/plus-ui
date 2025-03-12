<template>
  <el-collapse v-model="activeNames" :style="{ width: '100%' }" @change="handleChange">
    <!-- 基本信息 -->
    <el-collapse-item name="1">
      <template #title>
        <b style="font-size: 18px">基本信息</b>
      </template>
      <el-form
        ref="basicInfoFormRef"
        :model="basicInfo"
        :rules="rules.basicInfoRules"
        label-width="auto"
        :disabled="disabled"
        style="padding: 20px 50px"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="姓名" prop="name">
              <el-input v-model="basicInfo.name" placeholder="请填写姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="性别" prop="gender">
              <el-select v-model="basicInfo.gender" placeholder="请选择性别">
                <el-option v-for="dict in resume_user_sex" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="单位" prop="organization">
              <el-input v-model="basicInfo.organization" placeholder="请填写单位" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="科室" prop="department">
              <!-- <el-input v-model="basicInfo.department" placeholder="请填写科室" /> -->
              <el-tree-select
                v-model="basicInfo.department"
                :data="treeData"
                placeholder="请选择科室"
                filterable
                style="width: 300px"
                disabled
                @node-click="handleSelect1"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="职务" prop="position">
              <el-input v-model="basicInfo.position" placeholder="请填写职务" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="职称" prop="title">
              <el-select v-model="basicInfo.title" placeholder="请填写职称" clearable>
                <el-option v-for="dict in resume_position_title" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="手机号码" prop="telephone">
              <el-input v-model="basicInfo.telephone" placeholder="请填写手机号码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="basicInfo.email" placeholder="请填写邮箱" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出生年月" prop="birth">
              <el-date-picker v-model="basicInfo.birth" type="month" format="YYYY年MM月" value-format="YYYY年M月" placeholder="请选择出生年月" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="研究方向" prop="researchDirection">
              <el-input v-model="basicInfo.researchDirection" placeholder="请填写研究方向" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="地址" prop="address">
              <el-input v-model="basicInfo.address" placeholder="请填写地址" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮编" prop="postcode">
              <el-input v-model="basicInfo.postcode" placeholder="请填写邮编" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="电子签名">
              <template v-if="basicInfo.signatureOssId">
                <span>已上传</span>
              </template>
              <template v-else>
                <span>未上传</span>
              </template>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否获得GCP证书" prop="isGcp">
              <el-select v-model="basicInfo.isGcp" placeholder="是否参加GCP知识培训">
                <el-option v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="GCP证书">
              <template v-if="basicInfo.gcpOssId">
                <span>已上传</span>
              </template>
              <template v-else>
                <span>未上传</span>
              </template>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="参加GCP知识培训" prop="isGcpTrain">
              <el-select v-model="basicInfo.isGcpTrain" placeholder="是否参加GCP知识培训">
                <el-option v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item v-if="basicInfo.isGcpTrain === 1" label="GCP知识培训情况" prop="gcp_train_type">
              <el-select v-model="basicInfo.gcpTrainType" placeholder="GCP知识培训情况">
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
      <el-form ref="eduForm" :model="basicInfo.eduExperienceList" :rules="rules" label-width="auto" :disabled="disabled">
        <el-row v-for="(edu, index) in basicInfo.eduExperienceList" :key="index" :gutter="20" justify="center" align="middle">
          <el-col :span="5">
            <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
              <el-date-picker
                v-model="edu.beginDate"
                type="month"
                format="YYYY年MM月"
                value-format="YYYY年M月"
                placeholder="选择月份"
                @change="(value) => handleStartDateChange(value, 'eduExperienceList', index)"
              />
            </el-form-item>
          </el-col>
          <el-col :span="5">
            <el-form-item label="结束时间" :prop="`[${index}].endDate`">
              <el-date-picker
                v-model="edu.endDate"
                type="month"
                format="YYYY年MM月"
                value-format="YYYY年M月"
                :disabled-date="(time) => disabledDate(time, 'eduExperienceList', index)"
                placeholder="选择月份"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="学校" :prop="`[${index}].school`">
              <el-input v-model="edu.school" placeholder="请填写学校" />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="学位" :prop="`[${index}].degree`">
              <el-select v-model="edu.degree" placeholder="请选择学位" clearable>
                <el-option v-for="dict in resume_degee" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="导师" :prop="`[${index}].mentor`">
              <el-input v-model="edu.mentor" placeholder="请填写导师" />
            </el-form-item>
          </el-col>
          <el-col :span="1">
            <el-form-item>
              <el-button type="primary" icon="el-icon-plus" @click="addEduExperienceAtIndex(index)"></el-button>
            </el-form-item>
          </el-col>
          <el-col :span="1">
            <el-form-item>
              <el-button type="danger" icon="el-icon-delete" @click="removeEduExperience(index)"></el-button>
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
      <el-form ref="workForm" :model="basicInfo.workExperienceList" :rules="rules" label-width="auto" :disabled="disabled">
        <el-row v-for="(work, index) in basicInfo.workExperienceList" :key="index" :gutter="20" justify="center" align="middle">
          <el-col :span="5">
            <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
              <el-date-picker
                v-model="work.beginDate"
                type="month"
                format="YYYY年MM月"
                value-format="YYYY年M月"
                placeholder="选择月份"
                @change="(value) => handleStartDateChange(value, 'workExperienceList', index)"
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
                :disabled-date="(time) => disabledDate(time, 'workExperienceList', index)"
                placeholder="选择月份"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="单位" :prop="`[${index}].organization`">
              <el-input v-model="work.organization" placeholder="请填写单位" />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="科室" :prop="`[${index}].department`">
              <el-input v-model="work.department" placeholder="请填写科室" />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="职务" :prop="`[${index}].position`">
              <el-input v-model="work.position" placeholder="请填写职务" />
            </el-form-item>
          </el-col>
          <el-col :span="1">
            <el-form-item>
              <el-button type="primary" icon="el-icon-plus" @click="addWorkExperienceAtIndex(index)"></el-button>
            </el-form-item>
          </el-col>
          <el-col :span="1">
            <el-form-item>
              <el-button type="danger" icon="el-icon-delete" @click="removeWorkExperience(index)"></el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-collapse-item>

    <!-- 临床研究经历 -->
    <el-collapse-item name="4">
      <template #title>
        <b style="font-size: 18px">临床研究经历</b>
      </template>
      <el-form
        ref="clinicalForm"
        :model="basicInfo.clinicalExperienceList"
        :rules="clinicalRules"
        label-width="auto"
        :disabled="disabled"
        style="margin: 10px"
      >
        <el-row v-for="(clinical, index) in basicInfo.clinicalExperienceList" :key="index" align="middle" class="mb-2">
          <el-col :span="4.5">
            <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
              <el-date-picker
                v-model="clinical.beginDate"
                type="month"
                format="YYYY年MM月"
                value-format="YYYY年M月"
                placeholder="选择月份"
                @change="(value) => handleStartDateChange(value, 'clinicalExperienceList', index)"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4.5">
            <el-form-item label="结束时间" :prop="`[${index}].endDate`">
              <el-date-picker
                v-model="clinical.endDate"
                type="month"
                format="YYYY年MM月"
                value-format="YYYY年M月"
                :disabled-date="(time) => disabledDate(time, 'clinicalExperienceList', index)"
                placeholder="选择月份"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4.5">
            <el-form-item label="单位" :prop="`[${index}].organization`">
              <el-input v-model="clinical.organization" placeholder="请填写单位" />
            </el-form-item>
          </el-col>
          <el-col :span="4.5">
            <el-form-item label="项目名称" :prop="`[${index}].projectName`">
              <el-input v-model="clinical.projectName" placeholder="请填写项目名称" />
            </el-form-item>
          </el-col>
          <el-col :span="1" style="margin-left: 10px">
            <el-form-item>
              <el-button type="primary" icon="el-icon-plus" @click="addClinicalAtIndex(index)"></el-button>
            </el-form-item>
          </el-col>
          <el-col :span="1">
            <el-form-item>
              <el-button type="danger" icon="el-icon-delete" @click="removeClinical(index)"></el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-collapse-item>

    <!-- 成果 -->
    <el-collapse-item name="5">
      <template #title>
        <b style="font-size: 18px">成果</b>
      </template>
      <el-form ref="awardForm" :model="basicInfo.awardList" :rules="AwardRules" label-width="auto" :disabled="disabled">
        <el-row v-for="(award, index) in basicInfo.awardList" :key="index" :gutter="20" align="middle">
          <el-col :span="5">
            <el-form-item label="获得时间" :prop="`[${index}].beginDate`">
              <el-date-picker v-model="award.beginDate" type="month" format="YYYY年MM月" value-format="YYYY年M月" placeholder="选择月份" />
            </el-form-item>
          </el-col>
          <el-col :span="9">
            <el-form-item label="奖项名称" :prop="`[${index}].name`">
              <el-input v-model="award.name" placeholder="请填写奖项名称" />
            </el-form-item>
          </el-col>
          <el-col :span="1">
            <el-form-item>
              <el-button type="primary" icon="el-icon-plus" @click="addAwardAtIndex(index)"></el-button>
            </el-form-item>
          </el-col>
          <el-col :span="1">
            <el-form-item>
              <el-button type="danger" icon="el-icon-delete" @click="removeAward(index)"></el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-collapse-item>

    <!-- 学术任职 -->
    <el-collapse-item name="6">
      <template #title>
        <b style="font-size: 18px">学术任职</b>
      </template>
      <el-form ref="positionForm" :model="basicInfo.academicPositionList" :rules="positionRules" label-width="auto" :disabled="disabled">
        <el-row v-for="(position, index) in basicInfo.academicPositionList" :key="index" :gutter="20" align="middle">
          <el-col :span="5">
            <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
              <el-date-picker
                v-model="position.beginDate"
                type="month"
                format="YYYY年MM月"
                value-format="YYYY年M月"
                placeholder="选择月份"
                @change="(value) => handleStartDateChange(value, 'academicPositionList', index)"
              />
            </el-form-item>
          </el-col>
          <el-col :span="5">
            <el-form-item label="结束时间" :prop="`[${index}].endDate`">
              <el-date-picker
                v-model="position.endDate"
                type="month"
                format="YYYY年MM月"
                value-format="YYYY年M月"
                :disabled-date="(time) => disabledDate(time, 'academicPositionList', index)"
                placeholder="选择月份"
              />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="单位" :prop="`[${index}].organization`">
              <el-input v-model="position.organization" placeholder="请填写单位" />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="职务" :prop="`[${index}].position`">
              <el-input v-model="position.position" placeholder="请填写职务" />
            </el-form-item>
          </el-col>
          <el-col :span="1">
            <el-form-item>
              <el-button type="primary" icon="el-icon-plus" @click="addAcademicPositionAtIndex(index)"></el-button>
            </el-form-item>
          </el-col>
          <el-col :span="1">
            <el-form-item>
              <el-button type="danger" icon="el-icon-delete" @click="removeAcademicPosition(index)"></el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-collapse-item>
  </el-collapse>
</template>
<script setup lang="ts">
import { computed, PropType, reactive, ref } from 'vue';
import { AcademicPositionVo, AwardVo, EduExperienceVo, ResumeVO, WorkExperienceVo } from '@/api/resume/resumeList/types';
import { addResume, updateResume } from '@/api/resume/resumeList/index';
import { listDept, getDept } from '@/api/system/dept';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { resume_user_sex } = toRefs<any>(proxy?.useDict('resume_user_sex')); //性别
const { member_yes_no } = toRefs<any>(proxy?.useDict('member_yes_no')); //是否
const { resume_gcp_train_type } = toRefs<any>(proxy?.useDict('resume_gcp_train_type')); //GCP知识培训
const { resume_position_title } = toRefs<any>(proxy?.useDict('resume_position_title')); //职称
const { resume_degee } = toRefs<any>(proxy?.useDict('resume_degee')); //学位
const basicInfoFormRef = ref<ElFormInstance>();
const workForm = ref<ElFormInstance>();
const eduForm = ref<ElFormInstance>();
const awardForm = ref<ElFormInstance>();
const clinicalForm = ref<ElFormInstance>();
const positionForm = ref<ElFormInstance>();
const options = ref([]); // 存储接口返回的选项数据
// 接收父组件传递的 `basicInfo` 和 `disabled` 属性
const props = defineProps({
  basicInfo: {
    type: Object as PropType<ResumeVO>,
    required: true
  },
  disabled: {
    type: Boolean,
    default: false
  }
});
const queryParams = ref<Record<string, any>>({
  pageNum: 1,
  pageSize: 10,
  userName: '',
  nickName: '',
  taskId: ''
});
// 定义事件，用于向父组件传递数据
const emit = defineEmits(['updateBasicInfo', 'basicInfoFormRef']);

// 本地状态，用于编辑表单数据
const localBasicInfo = reactive<ResumeVO>({ ...props.basicInfo });

// 监听 localBasicInfo 的变化并向父组件同步更新
watch(
  localBasicInfo,
  (newVal) => {
    emit('updateBasicInfo', newVal);
  },
  { deep: true }
);

// 监听表单变化的通用函数
const watchForm = (formRef, eventName) => {
  watch(
    () => formRef.value,
    (newVal) => {
      emit(eventName, newVal);
    },
    { immediate: true }
  );
};

// 监听各个表单的变化
watchForm(basicInfoFormRef, 'basicInfoFormRef');
watchForm(workForm, 'workForm');
watchForm(eduForm, 'eduForm');
watchForm(awardForm, 'awardForm');
watchForm(clinicalForm, 'clinicalForm');
watchForm(positionForm, 'positionForm');

// const disabled = ref(false);
const parseDate = (dateString) => {
  // 使用正则匹配 'YYYY年MM月' 格式
  const parts = dateString.match(/(\d{4})年(\d{1,2})月/);
  if (parts) {
    const year = parseInt(parts[1], 10);
    const month = parseInt(parts[2], 10) - 1;
    return new Date(year, month, 1);
  }
  return null;
};

// 通用禁用日期方法，检查结束日期是否早于开始日期
const disabledDate = (time, listName, index) => {
  const beginDate = parseDate(props.basicInfo[listName][index].beginDate);
  return beginDate ? time.getTime() < beginDate.getTime() : false;
};

const handleStartDateChange = (value, listName, index) => {
  const startDate = parseDate(value);
  const endDate = parseDate(props.basicInfo[listName][index].endDate);

  // 如果结束日期在新开始日期之前，则重置结束日期
  if (startDate && endDate && endDate.getTime() < startDate.getTime()) {
    props.basicInfo[listName][index].endDate = ''; // 重置结束日期
  }
};
const rules = computed(() => {
  const eduRules = {};
  props.basicInfo.eduExperienceList.forEach((edu, index) => {
    eduRules[`[${index}].beginDate`] = [{ required: true, message: '开始时间必填', trigger: 'change' }];
    eduRules[`[${index}].endDate`] = [{ required: true, message: '结束时间晚于开始时间，必填', trigger: 'change' }];
    eduRules[`[${index}].school`] = [{ required: true, message: '学校必填', trigger: 'blur' }];
    eduRules[`[${index}].degree`] = [{ required: true, message: '学位必填', trigger: 'blur' }];
    eduRules[`[${index}].mentor`] = [{ required: true, message: '导师必填', trigger: 'blur' }];
  });

  const workRules = {};
  props.basicInfo.workExperienceList.forEach((work, index) => {
    workRules[`[${index}].beginDate`] = [{ required: true, message: '开始时间必填', trigger: 'change' }];
    workRules[`[${index}].endDate`] = [{ required: true, message: '结束时间必填', trigger: 'change' }];
    workRules[`[${index}].organization`] = [{ required: true, message: '单位必填', trigger: 'blur' }];
    workRules[`[${index}].department`] = [{ required: true, message: '科室必填', trigger: 'blur' }];
    workRules[`[${index}].position`] = [{ required: true, message: '职务必填', trigger: 'blur' }];
  });

  return {
    basicInfoRules: {
      name: [{ required: true, message: '姓名必填', trigger: 'blur' }],
      gender: [{ required: true, message: '性别必填', trigger: 'change' }],
      organization: [{ required: true, message: '单位必填', trigger: 'blur' }],
      department: [{ required: true, message: '科室必填', trigger: 'blur' }],
      isGcp: [{ required: true, message: '是否有Gcp证书必填', trigger: ['blur', 'change'] }],
      isGcpTrain: [{ required: true, message: '是否参加GCP知识培训必填', trigger: ['blur', 'change'] }],
      email: [
        { required: true, message: '邮箱必填', trigger: 'blur' },
        { type: 'email', message: '请输入有效的邮箱', trigger: ['blur', 'change'] }
      ],
      telephone: [{ pattern: /^1[3-9]\d{9}$/, message: '请输入有效的手机号码', trigger: ['blur', 'change'] }],
      postcode: [{ pattern: /^[0-9]{6}$/, message: '请输入有效的邮编', trigger: ['blur', 'change'] }]
    },
    ...eduRules,
    ...workRules
  };
});
// 通用校验规则生成函数
const createValidationRules = (list, rules) => {
  const ruleSet = {};
  list.forEach((item, index) => {
    const isAnyFieldFilled = rules.some((rule) => item[rule]);

    rules.forEach((rule) => {
      let message;
      switch (rule) {
        case 'beginDate':
          message = '开始时间必填';
          break;
        case 'endDate':
          message = '结束时间必填';
          break;
        case 'organization':
          message = '单位必填';
          break;
        case 'projectName':
          message = '项目名称必填';
          break;
        case 'name':
          message = '奖项名称必填';
          break;
        case 'position':
          message = '职位名称必填';
          break;
        default:
          message = `${rule}必填`;
      }
      ruleSet[`[${index}].${rule}`] = isAnyFieldFilled ? [{ required: true, message, trigger: 'change' }] : [];
    });
  });
  return ruleSet;
};

// 动态校验规则
const clinicalRules = computed(() => {
  // 如果 basicInfo 或 clinicalExperienceList 不存在，则返回空数组
  const list = props.basicInfo?.clinicalExperienceList || [];
  return createValidationRules(list, ['beginDate', 'endDate', 'organization', 'projectName']);
});

// 监听数据变化，清除校验状态
watch(
  () => props.basicInfo?.clinicalExperienceList || [], // 确保监听时不出现 null
  (newList, oldList) => {
    if (!newList || !oldList) return; // 若数据不存在则直接返回

    newList.forEach((clinical, index) => {
      const isEmpty = !clinical?.beginDate && !clinical?.endDate && !clinical?.organization && !clinical?.projectName;

      if (isEmpty && oldList[index]) {
        // 清除该条目的所有校验状态，确保表单存在再操作
        clinicalForm.value?.clearValidate(`[${index}].beginDate`);
        clinicalForm.value?.clearValidate(`[${index}].endDate`);
        clinicalForm.value?.clearValidate(`[${index}].organization`);
        clinicalForm.value?.clearValidate(`[${index}].projectName`);
      }
    });
  },
  { deep: true }
);

const AwardRules = computed(() => {
  return createValidationRules(props.basicInfo.awardList, ['beginDate', 'name']);
});
watch(
  () => props.basicInfo.awardList,
  (newList, oldList) => {
    newList.forEach((award, index) => {
      const isEmpty = !award.beginDate && !award.name;
      if (isEmpty && oldList[index]) {
        // 清除该条目的所有校验状态
        awardForm.value?.clearValidate(`[${index}].beginDate`);
        awardForm.value?.clearValidate(`[${index}].name`);
      }
    });
  },
  { deep: true }
);

const positionRules = computed(() => {
  return createValidationRules(props.basicInfo.academicPositionList, ['beginDate', 'endDate', 'organization', 'position']);
});
watch(
  () => props.basicInfo.academicPositionList || [],
  (newList, oldList) => {
    newList.forEach((position, index) => {
      const isEmpty = !position.beginDate && !position.endDate && !position.organization && !position.position;
      if (isEmpty && oldList[index]) {
        positionForm.value?.clearValidate(`[${index}].beginDate`);
        positionForm.value?.clearValidate(`[${index}].endDate`);
        positionForm.value?.clearValidate(`[${index}].organization`);
        positionForm.value?.clearValidate(`[${index}].position`);
      }
    });
  },
  { deep: true }
);
const activeNames = ref(['1', '2', '3', '4', '5', '6']);
const handleChange = (val: string[]) => {
  // 处理折叠面板的状态变化
};

const addEduExperienceAtIndex = (index: number) => {
  props.basicInfo.eduExperienceList.splice(
    index + 1,
    0,
    reactive<EduExperienceVo>({
      beginDate: '',
      endDate: '',
      school: '',
      degree: '',
      mentor: ''
    })
  );
};

const removeEduExperience = async (index: number) => {
  if (props.basicInfo.eduExperienceList.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该教育经历？`);
    props.basicInfo.eduExperienceList.splice(index, 1);
  }
};

const addWorkExperienceAtIndex = (index: number) => {
  props.basicInfo.workExperienceList.splice(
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
const treeData = ref([]); // 树形结构数据
// 将扁平数据转换为树结构的函数
const buildTree = (data: any[], parentId = 0) => {
  return data
    .filter((item) => item.parentId === parentId)
    .map((item) => ({
      value: item.deptName,
      label: item.deptName,
      director: item.deptId,
      children: buildTree(data, item.deptId)
    }));
};
// 获取数据并处理成树形结构
const fetchOptions = async () => {
  try {
    const res = await listDept(queryParams.value);
    options.value = res.data;
    treeData.value = buildTree(options.value); // 转换为树结构
  } catch (error) {
    console.error('获取数据失败：', error);
  }
};
// 选中选项后的回调
const handleSelect1 = async (item) => {
  props.basicInfo.department = item.label;
};
const removeWorkExperience = async (index: number) => {
  if (props.basicInfo.workExperienceList.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该工作经历？`);
    props.basicInfo.workExperienceList.splice(index, 1);
  }
};

const addAwardAtIndex = (index: number) => {
  props.basicInfo.awardList.splice(
    index + 1,
    0,
    reactive<AwardVo>({
      beginDate: '',
      name: ''
    })
  );
};
const addClinicalAtIndex = (index: number) => {
  props.basicInfo.clinicalExperienceList.splice(
    index + 1,
    0,
    reactive<AwardVo>({
      beginDate: '',
      name: ''
    })
  );
};
const removeClinical = async (index: number) => {
  if (props.basicInfo.clinicalExperienceList.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该临床研究经历？`);
    props.basicInfo.clinicalExperienceList.splice(index, 1);
  }
};
const removeAward = async (index: number) => {
  if (props.basicInfo.awardList.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该成果？`);
    props.basicInfo.awardList.splice(index, 1);
  }
};

const addAcademicPositionAtIndex = (index: number) => {
  props.basicInfo.academicPositionList.splice(
    index + 1,
    0,
    reactive<AcademicPositionVo>({
      beginDate: '',
      endDate: '',
      organization: '',
      position: ''
    })
  );
};

const removeAcademicPosition = async (index: number) => {
  if (props.basicInfo.academicPositionList.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该学术任职？`);
    props.basicInfo.academicPositionList.splice(index, 1);
  }
};
onMounted(() => {
  fetchOptions();
});
</script>
<style scoped lang="scss"></style>
