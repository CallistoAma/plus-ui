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
            v-if="standardForm && standardForm.id && standardForm.claimState && standardForm.claimState!==ClaimStateEnum.DRAFT && standardForm.claimState!==ClaimStateEnum.ADMIN "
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
      <b style="font-size: 18px">标准信息</b>
      <el-form ref="standardFormRef" :model="standardForm" align-center label-width="auto" style="padding:20px;"
               :disabled="routeParams.type === 'view'" :rules="rules">
        <el-row>
          <!-- 标准号 -->
          <el-col :span="12">
            <el-form-item label="标准号" prop="code">
              <el-input v-model="standardForm.code" placeholder="标准号" style="width: 100%"
                        :style="{ color: isFieldChanged('CODE') ? 'red' : 'inherit' }" />
              <span v-if="isFieldChanged('CODE')" style="color: red; font-size: 14px;">修改前: {{ getOldValue('CODE')
                }}</span>
            </el-form-item>
          </el-col>

          <!-- 标准名 -->
          <el-col :span="12">
            <el-form-item label="标准名" prop="name">
              <el-input v-model="standardForm.name" placeholder="标准名"
                        :style="{ color: isFieldChanged('NAME') ? 'red' : 'inherit' }" />
              <span v-if="isFieldChanged('NAME')" style="color: red; font-size: 14px;">修改前: {{ getOldValue('NAME')
                }}</span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 发布日期 -->
          <el-col :span="12">
            <el-form-item label="发布日期" prop="publishDate">
              <el-date-picker v-model="standardForm.publishDate" placeholder="发布日期" type="date"
                              value-format="YYYY-MM-DD"
                              :style="{ color: isFieldChanged('PUBLISH_DATE') ? 'red' : 'inherit' }" />
              <span v-if="isFieldChanged('PUBLISH_DATE')"
                    style="color: red; font-size: 14px;">修改前: {{ getOldValue('PUBLISH_DATE') }}</span>
            </el-form-item>
          </el-col>

          <!-- 实施日期 -->
          <el-col :span="12">
            <el-form-item label="实施日期" prop="implementationDate">
              <el-date-picker v-model="standardForm.implementationDate" placeholder="实施日期" type="date"
                              value-format="YYYY-MM-DD"
                              :style="{ color: isFieldChanged('IMPLEMENTATION_DATE') ? 'red' : 'inherit' }" />
              <span v-if="isFieldChanged('IMPLEMENTATION_DATE')"
                    style="color: red; font-size: 14px;">修改前: {{ getOldValue('IMPLEMENTATION_DATE') }}</span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 起草单位 -->
          <el-col :span="12">
            <el-form-item label="起草单位" prop="organization">
              <el-input v-model="standardForm.organization" placeholder="起草单位" type="textarea" :rows="2"
                        :style="{ color: isFieldChanged('ORGANIZATION') ? 'red' : 'inherit' }" />
              <span v-if="isFieldChanged('ORGANIZATION')"
                    style="color: red; font-size: 14px;">修改前: {{ getOldValue('ORGANIZATION') }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
        <!-- 起草人 -->
          <el-col :span="12">
            <el-form-item label="起草人" prop="draftsman" >
              <el-input v-model="standardForm.draftsman" :value="draftsmanNames" placeholder="起草人"  readonly
                        :style="{ color: isFieldChanged('DRAFTSMAN') ? 'red' : 'inherit' }" disabled/>
              <span v-if="isFieldChanged('DRAFTSMAN')"
                    style="color: red; font-size: 14px;">修改前: {{ getOldValue('DRAFTSMAN') }}</span>
            </el-form-item>
          </el-col>
          </el-row>
        <el-row>
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="12">
                  <el-form-item :label="'排序: ' + (index + 1)+'  起草人'">
                    <el-input v-model="author.name" placeholder="起草人" />
<!--                    <el-select v-model="author.name" placeholder="请选择用户,如果不在本系统内请直接输入" clearable  filterable allow-create>-->
<!--                      <el-option-->
<!--                        v-for="user in userOptions"-->
<!--                        :key="user.userId"-->
<!--                        :label="user.nickName"-->
<!--                        :value="user.userId">-->
<!--                      </el-option>-->
<!--                    </el-select>-->
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="身份">
                    <el-select v-model="author.identity" placeholder="选择身份" clearable multiple>
                      <el-option label="教师" value="教师" />
                      <el-option label="本科生" value="本科生" />
                      <el-option label="硕士" value="硕士" />
                      <el-option label="博士" value="博士" />
                      <el-option label="博士后" value="博士后" />
                    </el-select>
                  </el-form-item>
                </el-col>
                &nbsp;&nbsp;&nbsp;&nbsp;
                <el-button @click="removeAuthor(index)" type="danger" icon="Delete" />
                <el-button @click="addAuthor" type="primary" icon="Plus"></el-button>
              </el-row>
            </div>
          </el-col>
        </el-row>

        <el-row>
          <!-- 类型 -->
          <el-col :span="12">
            <el-form-item label="类型" prop="type">
              <el-select v-model="standardForm.type" placeholder="请选择类型" clearable
                         :style="{ color: isFieldChanged('TYPE') ? 'red' : 'inherit' }">
                <el-option label="国家标准 (GB)" value="GB"></el-option>
                <el-option label="行业标准 (HB)" value="HB"></el-option>
                <el-option label="地方标准 (DB)" value="DB"></el-option>
                <el-option label="企业标准 (Q)" value="Q"></el-option>
                <el-option label="团体标准 (T)" value="T"></el-option>
                <el-option label="国际标准 (ISO)" value="ISO"></el-option>
                <el-option label="军用标准 (GJB)" value="GJB"></el-option>
              </el-select>
              <span v-if="isFieldChanged('TYPE')" style="color: red; font-size: 14px;">修改前: {{ getOldValue('TYPE')
                }}</span>
            </el-form-item>
          </el-col>

          <!-- 参考链接 -->
          <el-col :span="12">
            <el-form-item label="参考链接" prop="url">
              <el-input v-model="standardForm.url" placeholder="参考链接" type="textarea" :rows="3"
                        :style="{ color: isFieldChanged('URL') ? 'red' : 'inherit' }" />
              <span v-if="isFieldChanged('URL')" style="color: red; font-size: 14px;">修改前: {{ getOldValue('URL')
                }}</span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="standardForm.file" />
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
import { AxiosResponse } from 'axios';
import { startWorkFlow } from '@/api/workflow/task';
import { StandardVO } from '@/api/achievement/standard/types';
import {
  getStandardDetail,
  addStandardData,
  updateStandardData,
  checkStandardCodeUnique
} from '@/api/achievement/standard';
import api, { getUserProfile } from '@/api/system/user';
import { getAchHistoryLastByAchId, getAchUser } from '@/api/achievement';
import { AchievementTypeEnum, ClaimStateEnum, TableNameEnum, TableNameToAchievementType } from '@/api/achievement/type';
import useUserStore from "@/store/modules/user";
import {UserVO} from "@/api/system/user/types";
const deptId: any = ref(useUserStore().deptId)?.value;
const userOptions = ref<UserVO[]>([]);

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const buttonLoading = ref(false);
const loading = ref(true);
const standardFormRef = ref<ElFormInstance>();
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

const taskVariables = ref<Record<string, any>>({});
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
//审批记录组件
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();

const initFormData: StandardVO = {
  code: '',
  draftsman: '',
  implementationDate: '',
  name: '',
  organization: '',
  publishDate: '',
  type: '',
  file: '',
  url: '',
  draftsmanJson: ''
};

const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值
const standardForm = ref(initFormData);
const getRelation = async () => {
  const res = await getAchUser(routeParams.value.id, AchievementTypeEnum.STANDARD);
  Object.assign(achUserForm.value, res.data);
};
const validateDates = (rule, value, callback) => {
  const { publishDate, implementationDate } = standardForm.value;
  if (publishDate && implementationDate && new Date(publishDate) > new Date(implementationDate)) {
    callback(new Error('发布日期不能晚于实施日期'));
  } else {
    callback();
  }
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

const draftsmanNames = computed(() => {
  return authorList.value.map(author => author.name).join('、');
});
const validateCodeUnique = async (rule: any, value: string, callback: any) => {
  if (!value) return callback();
  try {
    const res = await checkStandardCodeUnique(value,standardForm.value.id); // 注意传入当前id避免误判
    if (res.data) {
      callback(new Error('该标准号已存在,请重新输入'));
    } else {
      callback();
    }
  } catch (error) {
    console.error('校验失败:', error);
    callback(new Error('校验失败，请稍后重试'));
  }
};
const rules = ref({
  type: [{ required: true, message: '请输入类型', trigger: 'blur' }],
  name: [{ required: true, message: '请输入标准号', trigger: 'blur' }],
  code: [
    { required: true, message: '请输入标准号', trigger: 'blur' },
    { validator: validateCodeUnique, trigger: 'blur' }
  ],
  publishDate: [
    { required: true, message: '请输入发布日期', trigger: 'blur' },
    { validator: validateDates, trigger: 'change' }
  ],
  implementationDate: [
    { required: true, message: '请输入实施日期', trigger: 'blur' },
    { validator: validateDates, trigger: 'change' }
  ],
  organization: [{ required: true, message: '请输入起草单位', trigger: 'blur' }],
  // draftsman: [{ required: true, message: '请输入起草人', trigger: 'blur' }]
});
/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getStandardDetail(routeParams.value.id);
    authorList.value = JSON.parse(res.data.draftsmanJson);
    Object.assign(standardForm.value, res.data);
    loading.value = false;
    buttonLoading.value = false;
  });

  getAchHistoryLastByAchId(routeParams.value.id, { tableName: TableNameEnum.ACH_STANDARD }).then(res => {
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
  standardForm.value = initFormData;
};
/* 认领按钮 */
const submitForm = async (status: string) => {
  buttonLoading.value = true;
  try {
    standardForm.value.draftsman = draftsmanNames.value;

    await standardFormRef.value?.validate(); // 若验证失败会 throw
    standardForm.value.draftsmanJson = JSON.stringify(authorList.value);

    let res: AxiosResponse<StandardVO>;
    if (standardForm.value.id) {
      res = await updateStandardData(standardForm.value);
    } else {
      res = await addStandardData(standardForm.value);
      standardForm.value.id = res.data.id;
    }

    if (status === 'draft') {
      proxy?.$modal.msgSuccess('暂存成功');
      await proxy.$tab.closePage(proxy.$route);
      proxy.$router.go(-1);
    } else {
      await handleStartWorkFlow(standardForm.value);
    }
  } catch (error) {
    proxy?.$modal.msgError('提交失败，请检查表单或接口');
    console.error(error);
  } finally {
    buttonLoading.value = false;
  }
};



//发起流程
const handleStartWorkFlow = async (data: StandardVO) => {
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
  // let achName = 'standard';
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
  approvalRecordRef.value.init(standardForm.value.id);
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
      standardForm.value.claimState &&
      (standardForm.value.claimState === ClaimStateEnum.DRAFT || standardForm.value.claimState === ClaimStateEnum.CANCEL || standardForm.value.claimState === ClaimStateEnum.BACK))
  );
});

//校验审批按钮是否显示
const approvalButtonShow = computed(() => {
  return routeParams.value.type === 'approval' && standardForm.value.claimState && standardForm.value.claimState === ClaimStateEnum.WAITING;
});

//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
const getUserSelect = async () => {
  const res = await api.listUser();
  userOptions.value = res.rows;
};
onMounted(() => {
  getUserRoleKey();
  getUserSelect();
  nextTick(async () => {
    routeParams.value = proxy.$route.query;
    reset();
    loading.value = false;
    if (routeParams.value.type === 'claim' || routeParams.value.type === 'update' || routeParams.value.type === 'approval' || routeParams.value.type === 'view') {
      getInfo();
      await getRelation();
    }
  });
});
</script>
<style scoped lang="scss">

</style>
