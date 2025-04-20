<template>
  <div class="p-2">
    <div v-loading="loading" class="no-border-card" style="padding: 20px 20px; flex: 1">
      <el-form ref="personalInfoFormRef" :model="form" :rules="rules" label-width="130" style="padding: 20px 50px">
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1300px">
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
            <el-form-item label="国籍/地区" prop="region">
              <RegionPicker v-model="form.nationality" required placeholder="请选择省/市/区" size="default" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1300px">
          <el-col :span="8">
            <el-form-item label="出生日期" prop="birthDate">
              <el-date-picker v-model="form.birthDate" type="date" placeholder="请选择出生日期" />
            </el-form-item>
          </el-col>

          <!--          <el-col :span="8">-->
          <!--            <el-form-item label="籍贯" prop="nativePlace">-->
          <!--              <el-input v-model="form.nativePlace" placeholder="请输入籍贯" />-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <el-col :span="8">
            <el-form-item label="籍贯" prop="nativePlace">
              <RegionPicker
                v-model="form.nativePlace"
                required
                placeholder="请选择省/市/区"
                size="default"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="身份证号/护照号" prop="idNumber">
              <el-input v-model="form.idNumber" placeholder="请输入身份证号/护照号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1300px">
          <el-col :span="8">
            <el-form-item label="民族" prop="ethnicity">
              <el-select v-model="form.ethnicity" placeholder="请输入民族">
                <el-option v-for="option in nationalityOptions" :key="option" :label="option" :value="option" />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="政治面貌" prop="politicalStatus">
              <el-select v-model="form.politicalStatus" placeholder="请输入政治面貌">
                <el-option label="党员" value="党员"/>
                <el-option label="共青团员" value="共青团员"/>
                <el-option label="群众" value="群众"/>
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="毕业院校" prop="graduatedSchool">
              <el-input v-model="form.graduatedSchool" placeholder="请输入毕业院校" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1300px">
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
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1300px">
          <el-col :span="8">
            <el-form-item label="联系电话" prop="contactPhone">
              <el-input v-model="form.contactPhone" placeholder="请输入联系电话" />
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
        <el-row :gutter="100" style="margin-bottom: 20px; width: 1300px">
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
      <el-row style="display: flex; justify-content: flex-end">
        <el-button type="primary" @click="handleSyncPersonInfo">保存</el-button>
      </el-row>
    </div>
  </div>
</template>

<script setup name="AppointRequest" lang="ts">
import { ref } from 'vue';
import { addPersonInfoData, listPersonInfo } from '@/api/appointmentRequest/personInfo';
import { PersonInfoVO, PersonInfoQuery, PersonInfoForm } from '@/api/appointmentRequest/personInfo/types';
import router from '@/router';
import { listTenant } from '@/api/system/tenant';
import RegionPicker from "@/components/RegionPicker/RegionPicker.vue";
const personalInfoFormRef = ref(null);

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
const nationalityOptions = [
  "汉族", "蒙古族", "回族", "藏族", "维吾尔族", "苗族", "彝族", "壮族", "布依族", "朝鲜族",
  "满族", "侗族", "瑶族", "白族", "土家族", "哈尼族", "哈萨克族", "傣族", "黎族", "傈僳族",
  "佤族", "畲族", "高山族", "拉祜族", "水族", "东乡族", "纳西族", "景颇族", "柯尔克孜族", "土族",
  "达斡尔族", "仫佬族", "羌族", "布朗族", "撒拉族", "毛南族", "仡佬族", "锡伯族", "阿昌族", "普米族",
  "塔吉克族", "怒族", "乌孜别克族", "俄罗斯族", "鄂温克族", "德昂族", "保安族", "裕固族", "京族", "塔塔尔族",
  "独龙族", "鄂伦春族", "赫哲族", "门巴族", "珞巴族", "基诺族"
];
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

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
  standby1: undefined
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
  const res = await listPersonInfo(queryParams.value);
  appointmentList.value = res.rows;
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

// 多选框选中数据
const handleSelectionChange = (selection: PersonInfoVO[]) => {
  ids.value = selection.map((item) => item.positionId);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加岗位';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: PersonInfoVO) => {
  reset();
  const _id = row?.positionId || ids.value[0];
  const res = await getPersonInfo(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改岗位信息';
};

/** 提交按钮 */
const submitForm = () => {
  tenantFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.positionId) {
        await updatePersonInfo(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addPersonInfo(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: PersonInfoVO) => {
  const _ids = row?.positionId || ids.value;
  await proxy?.$modal.confirm('是否确认删除岗位id为"' + _ids + '"的数据项？');
  loading.value = true;
  await delPersonInfo(_ids).finally(() => (loading.value = false));
  await getList();
  proxy?.$modal.msgSuccess('删除成功');
};

/** 同步租户套餐按钮操作 */
const handleSyncTenantPackage = async (row: PersonInfoVO) => {
  try {
    await proxy?.$modal.confirm('是否确认同步租户套餐租户编号为"' + row.positionId + '"的数据项？');
    loading.value = true;
    // await syncTenantPackage(row.positionIdId, row.packageId);
    await getList();
    proxy?.$modal.msgSuccess('同步成功');
  } catch {
    return;
  } finally {
    loading.value = false;
  }
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'system/tenant/export',
    {
      ...queryParams.value
    },
    `tenant_${new Date().getTime()}.xlsx`
  );
};
const handleSyncPersonInfo = async (row: PersonInfoVO) => {
  const res = await addPersonInfoData(form.value);
  const id = res.data;
  proxy?.$modal.msgSuccess('操作成功');
  dialog.visible = false;
  // await getList();
  sendDataToParent(id);
};

const getPositionLabel = (positionValue) => {
  return positionMap[positionValue] || '未知职位';
};
onMounted(() => {
  getList();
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
</script>

<style scoped>
.no-border-card {
  border: none !important;
}

::v-deep(.el-form-item__label) {
  font-weight: bold;
  font-size: 16px;
}

::v-deep(.el-text) {
  font-size: 15px;
}
</style>
