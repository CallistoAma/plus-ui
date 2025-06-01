<template>
  <div class="p-2">
    <div v-if="true" shadow="hover">
      <div class="tab-nav">
        <button :class="{ active: activeTab === 'personInfo' }" @click="activeTab = 'personInfo'">论文成果</button>
        <button :class="{ active: activeTab === 'tab1' }" @click="activeTab = 'tab1'">指南成果</button>
        <button :class="{ active: activeTab === 'tab2' }" @click="activeTab = 'tab2'">著作成果</button>
        <button :class="{ active: activeTab === 'tab3' }" @click="activeTab = 'tab3'">获奖成果</button>
        <button :class="{ active: activeTab === 'promise' }" @click="activeTab = 'promise'">指南成果</button>
        <button :class="{ active: activeTab === 'ach6' }" @click="activeTab = 'ach6'">标准成果</button>
      </div>
      <div class="container">
        <div class="component-wrapper">
          <keep-alive>
            <component :is="getComponent(activeTab)" :apply-data="applyData" @send-data="handleReceivedData" />
          </keep-alive>
        </div>
      </div>
    </div>
    <!-- 添加或修改岗位对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="tenantFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="单位名称" prop="unitName">
          <el-input v-model="form.unitName" placeholder="请输入单位名称" />
        </el-form-item>
        <el-form-item label="职位类别" prop="jobCategory">
          <el-input v-model="form.jobCategory" placeholder="请输入职位类别" />
        </el-form-item>
        <el-form-item label="职位名称" prop="jobName">
          <el-input v-model="form.jobName" placeholder="请输入职位类别" />
        </el-form-item>
        <el-form-item label="职位类型" prop="positionName">
          <el-select v-model="queryParams.positionName" filterable clearable placeholder="请选择/输入数据源名称">
            <el-option key="" label="全部" value="" />
            <el-option v-for="(label, value) in positionMap" :key="value" :label="label" :value="value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="人才计划" prop="talentProgram">
          <el-input v-model="form.talentProgram" placeholder="请输入人才计划" />
        </el-form-item>
        <el-form-item label="设岗学科" prop="discipline">
          <el-input v-model="form.discipline" placeholder="请输入设岗学科" />
        </el-form-item>
        <el-form-item label="岗位要求" prop="jobRequirements">
          <el-input v-model="form.jobRequirements" placeholder="岗位要求" />
        </el-form-item>
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="请输入联系人" />
        </el-form-item>
        <el-form-item label="联系电话" prop="contactInfo">
          <el-input v-model="form.contactInfo" placeholder="请输入联系电话" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
  <el-row style="display: flex; justify-content: flex-end">
    <!--    <el-button type="primary" @click="handleSyncAchievementInfo">保存</el-button>-->
  </el-row>
</template>

<script setup name="AppointRequest" lang="ts">
import personInfo from './achievement/ach1.vue';
import Tab1 from './achievement/ach2.vue';
import Tab2 from './achievement/ach3.vue';
import Tab3 from './achievement/ach4.vue';
import promise from './achievement/ach5.vue';
import ach6 from './achievement/ach6.vue';

// 定义当前激活的标签页
const activeTab = ref('psersonInfo');

// 根据激活的标签页返回对应的组件
const getComponent = (tab) => {
  switch (tab) {
    case 'personInfo':
      return personInfo;
    case 'tab1':
      return Tab1;
    case 'tab2':
      return Tab2;
    case 'tab3':
      return Tab3;
    case 'promise':
      return promise;
    case 'ach6':
      return ach6;
    default:
      return personInfo;
  }
};
import { ref } from 'vue';
import { addAchievementInfoData, listAchievementInfo } from '@/api/appointmentRequest/achievementInfo';
import { AchievementInfoVO, AchievementInfoQuery, AchievementInfoForm } from '@/api/appointmentRequest/achievementInfo/types';
import router from '@/router';
import { listTenant } from '@/api/system/tenant';
import { AppointmentTableVO } from '@/api/appointmentRequest/types';
const personalInfoFormRef = ref(null);

const rulestetst = ref({
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }]
  // 可以根据需要添加更多验证规则
});

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const appointmentList = ref<AchievementInfoVO[]>([]);
const packageList = ref<AchievementInfoVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const tenantFormRef = ref<ElFormInstance>();

const props = defineProps({
  applyData: {
    type: Object,
    required: false
  }
});

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: AchievementInfoForm = {
  id: undefined,
  userid: undefined,
  positionid: undefined,
  award_achievements: undefined,
  project_topics: undefined,
  papers_works: undefined,
  platform_construction: undefined,
  intellectual_property: undefined,
  society_positions: undefined,
  important_scientific_achievements: undefined,
  other_info: undefined,
  status: undefined,
  extJson: undefined,
  standby1: undefined,
  standby2: undefined
};
// 定义本地数据源映射
const positionMap = {
  1: '教授',
  2: '副教授'
};
const data = reactive<PageData<AchievementInfoForm, AchievementInfoQuery>>({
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
  const res = await listAchievementInfo(queryParams.value);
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
const handleStatusChange = async (row: AchievementInfoVO) => {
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
const handleSelectionChange = (selection: AchievementInfoVO[]) => {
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
const handleUpdate = async (row?: AchievementInfoVO) => {
  reset();
  const _id = row?.positionId || ids.value[0];
  const res = await getAchievementInfo(_id);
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
        await updateAchievementInfo(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addAchievementInfo(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: AchievementInfoVO) => {
  const _ids = row?.positionId || ids.value;
  await proxy?.$modal.confirm('是否确认删除岗位id为"' + _ids + '"的数据项？');
  loading.value = true;
  await delAchievementInfo(_ids).finally(() => (loading.value = false));
  await getList();
  proxy?.$modal.msgSuccess('删除成功');
};

/** 同步租户套餐按钮操作 */
const handleSyncTenantPackage = async (row: AchievementInfoVO) => {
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

const handleSyncAchievementInfo = async (row: AchievementInfoVO) => {
  const res = await addAchievementInfoData(form.value).finally(() => (buttonLoading.value = false));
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
  // getList();
  console.log('tab1' + props.applyData.awardPoList);
});

const handleReceivedData = (data) => {
  console.log('接收到子组件的数据:', data);
  if (data.index === 1) {
    form.value.award_achievements = JSON.stringify(data.ids);
  } else if (data.index === 2) {
    form.value.award_achievements = JSON.stringify(data.ids);
  } else if (data.index === 3) {
    form.value.award_achievements = JSON.stringify(data.ids);
  } else if (data.index === 4) {
    console.log('123213据:', data);
    form.value.award_achievements = JSON.stringify(data.ids);
  } else if (data.index === 5) {
    form.value.award_achievements = JSON.stringify(data.ids);
  }
};

const emits = defineEmits(['sendData']);

// 触发自定义事件并传递数据
const sendDataToParent = (id: number) => {
  const data = {
    index: 2,
    id: id
  };
  console.log('发送子组件的数据:', data);
  emits('sendData', data);
};
</script>
<style scoped>
.tab-nav {
  padding: 10px 8px 0px;
}

.tab-nav button {
  padding: 10px 30px;
  gap: 8px;
  border: none;
  background-color: #f0f0f0;
  cursor: pointer;
}

.tab-nav button.active {
  background-color: #007bff;
  color: white;
}

.container {
  display: flex;
  flex-direction: column; /* 竖直排列 */
  gap: 20px; /* 组件之间的间距 */
  align-items: center; /* 居中对齐 */
}

.component-wrapper {
  width: 100%;
}
</style>
