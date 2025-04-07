<template>
  <div class="p-2">
    <!-- 基本信息 -->
    <div v-loading="loading" class="no-border-card" style="padding: 20px 20px; flex: 1">
      <el-form ref="basicInfoFormRef" :model="basicInfo" :rules="rules.basicInfoRules" label-width="auto" style="padding: 20px 50px">
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1300px">
          <el-col :span="8">
            <el-form-item>
              <template #label><span style="color: red">*</span>姓名</template>
              <el-input v-model="form.name" placeholder="请输入姓名"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="性别">
              <el-input v-model="form.Gender" placeholder="请输入性别"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="教工号">
              <el-input v-model="form.staffId" placeholder="请输入教工号"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1300px">
          <el-col :span="8">
            <el-form-item label="出生日期">
              <el-input v-model="form.birth" placeholder="请输入出生日期"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="单位">
              <el-input v-model="form.organization" placeholder="请输入单位"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="科室">
              <el-input v-model="form.department" placeholder="请输入科室"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1300px">
          <el-col :span="8">
            <el-form-item label="受聘临床教师职务">
              <el-input v-model="form.teachingPosition" placeholder="请输入受聘临床教师职务"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="医疗职称">
              <el-input v-model="form.medicalTitle" placeholder="请输入医疗职称"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="党政职务">
              <el-input v-model="form.administrativePosition" placeholder="请输入党政职务"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1300px">
          <el-col :span="8">
            <el-form-item label="合同期限">
              <el-input v-model="form.contractTerm" placeholder="请输入合同期限"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="本聘期内是否受过各级各类处分" label-position="top">
          <el-input v-model="form.ifDisciplinaryAction" type="textarea"></el-input>
        </el-form-item>
        <el-form-item label="出境或外派挂职等（六个月）" label-position="top">
          <el-input v-model="form.overseasOrExternalSecondment" type="textarea"></el-input>
        </el-form-item>
        <el-form-item label="本聘期医院年度考核结果" label-position="top"> </el-form-item>
        <div class="year-result-table">
          <table>
            <tr>
              <th v-for="item in auditList" :key="item.year">{{ item.year }}年</th>
            </tr>
            <tr>
              <td v-for="item in auditList" :key="item.year">
                <el-tag :type="getTagType(item.result)">
                  {{ getResultText(item.result) }}
                </el-tag>
              </td>
            </tr>
          </table>
        </div>
      </el-form>

      <!-- 添加或修改OSS对象存储对话框 -->
      <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
        <el-form ref="ossFormRef" :model="form" :rules="ossRules" label-width="80px">
          <el-form-item label="文件名">
            <imageUpload v-model="form.file" accept=".jpg,.jpeg,.png" @update:data="handleUpdateData" />
          </el-form-item>
        </el-form>
        <template #footer>
          <div class="dialog-footer">
            <el-button :loading="buttonLoading" type="primary" @click="ossSubmitForm">确 定</el-button>
            <el-button @click="ossCancel">取 消</el-button>
          </div>
        </template>
      </el-dialog>
    </div>
    <el-dialog v-model="applyDialog.visible" modal-class="custom-full-dialog" :title="applyDialog.title" fullscreen append-to-body>
      <resumeInfoApply ref="userInfoAuthApply" :info="basicInfo" @on-complate="handleInfoApplyComplate" />
    </el-dialog>
    <!-- 上传证明材料 -->
    <UploadEvidence ref="uploadEvidenceRef" :dialog="uploadDialog" :form="infoItemForm" @on-submit="handleUpload" @on-close="closeUploadDialog" />
    <!-- 文件预览 -->
    <el-dialog v-model="filePreviewDialog.visible" modal-class="file-preview custom-full-dialog" :title="filePreviewDialog.title" fullscreen>
      <iframe :src="iframeSrc" frameborder="0" class="preview-iframe"></iframe>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, watch, reactive, computed, onMounted, ComponentInternalInstance } from 'vue';
import { ResumeVO, EduExperienceVo, WorkExperienceVo, AwardVo, AcademicPositionVo, GcpVo, ClinicalExperienceVo } from '@/api/resume/resumeList/types';
import useAch from '@/api/resume/achList/hooks/useAch';
import useUserAuth from '@/api/resume/achList/hooks/useUserAuth';
import { listByIds } from '@/api/system/oss';
import { getUserProfile, updateUser } from '@/api/system/user/index';
import { addResume, getResumeByUserId, updateResume } from '@/api/resume/resumeList/index';
import resumeInfoApply from '@/views/resume/resumeList/components/resumeInfoApply.vue';
import { UserForm } from '@/api/system/user/types';
import vueEsign from '@/views/resume/resumeList/vueEsign.vue';
import { OssForm, OssQuery, OssVO } from '@/api/system/oss/types';
import { listDept, getDept } from '@/api/system/dept';
import { useUserStore } from '@/store/modules/user';
import { setInfoId, genId } from '@/views/resume/utils/common';
import resumeInfoAuthStatus from '@/views/resume/resumeList/components/resumeInfoAuthStatus.vue';
import UploadEvidence from '@/views/resume/resumeList/components/UploadEvidence.vue';
import fileItem from '@/views/resume/resumeList/components/fileItem.vue';
import useUpload from '@/api/resume/achList/hooks/useUpload';

const ossFormRef = ref<ElFormInstance>();
const basicInfoFormRef = ref<ElFormInstance>();
const workForm = ref<ElFormInstance>();
const eduForm = ref<ElFormInstance>();
const awardForm = ref<ElFormInstance>();
const gcpForm = ref<ElFormInstance>();
const clinicalForm = ref<ElFormInstance>();
const positionForm = ref<ElFormInstance>();
const loading = ref(false);
const buttonLoading = ref(false);
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { sys_user_sex } = toRefs<any>(proxy?.useDict('sys_user_sex')); //性别
const { member_yes_no } = toRefs<any>(proxy?.useDict('member_yes_no')); //是否
const { resume_degee } = toRefs<any>(proxy?.useDict('resume_degee')); //学位
const { resume_gcp_train_type } = toRefs<any>(proxy?.useDict('resume_gcp_train_type')); //GCP知识培训
const { resume_position_title } = toRefs<any>(proxy?.useDict('resume_position_title')); //职称
const { gcp_level } = toRefs<any>(proxy?.useDict('gcp_level')); //gcp级别

const isView = ref(true); //默认是查看详情 此时表单禁用
const imageUrl = ref(''); // 用于存储图片的 URL
const GCPimageUrl = ref(''); // 用于存储图片的 URL
const oldImageUrl = ref('');
const oldsignatureOssId = ref('');
const oldGCPimageUrl = ref('');
const oldGcpOssId = ref('');
const hasImage = computed(() => !!basicInfo.signatureOssId); // 计算属性判断是否有图片
const hasGCPImage = computed(() => !!basicInfo.gcpOssId); // 计算属性判断是否有图片
const fit = 'contain'; // el-image 的适配方式
const options = ref([]); // 存储接口返回的选项数据
const isAuth = ref(true); // 是否需要认证
// 从pinia获取用户ID
const userId: any = ref(useUserStore().userId)?.value;
// 个人成果数据相关
const { editableTabs, editableTabsValue, initAchCountMap, achCountMap } = useAch();
// 获取用户信息的认证状态
const { initUserInfoAuthStatusMap, userInfoAuthStatusMap } = useUserAuth();
const { uploadDialog, handleOpenUpload, infoItemForm, resetDialog, handleFilePreview, iframeSrc, filePreviewDialog } = useUpload();

// 使用 ResumeVO 作为表单的基础数据结构
const basicInfo = reactive<ResumeVO>({
  userId: -1,
  signatureOssId: '',
  // gcpOssId: '',
  name: '',
  gender: '',
  organization: '',
  department: '',
  position: '',
  telephone: '',
  email: '',
  birth: '',
  researchDirection: '',
  isGcp: '0',
  isGcpTrain: '',
  gcpTrainType: '',
  eduExperienceList: [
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
  workExperienceList: [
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
  clinicalExperienceList: [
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
  awardList: [
    {
      beginDate: '',
      name: '',
      uid: '',
      state: '',
      ossId: ''
    }
  ],
  gcpList: [
    {
      beginDate: '',
      level: '',
      expirationDate: '',
      isExpiration: '',
      uid: '',
      state: '',
      ossId: ''
    }
  ],
  academicPositionList: [
    {
      beginDate: '',
      endDate: '',
      organization: '',
      position: '',
      uid: '',
      state: '',
      ossId: ''
    }
  ],
  gcpOssId: 0
});
const userForm = reactive<UserForm>({
  signatureOssId: undefined,
  gcpOssId: undefined,
  userId: undefined,
  deptId: undefined,
  userName: '',
  nickName: undefined,
  password: '',
  phonenumber: undefined,
  email: undefined,
  sex: undefined,
  status: '0',
  remark: '',
  postIds: [],
  roleIds: []
});

const auditList = [
  { year: 2021, result: 'pass' },
  { year: 2022, result: 'fail' },
  { year: 2023, result: 'pass' },
  { year: 2024, result: 'pass' },
  { year: 2025, result: 'pass' }
];

const getResultText = (res) => {
  switch (res) {
    case 'pass':
      return '通过';
    case 'fail':
      return '未通过';
    case 'pending':
      return '待审核';
    default:
      return '未知';
  }
};

const getTagType = (res) => {
  switch (res) {
    case 'pass':
      return 'success';
    case 'fail':
      return 'danger';
    case 'pending':
      return 'warning';
    default:
      return '';
  }
};

const parseDate = (dateString) => {
  // 使用正则匹配 'YYYY年MM月' 格式
  const parts = dateString.match(/(\d{4})年(\d{1,2})月/);
  if (parts) {
    const year = parseInt(parts[1], 10);
    const month = parseInt(parts[2], 10) - 1;
    return new Date(year, month, 1);
  }
  return null;
};

// 通用禁用日期方法，检查结束日期是否早于开始日期
const disabledDate = (time, listName, index) => {
  const beginDate = parseDate(basicInfo[listName][index].beginDate);
  return beginDate ? time.getTime() < beginDate.getTime() : false;
};

const handleStartDateChange = (value, listName, index) => {
  const startDate = parseDate(value);
  const endDate = parseDate(basicInfo[listName][index].endDate);

  // 如果结束日期在新开始日期之前，则重置结束日期
  if (startDate && endDate && endDate.getTime() < startDate.getTime()) {
    basicInfo[listName][index].endDate = ''; // 重置结束日期
  }
};

const rules = computed(() => {
  const eduRules = {};
  basicInfo.eduExperienceList.forEach((edu, index) => {
    eduRules[`[${index}].beginDate`] = [{ required: true, message: '开始时间必填', trigger: 'change' }];
    eduRules[`[${index}].endDate`] = [{ required: true, message: '结束时间必填', trigger: 'change' }];
    eduRules[`[${index}].school`] = [{ required: true, message: '学校必填', trigger: 'blur' }];
    eduRules[`[${index}].degree`] = [{ required: true, message: '学位必填', trigger: 'blur' }];
    eduRules[`[${index}].mentor`] = [{ required: true, message: '导师必填', trigger: 'blur' }];
  });

  const workRules = {};
  basicInfo.workExperienceList.forEach((work, index) => {
    workRules[`[${index}].beginDate`] = [{ required: true, message: '开始时间必填', trigger: 'change' }];
    workRules[`[${index}].endDate`] = [{ required: true, message: '结束时间必填', trigger: 'change' }];
    workRules[`[${index}].organization`] = [{ required: true, message: '单位必填', trigger: 'blur' }];
    workRules[`[${index}].department`] = [{ required: true, message: '科室必填', trigger: 'blur' }];
    workRules[`[${index}].position`] = [{ required: true, message: '职务必填', trigger: 'blur' }];
  });

  return {
    basicInfoRules: {
      name: [{ required: true, message: '姓名必填', trigger: 'blur' }],
      gender: [{ required: true, message: '性别必填', trigger: 'change' }],
      organization: [{ required: true, message: '单位必填', trigger: 'blur' }],
      department: [{ required: true, message: '科室必填', trigger: 'blur' }],
      signatureOssId: [{ required: true, message: '电子签名必填', trigger: ['blur', 'change'] }],
      isGcp: [{ required: true, message: '是否有Gcp证书必填', trigger: ['blur', 'change'] }],
      isGcpTrain: [{ required: true, message: '是否参加GCP知识培训必填', trigger: ['blur', 'change'] }],
      gcpTrainType: [{ required: true, message: 'GCP知识培训情况必填', trigger: ['blur', 'change'] }],
      email: [
        { required: true, message: '邮箱必填', trigger: 'blur' },
        { type: 'email', message: '请输入有效的邮箱', trigger: ['blur', 'change'] }
      ],
      telephone: [{ pattern: /^1[3-9]\d{9}$/, message: '请输入有效的手机号码', trigger: ['blur', 'change'] }],
      postcode: [{ pattern: /^[0-9]{6}$/, message: '请输入有效的邮编', trigger: ['blur', 'change'] }]
    },
    ...eduRules,
    ...workRules
  };
});
const gcpOssIdRules = computed(() => {
  return basicInfo.isGcp === 1 ? [{ required: true, message: '请上传GCP证书', trigger: 'change' }] : [];
});
// 通用校验规则生成函数
const createValidationRules = (list, rules) => {
  const ruleSet = {};
  list.forEach((item, index) => {
    const isAnyFieldFilled = rules.some((rule) => item[rule]);

    rules.forEach((rule) => {
      let message;
      switch (rule) {
        case 'beginDate':
          message = '开始时间必填';
          break;
        case 'endDate':
          message = '结束时间必填';
          break;
        case 'organization':
          message = '单位必填';
          break;
        case 'projectName':
          message = '项目名称必填';
          break;
        case 'name':
          message = '奖项名称必填';
          break;
        case 'position':
          message = '职位名称必填';
          break;
        case 'level':
          message = '证书级别必填';
          break;
        default:
          message = `${rule}必填`;
      }
      ruleSet[`[${index}].${rule}`] = isAnyFieldFilled ? [{ required: true, message, trigger: 'change' }] : [];
    });
  });
  return ruleSet;
};

// 动态校验规则
const clinicalRules = computed(() => {
  return createValidationRules(basicInfo.clinicalExperienceList, ['beginDate', 'endDate', 'organization', 'projectName']);
});
// 监听数据变化，清除校验状态
watch(
  () => basicInfo.clinicalExperienceList,
  (newList, oldList) => {
    newList.forEach((clinical, index) => {
      const isEmpty = !clinical.beginDate && !clinical.endDate && !clinical.organization && !clinical.projectName;
      if (isEmpty && oldList[index]) {
        // 清除该条目的所有校验状态
        clinicalForm.value?.clearValidate(`[${index}].beginDate`);
        clinicalForm.value?.clearValidate(`[${index}].endDate`);
        clinicalForm.value?.clearValidate(`[${index}].organization`);
        clinicalForm.value?.clearValidate(`[${index}].projectName`);
      }
    });
  },
  { deep: true }
);

const AwardRules = computed(() => {
  return createValidationRules(basicInfo.awardList, ['beginDate', 'name']);
});
watch(
  () => basicInfo.awardList,
  (newList, oldList) => {
    newList.forEach((award, index) => {
      const isEmpty = !award.beginDate && !award.name;
      if (isEmpty && oldList[index]) {
        // 清除该条目的所有校验状态
        awardForm.value?.clearValidate(`[${index}].beginDate`);
        awardForm.value?.clearValidate(`[${index}].name`);
      }
    });
  },
  { deep: true }
);

const gcpMap = {
  0: 5,
  1: 3
};

const gcpRules = computed(() => {
  return createValidationRules(basicInfo.gcpList, ['beginDate', 'level']);
});

watch(
  () => basicInfo.gcpList,
  (newList, oldList) => {
    newList.forEach((gcp, index) => {
      const isEmpty = !gcp.beginDate && !gcp.level;
      if (isEmpty && oldList[index]) {
        gcpForm.value?.clearValidate(`[${index}].beginDate`);
        gcpForm.value?.clearValidate(`[${index}].level`);
      }
    });
  },
  { deep: true }
);

const positionRules = computed(() => {
  return createValidationRules(basicInfo.academicPositionList, ['beginDate', 'endDate', 'organization', 'position']);
});
watch(
  () => basicInfo.academicPositionList,
  (newList, oldList) => {
    newList.forEach((position, index) => {
      const isEmpty = !position.beginDate && !position.endDate && !position.organization && !position.position;
      if (isEmpty && oldList[index]) {
        positionForm.value?.clearValidate(`[${index}].beginDate`);
        positionForm.value?.clearValidate(`[${index}].endDate`);
        positionForm.value?.clearValidate(`[${index}].organization`);
        positionForm.value?.clearValidate(`[${index}].position`);
      }
    });
  },
  { deep: true }
);

const handleChange = (val: string[]) => {
  // 处理折叠面板的状态变化
};

const initFormData = {
  file: undefined
};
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
// 获取数据并处理成树形结构
const fetchOptions = async () => {
  try {
    const res = await listDept(queryParams.value);
    options.value = res.data;
    treeData.value = buildTree(options.value); // 转换为树结构
  } catch (error) {
    console.error('获取数据失败：', error);
  }
};
// 选中选项后的回调
const handleSelect1 = async (item) => {
  basicInfo.department = item.label;
};
// 默认排序
const defaultSort = ref({ prop: 'createTime', order: 'ascending' });
const data = reactive<PageData<OssForm, OssQuery>>({
  form: { ...initFormData },
  // 查询参数
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    fileName: '',
    originalName: '',
    fileSuffix: '',
    createTime: '',
    service: '',
    orderByColumn: defaultSort.value.prop,
    isAsc: defaultSort.value.order
  },
  ossRules: {
    file: [{ required: true, message: '文件不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, ossRules } = toRefs(data);
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const changeImageId = ref(undefined);
/** 图片按钮操作 */
const handleImageN = () => {
  reset();
  dialog.visible = true;
  dialog.title = '上传GCP证书';
  changeImageId.value = 3;
  console.log('我再上传证书');
};
const handleSimageN = () => {
  reset();
  dialog.visible = true;
  dialog.title = '上传签名';
  changeImageId.value = 4;
};
const handleImage = () => {
  reset();
  dialog.visible = true;
  dialog.title = '更换GCP证书';
  changeImageId.value = 2;
};
const handleSimage = () => {
  reset();
  console.log('handleSimage->', form.value.file);
  dialog.visible = true;
  dialog.title = '更换签名';
  changeImageId.value = 1;
};
/** 表单重置 */
function reset() {
  form.value = { ...initFormData };
  ossFormRef.value?.resetFields();
}
/** 文件取消按钮 */
function ossCancel() {
  dialog.visible = false;
  reset();
}
/** 文件提交按钮 */
const ossSubmitForm = () => {
  dialog.visible = false;
  if (data) {
    let updatedBasicInfo;
    if (changeImageId.value === 1) {
      updatedBasicInfo = { ...basicInfo, signatureOssId: basicInfo.signatureOssId, Url: imageUrl.value };
      updateResume(updatedBasicInfo).then((res) => {
        if (res.code === 200) {
          proxy?.$modal.msgSuccess('修改信息成功！');
        } else {
          proxy?.$modal.msgError('修改信息失败！请联系管理员解决！');
        }
      });
    } else if (changeImageId.value === 2) {
      updatedBasicInfo = { ...basicInfo, gcpOssId: basicInfo.gcpOssId, Url: GCPimageUrl.value };
      updateResume(updatedBasicInfo).then((res) => {
        if (res.code === 200) {
          proxy?.$modal.msgSuccess('修改信息成功！');
          getResumeInfoByUserId();
        } else {
          proxy?.$modal.msgError('修改信息失败！请联系管理员解决！');
        }
      });
    } else if (changeImageId.value === 3) {
      updatedBasicInfo = { ...basicInfo, gcpOssId: basicInfo.gcpOssId, Url: GCPimageUrl.value };
    } else if (changeImageId.value === 4) {
      updatedBasicInfo = { ...basicInfo, signatureOssId: basicInfo.signatureOssId, Url: imageUrl.value };
    }
    // updateResume(updatedBasicInfo).then((res) => {
    // if (res.code === 200) {
    //     proxy?.$modal.msgSuccess('修改信息成功！');
    //   } else {
    //     proxy?.$modal.msgError('修改信息失败！请联系管理员解决！');
    //   }
    // });
  }
};
const handleUpdateData = (data) => {
  if (data) {
    if (changeImageId.value === 1) {
      basicInfo.signatureOssId = data.ossId; //更换签名
      imageUrl.value = data.url;
    } else if (changeImageId.value === 2) {
      basicInfo.gcpOssId = data.ossId; //更换GCP证书图片
      GCPimageUrl.value = data.url;
    } else if (changeImageId.value === 3) {
      basicInfo.gcpOssId = data.ossId; //上传GCP证书图片
      GCPimageUrl.value = data.url;
    } else {
      basicInfo.signatureOssId = data.ossId; //上传GCP证书图片
      imageUrl.value = data.url;
    }
  } else {
    // 当 data 为 undefined 时清空对应的值
    if (changeImageId.value === 1 || changeImageId.value === 4) {
      basicInfo.signatureOssId = oldsignatureOssId.value;
      imageUrl.value = oldImageUrl.value;
    } else if (changeImageId.value === 2 || changeImageId.value === 3) {
      // basicInfo.gcpOssId = oldGcpOssId.value;
      //  GCPimageUrl.value = oldGCPimageUrl.value;
    }
  }
};
const addEduExperienceAtIndex = (index: number) => {
  basicInfo.eduExperienceList.splice(
    index + 1,
    0,
    reactive<EduExperienceVo>({
      beginDate: '',
      endDate: '',
      school: '',
      degree: '',
      mentor: '',
      uid: '',
      state: '',
      ossId: ''
    })
  );
};

const removeEduExperience = async (index: number) => {
  if (basicInfo.eduExperienceList.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该教育经历？`);
    basicInfo.eduExperienceList.splice(index, 1);
  }
};

const addWorkExperienceAtIndex = (index: number) => {
  basicInfo.workExperienceList.splice(
    index + 1,
    0,
    reactive<WorkExperienceVo>({
      beginDate: '',
      endDate: '',
      organization: '',
      department: '',
      position: '',
      uid: '',
      state: '',
      ossId: ''
    })
  );
};

const removeWorkExperience = async (index: number) => {
  if (basicInfo.workExperienceList.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该工作经历？`);
    basicInfo.workExperienceList.splice(index, 1);
  }
};

const addClinicalAtIndex = (index: number) => {
  basicInfo.clinicalExperienceList.splice(
    index + 1,
    0,
    reactive<ClinicalExperienceVo>({
      beginDate: '',
      endDate: '',
      organization: '',
      projectName: '',
      uid: '',
      state: '',
      ossId: ''
    })
  );
};
const removeClinical = async (index: number) => {
  if (basicInfo.clinicalExperienceList.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该临床研究经历？`);
    basicInfo.clinicalExperienceList.splice(index, 1);
  }
};

const addGcpAtIndex = (index: number) => {
  basicInfo.gcpList.splice(
    index + 1,
    0,
    reactive<GcpVo>({
      beginDate: '',
      level: '',
      expirationDate: '',
      isExpiration: '',
      uid: '',
      state: '',
      ossId: ''
    })
  );
};

const removeGcp = async (index: number) => {
  if (basicInfo.gcpList.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该Gcp证书？`);
    basicInfo.gcpList.splice(index, 1);
  }
};

const addAwardAtIndex = (index: number) => {
  basicInfo.awardList.splice(
    index + 1,
    0,
    reactive<AwardVo>({
      beginDate: '',
      name: '',
      uid: '',
      state: '',
      ossId: ''
    })
  );
};

// 个人信息数据回显 保存
const getResumeInfoByUserId = async () => {
  try {
    loading.value = true; // 开始加载时设置 loading 为 true

    // 获取用户信息
    const userRes = await getUserProfile();
    const { user } = userRes.data;
    Object.assign(userForm, user);

    // 设置 basicInfo
    Object.assign(basicInfo, {
      userId: user.userId,
      name: user.nickName,
      gender: user.sex,
      email: user.email,
      telephone: user.phonenumber,
      department: user.deptName,
      organization: user.tenantName
    });

    // 获取简历信息
    const resumeRes = await getResumeByUserId(basicInfo.userId);
    if (resumeRes.data) {
      // Object.assign(basicInfo, resumeRes.data);
      Object.entries(resumeRes.data).forEach(([key, value]) => {
        if (value !== null) {
          if (key === 'gender') {
            basicInfo[key] = String(value); // 确保 gender 为 string 类型
          } else {
            basicInfo[key] = value;
          }
        }
      });

      const signatureOssId = resumeRes.data.signatureOssId;
      // 原来gcp的上传先不用了。
      //const gcpOssId = resumeRes.data.gcpOssId;
      // 同时获取 signature 和 gcp 的图片（如果存在）
      // const [signatureData, gcpData] = await Promise.all([
      //   signatureOssId ? listByIds(signatureOssId) : Promise.resolve(null),
      //      gcpOssId ? listByIds(gcpOssId) : Promise.resolve(null)
      // ]);

      const signatureData = await (signatureOssId ? listByIds(signatureOssId) : Promise.resolve(null));
      oldsignatureOssId.value = signatureOssId;
      //      oldGcpOssId.value = gcpOssId;
      // 处理 signature 图片 URL
      if (signatureData?.data?.length > 0) {
        imageUrl.value = signatureData.data[0].url;
        oldImageUrl.value = signatureData.data[0].url;
      }
      // 处理 gcp 图片 URL
      // if (gcpData?.data?.length > 0) {
      //   GCPimageUrl.value = oldGCPimageUrl.value = gcpData.data[0].url;
      // }
    }
  } catch (error) {
    console.error('获取用户数据或简历信息失败:', error);
  } finally {
    loading.value = false; // 无论请求成功还是失败，最后都关闭 loading
  }
};

// 监听 isView 的变化
watch(isView, (newValue) => {
  if (newValue) {
    getResumeInfoByUserId();
  }
});

const applyDialog = reactive<DialogOption>({
  visible: false,
  title: '信息认证申请'
});

/**
 * 去认证
 */
const userInfoAuthApply = ref();
const handleAuth = async () => {
  applyDialog.visible = true;
  await nextTick();
  userInfoAuthApply.value.getInfo();
};

const handleInfoApplyComplate = async () => {
  applyDialog.visible = false;
  // await getResumeInfoByUserId(); // 重新加载表单数据
  await initUserInfoAuthStatusMap(userId); // 初始化用户信息的认证状态
};

watch(
  () => applyDialog.visible,
  (newValue) => {
    if (!newValue) {
      userInfoAuthApply.value.reset();
    }
  }
);
/**
 * 关闭证明文件上传窗口
 */
const closeUploadDialog = () => {
  uploadDialog.visible = false;
};
/**
 * 上传证明文件
 */
const handleUpload = (form) => {
  const newForm = { ...form };
  Object.assign(basicInfo[uploadDialog.infoItemName][uploadDialog.index], newForm);
  console.log('handleUpload->basicInfo', basicInfo);
  resetDialog();
  closeUploadDialog();
};

const checkGcpIsExpiration = (dateStr, expirationDate) => {
  const currentDate = new Date();
  const gcpDate = new Date(dateStr);
  // 计算N年后的日期
  const expiryDate = new Date(gcpDate.getFullYear() + expirationDate, gcpDate.getMonth(), gcpDate.getDate());
  // 如果过期返回true ,否则false
  return currentDate > expiryDate;
};
const updGcpExpiration = () => {
  basicInfo.gcpList?.forEach((item) => {
    if (item.level) {
      item.expirationDate = gcpMap[item.level];
    }
    if (item.beginDate && item.expirationDate && item.state != 1 && item.state != 2) {
      item.isExpiration = String(checkGcpIsExpiration(item.beginDate, item.expirationDate) ? 1 : 0);
    }
  });
};

onMounted(() => {
  // getResumeInfoByUserId();
  fetchOptions();
  // initAchCountMap(userId); // 初始化个人成果统计数
  // initUserInfoAuthStatusMap(userId); // 初始化用户信息的认证状态
});
// 表单提交和取消
</script>

<style lang="scss" scoped>
.mb-2 {
  margin-bottom: 20px;
}
.file-preview::v-deep .el-dialog__body {
  height: calc(100% - 10px);
  overflow-y: hidden !important;
}

.preview-iframe {
  width: 100%;
  height: 100%;
}

.gcp-form::v-deep .el-form-item__label-wrap {
  margin-left: 0 !important;
}

.no-border-card {
  border: none !important;
}

.info-form {
  max-width: 500px;
  margin: 0 auto;
}

::v-deep(.el-form-item__label) {
  font-size: 18px;
  font-weight: bolder;
  color: #333;
}

::v-deep(.el-input__inner) {
  font-size: 14px;
}

.year-result-table table {
  width: 100%;
  border-collapse: collapse;
  text-align: center;
  margin-top: 10px;
}

.year-result-table th,
.year-result-table td {
  border: 1px solid #ddd;
  padding: 10px;
  font-size: 16px;
}
.year-result-table th {
  background-color: #f5f5f5;
  font-weight: bold;
}

::v-deep(.el-form-item__label) {
  font-weight: bold;
  font-size: 16px;
}

::v-deep(.el-text) {
  font-size: 15px;
}
</style>
