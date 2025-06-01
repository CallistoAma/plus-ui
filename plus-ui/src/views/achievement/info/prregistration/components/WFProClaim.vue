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
      <b style="font-size: 18px">项目信息</b>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="135px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-input v-model="form.unit" placeholder="请输入单位" clearable/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属系部" prop="departmentName">
              <el-input v-model="form.departmentName" placeholder="请输入所属系部" clearable/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="项目来源" prop="projectSource">
              <el-select
                v-model="form.projectSource"
                placeholder="请选择项目来源"
                clearable
              >
                <el-option
                  v-for="option in projectSourceOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目类别" prop="projectCategory">
              <el-select
                v-model="form.projectCategory"
                placeholder="请选择项目类别"
                clearable
              >
                <el-option
                  v-for="option in projectCategoryOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人" prop="leader">
              <el-input v-model="form.leader" placeholder="请输入负责人"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目编号" prop="projectNumber">
              <el-input v-model="form.projectNumber" placeholder="请输入项目编号"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="资助经费（万元）" prop="funding">
              <el-input-number v-model="form.funding" placeholder="请输入资助经费" style="width: 200px"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="外拨经费" prop="externalFund">
              <el-input v-model="form.externalFund" type="number" placeholder="请输入外拨经费（元）" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="form.projectName" placeholder="请输入项目名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12" v-hasPermi="['achievement:pr_registration:downloadTemplate']">
            <el-form-item label="项目状态" prop="projectStatus">
              <el-select
                v-model="form.projectStatus"
                placeholder="请选择项目状态"
                clearable
              >
                <el-option
                  v-for="option in projectStatusOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="牵头单位" prop="leadingUnit">
              <el-input v-model="form.leadingUnit" placeholder="请输入牵头单位"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合作单位" prop="cooperatingUnit">
              <el-input v-model="form.cooperatingUnit" placeholder="请输入合作单位"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="开始日期" prop="startDate">
              <el-date-picker v-model="form.startDate" type="date" value-format="YYYY-M-D"
                              placeholder="请选择开始日期"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束日期" prop="endDate">
              <el-date-picker v-model="form.endDate" type="date" value-format="YYYY-MM-DD"
                              placeholder="请选择结束日期"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="备注" prop="remarks">
              <el-input v-model="form.remarks" type="textarea" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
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
import {
  addProjectRegistration,
  editProjectRegistration,
  getProjectRegistrationById
} from "@/api/achievement/info/prregistration";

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

const initFormData = {
  id: null,
  unit: '',
  departmentName: '',
  projectSource: '',
  projectCategory: '',
  projectNumber: '',
  leader: '',
  projectName: '',
  funding: null,
  startDate: '',
  endDate: '',
  leadingUnit: '',
  cooperatingUnit: '',
  projectStatus: '',
  externalFund:undefined,
  remarks: '',
  claimState:undefined,
};
const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值

const form = ref(initFormData);


const projectCategoryOptions = ref([]);
const projectSourceOptions = ref([]);
const projectStatusOptions = ref([]);
const rules = {
  unit: [{required: true, message: '单位不能为空', trigger: 'blur'}],
  department: [{required: true, message: '所属系部不能为空', trigger: 'blur'}],
  projectSource: [{required: true, message: '项目来源不能为空', trigger: 'blur'}],
  projectCategory: [{required: true, message: '项目类别不能为空', trigger: 'blur'}],
  projectNumber: [{required: true, message: '项目编号不能为空', trigger: 'blur'}],
  leader: [{required: true, message: '负责人不能为空', trigger: 'blur'}],
  projectName: [{required: true, message: '项目名称不能为空', trigger: 'blur'}],
  funding: [{required: true, message: '资助经费不能为空', trigger: 'blur', type: 'number'}],
  startDate: [{required: true, message: '开始日期不能为空', trigger: 'change'}],
  endDate: [{required: true, message: '结束日期不能为空', trigger: 'change'}],
  leadingUnit: [{required: true, message: '牵头单位不能为空', trigger: 'blur'}],
  cooperatingUnit: [{required: true, message: '合作单位不能为空', trigger: 'blur'}],
  externalFund: [{required: true, message: '外拨经费不能为空', trigger: 'blur'}],
  // projectStatus: [{required: true, message: '项目状态不能为空', trigger: 'change'}]
};


/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getProjectRegistrationById(routeParams.value.id);
    Object.assign(form.value, res.data);
    loading.value = false;
    buttonLoading.value = false;
  });

  getAchHistoryLastByAchId(routeParams.value.id, { tableName: TableNameEnum.ACH_PR_REGISTRATION }).then(res => {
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
    if (form.value.id) {
      await editProjectRegistration(form.value);
    } else {
      res = await addProjectRegistration(form.value);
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
    proxy?.$modal.msgError('提交失败');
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
  // let achName = 'prregistration';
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

//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};

const initDictData = async () => {
  getDicts("pro_registration_category").then(res => {
    projectCategoryOptions.value = res.data;
  });
  getDicts("pro_registration_source").then(res => {
    projectSourceOptions.value = res.data;
  });
  getDicts("pro_registration_status").then(res => {
    projectStatusOptions.value = res.data;
  });
};
onMounted(() => {
  getUserRoleKey();
  initDictData();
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
