<template>
  <div>
    <div class="p-2">
      <el-card shadow="hover" style="padding: 20px; min-height: 620px">
        <!-- 展示应聘人员信息 -->
        <div v-if="staffProfile && staffProfile.name">
          <!-- 标题部分 -->
          <div class="title-container" style="margin-bottom: 70px">
            <span class="font-bold">教工卡信息</span>
<!--            <span v-if="staffProfile.staffNumber" color-coolGray font-200>No.{{ staffProfile.staffNumber }}</span>-->
<!--            <el-form-item v-else label="教工号" label-width="80px">-->
<!--              <el-input-->
<!--                v-model="staffProfile.staffNumber"-->
<!--                placeholder="请分配教工号"-->
<!--                :disabled="disabled"-->
<!--              />-->
<!--            </el-form-item>-->
            <span v-if="staffProfile.staffNumber" color-coolGray font-200>No.{{ staffProfile.staffNumber }}</span>
            <!-- 如果未提交教工号，显示输入框 -->
            <el-form-item v-else label="教工号" label-width="80px">
              <el-input
                v-model="staffNumberInput"
                placeholder="请分配教工号"
                :disabled="disabled"
              />
            </el-form-item>
          </div>
          <!-- 内容部分 -->
          <el-row :gutter="20" class="content-row">
            <!-- 左侧照片 -->
            <el-col :span="6" class="photo-col">
              <div class="photo-container">
                <img :src="imageUrl" alt="照片" class="photo" />
              </div>
            </el-col>
            <!-- 右侧信息 -->
            <el-col :span="18">
              <el-row :gutter="20">
                <!-- 第一行 -->
                <el-col :span="8">
                  <el-form-item label="姓名" label-width="80px">
                    <el-input v-model="staffProfile.name" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="性别" label-width="80px">
                    <el-input v-model="staffProfile.sex" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="国籍/地区" label-width="80px">
                    <el-input v-model="staffProfile.region" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <!-- 第二行 -->
                <el-col :span="8">
                  <el-form-item label="出生日期" label-width="80px">
                    <el-input v-model="staffProfile.birthDay" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="民族" label-width="80px">
                    <el-input v-model="staffProfile.nationality" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="籍贯" label-width="80px">
                    <el-input v-model="staffProfile.nativePlace" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <!-- 第三行 -->
                <el-col :span="8">
                  <el-form-item label="联系电话" label-width="80px">
                    <el-input v-model="staffProfile.phone" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="电子邮箱" label-width="80px">
                    <el-input v-model="staffProfile.email" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="科室" label-width="80px">
                    <el-input v-model="staffProfile.department" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <!-- 第四行 -->
                <el-col :span="8">
                  <el-form-item label="婚姻状况" label-width="80px">
                    <el-input v-model="staffProfile.maritalStatus" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="通讯地址" label-width="80px">
                    <el-input v-model="staffProfile.contactAddress" :disabled="disabled" />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="内部人员" label-width="80px">
                    <el-input v-model="staffProfile.insider" :disabled="disabled" />
                  </el-form-item>
                </el-col>
              </el-row>
            </el-col>
          </el-row>
        </div>
        <div style="display: flex; justify-content: center; margin-top: 70px">
          <div v-if="routeParams" class="dialog-footer" style="display: flex; justify-content: center">
            <el-button v-show="reviewButtonShow" :loading="buttonLoading" type="primary" @click="approvalVerifyOpen">审批 </el-button>
            <el-button type="primary" @click="handleApprovalRecord">流程进度</el-button>
            <el-button v-show="reviewButtonShow" :loading="buttonLoading" :type="disabled==true?'danger':'success'" @click="changeOrSave">{{ disabled?'修改':'保存' }}</el-button>
          </div>
          <div>
            <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" @last-node="lastNodeCallback" />
            <approvalRecord ref="approvalRecordRef" />
          </div>
        </div>
      </el-card>
    </div>

    <!-- 修改信息的 Dialog -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1200px" append-to-body>
      <el-form ref="staffProfileFormRef" :model="form" :rules="rules" label-width="80px">
        <el-row :gutter="20">
          <!-- 左侧：上传照片 -->
          <el-col :span="6">
            <el-form-item label="照片" prop="picture">
              <image-upload v-model="form.picture" />
            </el-form-item>
          </el-col>

          <!-- 右侧：表单内容 -->
          <el-col :span="18">
            <el-row :gutter="20">
              <!-- 第一行 -->
              <el-col :span="8">
                <el-form-item label="姓名" prop="name">
                  <el-input v-model="form.name" placeholder="请输入用户姓名" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="性别" prop="sex">
                  <el-select v-model="form.sex" placeholder="请选择性别">
                    <el-option label="男" value="男" />
                    <el-option label="女" value="女" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="国籍/地区" prop="region">
                  <RegionPicker v-model="form.region" required placeholder="请选择省/市/区" size="default" style="width: 100%" />
                </el-form-item>
              </el-col>
              <!--            <el-col :span="8">-->
              <!--              <el-form-item label="国籍/地区" prop="nationality">-->
              <!--                <el-input v-model="form.region" placeholder="请输入国籍/地区" />-->
              <!--              </el-form-item>-->
              <!--            </el-col>-->
              <!-- 第二行 -->
              <el-col :span="8">
                <el-form-item label="出生日期" prop="birthDay">
                  <el-date-picker v-model="form.birthDay" type="date" placeholder="请选择出生日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="民族" prop="nationality">
                  <el-select v-model="form.nationality" placeholder="请选择民族">
                    <el-option v-for="option in nationalityOptions" :key="option" :label="option" :value="option" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="籍贯" prop="nativePlace">
                  <RegionPicker v-model="form.nativePlace" required placeholder="请输入籍贯" size="default" style="width: 100%" />
                </el-form-item>
              </el-col>
              <!--            <el-col :span="8">-->
              <!--              <el-form-item label="籍贯" prop="nativePlace">-->
              <!--                <el-input v-model="form.nativePlace" placeholder="请输入籍贯" />-->
              <!--              </el-form-item>-->
              <!--            </el-col>-->
              <!-- 第三行 -->
              <el-col :span="8">
                <el-form-item label="联系电话" prop="phone">
                  <el-input v-model="form.phone" placeholder="请输入联系电话" />
                </el-form-item>
                c
              </el-col>
              <el-col :span="8">
                <el-form-item label="电子邮箱" prop="email">
                  <el-input v-model="form.email" placeholder="请输入电子邮箱" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="科室" prop="department">
                  <el-select v-model="form.department" placeholder="请输入科室">
                    <el-option label="耳鼻咽喉科" value="耳鼻咽喉科" />
                    <el-option label="皮肤科" value="皮肤科" />
                  </el-select>
                </el-form-item>
              </el-col>
              <!-- 第四行 -->
              <el-col :span="8">
                <el-form-item label="婚姻状况" prop="maritalStatus">
                  <el-select v-model="form.maritalStatus" placeholder="请选择婚姻状况">
                    <el-option label="未婚" value="未婚" />
                    <el-option label="已婚" value="已婚" />
                    <el-option label="其他" value="其他" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="通讯地址" prop="contactAddress">
                  <el-input v-model="form.contactAddress" placeholder="请输入通讯地址" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="内部人员" prop="insider">
                  <el-select v-model="form.insider" placeholder="是否为内部人员">
                    <el-option label="是" value="是" />
                    <el-option label="否" value="否" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <div class="dialog-footer" style="display: flex; justify-content: center">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog v-model="cancelDialog.visible" :title="cancelDialog.title" width="400px" append-to-body>
      <div class="dialog-footer" style="display: flex; justify-content: center">
        <el-button :loading="buttonLoading" type="primary" @click="cancelChangeConfirm">确 定</el-button>
        <el-button @click="cancelChangeCancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog v-model="staffNumberDialog.visible" title="请输入教工号">
      <el-form>
        <el-form-item label="教工号">
          <el-input v-model="staffProfile.value.staffNumber" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="staffNumberDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="onDialogConfirm">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="StaffProfile" lang="ts">
import {
  listStaffProfile,
  getStaffProfile,
  delStaffProfile,
  addStaffProfile,
  updateStaffProfile,
  updateStaffProfileStatus,
  getPhotoLink
} from '@/api/staff/staffProfile';
import RegionPicker from '@/components/RegionPicker/RegionPicker.vue';
import { StaffProfileVO, StaffProfileQuery, StaffProfileForm } from '@/api/staff/staffProfile/types';
import { computed, reactive, ref } from 'vue';
import { getUserProfile } from '@/api/system/user';
import { addRecruitType, updateRecruitType } from '@/api/todolist/recruitType';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import { AxiosResponse } from 'axios';
import { AppointmentFlowForm, AppointmentFlowVO } from '@/api/workflow/appointmentFlow/types';
import { addAppointmentFlow, updateAppointmentFlow } from '@/api/workflow/appointmentFlow';
import { StaffProfileFlowForm, StaffProfileFlowVO } from '@/api/workflow/staffProfileFlow/types';
import {
  addStaffProfileFlow,
  delStaffProfileFlow,
  getStaffProfileFlow,
  listStaffProfileFlow,
  updateStaffProfileFlow
} from '@/api/workflow/staffProfileFlow';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import { startWorkFlow } from '@/api/workflow/task/index';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const staffProfile = ref<StaffProfileFlowVO | null>(null);
const buttonLoading = ref(false);
const imageUrl = ref('');
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const routeParams = ref<Record<string, any>>({});
const queryFormRef = ref<ElFormInstance>();
const staffProfileFormRef = ref<ElFormInstance>();
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const nationalityOptions = [
  '汉族',
  '蒙古族',
  '回族',
  '藏族',
  '维吾尔族',
  '苗族',
  '彝族',
  '壮族',
  '布依族',
  '朝鲜族',
  '满族',
  '侗族',
  '瑶族',
  '白族',
  '土家族',
  '哈尼族',
  '哈萨克族',
  '傣族',
  '黎族',
  '傈僳族',
  '佤族',
  '畲族',
  '高山族',
  '拉祜族',
  '水族',
  '东乡族',
  '纳西族',
  '景颇族',
  '柯尔克孜族',
  '土族',
  '达斡尔族',
  '仫佬族',
  '羌族',
  '布朗族',
  '撒拉族',
  '毛南族',
  '仡佬族',
  '锡伯族',
  '阿昌族',
  '普米族',
  '塔吉克族',
  '怒族',
  '乌孜别克族',
  '俄罗斯族',
  '鄂温克族',
  '德昂族',
  '保安族',
  '裕固族',
  '京族',
  '塔塔尔族',
  '独龙族',
  '鄂伦春族',
  '赫哲族',
  '门巴族',
  '珞巴族',
  '基诺族'
];
const cancelDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const staffNumberDialog = reactive<DialogOption>({
  visible: false,
  title: '分配教工号'
});

let disabled = ref(true);
const staffNumberInput = ref('');

const initFormData: StaffProfileForm = {
  userId: undefined,
  name: undefined,
  sex: undefined,
  region: undefined,
  birthDay: undefined,
  nationality: undefined,
  nativePlace: undefined,
  phone: undefined,
  email: undefined,
  department: undefined,
  maritalStatus: undefined,
  contactAddress: undefined,
  insider: undefined,
  picture: undefined
};
const data = reactive<PageData<StaffProfileForm, StaffProfileQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    params: {}
  },
  rules: {
    userId: [{ required: true, message: '用户id不能为空', trigger: 'blur' }],
    name: [{ required: true, message: '申请人名称不能为空', trigger: 'blur' }],
    sex: [{ required: true, message: '性别不能为空', trigger: 'blur' }],
    region: [{ required: true, message: '国籍/地区不能为空', trigger: 'blur' }],
    birthDay: [{ required: true, message: '出生日期不能为空', trigger: 'blur' }],
    picture: [{ required: true, message: '照片不能为空', trigger: 'blur' }]
  }
});

let flowFormData: StaffProfileFlowForm = {
  id: undefined,
  staffProfileFlowType: undefined,
  startDate: undefined,
  endDate: undefined,
  staffProfileFlowDays: undefined,
  remark: undefined,
  status: undefined
};
const taskVariables = ref<Record<string, any>>({});
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();
let isNewAdded = ref(false);
let reviewButtonShow = ref(true);

//审批记录组件
const dialogVisible = reactive<DialogOption>({
  visible: false,
  title: '流程定义'
});
const submitFormData = ref<StartProcessBo>({
  businessId: '',
  flowCode: '',
  variables: {}
});
const flowCode = ref<string>('');
const flowCodeOptions = [
  {
    value: 'staffProfile',
    label: '教工管理'
  }
];
const { queryParams, form, rules } = toRefs(data);

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  staffProfileFormRef.value?.resetFields();
};

/** 查询教工卡信息 */
const getProfileFlow = async () => {
  loading.value = true;
  const res = await getStaffProfileFlow(routeParams.value.id);
  const res2 = await getStaffProfile(res.data.userId);
  console.log('res2', res2);
  if (res2.data == null) {
    console.log('res2.data==null');
    isNewAdded.value = true;
  }
  if (res.data.birthDay != null) res.data.birthDay = res.data.birthDay.slice(0, 10);
  staffProfile.value = res.data;
  console.log(staffProfile.value);
  if (staffProfile.value.picture != '') {
    const res2 = await getPhotoLink(staffProfile.value.picture);
    imageUrl.value = res2.data[0].url;
  }
};

const changeInfo = () => {
  reset();
  dialog.visible = true;
  dialog.title = '修改教工信息';
  // form.value.userId = staffProfile.value?.userId;
  // form.value = staffProfile.value;
  //浅拷贝
  form.value = Object.assign({}, staffProfile.value);
};

const isEditButtonEnabled = computed(() => {
  return Number(staffProfile.value.status) === 6 || Number(staffProfile.value.status) === 0;
});

const approvalVerifyOpen = () => {
  submitVerifyRef.value.openDialog(routeParams.value.taskId);
};
const changeOrSave = () => {
  //禁止状态下点击，则为'修改'按钮
  if(disabled.value==true){
    disabled.value=false
  }
  //非禁止状态下点击，则为'保存'按钮
  else{
    disabled.value=true
    console.log(staffProfile.value);
    staffProfile.value.staffNumber=staffNumberInput.value
    updateStaffProfileFlow(staffProfile.value);
    console.log(staffProfile.value);
    proxy?.$modal.msgSuccess('保存成功');
  }
};
const handleApprovalRecord = () => {
  approvalRecordRef.value.init(staffProfile.value.id);
};
const submitForm = async () => {
  //提交表单信息
  staffProfileFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      form.value.status = '1';
      if (form.value.userId) {
        await updateStaffProfile(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addStaffProfile(form.value).finally(() => (buttonLoading.value = false));
      }
      await submitFlowForm('submit', form.value.userId);
      await getProfile();
    }
  });
};

const submitFlowForm = async (status: string, userId: number | string) => {
  flowFormData = {
    ...flowFormData,
    startDate: new Date().toISOString(),
    endDate: '2021-01-03',
    staffProfileFlowType: '1',
    userId: userId // 使用传入的最新userId
  };
  try {
    buttonLoading.value = true;
    let res: AxiosResponse<StaffProfileFlowVO>;
    if (flowFormData.id) {
      console.log('update');
      res = await updateStaffProfileFlow(flowFormData);
    } else {
      console.log('add');
      res = await addStaffProfileFlow(flowFormData);
    }
    flowFormData = res.data;
    if (status === 'draft') {
      buttonLoading.value = false;
      proxy?.$modal.msgSuccess('暂存成功');
      proxy.$tab.closePage(proxy.$route);
      proxy.$router.go(-1);
    } else {
      flowCode.value = flowCodeOptions[0].value;
      dialogVisible.visible = true;
      await handleStartWorkFlow(res.data);
    }
  } finally {
    buttonLoading.value = false;
  }
};

//提交申请
const handleStartWorkFlow = async (data: StaffProfileFlowForm) => {
  try {
    submitFormData.value.flowCode = flowCode.value;
    submitFormData.value.businessId = data.id;
    //流程变量
    // taskVariables.value = {
    //   staffProfileFlowDays: data.staffProfileFlowDays
    // };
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

const submitCallback = () => {
  dialog.visible = false;
  window.history.back(); // 返回上一级页面
};
const cancelCallback = () => {
  console.log('删除流程');
  delStaffProfileFlow(flowFormData.id);
};

const lastNodeCallback = () => {
  //status为1标志流程结束
  staffProfile.value.status = '1';
  updateStaffProfileFlow(staffProfile.value);
  staffProfile.value.status = '0';
  //
  if (isNewAdded.value) {
    addStaffProfile(staffProfile.value);
  } else {
    updateStaffProfile(staffProfile.value);
  }
};

// const lastNodeCallback = async () => {
//   // status为1标志流程结束
//   staffProfile.value.status = '1';
//   updateStaffProfileFlow(staffProfile.value);
//   staffProfile.value.status = '0';
//
//   // 如果用户是新申请，没有教工号，则弹窗让审核人输入 staffNumber
//   console.log("111")
//   console.log(staffProfile.value.staffNumber)
//   if (!staffProfile.value.staffNumber) {
//     console.log("222")
//     await waitForStaffNumberInput(); // 等用户填写后再执行下面的逻辑
//     console.log("333")
//   }
//
//   if (isNewAdded.value) {
//     console.log("444")
//     addStaffProfile(staffProfile.value);
//     console.log("555")
//   } else {
//     console.log("666")
//     updateStaffProfile(staffProfile.value);
//     console.log("777")
//   }
//   window.history.back();
// };

const cancelChange = async () => {
  cancelDialog.visible = true;
  cancelDialog.title = '是否撤回修改申请？';
};

const cancelChangeConfirm = async () => {
  cancelDialog.visible = false;
  staffProfile.value.status = '0';
  await updateStaffProfileStatus(staffProfile.value.userId, staffProfile.value.status).finally(() => (buttonLoading.value = false));
  proxy?.$modal.msgSuccess('操作成功');
  await getProfile(); // 重新加载数据
};

const cancelChangeCancel = () => {
  cancelDialog.visible = false;
};

// 根据步骤索引和当前状态返回步骤状态
const getStepStatus = (stepIndex: number) => {
  if (stepIndex < Number(staffProfile.value.status)) {
    return 'success'; // 已完成步骤
  } else if (stepIndex === Number(staffProfile.value.status)) {
    return 'process'; // 当前步骤
  } else {
    return 'wait'; // 未完成步骤
  }
};
/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    // id:business id
    const res = await getStaffProfileFlow(routeParams.value.id);
    console.log(res);
    Object.assign(form.value, res.data);
    loading.value = false;
    buttonLoading.value = false;
  });
};

onMounted(() => {
  nextTick(async () => {
    routeParams.value = proxy.$route.query;
    reset();
    loading.value = false;
    if (routeParams.value.type === 'update' || routeParams.value.type === 'view' || routeParams.value.type === 'approval') {
      getProfileFlow();
      if (routeParams.value.type !== 'approval') reviewButtonShow.value = false;
    }
  });
  // console.log('mounted');
  // getProfile();
});
</script>

<style scoped>
:deep(.el-form-item__label) {
  width: 100px !important; /* 调整为你需要的宽度 */
  text-align: right; /* 保持和 Element Plus 默认对齐方式一致 */
}

.title-container {
  margin-bottom: 80px; /* 控制标题和内容之间的间距 */
  display: flex;
  justify-content: space-between; /* 将内容分布在容器的两端 */
  align-items: center; /* 垂直居中 */
  width: 100%; /* 确保容器宽度占满父容器 */
  padding: 10px; /* 添加内边距 */
}

.content-row {
  display: flex;
  align-items: center; /* 垂直居中对齐 */
}

.photo-col {
  display: flex;
  justify-content: center;
  align-items: center;
}

.photo-container {
  width: 197px; /* 一寸照片宽度 */
  height: 275px; /* 一寸照片高度 */
  background-color: #f0f0f0;
  border-radius: 10px;
  padding: 10px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  overflow: hidden; /* 确保照片不超出容器 */
}

.photo {
  width: 100%;
  height: 100%;
  object-fit: cover; /* 保持照片比例并填充容器 */
  border-radius: 10px; /* 圆角 */
}

.el-form-item {
  margin-bottom: 16px;
}
.upload-card {
  height: 100%; /* 高度与右侧表单内容一致 */
  display: flex;
  align-items: center;
  justify-content: center;
}

.upload-container {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.avatar-uploader {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  background-color: #fafafa;
  cursor: pointer;
}

.avatar-uploader:hover {
  border-color: #409eff;
}

.avatar {
  width: 100%;
  height: 100%;
  max-height: 300px;
  border-radius: 6px;
  object-fit: cover; /* 保持图片比例 */
}

.upload-placeholder {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
}

.upload-text {
  margin-top: 8px;
  font-size: 14px;
  color: #8c939d;
}
</style>
