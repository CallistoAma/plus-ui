<template>
  <div class="p-2" style="display: flex; flex-direction: column; min-height: 90vh;">
    <el-card shadow="never">
      <div style="display: flex; justify-content: space-between">
        <div>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="info" @click="submitForm('draft')">暂存
          </el-button>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="primary" @click="submitForm('submit')">提交
          </el-button>
          <el-button v-if="approvalButtonShow" :loading="buttonLoading" type="primary" @click="approvalVerifyOpen">
            审批
          </el-button>
          <el-button v-if="form && form.id && form.claimState && form.claimState!==0"
                     type="primary" @click="handleApprovalRecord">流程进度
          </el-button>
        </div>
        <div>
          <el-button style="float: right" @click="goBack()">返回</el-button>
        </div>
      </div>
    </el-card>
    <el-card shadow="never" v-if="routeParams.type !== 'add'">
      <b style="font-size: 18px">关联信息</b>
      <el-form :model="achUserForm" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="所属个人:">
              <el-input v-model="achUserForm.userNames" readonly>
                <el-tag
                  v-for="(userName, index) in achUserForm.userNames"
                  :key="index"
                  type="success"
                  size="small"
                  style="margin: 2px;"
                >
                  {{ userName }}
                </el-tag>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门:">
              <el-input v-model="achUserForm.deptNames" readonly>
                <el-tag
                  v-for="(deptName, index) in achUserForm.deptNames"
                  :key="index"
                  type="warning"
                  size="small"
                  style="margin: 2px;"
                >
                  {{ deptName }}
                </el-tag>
              </el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
    <el-card shadow="never">
      <b style="font-size: 18px">科研平台信息</b>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="机构名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入机构名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="依托单位" prop="affiliatedUnit">
              <el-select v-model="form.affiliatedUnit" placeholder="请选择依托单位" clearable filterable
                         allow-create
                         default-first-option>
                <el-option v-for="unit in affiliatedUnits" :key="unit" :label="unit" :value="unit" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="所在院系所" prop="department">
              <template v-if="isMedicalSchool">
                <el-cascader
                  style="width: 100%;"
                  :options="medicalSchoolOptions"
                  :props="{ checkStrictly: true }"
                  :model-value="departmentCascaderValue"
                  placeholder="请选择所在院系所"
                  @change="handleDepartmentChange"
                />
              </template>
              <template v-else>
                <el-input v-model="form.department" placeholder="请输入所在院系所" />
              </template>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批准部门" prop="approvalDepartment">
              <el-input v-model="form.approvalDepartment" placeholder="请输入批准部门" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="负责人" prop="leader">
              <el-input v-model="form.leader" placeholder="请输入负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批准时间" prop="approvalDate">
              <el-date-picker v-model="form.approvalDate" type="date" value-format="YYYY-MM-DD"
                              placeholder="请选择批准时间" />
            </el-form-item>
          </el-col>
        </el-row>
        <div v-for="(assessment, index) in assessmentList" :key="index" class="author-row">
          <el-row  :gutter="20">
            <el-col :span="12">
              <el-form-item label="考核年份" prop="assessmentYear">
                <el-date-picker v-model="assessment.year" type="year" value-format="YYYY"
                                placeholder="请选择考核年份" />
                &nbsp;&nbsp;&nbsp;&nbsp;
                <el-button @click="removeAssessment(index)" type="danger" icon="el-icon-delete" />
                <el-button @click="addAssessment" type="primary" icon="el-icon-plus"></el-button>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="考核结果" prop="assessmentResult">
                <el-input v-model="assessment.result" placeholder="请输入考核结果" />
              </el-form-item>
            </el-col>
          </el-row>
        </div>
        <el-form-item label="备注" prop="remarks">
          <el-input v-model="form.remarks" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>

    </el-card>
    <!-- 提交组件 -->
    <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
    <!-- 审批记录 -->
    <approvalRecord ref="approvalRecordRef" />

  </div>
</template>

<script setup lang="ts" name="PlatformClaimComponent">
import { ElButton, ElCol, ElDatePicker, ElForm, ElFormItem, ElInput, ElRow } from 'element-plus';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import { ComponentInternalInstance, nextTick, ref } from 'vue';
import { startWorkFlow } from '@/api/workflow/task';
import { getUserProfile } from '@/api/system/user';
import { AxiosResponse } from 'axios';
import { getAchHistoryLastByAchId, getAchUser } from '@/api/achievement';
import { AchievementTypeEnum, TableNameEnum } from '@/api/achievement/type';
import useUserStore from "@/store/modules/user";
import {ResearchPlatformVO} from "@/api/achievement/info/researchPlatform/type";
import {
  addResearchPlatform,
  getResearchPlatformDetail,
  updateResearchPlatform
} from "@/api/achievement/info/researchPlatform";

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const buttonLoading = ref(false);
const loading = ref(true);
const formRef = ref<ElFormInstance>();
const achUserForm = ref({
  userNames: undefined,
  deptNames: undefined
});

//路由参数
const routeParams = ref<Record<string, any>>({});
//提交流程数据
const submitFormData = ref<StartProcessBo>({
  businessId: '',
  flowCode: '',
  variables: {}
});
const getRelation = async () => {
  const res = await getAchUser(routeParams.value.id, AchievementTypeEnum.PR_REGISTRATION);
  Object.assign(achUserForm.value, res.data);
};
const taskVariables = ref<Record<string, any>>({});
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
//审批记录组件
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();

const initFormData:ResearchPlatformVO={
  affiliatedUnit: "",
  approvalDate: "",
  approvalDepartment: "",
  assessment: "",
  department: "",
  id: 0,
  leader: "",
  name: "",
  remarks: "",
  claimState:null,
}
const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值

const form = ref<ResearchPlatformVO>(initFormData);
const assessmentList = ref([
  {
    index: 0,
    year: '',
    result: ''
  }
]);

// 添加新的作者行
const addAssessment = () => {
  assessmentList.value.push({
    index: assessmentList.value.length + 1,
    year: '',
    result: ''
  });
};

// 删除某一行作者信息
const removeAssessment = (index) => {
  if (assessmentList.value.length === 1) {
    ElMessage.warning('至少保留一行考核信息');
    return;
  }
  assessmentList.value.splice(index, 1);
  // 更新排序
  assessmentList.value.forEach((item, idx) => {
    item.index = idx + 1;
  });
};

const rules = {
  name: [{ required: true, message: '机构名称不能为空', trigger: 'blur' }],
  affiliatedUnit: [{ required: true, message: '依托单位不能为空', trigger: 'blur' }],
  department: [{ required: true, message: '所在院系所不能为空', trigger: 'blur' }],
  approvalDepartment: [{ required: true, message: '批准部门不能为空', trigger: 'blur' }],
  approvalDate: [{ required: true, message: '批准时间不能为空', trigger: 'blur' }],
  leader: [{ required: true, message: '负责人不能为空', trigger: 'blur' }],
};
const affiliatedUnits = [
  '厦门大学医学院', '附属翔安医院', '附属第一医院', '附属中山医院', '附属厦门眼科中心',
  '附属东南医院', '附属东方医院', '附属成功医院', '附属福州第二医院',
  '附属心血管病医院', '附属妇女儿童医院', '附属龙岩中医院',
  '厦门市中医院', '厦门市仙岳医院', '厦门市儿童医院',
  '厦门市口腔医院', '厦门长庚医院'
]

const medicalSchoolOptions = [
  {
    value: '系部中心',
    label: '系部中心',
    children: [
      { value: '基础医学部', label: '基础医学部' },
      { value: '中医系', label: '中医系' },
      { value: '护理系', label: '护理系' },
      { value: '口腔医学系', label: '口腔医学系' },
      { value: '抗癌研究中心', label: '抗癌研究中心' },
      { value: '创新单元', label: '创新单元' },
      { value: '国家大数据研究院', label: '国家大数据研究院' },
      { value: '眼科研究所', label: '眼科研究所' },
      { value: '神经科学研究所', label: '神经科学研究所' },
      { value: '生殖中心', label: '生殖中心' },
      { value: '器官移植研究所', label: '器官移植研究所' }
    ]
  },
  {
    value: '学院行政',
    label: '学院行政',
    children: [
      { value: '学院办公室', label: '学院办公室' },
      { value: '党务办公室', label: '党务办公室' },
      { value: '人事办公室', label: '人事办公室' },
      { value: '教务办公室', label: '教务办公室' },
      { value: '研究生办公室', label: '研究生办公室' },
      { value: '科研办公室', label: '科研办公室' },
      { value: 'MBBS中心', label: 'MBBS中心' },
      { value: '团委', label: '团委' }
    ]
  },
  {
    value: '教学科研辅助中心',
    label: '教学科研辅助中心',
    children: [
      { value: '科研服务中心', label: '科研服务中心' },
      { value: '实验服务中心', label: '实验服务中心' },
      { value: '临床技能中心', label: '临床技能中心' },
      { value: '基础实验教学中心', label: '基础实验教学中心' }
    ]
  }
]

const isMedicalSchool = computed(() => form.value.affiliatedUnit === '厦门大学医学院')

watch(() => form.value.affiliatedUnit, (newVal) => {
  if (newVal !== '厦门大学医学院') {
    form.value.department = ''
  }
})

const handleDepartmentChange = (val: string[]) => {
  form.value.department = val.join('/')
}
// 显示用的值（string => array）
const departmentCascaderValue = computed(() => {
  return form.value.department ? form.value.department.split('/') : []
})

/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getResearchPlatformDetail(routeParams.value.id);
    Object.assign(form.value, res.data);
    if(res.data.assessment){
      assessmentList.value = JSON.parse(res.data.assessment);
    }else{
      assessmentList.value = [
        {
          index: 0,
          year: '',
          result: ''
        }
      ];
    }
    loading.value = false;
    buttonLoading.value = false;
  });

  getAchHistoryLastByAchId(routeParams.value.id, { tableName: TableNameEnum.ACH_RESEARCH_PLATFORM }).then(res => {
    if (res.data.changedData) {
      changedData.value = JSON.parse(res.data.changedData);
    }
  });
};
// 获取修改前的值
const getOldValue = (key: string) => {
  if (changedData.value[key] && changedData.value[key].includes('->')) {
    return changedData.value[key].split('->')[0].trim(); // 获取修改前的值
  }
  return null;
};

const isFieldChanged = (key: string) => {
  return !!changedData.value[key]; // 检查字段是否被修改
};
/** 表单重置 */
const reset = () => {
  form.value = initFormData;
};
/* 认领按钮 */
const submitForm = async (status: string) => {
  const valid = await new Promise<boolean>((resolve) => {
    formRef.value?.validate((v: boolean) => resolve(v));
  });
  if (!valid) return;

  buttonLoading.value = true;
  try {
    let res: AxiosResponse;
    form.value.assessment = JSON.stringify(assessmentList.value);

    if (form.value.id) {
      await updateResearchPlatform(form.value);
    } else {
      res = await addResearchPlatform(form.value);
      form.value.id = res.data.id;
    }

    if (status === 'draft') {
      proxy?.$modal.msgSuccess('暂存成功');
      proxy.$tab.closePage(proxy.$route);
      proxy.$router.go(-1);
    } else {
      await handleStartWorkFlow(form.value);
    }
  } catch (err) {
    proxy?.$modal.msgError('提交失败，请检查接口或网络');
    console.error(err);
  } finally {
    buttonLoading.value = false;
  }
};

const deptId: any = ref(useUserStore().deptId)?.value;

//发起流程
const handleStartWorkFlow = async (data: any) => {
  try {
    submitFormData.value.businessId = data.id;
    //流程变量
    taskVariables.value = {
      entity: data,
      deptId: deptId
    };
    submitFormData.value.variables = taskVariables.value;

    const resp = await startWorkFlow(submitFormData.value);
    if (submitVerifyRef.value) {
      buttonLoading.value = false;
      submitVerifyRef.value.openDialog(resp.data.taskId);
    }
  } finally {
    buttonLoading.value = false;
  }
};

// 查询用户信息 获取到当前用户所属角色
const getUserRoleKey = async () => {    //判断用户权限 发起单位认领 /个人认领流程
  const res = await getUserProfile();
  const roleTableMap = {
    'achunit': '_uclaim',  // 成果部门认领
    'achperson': '_claim'    // 成果个人认领
  };
  const roles = res.data?.user?.roles || [];
  // 默认表名为空
  let tableName = '';
  // let achName = 'platform';
  let achName = 'ach';
  // 如果有多个角色 优先检查 'achunit' 角色 多个情况下会默认走单位认领流程
  if (roles.some(item => item.roleKey === 'superadmin')) {
    tableName = achName+ roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achunit')) {
    tableName = achName + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achperson')) {
    tableName = achName + roleTableMap['achperson'];
  }
  // 设置表名
  submitFormData.value.flowCode = tableName;
};

//审批
const approvalVerifyOpen = async () => {
  submitVerifyRef.value.openDialog(routeParams.value.taskId);
};

//审批记录
const handleApprovalRecord = () => {
  approvalRecordRef.value.init(form.value.id);
};
//提交回调
const submitCallback = async () => {
  await proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
//校验认领按钮是否显示
const submitButtonShow = computed(() => {
  return (
    routeParams.value.type === 'claim' || routeParams.value.type === 'add' ||
    (routeParams.value.type === 'update' &&
      form.value.claimState &&
      (form.value.claimState === 0 || form.value.claimState === 5 || form.value.claimState === 4))
  );
});

//校验审批按钮是否显示
const approvalButtonShow = computed(() => {
  return routeParams.value.type === 'approval' && form.value.claimState && form.value.claimState === 1;
});

const typeDisabled = computed(()=>{
  return routeParams.value.type !== 'add';
})

//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};

onMounted(() => {
  getUserRoleKey();
  nextTick(async () => {
    routeParams.value = proxy.$route.query;
    reset();
    loading.value = false;
    if (routeParams.value.type === 'claim' || routeParams.value.type === 'approval'
      || routeParams.value.type === 'view' || routeParams.value.type === 'update') {
      getInfo();
      await getRelation();
    }
  });
});
</script>
<style scoped lang="scss">

</style>
