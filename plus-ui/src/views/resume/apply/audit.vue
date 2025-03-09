<template>
  <div class="p-2">
    <el-card shadow="never">
      <div style="display: flex; justify-content: space-between">
        <div>
          <!-- <el-button v-if="submitButtonShow" :loading="buttonLoading" type="info" @click="submitForm('draft')">暂存</el-button> -->
          <!-- <el-button v-if="submitButtonShow" :loading="buttonLoading" type="primary" @click="submitForm('submit')">提 交</el-button> -->
          <el-button v-if="approvalButtonShow" :loading="buttonLoading" type="primary" @click="approvalVerifyOpen">审批</el-button>
          <el-button v-if="form && form.id && form.status !== 'draft'" type="primary" @click="handleApprovalRecord">流程进度</el-button>
        </div>
        <div>
          <el-button style="float: right" @click="goBack()">返回</el-button>
        </div>
      </div>
    </el-card>
    <el-card shadow="never" class="view-box" style="height: 78vh; overflow-y: auto">
      <div class="app-container">
        <!-- 左侧抽屉 -->
        <div class="sidebar">
          <el-empty v-if="iframeSrc == 'about:blank' || iframeSrc == ''" description="文件预览" class="m-t-20" />
          <!-- 使用动态绑定的src属性 -->
          <iframe v-else :src="iframeSrc" frameborder="0" class="preview-iframe"></iframe>
        </div>

        <!-- 右侧表单 -->
        <div class="form-container">
          <el-card class="from-card" shadow="never">
            <template #header>人员信息</template>

            <el-row>
              <el-col :span="12">
                <el-form-item label="姓名：">{{ form.userVo?.name }}</el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="科室：">{{ form.userVo?.department }}</el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="手机号：">{{ form.userVo?.telephone }}</el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="邮箱：">{{ form.userVo?.email }}</el-form-item>
              </el-col>
            </el-row>
          </el-card>
          <div v-if="routeParams.type === 'approval'" style="width: 100%; padding-left: 10px">
            <el-button style="float: left" type="primary" @click="handleBatchPass()">认证通过</el-button>
          </div>

          <el-card v-show="form.userInfoAuthDetailMap?.eduExperience" class="from-card" shadow="never">
            <template #header>教育经历</template>

            <el-table
              ref="eduExperience"
              :data="form.userInfoAuthDetailMap?.eduExperience"
              style="width: 100%"
              @selection-change="handleEduSelectionChange"
            >
              <el-table-column type="selection" width="55" />
              <el-table-column fixed prop="beginDate" label="开始时间" />
              <el-table-column prop="endDate" label="结束时间" />
              <el-table-column prop="school" label="学校" />
              <el-table-column prop="degree" label="学位">
                <template #default="scope">
                  <dict-tag class="tag-style" :options="resume_degee" :value="scope.row?.degree" />
                </template>
              </el-table-column>
              <el-table-column prop="mentor" label="导师" />
              <el-table-column prop="ossid" label="证明文件">
                <template #default="scope">
                  <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                    >预览</el-button
                  >
                  <span v-else>无</span>
                </template>
              </el-table-column>
              <el-table-column prop="ossid" label="认证状态">
                <template #default="scope">
                  <el-tag v-if="scope.row?.status == 1" type="primary">审核中</el-tag>
                  <el-tag v-if="scope.row?.status == 2" type="success">通过</el-tag>
                  <el-tag v-if="scope.row?.status == 3" type="danger">
                    <el-tooltip class="box-item" effect="dark" :content="scope.row?.reason" placement="top-end"> 不通过 </el-tooltip>
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column v-if="routeParams.type === 'approval'" fixed="right" label="操作" width="100">
                <template #default="scope">
                  <authOperateItem :data="scope.row" @on-click="handleClick" />
                  <!-- <el-button link type="primary" size="small" @click="handleClick(scope.row, 2)"> 通过 </el-button>
                  <el-button link type="primary" class="btn-fail" size="small" @click="handleClick(scope.row, 3)">不通过</el-button> -->
                </template>
              </el-table-column>
            </el-table>
          </el-card>

          <el-card v-show="form.userInfoAuthDetailMap?.workExperience" class="from-card" shadow="never">
            <template #header>工作经历</template>
            <el-table
              ref="workExperience"
              :data="form.userInfoAuthDetailMap?.workExperience"
              style="width: 100%"
              @selection-change="handleWorkSelectionChange"
            >
              <el-table-column type="selection" width="55" />
              <el-table-column fixed prop="beginDate" label="开始时间" />
              <el-table-column prop="endDate" label="结束时间" />
              <el-table-column prop="organization" label="单位" />
              <el-table-column prop="department" label="科室" />
              <el-table-column prop="position" label="职务" />
              <el-table-column prop="ossid" label="证明文件">
                <template #default="scope">
                  <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                    >预览</el-button
                  >
                  <span v-else>无</span>
                </template>
              </el-table-column>
              <el-table-column prop="ossid" label="认证状态">
                <template #default="scope">
                  <el-tag v-if="scope.row?.status == 1" type="primary">审核中</el-tag>
                  <el-tag v-if="scope.row?.status == 2" type="success">通过</el-tag>
                  <el-tag v-if="scope.row?.status == 3" type="danger">
                    <el-tooltip class="box-item" effect="dark" :content="scope.row?.reason" placement="top-end"> 不通过 </el-tooltip>
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column v-if="routeParams.type === 'approval'" fixed="right" label="操作" width="120">
                <template #default="scope">
                  <authOperateItem :data="scope.row" @on-click="handleClick" />
                </template>
              </el-table-column>
            </el-table>
          </el-card>

          <el-card v-show="form.userInfoAuthDetailMap?.clinicalExperience" class="from-card" shadow="never">
            <template #header>临床研究经历</template>
            <el-table
              ref="clinicalExperience"
              :data="form.userInfoAuthDetailMap?.clinicalExperience"
              style="width: 100%"
              @selection-change="handleClinicalSelectionChange"
            >
              <el-table-column type="selection" width="55" />
              <el-table-column fixed prop="beginDate" label="开始时间" />
              <el-table-column prop="endDate" label="结束时间" />
              <el-table-column prop="organization" label="单位" />
              <el-table-column prop="projectName" label="项目" />
              <el-table-column prop="ossid" label="证明文件">
                <template #default="scope">
                  <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                    >预览</el-button
                  >
                  <span v-else>无</span>
                </template>
              </el-table-column>
              <el-table-column prop="ossid" label="认证状态">
                <template #default="scope">
                  <el-tag v-if="scope.row?.status == 1" type="primary">审核中</el-tag>
                  <el-tag v-if="scope.row?.status == 2" type="success">通过</el-tag>
                  <el-tag v-if="scope.row?.status == 3" type="danger">
                    <el-tooltip class="box-item" effect="dark" :content="scope.row?.reason" placement="top-end"> 不通过 </el-tooltip>
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column v-if="routeParams.type === 'approval'" fixed="right" label="操作" width="100">
                <template #default="scope">
                  <authOperateItem :data="scope.row" @on-click="handleClick" />
                </template>
              </el-table-column>
            </el-table>
          </el-card>

          <el-card v-show="form.userInfoAuthDetailMap?.gcp" class="from-card" shadow="never">
            <template #header>GCP证书</template>
            <el-table ref="award" :data="form.userInfoAuthDetailMap?.gcp" style="width: 100%" @selection-change="handleGcpSelectionChange">
              <el-table-column type="selection" width="55" />
              <el-table-column fixed prop="beginDate" label="获得时间" />
              <el-table-column prop="level" label="证书级别">
                <template #default="scope">
                  <dict-tag class="tag-style" :options="gcp_level" :value="scope.row?.level" />
                </template>
              </el-table-column>
              <el-table-column prop="expirationDate" label="有效期" />
              <el-table-column prop="isExpiration" label="是否到期">
                <template #default="scope">
                  <dict-tag class="tag-style" :options="member_yes_no" :value="scope.row?.isExpiration" />
                </template>
              </el-table-column>
              <el-table-column prop="ossid" label="证明文件">
                <template #default="scope">
                  <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                    >预览</el-button
                  >
                  <span v-else>无</span>
                </template>
              </el-table-column>
              <el-table-column prop="ossid" label="认证状态">
                <template #default="scope">
                  <el-tag v-if="scope.row?.status == 1" type="primary">审核中</el-tag>
                  <el-tag v-if="scope.row?.status == 2" type="success">通过</el-tag>
                  <el-tag v-if="scope.row?.status == 3" type="danger">
                    <el-tooltip class="box-item" effect="dark" :content="scope.row?.reason" placement="top-end"> 不通过 </el-tooltip>
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column v-if="routeParams.type === 'approval'" fixed="right" label="操作" width="100">
                <template #default="scope">
                  <authOperateItem :data="scope.row" @on-click="handleClick" />
                </template>
              </el-table-column>
            </el-table>
          </el-card>

          <el-card v-show="form.userInfoAuthDetailMap?.award" class="from-card" shadow="never">
            <template #header>获奖</template>
            <el-table ref="award" :data="form.userInfoAuthDetailMap?.award" style="width: 100%" @selection-change="handleAwardSelectionChange">
              <el-table-column type="selection" width="55" />
              <el-table-column fixed prop="beginDate" label="获得时间" />
              <el-table-column prop="name" label="奖项名称" />
              <el-table-column prop="ossid" label="证明文件">
                <template #default="scope">
                  <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                    >预览</el-button
                  >
                  <span v-else>无</span>
                </template>
              </el-table-column>
              <el-table-column prop="ossid" label="认证状态">
                <template #default="scope">
                  <el-tag v-if="scope.row?.status == 1" type="primary">审核中</el-tag>
                  <el-tag v-if="scope.row?.status == 2" type="success">通过</el-tag>
                  <el-tag v-if="scope.row?.status == 3" type="danger">
                    <el-tooltip class="box-item" effect="dark" :content="scope.row?.reason" placement="top-end"> 不通过 </el-tooltip>
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column v-if="routeParams.type === 'approval'" fixed="right" label="操作" width="100">
                <template #default="scope">
                  <authOperateItem :data="scope.row" @on-click="handleClick" />
                </template>
              </el-table-column>
            </el-table>
          </el-card>

          <el-card v-show="form.userInfoAuthDetailMap?.academicPosition" class="from-card" shadow="never">
            <template #header>学术任职</template>
            <el-table
              ref="academicPosition"
              :data="form.userInfoAuthDetailMap?.academicPosition"
              style="width: 100%"
              @selection-change="handleAcademicSelectionChange"
            >
              <el-table-column type="selection" width="55" />
              <el-table-column fixed prop="beginDate" label="开始时间" />
              <el-table-column prop="endDate" label="结束时间" />
              <el-table-column prop="organization" label="单位" />
              <el-table-column prop="position" label="职务" />
              <el-table-column prop="ossid" label="证明文件">
                <template #default="scope">
                  <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                    >预览</el-button
                  >
                  <span v-else>无</span>
                </template>
              </el-table-column>
              <el-table-column prop="ossid" label="认证状态">
                <template #default="scope">
                  <el-tag v-if="scope.row?.status == 1" type="primary">审核中</el-tag>
                  <el-tag v-if="scope.row?.status == 2" type="success">通过</el-tag>
                  <el-tag v-if="scope.row?.status == 3" type="danger">
                    <el-tooltip class="box-item" effect="dark" :content="scope.row?.reason" placement="top-end"> 不通过 </el-tooltip>
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column v-if="routeParams.type === 'approval'" fixed="right" label="操作" width="100">
                <template #default="scope">
                  <authOperateItem :data="scope.row" @on-click="handleClick" />
                </template>
              </el-table-column>
            </el-table>
          </el-card>
        </div>
      </div>
    </el-card>
    <!-- 提交组件 -->
    <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
    <!-- 审批记录 -->
    <approvalRecord ref="approvalRecordRef" />
    <!-- 填写不通过原因的模式框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="authFormRef" :model="authForm" :rules="authRules" label-width="80px">
        <el-form-item label="认证：">不通过</el-form-item>
        <el-form-item label="说明原因" prop="reason">
          <el-input v-model="authForm.reason" type="textarea" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="handleSubmit">确 定</el-button>
          <el-button @click="handleCancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="userInfoAuth" lang="ts">
import { getUserApply, auditUserApply } from '@/api/resume/apply/index';
import { UserInfoAuthVo, UserInfoAuthQuery, UserInfoAuditForm } from '@/api/resume/apply/types';
import { startWorkFlow } from '@/api/workflow/task';
import SubmitVerify from '@/components/Process/submitVerifyCst.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import AuthOperateItem from '@/views/resume/apply/authOperateItem.vue';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { member_yes_no } = toRefs<any>(proxy?.useDict('member_yes_no')); //是否
const { resume_degee } = toRefs<any>(proxy?.useDict('resume_degee')); //学位
const { gcp_level } = toRefs<any>(proxy?.useDict('gcp_level')); //gcp级别
import useUpload from '@/api/resume/achList/hooks/useUpload';
const { uploadDialog, handleOpenUpload, infoItemForm, resetDialog, handleFilePreview, iframeSrc, filePreviewDialog } = useUpload();
const dialog = ref<DialogOption>({
  visible: false,
  title: '填写原因'
});
const authFormRef = ref<ElFormInstance>();
const isPass = ref(false);
const router = useRouter();
const route = useRoute();

const buttonLoading = ref(false);
const loading = ref(true);
const leaveTime = ref<Array<string>>([]);
//路由参数
const routeParams = ref<Record<string, any>>({});
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
//审批记录组件
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();

const leaveFormRef = ref<ElFormInstance>();

const submitFormData = ref<StartProcessBo>({
  businessKey: '',
  tableName: '',
  variables: {}
});
const taskVariables = ref<Record<string, any>>({});

const initFormData: UserInfoAuthVo = {
  id: undefined,
  userVo: undefined,
  status: '',
  userId: ''
};

const data = reactive<PageData<UserInfoAuthVo, UserInfoAuthQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10
  },
  rules: {
    id: [{ required: true, message: '主键不能为空', trigger: 'blur' }]
  }
});

const { form, rules } = toRefs(data);

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  leaveTime.value = [];
  leaveFormRef.value?.resetFields();
};

/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getUserApply(routeParams.value.id);
    console.log('getUserApply->', res);
    Object.assign(form.value, res.data);
    loading.value = false;
    buttonLoading.value = false;
  });
};

const submitForm = async (status: string) => {
  buttonLoading.value = true;
  // 这个页面不做修改，直接提交
  await handleStartWorkFlow(form.value);
};

//提交申请
const handleStartWorkFlow = async (data: UserInfoAuthVo) => {
  try {
    // 流程定义->表名/表单KEY
    submitFormData.value.tableName = 'user_info_audit';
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
//审批记录
const handleApprovalRecord = () => {
  approvalRecordRef.value.init(form.value.id);
};
//提交回调
const submitCallback = async () => {
  await proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};

//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1); // 返回有问题，好像是iframe地址的影响，toto
};

/**
 * 监听列表选中/取消事件
 */
let eduExperienceList = [];
const handleEduSelectionChange = (selection) => {
  eduExperienceList = [];
  eduExperienceList = eduExperienceList.concat(selection);
};
let workExperienceList = [];
const handleWorkSelectionChange = (selection) => {
  workExperienceList = [];
  workExperienceList = workExperienceList.concat(selection);
};
let clinicalExperienceList = [];
const handleClinicalSelectionChange = (selection) => {
  clinicalExperienceList = [];
  clinicalExperienceList = clinicalExperienceList.concat(selection);
};
let awardList = [];
const handleAwardSelectionChange = (selection) => {
  awardList = [];
  awardList = awardList.concat(selection);
};
let gcpList = [];
const handleGcpSelectionChange = (selection) => {
  gcpList = [];
  gcpList = awardList.concat(selection);
};
let academicPositionList = [];
const handleAcademicSelectionChange = (selection) => {
  academicPositionList = [];
  academicPositionList = academicPositionList.concat(selection);
};

const handleBatchPass = async () => {
  let ids = [];
  ids = ids.concat(eduExperienceList?.map((item) => item.detailId) || []);
  ids = ids.concat(workExperienceList?.map((item) => item.detailId) || []);
  ids = ids.concat(clinicalExperienceList?.map((item) => item.detailId) || []);
  ids = ids.concat(awardList?.map((item) => item.detailId) || []);
  ids = ids.concat(academicPositionList?.map((item) => item.detailId) || []);

  if (!ids || ids.length == 0) {
    proxy?.$modal.msgError('请选择一条或多条进行操作');
    return;
  }

  const list = [];
  ids.forEach((id) => {
    list.push({
      id: id,
      status: 2,
      reason: '认证通过'
    });
  });

  try {
    buttonLoading.value = true;
    const res = await auditUserApply(list);
    if (res.code == 200) {
      proxy?.$modal.msgSuccess('保存成功');
      resetAuthForm();
      getInfo();
      dialog.value.visible = false;
    } else {
      proxy?.$modal.msgError('保存失败');
    }
  } finally {
    buttonLoading.value = false;
  }
};

//审批
const approvalVerifyOpen = async () => {
  let p1 = checkInfoItemState(form.value.userInfoAuthDetailMap?.eduExperience);
  let p2 = checkInfoItemState(form.value.userInfoAuthDetailMap?.workExperience);
  let p3 = checkInfoItemState(form.value.userInfoAuthDetailMap?.clinicalExperience);
  let p4 = checkInfoItemState(form.value.userInfoAuthDetailMap?.award);
  let p5 = checkInfoItemState(form.value.userInfoAuthDetailMap?.academicPosition);
  var res = (await Promise.all([p1, p2, p3, p4, p5])).map((p) => p);
  console.log('res->', res);
  const isValid = res.every((result) => result === true); // 只要有一个验证未通过，立即返回false;
  console.log('isValid->', isValid);
  if (!isValid) {
    proxy?.$modal.msgError('请完成信息的认证操作');
    return;
  }

  if (!checkInfoItemStateIsExist()) {
    console.log('调用驳回！！！！！');
    submitVerifyRef.value.openBackDialog(routeParams.value.taskId);
    return;
  }
  submitVerifyRef.value.openDialog(routeParams.value.taskId);
};
//校验提交按钮是否显示
const submitButtonShow = computed(() => {
  return (
    routeParams.value.type === 'add' ||
    (routeParams.value.type === 'update' &&
      form.value.status &&
      (form.value.status === 'draft' || form.value.status === 'cancel' || form.value.status === 'back'))
  );
});

//校验审批按钮是否显示
const approvalButtonShow = computed(() => {
  return routeParams.value.type === 'approval' && form.value.status && form.value.status === 'waiting';
});

// 获取信息项状态
const getInfoItemState = (list) => {
  if (!list) {
    return [];
  }
  return list?.map((item) => (item.status === 3 ? false : true));
};

// 认证状态是否存在失败
const checkInfoItemStateIsExist = () => {
  let list = [];
  list = list.concat(getInfoItemState(form.value.userInfoAuthDetailMap?.eduExperience));
  list = list.concat(getInfoItemState(form.value.userInfoAuthDetailMap?.workExperience));
  list = list.concat(getInfoItemState(form.value.userInfoAuthDetailMap?.clinicalExperience));
  list = list.concat(getInfoItemState(form.value.userInfoAuthDetailMap?.award));
  list = list.concat(getInfoItemState(form.value.userInfoAuthDetailMap?.academicPosition));

  console.log('checkInfoItemStateIsExist->', list);

  // const arr = list?.map((item) => (item.status === 3 ? false : true));
  const flag = list?.every((item) => item === true);
  return flag;
};
/**验证是否每项都已审 */
const checkInfoItemState = (list) => {
  return new Promise((resolve) => {
    // console.log('checkInfoItemState->', JSON.stringify(list));
    if (!list || list.length == 0) {
      // 未审核的信息项无需审核
      resolve(true);
    } else {
      const arr = list?.map((item) => (item.status === 1 ? false : true));
      const flag = arr?.every((item) => item === true);
      if (flag) {
        resolve(true);
      } else {
        resolve(false);
      }
    }
  });
};

/** 认证意见 */
const initAuthForm: UserInfoAuditForm = reactive({
  id: 0,
  status: 0,
  reason: ''
});
const authData = reactive({
  form: { ...initAuthForm },
  rules: {
    reason: [{ required: true, message: '请填写不通过的原因', trigger: 'blur' }]
  }
});

const { form: authForm, rules: authRules } = toRefs(authData);

/** 表单重置 */
const resetAuthForm = () => {
  authForm.value = { ...initAuthForm };
  authFormRef.value?.resetFields();
};

const handleClick = (data, status) => {
  console.log('handleClick->', data);
  const form = { id: data.detailId, status, reason: data.reason };
  Object.assign(authForm.value, form);
  if (status === 2) {
    authForm.value.reason = '认证通过';
    handleSubmit();
    return;
  } else {
    authForm.value.reason = '';
  }
  dialog.value.visible = true;
};
const handleSubmit = async () => {
  const valid = authForm.value.status == 2 ? true : await authFormRef.value?.validate();
  if (valid) {
    try {
      buttonLoading.value = true;
      const res = await auditUserApply([authForm.value]);
      if (res.code == 200) {
        proxy?.$modal.msgSuccess('保存成功');
        resetAuthForm();
        getInfo();
        dialog.value.visible = false;
      } else {
        proxy?.$modal.msgError('保存失败');
      }
    } finally {
      buttonLoading.value = false;
    }
  }
};

const handleCancel = () => {
  resetAuthForm();
  dialog.value.visible = false;
};

watch(
  () => iframeSrc.value,
  () => {
    console.log('proxy.$route->', proxy.$route);
    // 动态修改路由参数
    // proxy.$router({
    //   query: proxy.$route.query
    // });
  }
);

onMounted(() => {
  nextTick(async () => {
    routeParams.value = proxy.$route.query;
    reset();
    loading.value = false;
    if (routeParams.value.type === 'update' || routeParams.value.type === 'view' || routeParams.value.type === 'approval') {
      getInfo();
    }
  });
});
</script>

<style scoped>
.view-box:deep(.el-card__body) {
  height: 100%;
}
.app-container {
  display: flex;
  height: 100%;
  padding: 0;
}

.sidebar {
  width: 85%;
  overflow: hidden;
}

.form-container {
  width: 70%;
  justify-content: center;
  align-items: center;
  display: flex;
  flex-wrap: wrap;
  align-content: flex-start;
  overflow-y: auto;
  border-left: 1px solid #e5e5e5;
}
.form-container .from-card {
  width: 98%;
}
.preview-iframe {
  width: 100%;
  height: 100%;
}
.el-table .warning-row {
  --el-table-tr-bg-color: var(--el-color-warning-light-9);
}
.el-table .success-row {
  --el-table-tr-bg-color: var(--el-color-success-light-9);
}
.el-button + .el-button.btn-fail {
  margin-left: 0 !important;
}
</style>
