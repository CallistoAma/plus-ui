<template>
  <div>
    <div style="display: flex; justify-content: flex-end; margin-bottom: 10px">
      <el-button type="primary" @click="handleSureSubmit()">确认提交</el-button>
    </div>

    <el-collapse v-model="activeNames" @change="handleChange">
      <!-- 基本信息 -->
      <el-collapse-item name="1">
        <template #title>
          <b style="font-size: 18px">基本信息</b>
        </template>
        <el-row>
          <el-col :span="12">
            <el-form-item label="姓名：">{{ info?.name }}</el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="科室：">{{ info?.department }}</el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="手机号：">{{ info?.telephone }}</el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮箱：">{{ info?.email }}</el-form-item>
          </el-col>
        </el-row>
      </el-collapse-item>

      <el-empty v-if="isEmpty" description="暂无需要提交认证的信息" class="m-t-20" />

      <!-- 教育经历 -->
      <el-collapse-item v-if="infoItem?.eduExperience[0]?.beginDate" name="2">
        <template #title>
          <b style="font-size: 18px">教育经历</b>
        </template>
        <el-table ref="eduExperienceRef" :data="infoItem?.eduExperience" style="width: 100%" @selection-change="handleEduSelectionChange">
          <el-table-column type="selection" width="55" />
          <el-table-column fixed prop="beginDate" label="开始时间" min-width="20%" />
          <el-table-column prop="endDate" label="结束时间" min-width="20%" />
          <el-table-column prop="school" label="学校" min-width="20%" />
          <el-table-column prop="degree" label="学位" min-width="20%">
            <template #default="scope">
              <dict-tag class="tag-style" :options="resume_degee" :value="scope.row?.degree" />
            </template>
          </el-table-column>
          <el-table-column prop="mentor" label="导师" min-width="20%" />
          <el-table-column prop="ossid" label="证明文件" min-width="20%">
            <template #default="scope">
              <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                >文件预览</el-button
              >
              <span v-else>无</span>
            </template>
          </el-table-column>
          <el-table-column v-if="false" fixed="right" label="操作">
            <template #default>
              <el-button link type="primary" size="small" @click="handleClick"> 修改 </el-button>
              <el-button link type="primary" size="small">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-collapse-item>

      <!-- 工作经历 -->
      <el-collapse-item v-if="infoItem?.workExperience[0]?.beginDate" name="3">
        <template #title>
          <b style="font-size: 18px">工作经历</b>
        </template>
        <el-table ref="workExperienceRef" :data="infoItem?.workExperience" style="width: 100%" @selection-change="handleWorkSelectionChange">
          <el-table-column type="selection" width="55" />
          <el-table-column fixed prop="beginDate" label="开始时间" />
          <el-table-column prop="endDate" label="结束时间" />
          <el-table-column prop="organization" label="单位" />
          <el-table-column prop="department" label="科室" />
          <el-table-column prop="position" label="职务" />
          <el-table-column prop="ossid" label="证明文件">
            <template #default="scope">
              <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                >文件预览</el-button
              >
              <span v-else>无</span>
            </template>
          </el-table-column>
          <el-table-column v-if="false" fixed="right" label="操作">
            <template #default>
              <el-button link type="primary" size="small" @click="handleClick"> 修改 </el-button>
              <el-button link type="primary" size="small">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-collapse-item>

      <!-- 临床研究经历 -->
      <el-collapse-item v-if="infoItem?.clinicalExperience[0]?.beginDate" name="4">
        <template #title>
          <b style="font-size: 18px">临床研究经历</b>
        </template>
        <el-table
          ref="clinicalExperienceRef"
          :data="infoItem?.clinicalExperience"
          style="width: 100%"
          @selection-change="handleClinicalSelectionChange"
        >
          <el-table-column type="selection" width="55" />
          <el-table-column fixed prop="beginDate" label="开始时间" min-width="20%" />
          <el-table-column prop="endDate" label="结束时间" min-width="20%" />
          <el-table-column prop="organization" label="单位" min-width="20%" />
          <el-table-column prop="projectName" label="项目" min-width="40%" />
          <el-table-column prop="ossid" label="证明文件" min-width="20%">
            <template #default="scope">
              <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                >文件预览</el-button
              >
              <span v-else>无</span>
            </template>
          </el-table-column>
          <el-table-column v-if="false" fixed="right" label="操作">
            <template #default>
              <el-button link type="primary" size="small" @click="handleClick"> 修改 </el-button>
              <el-button link type="primary" size="small">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-collapse-item>

      <el-collapse-item v-if="infoItem?.gcp[0]?.beginDate" name="5">
        <template #title>
          <b style="font-size: 18px">GCP证书</b>
        </template>
        <el-table ref="gcpRef" :data="infoItem?.gcp" style="width: 100%" @selection-change="handleGcpSelectionChange">
          <el-table-column type="selection" width="55" />
          <el-table-column fixed prop="beginDate" label="获得时间" min-width="20%" />
          <el-table-column prop="level" label="证书级别" min-width="20%">
            <template #default="scope">
              <dict-tag class="tag-style" :options="gcp_level" :value="scope.row?.level" />
            </template>
          </el-table-column>
          <el-table-column prop="expirationDate" label="有效期（年）" min-width="20%" />
          <el-table-column prop="isExpiration" label="是否到期" min-width="20%">
            <template #default="scope">
              <dict-tag class="tag-style" :options="member_yes_no" :value="scope.row?.isExpiration" />
            </template>
          </el-table-column>
          <el-table-column prop="ossid" label="证明文件" min-width="20%">
            <template #default="scope">
              <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                >文件预览</el-button
              >
              <span v-else>无</span>
            </template>
          </el-table-column>
          <el-table-column v-if="false" fixed="right" label="操作">
            <template #default>
              <el-button link type="primary" size="small" @click="handleClick"> 修改 </el-button>
              <el-button link type="primary" size="small">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-collapse-item>

      <el-collapse-item v-if="infoItem?.award[0]?.beginDate" name="6">
        <template #title>
          <b style="font-size: 18px">获奖</b>
        </template>
        <el-table ref="awardRef" :data="infoItem?.award" style="width: 100%" @selection-change="handleAwardSelectionChange">
          <el-table-column type="selection" width="55" />
          <el-table-column fixed prop="beginDate" label="获得时间" min-width="20%" />
          <el-table-column prop="name" label="奖项名称" min-width="80%" />
          <el-table-column prop="ossid" label="证明文件" min-width="20%">
            <template #default="scope">
              <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                >文件预览</el-button
              >
              <span v-else>无</span>
            </template>
          </el-table-column>
          <el-table-column v-if="false" fixed="right" label="操作">
            <template #default>
              <el-button link type="primary" size="small" @click="handleClick"> 修改 </el-button>
              <el-button link type="primary" size="small">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-collapse-item>

      <!-- 学术任职 -->
      <el-collapse-item v-if="infoItem?.academicPosition[0]?.beginDate" name="7">
        <template #title>
          <b style="font-size: 18px">学术任职</b>
        </template>
        <el-table ref="academicPositionRef" :data="infoItem?.academicPosition" style="width: 100%" @selection-change="handleAcademicSelectionChange">
          <el-table-column type="selection" width="55" />
          <el-table-column fixed prop="beginDate" label="开始时间" min-width="20%" />
          <el-table-column prop="endDate" label="结束时间" min-width="20%" />
          <el-table-column prop="organization" label="单位" min-width="20%" />
          <el-table-column prop="position" label="职务" min-width="40%" />
          <el-table-column prop="ossid" label="证明文件" min-width="20%">
            <template #default="scope">
              <el-button v-if="scope.row.ossId" type="primary" icon="View" link size="small" @click="handleFilePreview(scope.row.ossId)"
                >文件预览</el-button
              >
              <span v-else>无</span>
            </template>
          </el-table-column>
          <el-table-column v-if="false" fixed="right" label="操作">
            <template #default>
              <el-button link type="primary" size="small" @click="handleClick"> 修改 </el-button>
              <el-button link type="primary" size="small">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-collapse-item>
    </el-collapse>

    <!-- 提交组件 -->
    <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
    <!-- 审批记录 -->
    <approvalRecord ref="approvalRecordRef" />
    <!-- 文件预览 -->
    <el-dialog
      v-model="filePreviewDialog.visible"
      modal-class="file-preview custom-full-dialog"
      :title="filePreviewDialog.title"
      fullscreen
      append-to-body
    >
      <iframe :src="iframeSrc" frameborder="0" class="preview-iframe"></iframe>
    </el-dialog>
  </div>
</template>

<script lang="ts" name="resumeInfoApply" setup>
import { ResumeVO } from '@/api/resume/resumeList/types';
import { UserInfoAuthForm } from '@/api/resume/apply/types';
import { addUserApply, getUserApplyTodo } from '@/api/resume/apply/index';
import { ElTable } from 'element-plus';
import { startWorkFlow } from '@/api/workflow/task';
import SubmitVerify from '@/components/Process/submitVerifyCst.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import useUpload from '@/api/resume/achList/hooks/useUpload';
import { object } from 'vue-types';
const { handleFilePreview, iframeSrc, filePreviewDialog } = useUpload();
const taskVariables = ref<Record<string, any>>({});
const buttonLoading = ref(false);
const loading = ref(true);
const isEmpty = ref(false);
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const props = defineProps({
  info: {
    type: Object as PropType<ResumeVO>,
    required: true
  }
});
const eduExperienceRef = ref<InstanceType<typeof ElTable>>();
const workExperienceRef = ref<InstanceType<typeof ElTable>>();
const clinicalExperienceRef = ref<InstanceType<typeof ElTable>>();
const awardRef = ref<InstanceType<typeof ElTable>>();
const gcpRef = ref<InstanceType<typeof ElTable>>();
const academicPositionRef = ref<InstanceType<typeof ElTable>>();
const { info } = toRefs(props);
console.log('info->', info);
const activeNames = ref(['1', '2', '3', '4', '5', '6', '7']);
const { resume_degee } = toRefs<any>(proxy?.useDict('resume_degee')); //学位
const { member_yes_no } = toRefs<any>(proxy?.useDict('member_yes_no')); //是否
const { gcp_level } = toRefs<any>(proxy?.useDict('gcp_level')); //gcp级别
console.log('member_yes_no->', member_yes_no, resume_degee);
// 非响应数据
const baseInfoItem = {
  id: null,
  eduExperience: [
    {
      beginDate: '',
      endDate: '',
      school: '',
      degree: '',
      mentor: '',
      uid: '',
      state: '',
      ossId: ''
    }
  ],
  workExperience: [
    {
      beginDate: '',
      endDate: '',
      organization: '',
      department: '',
      position: '',
      uid: '',
      state: '',
      ossId: ''
    }
  ],
  clinicalExperience: [
    {
      beginDate: '',
      endDate: '',
      organization: '',
      projectName: '',
      uid: '',
      state: '',
      ossId: ''
    }
  ],
  award: [
    {
      beginDate: '',
      name: '',
      uid: '',
      state: '',
      ossId: ''
    }
  ],
  gcp: [
    {
      beginDate: '',
      level: '',
      expirationDate: '',
      uid: '',
      state: '',
      ossId: ''
    }
  ],
  academicPosition: [
    {
      beginDate: '',
      endDate: '',
      organization: '',
      position: '',
      uid: '',
      state: '',
      ossId: ''
    }
  ]
};

const infoItem = reactive({ ...baseInfoItem });

const handleChange = (val: string[]) => {
  // 处理折叠面板的状态变化
};
// 不再这里修改，修改信息项直接回到“个人信息维护页面”修改。
const handleClick = () => {
  console.log('click');
};

/**
 * 默认选中列表项
 */
const selTableItem = (ref, list) => {
  list?.forEach((row) => {
    ref.value?.toggleRowSelection(row, undefined);
  });
};
const initSelTableItem = () => {
  selTableItem(eduExperienceRef, infoItem.eduExperience);
  selTableItem(workExperienceRef, infoItem.workExperience);
  selTableItem(clinicalExperienceRef, infoItem.clinicalExperience);
  selTableItem(awardRef, infoItem.award);
  selTableItem(gcpRef, infoItem.gcp);
  selTableItem(academicPositionRef, infoItem.academicPosition);
};

/**
 * 需要认证的人员信息
 */
interface UserInfoForm {
  userId?: number | string;
  infoType: string;
  infoItem: object;
}

let userInfoFormArr: UserInfoForm[] = [];

/**
 * 监听列表选中/取消事件
 */
let eduExperienceList = [];
const handleEduSelectionChange = (selection) => {
  eduExperienceList = [];
  console.log(selection);
  eduExperienceList = eduExperienceList.concat(selection);
};
let workExperienceList = [];
const handleWorkSelectionChange = (selection) => {
  workExperienceList = [];
  console.log(selection);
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
  gcpList = gcpList.concat(selection);
};
let academicPositionList = [];
const handleAcademicSelectionChange = (selection) => {
  academicPositionList = [];
  academicPositionList = academicPositionList.concat(selection);
};

/**
 * 收集列表选中项
 * @param list
 * @param infoType
 */
const buildUserInfoItem = (list, infoType) => {
  list?.forEach((item: any) => {
    userInfoFormArr.push({
      infoType: infoType,
      infoItem: item
    });
  });
};

/**
 * 验证是否已经上传证明文件
 */
const checkFile = () => {
  const arr = userInfoFormArr?.map((item) => (!item.infoItem?.ossId ? false : true));
  const isValid = arr?.every((item) => item === true);
  if (!isValid) {
    proxy?.$modal.msgError('请上传证明文件');
  }
  return isValid;
};

/**
 * 获取需要认证的人员信息列表
 */
const getUserInfoFormArr = () => {
  userInfoFormArr = [];
  buildUserInfoItem(eduExperienceList, 'eduExperience');
  buildUserInfoItem(workExperienceList, 'workExperience');
  buildUserInfoItem(clinicalExperienceList, 'clinicalExperience');
  buildUserInfoItem(awardList, 'award');
  buildUserInfoItem(gcpList, 'gcp');
  buildUserInfoItem(academicPositionList, 'academicPosition');
};

/**
 * 判断需要认证的人员信息列表是否为空
 */
const checkUserInfoFromArr = () => {
  getUserInfoFormArr();
  isEmpty.value = userInfoFormArr.length == 0;
};

const handleSureSubmit = async () => {
  getUserInfoFormArr();
  if (userInfoFormArr.length == 0) {
    proxy?.$modal.msgError('目前没有需要认证的信息');
    return;
  }

  if (!checkFile()) {
    return;
  }

  await proxy?.$modal.confirm(`是否确认提交信息认证申请？`);

  if (infoItem.id) {
    handleStartWorkFlow(infoItem.id);
  } else {
    const res = await addUserApply(userInfoFormArr);
    if (res.code === 200) {
      infoItem.id = res.data.id;
      handleStartWorkFlow(res.data.id);
      proxy?.$modal.msgSuccess('新增信息成功！');
    } else {
      proxy?.$modal.msgError('新增信息失败！请联系管理员解决！');
    }
  }

  // todo 跳转我的申请
  console.log('userInfoFormArr->', userInfoFormArr);
};

const submitFormData = ref<StartProcessBo>({
  businessKey: '',
  tableName: '',
  variables: {}
});

//提交申请
const handleStartWorkFlow = async (id: string | number) => {
  try {
    // 流程定义-》表名/表单KEY
    submitFormData.value.tableName = 'user_info_audit';
    submitFormData.value.businessKey = id;
    //流程变量
    taskVariables.value = {
      entity: infoItem
    };
    submitFormData.value.variables = taskVariables.value;
    const resp = await startWorkFlow(submitFormData.value);
    if (submitVerifyRef.value) {
      // submitVerifyRef.value.openDialog(resp.data.taskId);
      // 默认自动加入工作流
      await submitVerifyRef.value.autoSubmit(resp.data.taskId);
      buttonLoading.value = false;
    }
  } finally {
    buttonLoading.value = false;
  }
};

/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  reset();
  nextTick(async () => {
    debugger;
    const res = await getUserApplyTodo(info.value.userId);
    console.log('getUserApply->', infoItem, res);
    infoItem.id = '';
    Object.assign(infoItem, res);
    loading.value = false;
    buttonLoading.value = false;
    // 等待列表数据渲染出来后，在选中列表项
    await nextTick();
    initSelTableItem();
    checkUserInfoFromArr();
  });
};

const emits = defineEmits(['on-complate']);

//提交回调
const submitCallback = async () => {
  infoItem.id = '';
  emits('on-complate');
  // 跳转很慢
  // await proxy.$tab.closePage(proxy.$route);
  // proxy.$router.push({
  //   path: '/user/info/apply'
  // });
};
// 重置申请页面的信息
const reset = () => {
  userInfoFormArr = [];
  eduExperienceList = [];
  workExperienceList = [];
  clinicalExperienceList = [];
  awardList = [];
  academicPositionList = [];
  Object.assign(infoItem, baseInfoItem);
};

// 对外暴露列表查询接口
defineExpose({ reset, getInfo });

// onMounted(() => {
//   getInfo();
// });
</script>

<style scoped>
.preview-iframe {
  width: 100%;
  height: 100%;
}
.preview-iframe:v-deep(.el-dialog__body) {
  overflow: hidden;
}
</style>
