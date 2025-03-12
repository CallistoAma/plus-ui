<template>
  <div class="p-2" style="display: flex; flex-direction: column; min-height: 90vh;">
    <el-card shadow="never">
      <div style="display: flex; justify-content: space-between">
        <div>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="info" @click="submitForm('draft')">暂存
          </el-button>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="primary" @click="submitForm('submit')">提
            交
          </el-button>
          <el-button v-if="approvalButtonShow" :loading="buttonLoading" type="primary" @click="approvalVerifyOpen">
            审批
          </el-button>
          <el-button
            v-if="awardForm && awardForm.id && awardForm.claimState && awardForm.claimState!==ClaimStateEnum.DRAFT && awardForm.claimState!==ClaimStateEnum.ADMIN"
            type="primary"
            @click="handleApprovalRecord">流程进度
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
      <b style="font-size: 18px">获奖信息</b>
      <el-form ref="awardFormRef" :model="awardForm" align-center label-width="auto" style="padding:20px;"
               :disabled="routeParams.type === 'view'" :rules="rules">
        <el-row>
          <!-- 获奖日期 -->
          <el-col :span="12">
            <el-form-item label="颁奖日期" prop="awardDate">
              <el-date-picker v-model="awardForm.awardDate" placeholder="请输入颁奖日期" type="date"
                              value-format="YYYY-MM-DD"
              :style="{ color: isFieldChanged('AWARD_DATE') ? 'red' : 'inherit' }"/>
              <span v-if="isFieldChanged('AWARD_DATE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('AWARD_DATE') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 奖项等级 -->
<!--          <el-col :span="12">-->
<!--            <el-form-item label="请输入奖项等级" prop="level">-->
<!--              <el-input-->
<!--                v-model="awardForm.level"-->
<!--                placeholder="奖项等级"-->
<!--                :style="{ color: isFieldChanged('LEVEL') ? 'red' : 'inherit' }"-->
<!--              />-->
<!--              <span v-if="isFieldChanged('LEVEL')" style="color: red; font-size: 14px;">-->
<!--        修改前: {{ getOldValue('LEVEL') }}-->
<!--      </span>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
          <el-col :span="12">
            <el-form-item label="请输入奖项等级" prop="level">
              <el-select
                v-model="awardForm.level"
                placeholder="请选择或输入奖项等级"
                filterable
                allow-create
                :style="{ color: isFieldChanged('LEVEL') ? 'red' : 'inherit' }"
                @change="handleLevelChange"
                clearable
              >
                <el-option
                  v-for="(option, index) in awardOptions"
                  :key="index"
                  :label="option.label"
                  :value="option.value"
                />
              </el-select>
              <span v-if="isFieldChanged('LEVEL')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('LEVEL') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 奖项类型 -->
          <el-col :span="12">
            <el-form-item label="奖项类型" prop="type">
              <el-input
                v-model="awardForm.type"
                placeholder="请输入奖项类型"
                :style="{ color: isFieldChanged('TYPE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('TYPE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('TYPE') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 项目编号 -->
          <el-col :span="12">
            <el-form-item label="项目编号" prop="projectCode">
              <el-input
                v-model="awardForm.projectCode"
                placeholder="请输入项目编号"
                :style="{ color: isFieldChanged('PROJECT_CODE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PROJECT_CODE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PROJECT_CODE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>

          <!-- 所有完成人 -->
          <el-col :span="12">
            <el-form-item label="所有完成人" prop="primaryContributors">
              <el-input
                v-model="awardForm.primaryContributors"
                placeholder="请输入所有完成人"
                type="textarea"
                :rows="3"
                :disabled="routeParams.type !== 'add'"
                :style="{ color: isFieldChanged('PRIMARY_CONTRIBUTORS') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PRIMARY_CONTRIBUTORS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PRIMARY_CONTRIBUTORS') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 项目名称 -->
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input
                v-model="awardForm.projectName"
                placeholder="请输入项目名称"
                type="textarea"
                :rows="2"
                :style="{ color: isFieldChanged('PROJECT_NAME') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PROJECT_NAME')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PROJECT_NAME') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="routeParams.type !== 'add'">
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="12">
                  <el-form-item :label="'排序: ' + (index + 1)+'  主要完成人'">
                    <el-input v-model="author.name" placeholder="主要完成人" />
                  </el-form-item>
                </el-col>

<!--                <el-col :span="12">-->
<!--                  <el-form-item label="身份">-->
<!--                    <el-select v-model="author.identity" placeholder="选择身份" clearable multiple>-->
<!--                      <el-option label="教师" value="教师" />-->
<!--                      <el-option label="本科生" value="本科生" />-->
<!--                      <el-option label="硕士" value="硕士" />-->
<!--                      <el-option label="博士" value="博士" />-->
<!--                      <el-option label="博士后" value="博士后" />-->
<!--                    </el-select>-->
<!--                  </el-form-item>-->
<!--                </el-col>-->

<!--                <el-col :span="6">-->
<!--                  <el-form-item label="校内外">-->
<!--                    <el-select v-model="author.location" placeholder="请选择" clearable>-->
<!--                      <el-option label="校内" value="校内" />-->
<!--                      <el-option label="校外" value="校外" />-->
<!--                    </el-select>-->
<!--                  </el-form-item>-->
<!--                </el-col>-->
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <el-col :span="1">
                  <el-form-item >
                    <el-button @click="removeAuthor(index)" type="danger" icon="el-icon-delete" />
                  </el-form-item>
                </el-col>
                <el-col :span="1">
                  <el-form-item >
                    <el-button @click="addAuthor" type="primary" icon="el-icon-plus"></el-button>
                  </el-form-item>
                </el-col>
              </el-row>
            </div>
          </el-col>
        </el-row>

        <el-row>
          <!-- 颁奖机构 -->
          <el-col :span="12">
            <el-form-item label="颁奖机构" prop="organization">
              <el-input
                v-model="awardForm.organization"
                placeholder="请输入颁奖机构"
                :style="{ color: isFieldChanged('ORGANIZATION') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('ORGANIZATION')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('ORGANIZATION') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 完成单位 -->
          <el-col :span="12">
            <el-form-item label="完成单位" prop="completionUnit">
              <el-input
                v-model="awardForm.completionUnit"
                placeholder="请输入完成单位"
                :style="{ color: isFieldChanged('COMPLETION_UNIT') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('COMPLETION_UNIT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('COMPLETION_UNIT') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 推荐单位 -->
          <el-col :span="12">
            <el-form-item label="推荐单位" prop="recommendOrganization">
              <el-input
                v-model="awardForm.recommendOrganization"
                placeholder="请输入推荐单位"
                :style="{ color: isFieldChanged('RECOMMEND_ORGANIZATION') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('RECOMMEND_ORGANIZATION')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('RECOMMEND_ORGANIZATION') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 奖项类别 -->
          <el-col :span="12">
            <el-form-item label="奖项类别" prop="category">
              <el-select
                v-model="awardForm.category"
                placeholder="请选择奖项类别"
                :style="{ color: isFieldChanged('CATEGORY') ? 'red' : 'inherit' }"
              >
                <el-option label="国家级" value="国家级"></el-option>
                <el-option label="省部级" value="省部级"></el-option>
                <el-option label="地市级" value="地市级"></el-option>
                <el-option label="社会力量" value="社会力量"></el-option>
              </el-select>
              <span v-if="isFieldChanged('CATEGORY')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('CATEGORY') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="awardForm.file" />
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
<script setup lang="ts" name="StandardClaimComponent">
import { ElButton, ElCol, ElDatePicker, ElForm, ElFormItem, ElInput, ElRow } from 'element-plus';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import { ComponentInternalInstance, nextTick, ref } from 'vue';
import { startWorkFlow } from '@/api/workflow/task';
import { AwardVO } from '@/api/achievement/award/types';
import { getUserProfile } from '@/api/system/user';
import { getAwardDetail, updateAwardData, addAwardData } from '@/api/achievement/award';
import { AxiosResponse } from 'axios';
import { getAchHistoryLastByAchId, getAchUser } from '@/api/achievement';
import { AchievementTypeEnum, ClaimStateEnum, TableNameEnum } from '@/api/achievement/type';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const buttonLoading = ref(false);
const loading = ref(true);
const awardFormRef = ref<ElFormInstance>();

//路由参数
const routeParams = ref<Record<string, any>>({});
//提交流程数据
const submitFormData = ref<StartProcessBo>({
  businessKey: '',
  tableName: '',
  variables: {}
});
const achUserForm = ref({
  userNames: undefined,
  deptNames: undefined
});
const taskVariables = ref<Record<string, any>>({});
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
//审批记录组件
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();

const initFormData: AwardVO = {
  level: '',
  primaryContributors: '',
  type: '',
  awardDate: '',
  claimState: undefined,
  file: '',
  organization: '',
  projectCode: '',
  projectName: '',
  completionUnit: '',
  recommendOrganization: '',
  category: '',
  primaryContributorsJson: '',
};
const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值

const awardForm = ref(initFormData);
const getRelation = async () => {
  const res = await getAchUser(routeParams.value.id, AchievementTypeEnum.AWARD);
  Object.assign(achUserForm.value, res.data);
};

const authorList = ref([
  {
    index: 1,
    name: '',
    identity: '',
    location: ''
  }
]);
// 添加新的作者行
const addAuthor = () => {
  authorList.value.push({
    index: authorList.value.length + 1,
    name: '',
    identity: '',
    location: ''
  });
};

// 删除某一行作者信息
const removeAuthor = (index) => {
  if (authorList.value.length === 1) {
    ElMessage.warning('至少保留一行作者信息');
    return;
  }
  authorList.value.splice(index, 1);
  // 更新排序
  authorList.value.forEach((author, idx) => {
    author.index = idx + 1;
  });
};

const primaryContributors = computed(() => {
  return authorList.value.map(author => author.name).join('、');
});

// 自定义校验函数，校验标点符号是否符合要求
const validatePunctuation = (rule, value, callback) => {
  if (!value) {
    return callback(new Error('请输入所有完成人,用"、"分隔'));
  }
  // 正则表达式：只允许字母、数字、汉字和顿号（、）
  const regex = /^[\w\u4e00-\u9fa5、]+$/;

  if (!regex.test(value)) {
    callback(new Error('标点符号只能包含顿号（、）'));
  } else {
    callback(); // 校验通过
  }
};
const rules = ref({
  year: [{ required: true, message: '请输入年份', trigger: 'blur' }],
  level: [{ required: true, message: '请输入奖项等级', trigger: 'blur' }],
  type: [{ required: true, message: '请输入奖项类型', trigger: 'blur' }],
  awardDate: [{ required: true, message: '请选择颁奖日期', trigger: 'blur' }],
  primaryContributors: [{ required: true, message: '请输入所有完成人,用"、"分隔', trigger: 'blur' },
    {
      validator: validatePunctuation, // 使用自定义校验函数
      trigger: 'blur',
    },],
  projectName: [{ required: true, message: '请输入项目名称', trigger: 'blur' }],
  completionUnit: [{ required: true, message: '请输入完成单位', trigger: 'blur' }],
  organization: [{ required: true, message: '请输入颁奖机构', trigger: 'blur' }],
  recommendOrganization: [{ required: true, message: '请输入推荐单位', trigger: 'blur' }],
  category: [{ required: true, message: '请选择奖项类别', trigger: 'blur' }],
  projectCode: [{ required: true, message: '请输入项目编号', trigger: 'blur' }],
});
// 默认奖项选项
const awardOptions = reactive([
  { label: "科学技术重大贡献奖", value: "科学技术重大贡献奖" },
  { label: "自然科学奖", value: "自然科学奖" },
  { label: "技术发明奖", value: "技术发明奖" },
  { label: "科学技术进步奖", value: "科学技术进步奖" },
]);
// 动态添加自定义选项
const handleLevelChange = (value) => {
  if (!awardOptions.some((option) => option.value === value)) {
    awardOptions.push({ label: value, value });
  }
};
/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getAwardDetail(routeParams.value.id);
    Object.assign(awardForm.value, res.data);
    // console.log(res);
    authorList.value = JSON.parse(awardForm.value.primaryContributorsJson);
    loading.value = false;
    buttonLoading.value = false;
  });
  getAchHistoryLastByAchId(routeParams.value.id, { tableName: TableNameEnum.ACH_AWARD }).then(res => {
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
  awardForm.value = initFormData;
};
/* 认领按钮 */
const submitForm = (status: string) => {
  try {
    if(routeParams.value.type !== 'add') {
      awardForm.value.primaryContributors = primaryContributors.value;
    }
    awardFormRef.value?.validate(async (valid: boolean) => {
      if (valid) {
        buttonLoading.value = true;
        let res: AxiosResponse<AwardVO>;
        awardForm.value.primaryContributorsJson = JSON.stringify(authorList.value);
        if (awardForm.value.id) {
          await updateAwardData(awardForm.value);
        } else {
          res = await addAwardData(awardForm.value);
          awardForm.value.id = res.data.id;
        }
        if (status === 'draft') {
          buttonLoading.value = false;
          proxy?.$modal.msgSuccess('暂存成功');
          proxy.$tab.closePage(proxy.$route);
          proxy.$router.go(-1);
        } else {
          await handleStartWorkFlow(awardForm.value);
        }
      }
    });
  } finally {
    buttonLoading.value = false;
  }
};

//发起流程
const handleStartWorkFlow = async (data: AwardVO) => {
  try {
    submitFormData.value.businessKey = data.id;
    //流程变量
    taskVariables.value = {
      entity: data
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
  // 如果有多个角色 优先检查 'achunit' 角色 多个情况下会默认走单位认领流程
  if (roles.some(item => item.roleKey === 'superadmin')) {
    tableName = 'award' + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achunit')) {
    tableName = 'award' + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achperson')) {
    tableName = 'award' + roleTableMap['achperson'];
  }
  // 设置表名
  submitFormData.value.tableName = tableName;
};

//审批
const approvalVerifyOpen = async () => {
  submitVerifyRef.value.openDialog(routeParams.value.taskId);
};

//审批记录
const handleApprovalRecord = () => {
  approvalRecordRef.value.init(awardForm.value.id);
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
      awardForm.value.claimState &&
      (awardForm.value.claimState === ClaimStateEnum.DRAFT || awardForm.value.claimState === ClaimStateEnum.CANCEL || awardForm.value.claimState === ClaimStateEnum.BACK))
  );
});

//校验审批按钮是否显示
const approvalButtonShow = computed(() => {
  return routeParams.value.type === 'approval' && awardForm.value.claimState && awardForm.value.claimState === ClaimStateEnum.WAITING;
});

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
