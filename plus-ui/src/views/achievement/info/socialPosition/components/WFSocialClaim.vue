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
      <b style="font-size: 18px">任职信息</b>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="140px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-input v-model="form.unit"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="类型" prop="type">
              <el-select v-model="form.type" @change="handleTypeChange" :disabled="typeDisabled">
                <el-option label="学会任职" value="学会任职"/>
                <el-option label="期刊任职" value="期刊任职"/>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="姓名（中文）" prop="nameCn">
              <el-input v-model="form.nameCn"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="姓名（英文）" prop="nameEn">
              <el-input v-model="form.nameEn"/>
            </el-form-item>
          </el-col>
        </el-row>
        <template v-if="form.type === '学会任职'">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="一级学会" prop="primarySociety">
                <el-input v-model="form.primarySociety"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="二级学会" prop="secondarySociety">
                <el-input v-model="form.secondarySociety"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="所在系部/科室" prop="department">
                <el-input v-model="form.department"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="当选时间" prop="electionTime">
                <el-date-picker v-model="form.electionTime" type="date" value-format="YYYY-MM-DD" placeholder="选择当选时间"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="当选届次" prop="electionTerm">
                <el-input v-model="form.electionTerm"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="学会职务" prop="societyPosition">
                <el-input v-model="form.societyPosition"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="任职时间" prop="termTime">
                <el-date-picker
                  v-model="form.termTime"
                  type="daterange"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                  range-separator="-"
                  value-format="YYYY-MM-DD"
                  unlink-panels
                  style="width: 100%;"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="备注" prop="remarks">
                <el-input v-model="form.remarks" type="textarea"/>
              </el-form-item>
            </el-col>
          </el-row>
        </template>
        <template v-else>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="期刊类型" prop="journalType">
                <el-input v-model="form.journalType"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="期刊英文名称" prop="journalName">
                <el-input v-model="form.journalName"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="ISSN" prop="issn" >
                <el-input v-model="form.issn" placeholder="如果没有可填写无"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="eISSN" prop="eissn">
                <el-input v-model="form.eissn" placeholder="如果没有可填写无"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="职位（英文）" prop="positionEn">
                <el-input v-model="form.positionEn"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="所在系部/科室" prop="department">
                <el-input v-model="form.department"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="研究方向" prop="researchDirection">
                <el-input v-model="form.researchDirection"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="任职时间" prop="termTime">
                <el-date-picker v-model="form.termTime" type="daterange"
                                start-placeholder="开始日期"
                                end-placeholder="结束日期"
                                range-separator="-"
                                value-format="YYYY-MM-DD"
                                unlink-panels
                                style="width: 100%;"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="期刊官网编委会任职链接" prop="officialLink">
                <el-input v-model="form.officialLink"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="备注" prop="remarks">
                <el-input v-model="form.remarks" type="textarea"/>
              </el-form-item>
            </el-col>
          </el-row>
        </template>
      </el-form>


    </el-card>
    <!-- 提交组件 -->
    <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
    <!-- 审批记录 -->
    <approvalRecord ref="approvalRecordRef" />

  </div>
</template>

<script setup lang="ts" name="BookClaimComponent">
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
import { getDicts } from '@/api/system/dict/data';
import useUserStore from "@/store/modules/user";
import {addSocialPosition, getSocialPositionDetail, updateSocialPosition} from "@/api/achievement/info/socialPosition";
import {SocialPositionVO} from "@/api/achievement/info/socialPosition/type";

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

const initFormData:SocialPositionVO = {
  id: null,
  unit: "",
  type: "期刊任职",
  nameCn: "",
  nameEn: "",
  primarySociety: "",
  secondarySociety: "",
  department: "",
  electionTime: null,
  electionTerm: "",
  societyPosition: "",
  journalType: "",
  journalName: "",
  issn: "",
  eissn: "",
  positionEn: "",
  researchDirection: "",
  officialLink: "",
  termTime: null,
  termStartTime: null,
  termEndTime: null,
  claimState:null,
  remarks: "",
};
const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值

const form = ref<SocialPositionVO>(initFormData);

const validateJournalFields = (rule, value, callback) => {
  if (form.value.type === "期刊任职" && !value) {
    callback(new Error(`${rule.field}不能为空`));
  } else {
    callback();
  }
};

const validateSocietyFields = (rule, value, callback) => {
  if (form.value.type === "学会任职" && !value) {
    callback(new Error(`${rule.field}不能为空`));
  } else {
    callback();
  }
};
const rules = {
  unit: [{ required: true, message: "单位不能为空", trigger: "blur" }],
  nameCn: [{ required: true, message: "姓名（中文）不能为空", trigger: "blur" }],
  nameEn: [{ required: true, message: "姓名（英文）不能为空", trigger: "blur" }],
  type: [{ required: true, message: "类型不能为空", trigger: "change" }],
  termTime: [{ type: 'array',required: true, message: "请选择任职时间范围", trigger: "change" }],
  journalType: [{  required: true, validator: validateJournalFields, message: "期刊类型不能为空", trigger: "blur" }],
  journalName: [{  required: true, validator: validateJournalFields, message: "期刊英文名称不能为空", trigger: "blur" }],
  issn: [{  required: true, validator: validateJournalFields, message: "ISSN不能为空", trigger: "blur" }],
  eissn: [{  required: true, validator: validateJournalFields, message: "eISSN不能为空", trigger: "blur" }],
  positionEn: [{  required: true, validator: validateJournalFields, message: "职位（英文）不能为空", trigger: "blur" }],
  researchDirection: [{  required: true, validator: validateJournalFields, message: "研究方向不能为空", trigger: "blur" }],
  officialLink: [{  required: true, validator: validateJournalFields, message: "期刊官网编委会任职链接不能为空", trigger: "blur" }],
  primarySociety: [{ required: true, validator: validateSocietyFields, message: "一级学会不能为空", trigger: "blur" }],
  secondarySociety: [{  required: true,validator: validateSocietyFields, message: "二级学会不能为空", trigger: "blur" }],
  department: [{ required: true,  message: "所在系部/科室不能为空", trigger: "blur" }],
  electionTime: [{  required: true,validator: validateSocietyFields, message: "当选时间不能为空", trigger: "blur" }],
  electionTerm: [{  required: true,validator: validateSocietyFields, message: "当选届次不能为空", trigger: "blur" }],
  societyPosition: [{  required: true,validator: validateSocietyFields, message: "学会职务不能为空", trigger: "blur" }],
};
watch(() => form.value.termTime, (newVal) => {
  if (Array.isArray(newVal) && newVal.length === 2) {
    form.value.termStartTime = newVal[0];
    form.value.termEndTime = newVal[1];
  } else {
    form.value.termStartTime = '';
    form.value.termEndTime = '';
  }
});
const handleTypeChange = (value) => {
  if (value === "学会任职") {
    Object.assign(form, {
      journalType: "",
      journalName: "",
      issn: "",
      eissn: "",
      nameCn: "",
      nameEn: "",
      positionEn: "",
      researchDirection: "",
      officialLink: "",
    });
  } else {
    Object.assign(form, {
      nameCn: "",
      nameEn: "",
      primarySociety: "",
      secondarySociety: "",
      department: "",
      electionTime: null,
      electionTerm: "",
      societyPosition: "",
    });
  }
};
const fillTermTime = () => {
  if (form.value.termStartTime && form.value.termEndTime) {
    form.value.termTime = [form.value.termStartTime, form.value.termEndTime];
  } else {
    form.value.termTime = [];
  }
};
/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getSocialPositionDetail(routeParams.value.id);
    Object.assign(form.value, res.data);
    fillTermTime();
    loading.value = false;
    buttonLoading.value = false;
  });

  getAchHistoryLastByAchId(routeParams.value.id, { tableName: TableNameEnum.ACH_SOCIAL_POSITION }).then(res => {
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
    fillTermTime(); // 时间处理函数
    let res: AxiosResponse;
    if (form.value.id) {
      await updateSocialPosition(form.value);
    } else {
      res = await addSocialPosition(form.value);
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
    proxy?.$modal.msgError('提交失败，请检查网络或数据格式');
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
  // let achName = 'social';
  let achName = 'ach';
  // 如果有多个角色 优先检查 'achunit' 角色 多个情况下会默认走单位认领流程
  if (roles.some(item => item.roleKey === 'superadmin')) {
    tableName = achName + roleTableMap['achunit'];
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
