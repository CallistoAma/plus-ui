<template>
  <div class="p-2">
    <div v-loading="loading" class="no-border-card" style="padding: 10px 10px; flex: 1">
      <el-form ref="personalInfoFormRef" :model="form" :rules="rules" label-width="130" style="padding: 20px 50px" :disabled=true>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1200px">
          <el-col :span="8">
            <el-form-item prop="name">
              <template #label><span style="color: red">*</span>姓名</template>
              <el-input v-model="form.name" placeholder="请输入姓名"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="性别" prop="gender">
              <el-select v-model="form.gender" filterable clearable placeholder="请选择性别">
                <el-option label="男" value="男" />
                <el-option label="女" value="女" />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="教工号" prop="nationality">
              <el-input v-model="form.nationality" placeholder="请输入国籍/地区"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1200px">
          <el-col :span="8">
            <el-form-item label="出生日期" prop="birthDate">
              <el-date-picker v-model="form.birthDate" type="date" placeholder="请选择出生日期" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="籍贯" prop="nativePlace">
              <el-input v-model="form.nativePlace" placeholder="请输入籍贯" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="身份证号/护照号" prop="idNumber">
              <el-input v-model="form.idNumber" placeholder="请输入身份证号/护照号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1200px">
          <el-col :span="8">
            <el-form-item label="民族" prop="ethnicity">
              <el-input v-model="form.ethnicity" placeholder="请输入民族" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="政治面貌" prop="politicalStatus">
              <el-input v-model="form.politicalStatus" placeholder="请输入政治面貌" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="毕业院校" prop="graduatedSchool">
              <el-input v-model="form.graduatedSchool" placeholder="请输入毕业院校" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1200px">
          <el-col :span="8">
            <el-form-item label="最高学历" prop="highestEducation">
              <el-select v-model="form.highestEducation" filterable clearable placeholder="请选择最高学历">
                <el-option label="高中" value="高中" />
                <el-option label="专科" value="专科" />
                <el-option label="本科" value="本科" />
                <el-option label="硕士" value="硕士" />
                <el-option label="博士" value="博士" />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="最高学位" prop="highestDegree">
              <el-select v-model="form.highestDegree" filterable clearable placeholder="请选择最高学位">
                <el-option label="学士" value="学士" />
                <el-option label="硕士" value="硕士" />
                <el-option label="博士" value="博士" />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="最高学位所学专业" prop="major">
              <el-input v-model="form.major" placeholder="请输入最高学位所学专业" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1200px">
          <el-col :span="8">
            <el-form-item label="联系电话" prop="telephone">
              <el-input v-model="form.telephone" placeholder="请输入联系电话" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="常用邮箱" prop="email">
              <el-input v-model="form.email" placeholder="请输入常用邮箱" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="所在科室" prop="department">
              <el-input v-model="form.department" placeholder="请输入所在科室" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1200px">
          <el-col :span="8">
            <el-form-item label="通讯地址" prop="address">
              <el-input v-model="form.address" placeholder="请输入通讯地址" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="行政职务" prop="administrativePosition">
              <el-input v-model="form.administrativePosition" placeholder="请输入行政职务" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="现专业技术职务" prop="professionalPosition">
              <el-input v-model="form.professionalPosition" placeholder="请输入现专业技术职务" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="现级别专业技术级别起聘时间" prop="startDate" label-position="top" style="padding: 0px 50px 10px">
          <el-date-picker v-model="form.startDate" type="date" placeholder="请选择现级别专业技术级别起聘时间" style="width: 400px" />
        </el-form-item>
        <el-form-item label="是否已取得高校教师资格证" prop="hasTeacherCertificate" label-position="top" style="padding: 0px 50px 10px">
          <el-radio-group v-model="form.hasTeacherCertificate">
            <el-radio :label="true">是</el-radio>
            <el-radio :label="false">否</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item
          label="是否参加过福建省高等学校青年教师岗前培训并取得合格证书"
          label-width="250"
          prop="hasTrainingCertificate"
          label-position="top"
          style="padding: 0px 50px 10px"
        >
          <el-radio-group v-model="form.hasTrainingCertificate">
            <el-radio :label="true">是</el-radio>
            <el-radio :label="false">否</el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="是否已有教学职称" prop="hasTeachingTitle" label-position="top" style="padding: 0px 50px 10px">
          <el-radio-group v-model="form.hasTeachingTitle">
            <el-radio :label="true">是</el-radio>
            <el-radio :label="false">否</el-radio>
          </el-radio-group>
        </el-form-item>
        <template v-if="form.hasTeachingTitle">
          <el-form-item label="现教学职称" prop="teachingTitle" label-position="top" style="padding: 0px 50px 10px">
            <el-input v-model="form.teachingTitle" placeholder="请输入现教学职称" />
          </el-form-item>
          <el-form-item label="现教学职称取得时间及学校" prop="titleObtainedInfo" label-position="top" style="padding: 0px 50px 10px">
            <el-input v-model="form.titleObtainedInfo" placeholder="请输入现教学职称取得时间及学校" />
          </el-form-item>
        </template>
      </el-form>
      <el-collapse v-model="activeNames">
        <el-collapse-item name="2">
          <template #title>
            <b style="font-size: 18px">教育经历</b>
          </template>
          <el-form ref="eduForm" :model="form.eduExperienceList" :disabled="isAllView" :rules="rules" label-width="auto" style="margin: 10px">
            <el-row v-for="(edu, index) in form.eduExperienceList" :key="index" align="middle" class="mb-2">
              <el-col :span="4">
                <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
                  <el-date-picker
                    v-model="edu.beginDate"
                    type="month"
                    placeholder="选择月份"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    :disabled="userInfoAuthStatusMap[edu.uid]?.disable"
                    @change="(value) => handleStartDateChange(value, 'eduExperienceList', index)"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="4">
                <el-form-item label="结束时间" :prop="`[${index}].endDate`">
                  <el-date-picker
                    v-model="edu.endDate"
                    type="month"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    :disabled-date="(time) => disabledDate(time, 'eduExperienceList', index)"
                    placeholder="选择月份"
                    :disabled="userInfoAuthStatusMap[edu.uid]?.disable"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="4">
                <el-form-item label="学校" :prop="`[${index}].school`">
                  <el-input v-model="edu.school" placeholder="请填写学校" :disabled="userInfoAuthStatusMap[edu.uid]?.disable" />
                </el-form-item>
              </el-col>
              <el-col :span="4">
                <el-form-item label="学位" :prop="`[${index}].degree`">
                  <el-select v-model="edu.degree" placeholder="请选择学位" clearable :disabled="userInfoAuthStatusMap[edu.uid]?.disable">
                    <el-option v-for="dict in resume_degee" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="4">
                <el-form-item label="导师" :prop="`[${index}].mentor`">
                  <el-input v-model="edu.mentor" placeholder="请填写导师" :disabled="userInfoAuthStatusMap[edu.uid]?.disable" />
                </el-form-item>
              </el-col>
              <el-col :span="2">
                <el-form-item style="margin-bottom: 0">
                  <fileItem
                    :show-upload="!userInfoAuthStatusMap[edu.uid]?.disable"
                    :oss-id="edu.ossId"
                    :list="form.value.eduExperienceList"
                    :list-name="'eduExperienceList'"
                    :index="index"
                    @on-open="handleOpenUpload"
                    @on-view="handleFilePreview"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="1">
                <el-form-item>
                  <el-button type="primary" icon="el-icon-plus" @click="addEduExperienceAtIndex(index)"></el-button>
                </el-form-item>
              </el-col>
              <el-col :span="1">
                <el-form-item>
                  <el-button
                    v-if="!userInfoAuthStatusMap[edu.uid]?.disable"
                    type="danger"
                    icon="el-icon-delete"
                    :disabled="userInfoAuthStatusMap[edu.uid]?.disable"
                    @click="removeEduExperience(index)"
                  ></el-button>
                </el-form-item>
              </el-col>
              <resumeInfoAuthStatus v-if="userInfoAuthStatusMap[edu.uid]" :is-auth="isAuth" :data="userInfoAuthStatusMap[edu.uid]" />
            </el-row>
          </el-form>
        </el-collapse-item>
        <el-collapse-item name="3">
          <template #title>
            <b style="font-size: 18px">工作经历</b>
          </template>
          <el-form ref="workForm" :model="form.workExperienceList" :disabled="isAllView" :rules="rules" label-width="auto" style="margin: 10px">
            <el-row v-for="(work, index) in form.workExperienceList" :key="index" align="middle" class="mb-2">
              <el-col :span="4">
                <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
                  <el-date-picker
                    v-model="work.beginDate"
                    type="month"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    placeholder="选择月份"
                    :disabled="userInfoAuthStatusMap[work.uid]?.disable"
                    @change="(value) => handleStartDateChange(value, 'workExperienceList', index)"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="4">
                <el-form-item label="结束时间" :prop="`[${index}].endDate`">
                  <el-date-picker
                    v-model="work.endDate"
                    type="month"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    :disabled-date="(time) => disabledDate(time, 'workExperienceList', index)"
                    placeholder="选择月份"
                    :disabled="userInfoAuthStatusMap[work.uid]?.disable"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="4">
                <el-form-item label="单位" :prop="`[${index}].organization`">
                  <el-input v-model="work.organization" placeholder="请填写单位" :disabled="userInfoAuthStatusMap[work.uid]?.disable" />
                </el-form-item>
              </el-col>
              <el-col :span="4">
                <el-form-item label="科室" :prop="`[${index}].department`">
                  <el-input v-model="work.department" placeholder="请填写科室" :disabled="userInfoAuthStatusMap[work.uid]?.disable" />
                </el-form-item>
              </el-col>
              <el-col :span="4">
                <el-form-item label="职务" :prop="`[${index}].position`">
                  <el-input v-model="work.position" placeholder="请填写职务" :disabled="userInfoAuthStatusMap[work.uid]?.disable" />
                </el-form-item>
              </el-col>
              <el-col :span="2">
                <el-form-item style="margin-bottom: 0">
                  <fileItem
                    :show-upload="!userInfoAuthStatusMap[work.uid]?.disable"
                    :oss-id="work.ossId"
                    :list="form.value.workExperienceList"
                    :list-name="'workExperienceList'"
                    :index="index"
                    @on-open="handleOpenUpload"
                    @on-view="handleFilePreview"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="1">
                <el-form-item>
                  <el-button type="primary" icon="el-icon-plus" @click="addWorkExperienceAtIndex(index)"></el-button>
                </el-form-item>
              </el-col>
              <el-col :span="1">
                <el-form-item>
                  <el-button
                    v-if="!userInfoAuthStatusMap[work.uid]?.disable"
                    type="danger"
                    icon="el-icon-delete"
                    :disabled="userInfoAuthStatusMap[work.uid]?.disable"
                    @click="removeWorkExperience(index)"
                  ></el-button>
                </el-form-item>
              </el-col>
              <!-- 显示认证信息 -->
              <resumeInfoAuthStatus v-if="userInfoAuthStatusMap[work.uid]" :is-auth="isAuth" :data="userInfoAuthStatusMap[work.uid]" />
            </el-row>
          </el-form>
        </el-collapse-item>

        <!-- 临床研究经历 -->
        <el-collapse-item name="4">
          <template #title>
            <b style="font-size: 18px">临床研究经历</b>
          </template>
          <el-form
            ref="clinicalForm"
            :model="form.clinicalExperienceList"
            label-width="auto"
            :rules="clinicalRules"
            :disabled="isAllView"
            style="margin: 10px"
          >
            <el-row v-for="(clinical, index) in form.clinicalExperienceList" :key="index" align="middle" class="mb-2">
              <el-col :span="4">
                <el-form-item label="开始时间" :prop="`[${index}].beginDate`">
                  <el-date-picker
                    v-model="clinical.beginDate"
                    type="month"
                    format="YYYY年MM月"
                    value-format="YYYY年M月"
                    placeholder="选择月份"
                    :disabled="userInfoAuthStatusMap[clinical.uid]?.disable"
                    @change="(value) => handleStartDateChange(value, 'clinicalExperienceList', index)"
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
                    :disabled-date="(time) => disabledDate(time, 'clinicalExperienceList', index)"
                    placeholder="选择月份"
                    :disabled="userInfoAuthStatusMap[clinical.uid]?.disable"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="4">
                <el-form-item label="单位" :prop="`[${index}].organization`">
                  <el-input v-model="clinical.organization" placeholder="请填写单位" :disabled="userInfoAuthStatusMap[clinical.uid]?.disable" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="项目名称" :prop="`[${index}].projectName`">
                  <el-input v-model="clinical.projectName" placeholder="请填写项目名称" :disabled="userInfoAuthStatusMap[clinical.uid]?.disable" />
                </el-form-item>
              </el-col>
              <el-col :span="2">
                <el-form-item style="margin-bottom: 0">
                  <fileItem
                    :show-upload="!userInfoAuthStatusMap[clinical.uid]?.disable"
                    :oss-id="clinical.ossId"
                    :list="form.value.clinicalExperienceList"
                    :list-name="'clinicalExperienceList'"
                    :index="index"
                    @on-open="handleOpenUpload"
                    @on-view="handleFilePreview"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="1">
                <el-form-item>
                  <el-button type="primary" icon="el-icon-plus" @click="addClinicalAtIndex(index)"></el-button>
                </el-form-item>
              </el-col>
              <el-col :span="1">
                <el-form-item>
                  <el-button
                    v-if="!userInfoAuthStatusMap[clinical.uid]?.disable"
                    type="danger"
                    icon="el-icon-delete"
                    :disabled="userInfoAuthStatusMap[clinical.uid]?.disable"
                    @click="removeClinical(index)"
                  ></el-button>
                </el-form-item>
              </el-col>
              <!-- 显示认证信息 -->
              <resumeInfoAuthStatus v-if="userInfoAuthStatusMap[clinical.uid]" :is-auth="isAuth" :data="userInfoAuthStatusMap[clinical.uid]" />
            </el-row>
          </el-form>
        </el-collapse-item>
      </el-collapse>

      <!--      <el-row style="display: flex; justify-content: flex-end">-->
      <!--        <el-button type="primary" @click="handleSyncPersonInfo">保存</el-button>-->
      <!--      </el-row>-->
    </div>
  </div>
  <el-row style="display: flex; justify-content: flex-end">
    <!--    <el-button type="primary" @click="handleSyncPersonInfo">保存</el-button>-->
  </el-row>
</template>

<script setup name="AppointRequest" lang="ts">
import { ref } from 'vue';
import { addPersonInfoData, getPersonInfoDetail, listPersonInfo } from '@/api/appointmentRequest/personInfo';
import {
  PersonInfoVO,
  PersonInfoQuery,
  PersonInfoForm,
  EduExperienceVo, WorkExperienceVo, ClinicalExperienceVo, GcpVo, AwardVo, AcademicPositionVo
} from "@/api/appointmentRequest/personInfo/types";
import router from '@/router';
import { listTenant } from '@/api/system/tenant';
const personalInfoFormRef = ref(null);

import { useRoute } from 'vue-router';
import { AppointmentTableForm, AppointmentTableVO } from '@/api/appointmentRequest/types';
const route = useRoute();

const rulestetst = ref({
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }]
  // 可以根据需要添加更多验证规则
});

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const appointmentList = ref<PersonInfoVO[]>([]);
const packageList = ref<PersonInfoVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const tenantFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const activeNames = ref(['1', '2', '3', '4', '5', '6', '7', '8']);
const initFormData: PersonInfoForm = {
  id: undefined,
  userid: undefined,
  positionid: undefined,
  name: undefined,
  gender: undefined,
  nationality: undefined,
  birthDate: undefined,
  nativePlace: undefined,
  idNumber: undefined,
  ethnicity: undefined,
  politicalStatus: undefined,
  graduatedSchool: undefined,
  highestEducation: undefined,
  highestDegree: undefined,
  major: undefined,
  contactPhone: undefined,
  email: undefined,
  department: undefined,
  address: undefined,
  administrativePosition: undefined,
  professionalPosition: undefined,
  startDate: undefined,
  hasTeachingTitle: undefined,
  teachingTitle: undefined,
  titleObtainedInfo: undefined,
  hasTeacherCertificate: undefined,
  hasTrainingCertificate: undefined,
  status: undefined,
  extJson: undefined,
  standby1: undefined,
  eduExperienceList: undefined,
  workExperienceList: undefined,
  clinicalExperienceList: undefined,
  academicPositionList: undefined
};
// 定义本地数据源映射
const positionMap = {
  1: '教授',
  2: '副教授'
};
const data = reactive<PageData<PersonInfoForm, PersonInfoQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10
    // positionId: undefined,
    // unitName: undefined,
    // jobCategory: undefined,
    // jobName: undefined,
    // discipline: undefined,
    // positionName: undefined,
    // talentProgram: undefined,
  },
  rules: {
    // appointmentId: [{ required: false, true: '租户编号不能为空', trigger: 'blur' }],
    // unitName: [{ required: true, message: '联系人不能为空', trigger: 'blur' }],
    // jobCategory: [{ required: true, message: '联系电话不能为空', trigger: 'blur' }],
    // jobName: [{ required: true, message: '企业名称不能为空', trigger: 'blur' }],
    // discipline:[
    //   { required: true, message: '用户名不能为空', trigger: 'blur' },
    //   { min: 2, max: 20, message: '用户名称长度必须介于 2 和 20 之间', trigger: 'blur' }
    // ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询所有租户套餐 */
const getTenantPackage = async () => {
  // const res = await selectTenantPackage();
  // packageList.value = res.data;
};

/** 查询租户列表 */
const getList = async () => {
  loading.value = true;
  const res = await getPersonInfoDetail(props.formData.standby1);
  convertVOToForm(res.data);
  total.value = res.total;
  loading.value = false;
};
const getPlaceholder = () => {
  const selectedValue = queryParams.value.positionName;
  if (selectedValue === 0) {
    return '请选择/输入数据源名称';
  }
  return positionMap[selectedValue] || '未知职位';
};
// 租户套餐状态修改
const handleStatusChange = async (row: PersonInfoVO) => {
  // let text = row.status === '0' ? '启用' : '停用';
  // try {
  //   await proxy?.$modal.confirm('确认要"' + text + '""' + row.companyName + '"租户吗？');
  //   await changeTenantStatus(row.id, row.tenantId, row.status);
  //   proxy?.$modal.msgSuccess(text + '成功');
  // } catch {
  //   row.status = row.status === '0' ? '1' : '0';
  // }
};

// 取消按钮
const cancel = () => {
  reset();
  dialog.visible = false;
};

// 表单重置
const reset = () => {
  form.value = { ...initFormData };
  tenantFormRef.value?.resetFields();
};

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

const handleSyncPersonInfo = async (row: PersonInfoVO) => {
  const res = await addPersonInfoData(form.value);
  const id = res.rows;
  proxy?.$modal.msgSuccess('操作成功');
  dialog.visible = false;
  // await getList();
  sendDataToParent(id);
};

const getPositionLabel = (positionValue) => {
  return positionMap[positionValue] || '未知职位';
};
const props = defineProps({
  formData: {
    type: Object as () => AppointmentTableVO,
    required: false
  },
  applyData: {
    type: Object,
    required: false
  }
});

onMounted(() => {
  console.log('rttt' + props.applyData.personInfo);
  form.value = props.applyData.personInfo;
  console.log(form.value);
  // getList();
  loading.value = false;
});
const emits = defineEmits(['sendData']);

// 触发自定义事件并传递数据
const sendDataToParent = (id: number) => {
  const data = {
    index: 1,
    id: id
  };
  console.log('发送子组件的数据:', data);
  emits('sendData', data);
};

const convertVOToForm = (vo: PersonInfoVO) => {
  // 基础字段浅拷贝
  form.value = {
    ...vo,
    // 处理特殊字段（日期字段保持原样）
    birthDate: vo.birthDate,
    startDate: vo.startDate,
    // 深拷贝扩展字段
    extJson: vo.extJson ? JSON.parse(JSON.stringify(vo.extJson)) : vo.extJson
  };

  // 处理 boolean 类型字段（确保类型安全）
  form.value.hasTeachingTitle = Boolean(vo.hasTeachingTitle);
  form.value.hasTeacherCertificate = Boolean(vo.hasTeacherCertificate);
  form.value.hasTrainingCertificate = Boolean(vo.hasTrainingCertificate);
};
</script>

<style scoped></style>
