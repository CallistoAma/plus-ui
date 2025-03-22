<template>
  <div class="p-2">
    <el-card shadow="hover">
      <!-- 展示应聘人员信息 -->
      <div v-if="staffProfile && staffProfile.name">
        <!-- 标题部分 -->
        <div class="title-container">
          <span class="font-bold">教工卡信息</span>
          <span color-coolGray font-200>No.{{ staffProfile.staffNumber }}</span>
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
                  <el-input v-model="staffProfile.name" readonly />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="性别" label-width="80px">
                  <el-input v-model="staffProfile.sex" readonly />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="国籍/地区" label-width="80px">
                  <el-input v-model="staffProfile.region" readonly />
                </el-form-item>
              </el-col>
              <!-- 第二行 -->
              <el-col :span="8">
                <el-form-item label="出生日期" label-width="80px">
                  <el-input v-model="staffProfile.birthDay" readonly />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="民族" label-width="80px">
                  <el-input v-model="staffProfile.nationality" readonly />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="籍贯" label-width="80px">
                  <el-input v-model="staffProfile.nativePlace" readonly />
                </el-form-item>
              </el-col>
              <!-- 第三行 -->
              <el-col :span="8">
                <el-form-item label="联系电话" label-width="80px">
                  <el-input v-model="staffProfile.phone" readonly />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="电子邮箱" label-width="80px">
                  <el-input v-model="staffProfile.email" readonly />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="科室" label-width="80px">
                  <el-input v-model="staffProfile.department" readonly />
                </el-form-item>
              </el-col>
              <!-- 第四行 -->
              <el-col :span="8">
                <el-form-item label="婚姻状况" label-width="80px">
                  <el-input v-model="staffProfile.maritalStatus" readonly />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="通讯地址" label-width="80px">
                  <el-input v-model="staffProfile.contactAddress" readonly />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="内部人员" label-width="80px">
                  <el-input v-model="staffProfile.insider" readonly />
                </el-form-item>
              </el-col>
            </el-row>
          </el-col>
        </el-row>
      </div>
      <div style="display: flex; justify-content: center; margin-top: 20px;">
        <el-tooltip
          v-if="staffProfile"
         content ="流程进行中"
         placement="top"
         effect="dark"
         :disabled="isEditButtonEnabled"
        >
          <div> <!-- 外层 div，用于触发 tooltip -->
            <el-button
              type="primary"
              @click="changeInfo"
              :disabled="!isEditButtonEnabled"
            >
              申请修改
            </el-button>
          </div>
        </el-tooltip>
        <el-button style="margin-left: 20px"
          v-if="staffProfile"
          v-show="!isEditButtonEnabled"
          type="danger"
          @click="cancelChange"
          >撤回修改</el-button>

      </div>
    </el-card>

    <div style="margin-top: 20px;">
      <el-card shadow="hover">
        <div class="title-container">
          <span class="font-bold">流程信息</span>
        </div>
        <el-steps v-if="staffProfile" :active="Number(staffProfile.status)" align-center >
          <el-step title="提交申请" :status="getStepStatus(0)"/>
          <el-step title="待审核" :status="getStepStatus(1)"/>
          <el-step title="审核中" :status="getStepStatus(2)"/>
          <el-step title="审核通过" :status="getStepStatus(3)"/>
          <el-step title="制卡中" :status="getStepStatus(4)"/>
          <el-step title="已完成" :status="getStepStatus(5)"/>
        </el-steps>
      </el-card>
    </div>
  </div>

  <!-- 修改信息的 Dialog -->
  <el-dialog :title="dialog.title" v-model="dialog.visible" width="1000px" append-to-body>
    <el-form ref="staffProfileFormRef" :model="form" :rules="rules" label-width="80px">
      <el-row :gutter="20">
        <!-- 左侧：上传照片 -->
        <el-col :span="6">
          <el-form ref="staffProfileFormRef" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="照片" prop="picture">
              <image-upload v-model="form.picture"/>
            </el-form-item>
          </el-form>
<!--          <el-card class="upload-card">-->

<!--            <div class="upload-container">-->

<!--              <el-upload-->
<!--                class="avatar-uploader"-->
<!--                action="https://your-upload-endpoint"-->
<!--                :show-file-list="false"-->
<!--                :on-success="handleAvatarSuccess"-->
<!--                :before-upload="beforeAvatarUpload"-->
<!--              >-->
<!--                &lt;!&ndash; 上传后的头像 &ndash;&gt;-->
<!--                <img v-if="form.picture" :src="form.picture" class="avatar" />-->
<!--                &lt;!&ndash; 上传前的占位符 &ndash;&gt;-->
<!--                <div v-else class="upload-placeholder">-->
<!--                  <el-icon class="avatar-uploader-icon">-->
<!--                    <Plus />-->
<!--                  </el-icon>-->
<!--                  <span class="upload-text">点击上传头像</span>-->
<!--                </div>-->
<!--              </el-upload>-->
<!--            </div>-->
<!--          </el-card>-->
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
              <el-form-item label="国籍/地区" prop="nationality">
                <el-input v-model="form.region" placeholder="请输入国籍/地区" />
              </el-form-item>
            </el-col>
            <!-- 第二行 -->
            <el-col :span="8">
              <el-form-item label="出生日期" prop="birthDay">
                <el-date-picker
                  v-model="form.birthDay"
                  type="date"
                  placeholder="请选择出生日期"
                  format="YYYY-MM-DD"
                  value-format="YYYY-MM-DD"
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="民族" prop="nationality">
                <el-input v-model="form.nationality" placeholder="请输入民族" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="籍贯" prop="nativePlace">
                <el-input v-model="form.nativePlace" placeholder="请输入籍贯" />
              </el-form-item>
            </el-col>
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
                <el-input v-model="form.department" placeholder="请输入科室" />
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
      <div class="dialog-footer" style="display: flex; justify-content: center;">
        <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </template>
  </el-dialog>
  <el-dialog :title="cancelDialog.title" v-model="cancelDialog.visible" width="400px" append-to-body>
    <div class="dialog-footer" style="display: flex; justify-content: center;">
      <el-button :loading="buttonLoading" type="primary" @click="cancelChangeConfirm">确 定</el-button>
      <el-button @click="cancelChangeCancel">取 消</el-button>
    </div>
  </el-dialog>
</template>

<script setup name="StaffProfile" lang="ts">
import {
  listStaffProfile,
  getStaffProfile,
  delStaffProfile,
  addStaffProfile,
  updateStaffProfile,
  updateStaffProfileStatus, getPhotoLink
} from '@/api/staff/staffProfile';
import { StaffProfileVO, StaffProfileQuery, StaffProfileForm } from '@/api/staff/staffProfile/types';
import {computed} from 'vue'
import { getUserProfile } from "@/api/system/user";
import {addRecruitType, updateRecruitType} from "@/api/todolist/recruitType";

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const staffProfile = ref<StaffProfileVO | null>(null);
const buttonLoading = ref(false);
const imageUrl = ref("");
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const staffProfileFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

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
}
const data = reactive<PageData<StaffProfileForm, StaffProfileQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    params: {}
  },
  rules: {
    userId: [
      { required: true, message: "用户id不能为空", trigger: "blur" }
    ],
    name: [
      { required: true, message: "申请人名称不能为空", trigger: "blur" }
    ],
    sex: [
      { required: true, message: "性别不能为空", trigger: "blur" }
    ],
    region: [
      { required: true, message: "国籍/地区不能为空", trigger: "blur" }
    ],
    birthDay: [
      { required: true, message: "出生日期不能为空", trigger: "blur" }
    ],
    picture: [
      { required: true, message: "照片不能为空", trigger: "blur" }
    ]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
}

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  staffProfileFormRef.value?.resetFields();
}

/** 查询教工卡信息 */
const getProfile = async () => {
  loading.value = true;
  const userRes = await getUserProfile();
  const { user } = userRes.data;
  // form.value.userId = user.userId;
  const res = await getStaffProfile(user.userId);
  staffProfile.value = res.data;
  const res2= await getPhotoLink(staffProfile.value.picture);
  imageUrl.value=res2.data[0].url;
  if (staffProfile.value.birthDay) {
    staffProfile.value.birthDay = staffProfile.value.birthDay.slice(0,10);
  }

}

const changeInfo = () => {
  reset();
  dialog.visible = true;
  dialog.title = "修改教工信息";
  form.value.userId = staffProfile.value?.userId;
}

const isEditButtonEnabled = computed(() => {
  return Number(staffProfile.value.status) === 6 || Number(staffProfile.value.status) === 0;
})


const submitForm = () => {
  staffProfileFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      form.value.status = '1';
      if (form.value.userId) {
        await updateStaffProfile(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addStaffProfile(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getProfile(); // 重新加载数据
    }
  });
}

const cancelChange = async () => {
  cancelDialog.visible = true;
  cancelDialog.title = "是否撤回修改申请？";
};

const cancelChangeConfirm = async () => {
  cancelDialog.visible = false;
  staffProfile.value.status = '0';
  await updateStaffProfileStatus(staffProfile.value.userId,staffProfile.value.status).finally(() =>  buttonLoading.value = false);
  proxy?.$modal.msgSuccess("操作成功");
  await getProfile(); // 重新加载数据
}

const cancelChangeCancel = ()=>{
  cancelDialog.visible = false;
}

// 根据步骤索引和当前状态返回步骤状态
const getStepStatus = (stepIndex:number) => {
  if (stepIndex < Number(staffProfile.value.status)) {
    return 'success'; // 已完成步骤
  } else if (stepIndex === Number(staffProfile.value.status)) {
    return 'process'; // 当前步骤
  } else {
    return 'wait'; // 未完成步骤
  }
};

onMounted(() => {
  console.log("组件已挂载");
  getProfile();
});
</script>

<style scoped>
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
