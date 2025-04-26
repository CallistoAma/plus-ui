<template>
  <div>
    <div class="p-2">
      <el-card shadow="hover" style="padding: 20px; min-height: 620px">
        <!-- 展示应聘人员信息 -->
        <!--      <div v-if="staffProfile && staffProfile.name">-->
        <div v-if="staffProfile || isNewCreated">
          <!-- 标题部分 -->
          <div class="title-container" style="margin-bottom: 70px">
            <span class="font-bold">教工卡信息</span>
            <span color-coolGray font-200>No.{{ staffProfile ? staffProfile.staffNumber : "" }}</span>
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
                    <el-input :value="staffProfile?.name || ''" readonly />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="性别" label-width="80px">
                    <el-input :value="staffProfile?.sex || ''" readonly />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="国籍/地区" label-width="80px">
                    <el-input :value="staffProfile?.region || ''" readonly />
                  </el-form-item>
                </el-col>
                <!-- 第二行 -->
                <el-col :span="8">
                  <el-form-item label="出生日期" label-width="80px">
                    <el-input :value="staffProfile?.birthDay || ''" readonly />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="民族" label-width="80px">
                    <el-input :value="staffProfile?.nationality || ''" readonly />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="籍贯" label-width="80px">
                    <el-input :value="staffProfile?.nativePlace || ''" readonly />
                  </el-form-item>
                </el-col>
                <!-- 第三行 -->
                <el-col :span="8">
                  <el-form-item label="联系电话" label-width="80px">
                    <el-input :value="staffProfile?.phone || ''" readonly />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="电子邮箱" label-width="80px">
                    <el-input :value="staffProfile?.email || ''" readonly />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="科室" label-width="80px">
                    <el-input :value="staffProfile?.department || ''" readonly />
                  </el-form-item>
                </el-col>
                <!-- 第四行 -->
                <el-col :span="8">
                  <el-form-item label="婚姻状况" label-width="80px">
                    <el-input :value="staffProfile?.maritalStatus || ''" readonly />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="通讯地址" label-width="80px">
                    <el-input :value="staffProfile?.contactAddress || ''" readonly />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="内部人员" label-width="80px">
                    <el-input :value="staffProfile?.insider || ''" readonly />
                  </el-form-item>
                </el-col>
              </el-row>
            </el-col>
          </el-row>
        </div>
        <div style="display: flex; justify-content: center; margin-top: 20px">
          <el-tooltip v-if="staffProfile || isNewCreated" content="流程进行中" placement="top" effect="dark"
                      :disabled="isEditButtonEnabled">
            <div>
              <!-- 外层 div，用于触发 tooltip -->
              <el-button v-show="applyButtonShow" type="primary" :disabled="!isEditButtonEnabled"
                         style="margin-top: 50px" @click="changeInfo">
                {{ isNewCreated ? "新建申请" : "申请修改" }}
              </el-button>
            </div>
          </el-tooltip>
          <el-button v-if="staffProfile" v-show="!isEditButtonEnabled" style="margin-left: 20px" type="danger"
                     @click="cancelChange"
          >撤回修改
          </el-button
          >
        </div>
      </el-card>

      <!--    <div style="margin-top: 20px">-->
      <!--      <el-card shadow="hover">-->
      <!--        <div class="title-container">-->
      <!--          <span class="font-bold">流程信息</span>-->
      <!--        </div>-->
      <!--        <el-steps v-if="staffProfile" :active="Number(staffProfile.status)" align-center>-->
      <!--          <el-step title="提交申请" :status="getStepStatus(0)" />-->
      <!--          <el-step title="待审核" :status="getStepStatus(1)" />-->
      <!--          <el-step title="审核中" :status="getStepStatus(2)" />-->
      <!--          <el-step title="审核通过" :status="getStepStatus(3)" />-->
      <!--          <el-step title="制卡中" :status="getStepStatus(4)" />-->
      <!--          <el-step title="已完成" :status="getStepStatus(5)" />-->
      <!--        </el-steps>-->
      <!--      </el-card>-->
      <!--    </div>-->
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
                  <el-input v-model="form.name" :disabled="!isNewCreated" placeholder="请输入用户姓名" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="性别" prop="sex">
                  <el-select v-model="form.sex" :disabled="!isNewCreated" placeholder="请选择性别">
                    <el-option label="男" value="男" />
                    <el-option label="女" value="女" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="国籍/地区" prop="region">
                  <RegionPicker
                    v-model="form.region"
                    required
                    :disabled="!isNewCreated"
                    placeholder="请选择省/市/区"
                    size="default"
                    style="width: 100%"
                  />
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
                  <el-date-picker
                    v-model="form.birthDay"
                    type="date"
                    :disabled="!isNewCreated"
                    placeholder="请选择出生日期"
                    format="YYYY-MM-DD"
                    value-format="YYYY-MM-DD"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="民族" prop="nationality">
                  <el-select v-model="form.nationality" :disabled="!isNewCreated" placeholder="请选择民族">
                    <el-option v-for="option in nationalityOptions" :key="option" :label="option" :value="option" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="籍贯" prop="nativePlace">
                  <RegionPicker
                    v-model="form.nativePlace"
                    :disabled="!isNewCreated"
                    required
                    placeholder="请输入籍贯"
                    size="default"
                    style="width: 100%"
                  />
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
          <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback"
                        @cancel-callback="cancelCallback" />
        </div>
      </template>
    </el-dialog>
    <el-dialog v-model="cancelDialog.visible" :title="cancelDialog.title" width="400px" append-to-body>
      <div class="dialog-footer" style="display: flex; justify-content: center">
        <el-button :loading="buttonLoading" type="primary" @click="cancelChangeConfirm">确 定</el-button>
        <el-button @click="cancelChangeCancel">取 消</el-button>
      </div>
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
  exitStaffProfileFlow,
  getStaffProfileFlowByUserId,
  listStaffProfileFlow,
  updateStaffProfileFlow
} from '@/api/workflow/staffProfileFlow';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import { startWorkFlow } from '@/api/workflow/task/index';
import { watch } from 'vue'; // 记得导入watch

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const staffProfile = ref<StaffProfileVO | null>(null);
// const staffProfile = ref<StaffProfileVO>({
//   name: '',
//   sex: '',
//   region: '',
//   birthDay: '',
//   nationality: '',
//   nativePlace: '',
//   phone: '',
//   email: '',
//   department: '',
//   maritalStatus: '',
//   contactAddress: '',
//   insider: '',
//   staffNumber: '',
//   status: ''
// });
const buttonLoading = ref(false);
const imageUrl = ref('');
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const route = useRoute();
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
    name: [
      { required: true, message: '申请人名称不能为空', trigger: 'blur' },
      {
        pattern: /^[\u4e00-\u9fa5a-zA-Z]+$/,
        message: '姓名只能包含中英文字符',
        trigger: 'blur'
      }
    ],
    sex: [{ required: true, message: '性别不能为空', trigger: 'blur' }],
    region: [{ required: true, message: '国籍/地区不能为空', trigger: 'blur' }],
    birthDay: [{ required: true, message: '出生日期不能为空', trigger: 'blur' }],
    nationality: [{ required: true, message: '民族不能为空', trigger: 'blur' }],
    nativePlace: [{ required: true, message: '籍贯不能为空', trigger: 'blur' }],
    picture: [{ required: true, message: '照片不能为空', trigger: 'blur' }],
    phone: [
      {
        pattern: /^((1[3-9]\d{9})|((\d{3,4}-)?\d{7,8}))$/,
        message: '请输入正确的手机号或座机号',
        trigger: 'blur'
      }
    ],
    email: [
      {
        pattern: /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/,
        message: '邮箱格式有误，请重新输入',
        trigger: 'blur'
      }
    ]
  }
});

let flowFormData: StaffProfileFlowForm = {
  id: undefined,
  status: undefined,
  staffNumber: undefined,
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
const taskVariables = ref<Record<string, any>>({});
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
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
let isNewCreated = ref(false);
let userRes = ref(null);
const { queryParams, form, rules } = toRefs(data);
let applyButtonShow = ref(true);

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
const getProfile = async () => {
  try {
    loading.value = true;
    userRes.value = await getUserProfile();
    const { user } = userRes.value.data;
    form.value.userId = user.userId;
    const res = await getStaffProfile(user.userId);
    if (res.data == null) {
      isNewCreated.value = true;
    } else {
      res.data.birthDay = res.data.birthDay.slice(0, 10);
      staffProfile.value = res.data;
      const res2 = await getPhotoLink(staffProfile.value.picture);
      imageUrl.value = res2.data[0].url;
    }
  } catch (e) {
    console.error('加载教工卡信息失败', e);
    proxy?.$modal?.msgError('加载教工卡信息失败');
  } finally {
    loading.value = false;
  }
};

/** 浏览教工卡信息 */
const viewProfileFromList = async (userId: string) => {
  try {
    loading.value = true;
    form.value.userId = userId;
    console.log(form.value);
    const res = await getStaffProfile(userId);
    res.data.birthDay = res.data.birthDay.slice(0, 10);
    staffProfile.value = res.data;
    const res2 = await getPhotoLink(staffProfile.value.picture);
    imageUrl.value = res2.data[0].url;
  } catch (e) {
    console.error('加载教工卡信息失败', e);
    proxy?.$modal?.msgError('加载教工卡信息失败');
  } finally {
    loading.value = false;
  }
};

const changeInfo = () => {
  reset();
  dialog.visible = true;
  dialog.title = '修改教工卡信息';
  // form.value.userId = staffProfile.value?.userId;
  // form.value = staffProfile.value;
  //浅拷贝
  form.value = Object.assign({}, staffProfile.value);
  console.log('userRes.value.data.user.userId:', userRes.value.data.user.userId);
  form.value.userId = userRes.value.data.user.userId;
};

const isEditButtonEnabled = computed(() => {
  return isNewCreated || Number(staffProfile.value.status) === 6 || Number(staffProfile.value.status) === 0;
});

const submitForm = async () => {
  //提交表单信息
  staffProfileFormRef.value?.validate(async (valid: boolean) => {
    try {
      buttonLoading.value = true;
      console.log('submitForm1');
      if (valid) {
        console.log('submitForm2');
        await submitFlowForm('submit');
      }
    }catch (e) {
      console.error('流程提交失败', e);
      proxy?.$modal?.msgError('流程提交失败');
    }finally {
      buttonLoading.value = false;
    }
  });
};

const submitFlowForm = async (status: string) => {
  console.log('submitFlowForm1');
  flowFormData = form.value;
  try {
    buttonLoading.value = true;
    let res: AxiosResponse<StaffProfileFlowVO>;
    console.log('submitFlowForm2');
    console.log(form.value);
    console.log('userId:' + form.value.userId);
    res = await getStaffProfileFlowByUserId(form.value.userId);
    console.log('res:', res);
    console.log('submitFlowForm3');
    // if (res2.data != null) {
    //   flowFormData.id = res2.data.id;
    //   console.log('updateFlow');
    //   res = await updateStaffProfileFlow(flowFormData);
    // } else
    if (res.data == null) {
      console.log('addFlow');
      res = await addStaffProfileFlow(flowFormData);
    } else {
      console.log('update');
      flowFormData.id = res.data.id;
      res = await updateStaffProfileFlow(flowFormData);
    }
    flowFormData.id = res.data.id;
    // flowFormData = res.data;
    console.log('hello');
    if (status === 'draft') {
      console.log('draft');
      buttonLoading.value = false;
      proxy?.$modal.msgSuccess('暂存成功');
      proxy.$tab.closePage(proxy.$route);
      proxy.$router.go(-1);
    } else {
      console.log('!draft');
      flowCode.value = flowCodeOptions[0].value;
      dialogVisible.visible = true;
      await handleStartWorkFlow(res.data);
    }
  }catch (e) {
    console.error('流程提交失败', e);
    proxy?.$modal?.msgError('流程提交失败');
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
    taskVariables.value = {
      staffProfileFlowDays: data.staffProfileFlowDays
    };
    submitFormData.value.variables = taskVariables.value;
    console.log('handleStartWorkFlow1');
    const resp = await startWorkFlow(submitFormData.value);
    console.log('handleStartWorkFlow2');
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
};
const cancelCallback = async () => {
  try {
    await delStaffProfileFlow(flowFormData.id);
  }catch (e) {
  }
};

const cancelChange = async () => {
  cancelDialog.visible = true;
  cancelDialog.title = '是否撤回修改申请？';
};

const cancelChangeConfirm = async () => {
  try {
    cancelDialog.visible = false;
    staffProfile.value.status = '0';
    await updateStaffProfileStatus(staffProfile.value.userId, staffProfile.value.status).finally(() => (buttonLoading.value = false));
    proxy?.$modal.msgSuccess('操作成功');
    await getProfile(); // 重新加载数据
  }catch (e) {

  }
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
const loadProfile = async () => {
  const userId = route.query.userId;
  if (userId) {
    console.log("userId exist")
    applyButtonShow.value = false;
    await viewProfileFromList(userId);
  } else {
    applyButtonShow.value = true;
    await getProfile();
  }
};


onMounted(() => {
  loadProfile();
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
.fade-in {
  animation: fadeIn 0.8s ease-in-out;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(-10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
</style>
