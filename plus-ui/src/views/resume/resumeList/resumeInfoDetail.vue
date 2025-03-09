<template>
  <div class="user-info-detail">
    <el-collapse v-model="activeNames" :style="{ width: '100%' }">
      <!-- 基本信息 -->
      <el-collapse-item name="1">
        <template #title>
          <b style="font-size: 18px">基本信息</b>
        </template>
        <el-form ref="basicInfoFormRef" :model="basicInfo" label-width="auto" :disabled="disabled" style="padding: 20px 50px">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="姓名" prop="name">
                <el-input v-model="basicInfo.name" placeholder="请填写姓名" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="性别" prop="gender">
                <el-select v-model="basicInfo.gender" placeholder="请选择性别">
                  <el-option v-for="dict in resume_user_sex" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="单位" prop="organization">
                <el-input v-model="basicInfo.organization" placeholder="请填写单位" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="科室" prop="department">
                <el-tree-select v-model="basicInfo.department" :data="treeData" placeholder="请选择科室" filterable disabled />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="职务" prop="position">
                <el-input v-model="basicInfo.position" placeholder="请填写职务" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="职称" prop="title">
                <el-select v-model="basicInfo.title" placeholder="请填写职称" clearable>
                  <el-option v-for="dict in resume_position_title" :key="dict.value" :label="dict.label" :value="dict.value" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="手机号码" prop="telephone">
                <el-input v-model="basicInfo.telephone" placeholder="请填写手机号码" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="邮箱" prop="email">
                <el-input v-model="basicInfo.email" placeholder="请填写邮箱" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="出生年月" prop="birth">
                <el-date-picker v-model="basicInfo.birth" type="month" format="YYYY年MM月" value-format="YYYY年M月" placeholder="请选择出生年月" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="研究方向" prop="researchDirection">
                <el-input v-model="basicInfo.researchDirection" placeholder="请填写研究方向" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="地址" prop="address">
                <el-input v-model="basicInfo.address" placeholder="请填写地址" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="邮编" prop="postcode">
                <el-input v-model="basicInfo.postcode" placeholder="请填写邮编" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="电子签名">
                <template v-if="basicInfo.signatureOssId">
                  <span>已上传</span>
                </template>
                <template v-else>
                  <span>未上传</span>
                </template>
              </el-form-item>
            </el-col>
            <!-- <el-col :span="6">
              <el-form-item label="是否获得GCP证书" prop="isGcp">
                <el-select v-model="basicInfo.isGcp" placeholder="是否参加GCP知识培训">
                  <el-option v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="GCP证书">
                <template v-if="basicInfo.gcpOssId">
                  <span>已上传</span>
                </template>
                <template v-else>
                  <span>未上传</span>
                </template>
              </el-form-item>
            </el-col> -->
            <el-col :span="6">
              <el-form-item label="参加GCP知识培训" prop="isGcpTrain">
                <el-select v-model="basicInfo.isGcpTrain" placeholder="是否参加GCP知识培训">
                  <el-option v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item v-if="basicInfo.isGcpTrain" label="GCP知识培训情况" prop="gcp_train_type">
                <el-select v-model="basicInfo.gcpTrainType" placeholder="GCP知识培训情况">
                  <el-option v-for="dict in resume_gcp_train_type" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </el-collapse-item>

      <!-- 教育经历 -->
      <el-collapse-item name="2">
        <template #title>
          <b style="font-size: 18px">教育经历</b>
        </template>
        <el-form ref="eduForm" :model="basicInfo.eduExperienceList" label-width="auto" style="margin: 15px 20px">
          <el-row v-for="(edu, index) in basicInfo.eduExperienceList" :key="index" :gutter="20" align="middle">
            <el-col :span="4">
              <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
                <el-date-picker v-model="edu.beginDate" type="month" format="YYYY年MM月" value-format="YYYY年M月" placeholder="选择月份" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="4">
              <el-form-item label="结束时间" :prop="`[${index}].endDate`">
                <el-date-picker v-model="edu.endDate" type="month" format="YYYY年MM月" value-format="YYYY年M月" placeholder="选择月份" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="5">
              <el-form-item label="学校" :prop="`[${index}].school`">
                <el-input v-model="edu.school" placeholder="请填写学校" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="4">
              <el-form-item label="学位" :prop="`[${index}].degree`">
                <el-select v-model="edu.degree" placeholder="请选择学位" clearable disabled>
                  <el-option v-for="dict in resume_degee" :key="dict.value" :label="dict.label" :value="dict.value" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="5">
              <el-form-item label="导师" :prop="`[${index}].mentor`">
                <el-input v-model="edu.mentor" placeholder="请填写导师" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="2">
              <el-form-item style="margin-bottom: 0">
                <fileItem
                  :oss-id="edu.ossId"
                  :list="basicInfo.eduExperienceList"
                  :list-name="'eduExperienceList'"
                  :index="index"
                  @on-open="handleOpenUpload"
                  @on-view="handleFilePreview"
                />
              </el-form-item>
            </el-col>
            <resumeInfoAuthStatus
              v-if="userInfoAuthStatusMap[edu.uid]"
              :class="{ 'status': true }"
              :is-auth="isAuth"
              :data="userInfoAuthStatusMap[edu.uid]"
            />
          </el-row>
        </el-form>
      </el-collapse-item>

      <!-- 工作经历 -->
      <el-collapse-item name="3">
        <template #title>
          <b style="font-size: 18px">工作经历</b>
        </template>
        <el-form ref="workForm" :model="basicInfo.workExperienceList" label-width="auto" style="margin: 15px 20px">
          <el-row v-for="(work, index) in basicInfo.workExperienceList" :key="index" :gutter="20" align="middle">
            <el-col :span="4">
              <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
                <el-date-picker v-model="work.beginDate" type="month" format="YYYY年MM月" value-format="YYYY年M月" placeholder="选择月份" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="4">
              <el-form-item label="结束时间" :prop="`[${index}].endDate`">
                <el-date-picker v-model="work.endDate" type="month" format="YYYY年MM月" value-format="YYYY年M月" placeholder="选择月份" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="5">
              <el-form-item label="单位" :prop="`[${index}].organization`">
                <el-input v-model="work.organization" placeholder="请填写单位" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="4">
              <el-form-item label="科室" :prop="`[${index}].department`">
                <el-input v-model="work.department" placeholder="请填写科室" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="5">
              <el-form-item label="职务" :prop="`[${index}].position`">
                <el-input v-model="work.position" placeholder="请填写职务" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="2">
              <el-form-item style="margin-bottom: 0">
                <fileItem
                  :oss-id="work.ossId"
                  :list="basicInfo.workExperienceList"
                  :list-name="'workExperienceList'"
                  :index="index"
                  @on-open="handleOpenUpload"
                  @on-view="handleFilePreview"
                />
              </el-form-item>
            </el-col>
            <resumeInfoAuthStatus
              v-if="userInfoAuthStatusMap[work.uid]"
              :class="{ 'status': true }"
              :is-auth="isAuth"
              :data="userInfoAuthStatusMap[work.uid]"
            />
          </el-row>
        </el-form>
      </el-collapse-item>

      <!-- 临床研究经历 -->
      <el-collapse-item name="4">
        <template #title>
          <b style="font-size: 18px">临床研究经历</b>
        </template>
        <el-form ref="clinicalForm" :model="basicInfo.clinicalExperienceList" label-width="auto" style="margin: 15px 20px">
          <el-row v-for="(clinical, index) in basicInfo.clinicalExperienceList" :key="index" :gutter="20" align="middle">
            <el-col :span="4">
              <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
                <el-date-picker
                  v-model="clinical.beginDate"
                  type="month"
                  format="YYYY年MM月"
                  value-format="YYYY年M月"
                  placeholder="选择月份"
                  disabled
                />
              </el-form-item>
            </el-col>
            <el-col :span="4">
              <el-form-item label="结束时间" :prop="`[${index}].endDate`">
                <el-date-picker
                  v-model="clinical.endDate"
                  type="month"
                  format="YYYY年MM月"
                  value-format="YYYY年M月"
                  placeholder="选择月份"
                  disabled
                />
              </el-form-item>
            </el-col>
            <el-col :span="7">
              <el-form-item label="单位" :prop="`[${index}].organization`">
                <el-input v-model="clinical.organization" placeholder="请填写单位" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="7">
              <el-form-item label="项目名称" :prop="`[${index}].projectName`">
                <el-input v-model="clinical.projectName" placeholder="请填写项目名称" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="2">
              <el-form-item style="margin-bottom: 0">
                <fileItem
                  :oss-id="clinical.ossId"
                  :list="basicInfo.clinicalExperienceList"
                  :list-name="'clinicalExperienceList'"
                  :index="index"
                  @on-open="handleOpenUpload"
                  @on-view="handleFilePreview"
                />
              </el-form-item>
            </el-col>
            <resumeInfoAuthStatus
              v-if="userInfoAuthStatusMap[clinical.uid]"
              :class="{ 'status': true }"
              :is-auth="isAuth"
              :data="userInfoAuthStatusMap[clinical.uid]"
            />
          </el-row>
        </el-form>
      </el-collapse-item>

      <!-- GCP证书 -->
      <el-collapse-item name="5">
        <template #title>
          <b style="font-size: 18px">GCP证书</b>
        </template>
        <el-form
          ref="gcpForm"
          class="gcp-form"
          :model="basicInfo.gcpList"
          :rules="gcpRules"
          label-width="auto"
          :disabled="isAllView"
          style="margin: 10px"
        >
          <el-row v-for="(gcp, index) in basicInfo.gcpList" :key="index" align="middle" class="mb-2">
            <el-col :span="isAuth ? 4 : 4.5">
              <el-form-item label="获得时间" :prop="`[${index}].beginDate`">
                <el-date-picker
                  v-model="gcp.beginDate"
                  type="date"
                  format="YYYY年MM月DD日"
                  value-format="YYYY-MM-DD"
                  placeholder="选择时间"
                  :disabled="userInfoAuthStatusMap[gcp.uid]?.disable"
                  @change="handleChangeDate"
                />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="证书级别" :prop="`[${index}].level`">
                <el-select v-model="gcp.level" placeholder="请选择证书级别" clearable :disabled="userInfoAuthStatusMap[gcp.uid]?.disable">
                  <el-option v-for="dict in gcp_level" :key="dict.value" :label="dict.label" :value="dict.value" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="5">
              <el-form-item label="有效期（年）" :prop="`[${index}].expirationDate`" class="ml-5 mr-5">
                <el-input v-model="gcp.expirationDate" placeholder="证书有效期" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="7">
              <el-form-item label="是否到期" :prop="`[${index}].isExpiration`">
                <el-radio-group v-model="gcp.isExpiration" disabled>
                  <el-radio v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="dict.value">{{ dict.label }}</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
            <el-col :span="2">
              <el-form-item style="margin-bottom: 0">
                <fileItem
                  :show-upload="!userInfoAuthStatusMap[gcp.uid]?.disable"
                  :oss-id="gcp.ossId"
                  :list="basicInfo.gcpList"
                  :list-name="'gcpList'"
                  :index="index"
                  @on-open="handleOpenUpload"
                  @on-view="handleFilePreview"
                />
              </el-form-item>
            </el-col>
            <!-- 显示认证信息 -->
            <resumeInfoAuthStatus v-if="userInfoAuthStatusMap[gcp.uid]" :is-auth="isAuth" :data="userInfoAuthStatusMap[gcp.uid]" />
          </el-row>
        </el-form>
      </el-collapse-item>

      <!-- 获奖经历 -->
      <el-collapse-item name="6">
        <template #title>
          <b style="font-size: 18px">获奖</b>
        </template>
        <el-form ref="awardForm" :model="basicInfo.awardList" label-width="auto" style="margin: 15px 20px">
          <el-row v-for="(award, index) in basicInfo.awardList" :key="index" :gutter="20" align="middle">
            <el-col :span="4">
              <el-form-item label="获奖时间" :prop="`[${index}].beginDate`">
                <el-date-picker v-model="award.beginDate" type="month" format="YYYY年MM月" value-format="YYYY年M月" placeholder="选择月份" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="18">
              <el-form-item label="奖项名称" :prop="`[${index}].name`">
                <el-input v-model="award.name" placeholder="请填写奖项名称" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="2">
              <el-form-item style="margin-bottom: 0">
                <fileItem
                  :oss-id="award.ossId"
                  :list="basicInfo.awardList"
                  :list-name="'awardList'"
                  :index="index"
                  @on-open="handleOpenUpload"
                  @on-view="handleFilePreview"
                />
              </el-form-item>
            </el-col>
            <resumeInfoAuthStatus
              v-if="userInfoAuthStatusMap[award.uid]"
              :class="{ 'status': true }"
              :is-auth="isAuth"
              :data="userInfoAuthStatusMap[award.uid]"
            />
          </el-row>
        </el-form>
      </el-collapse-item>

      <!-- 学术任职 -->
      <el-collapse-item name="7">
        <template #title>
          <b style="font-size: 18px">学术任职</b>
        </template>
        <el-form ref="positionForm" :model="basicInfo.academicPositionList" label-width="auto" style="margin: 15px 20px">
          <el-row v-for="(position, index) in basicInfo.academicPositionList" :key="index" :gutter="20" align="middle">
            <el-col :span="4">
              <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
                <el-date-picker
                  v-model="position.beginDate"
                  type="month"
                  format="YYYY年MM月"
                  value-format="YYYY年M月"
                  placeholder="选择月份"
                  disabled
                />
              </el-form-item>
            </el-col>
            <el-col :span="4">
              <el-form-item label="结束时间" :prop="`[${index}].endDate`">
                <el-date-picker
                  v-model="position.endDate"
                  type="month"
                  format="YYYY年MM月"
                  value-format="YYYY年M月"
                  placeholder="选择月份"
                  disabled
                />
              </el-form-item>
            </el-col>
            <el-col :span="7">
              <el-form-item label="单位" :prop="`[${index}].organization`">
                <el-input v-model="position.organization" placeholder="请填写单位" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="7">
              <el-form-item label="职务" :prop="`[${index}].position`">
                <el-input v-model="position.position" placeholder="请填写职务" disabled />
              </el-form-item>
            </el-col>
            <el-col :span="2">
              <el-form-item style="margin-bottom: 0">
                <fileItem
                  :oss-id="position.ossId"
                  :list="basicInfo.academicPositionList"
                  :list-name="'academicPositionList'"
                  :index="index"
                  @on-open="handleOpenUpload"
                  @on-view="handleFilePreview"
                />
              </el-form-item>
            </el-col>
            <resumeInfoAuthStatus
              v-if="userInfoAuthStatusMap[position.uid]"
              :class="{ 'status': true }"
              :is-auth="isAuth"
              :data="userInfoAuthStatusMap[position.uid]"
            />
          </el-row>
        </el-form>
      </el-collapse-item>

      <el-collapse-item name="8">
        <template #title>
          <b style="font-size: 18px">个人成果</b>
        </template>
        <div>
          <!-- 个人成果列表 -->
          <el-tabs v-model="editableTabsValue" type="card" class="demo-tabs">
            <el-tab-pane
              v-for="item in editableTabs"
              :key="item.name"
              :label="item.title + '(' + (item.count > -1 ? item.count : 0) + ')'"
              :name="item.name"
            >
              <component :is="item.commpent" v-if="editableTabsValue == item.name" :user-id="userId"></component>
            </el-tab-pane>
          </el-tabs>
        </div>
      </el-collapse-item>
    </el-collapse>
    <!-- 文件预览 -->
    <el-dialog v-model="filePreviewDialog.visible" modal-class="file-preview custom-full-dialog" :title="filePreviewDialog.title" fullscreen>
      <iframe :src="iframeSrc" frameborder="0" class="preview-iframe"></iframe>
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
import { PropType, ref } from 'vue';
import { UserVO } from '@/api/resume/achList/types';
import useAch from '@/api/resume/achList/hooks/useAch';
import useUserAuth from '@/api/resume/achList/hooks/useUserAuth';
import fileItem from '@/views/resume/resumeList/components/fileItem.vue';
import useUpload from '@/api/resume/achList/hooks/useUpload';
import resumeInfoAuthStatus from '@/views/resume/resumeList/components/resumeInfoAuthStatus.vue';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { resume_user_sex } = toRefs<any>(proxy?.useDict('resume_user_sex')); //性别
const { member_yes_no } = toRefs<any>(proxy?.useDict('member_yes_no')); //是否
const { resume_gcp_train_type } = toRefs<any>(proxy?.useDict('resume_gcp_train_type')); //GCP知识培训
const { resume_position_title } = toRefs<any>(proxy?.useDict('resume_position_title')); //职称
const { resume_degee } = toRefs<any>(proxy?.useDict('resume_degee')); //学位
const { gcp_level } = toRefs<any>(proxy?.useDict('gcp_level')); //gcp级别
const basicInfoFormRef = ref<ElFormInstance>();
const workForm = ref<ElFormInstance>();
const eduForm = ref<ElFormInstance>();
const awardForm = ref<ElFormInstance>();
const clinicalForm = ref<ElFormInstance>();
const positionForm = ref<ElFormInstance>();
const options = ref([]); // 存储接口返回的选项数据
const userId = ref(0); // 获取明细数据的用户ID
const isAuth = ref(true); // 是否需要认证
// 个人成果数据相关
const { editableTabs, editableTabsValue, initAchCountMap, achCountMap } = useAch();
const { uploadDialog, handleOpenUpload, infoItemForm, resetDialog, handleFilePreview, iframeSrc, filePreviewDialog } = useUpload();
// 获取用户信息的认证状态
const { initUserInfoAuthStatusMap, userInfoAuthStatusMap } = useUserAuth();

// 接收父组件传递的 `basicInfo` 和 `disabled` 属性
const props = defineProps({
  basicInfo: {
    type: Object as PropType<UserVO>,
    required: true
  },
  disabled: {
    type: Boolean,
    default: false
  }
});

const { basicInfo, disabled } = toRefs({ ...props });
// console.log('resumeInfoDetail--props--->', basicInfo, disabled);
watch(
  () => basicInfo.value.userId,
  (newValue) => {
    // console.log('basicInfo.value.userId->', newValue);
    userId.value = newValue;
    initAchCountMap(newValue);
    initUserInfoAuthStatusMap(userId.value); // 初始化用户信息的认证状态
  },
  { immediate: true }
);

const activeNames = ref(['1', '2', '3', '4', '5', '6', '7', '8']);

const treeData = ref([]); // 树形结构数据
// 将扁平数据转换为树结构的函数
const buildTree = (data: any[], parentId = 0) => {
  return data
    .filter((item) => item.parentId === parentId)
    .map((item) => ({
      value: item.deptName,
      label: item.deptName,
      director: item.deptId,
      children: buildTree(data, item.deptId)
    }));
};
const filePreview = (ossId) => {
  console.log('ossId->', ossId);
  handleFilePreview(ossId);
};
onMounted(() => {});
</script>
<style scoped lang="scss">
.demo-tabs > .el-tabs__content {
  padding: 32px;
  color: #6b778c;
  font-size: 32px;
  font-weight: 600;
}
.file-view {
  color: #409eff;
  cursor: pointer;
}

.file-preview::v-deep .el-dialog__body {
  height: 100%;
  overflow-y: hidden;
}

.preview-iframe {
  width: 100%;
  height: 100%;
}
.user-info-detail::v-deep .info-status {
  bottom: 4px;
  right: -15px !important;
}
.gcp-form::v-deep .el-form-item__label-wrap {
  margin-left: 0 !important;
}
</style>
