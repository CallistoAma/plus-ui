<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave"> </transition>

    <div v-if="true" shadow="hover" class="tab-content2">
      <div class="tab-nav2">
        <button :class="{ active: activeTab === 'personInfo' }" @click="activeTab = 'personInfo'">课堂教学</button>
        <button :class="{ active: activeTab === 'tab1' }" @click="activeTab = 'tab1'">课堂外教学</button>
        <button :class="{ active: activeTab === 'tab2' }" @click="activeTab = 'tab2'">其他教学工作</button>
      </div>
      <div class="container">
        <div class="component-wrapper">
          <keep-alive>
            <component :is="getComponent(activeTab)" :apply-data="applyData" @send-data="handleReceivedData" />
          </keep-alive>
        </div>
      </div>
      <el-row style="display: flex; justify-content: flex-end">
        <!--      <el-button type="primary" @click="handleSyncTeachInfo">保存</el-button>-->
      </el-row>
    </div>
  </div>
</template>

<script setup name="AppointRequest" lang="ts">
import { ref } from 'vue';
import { addTeachInfoData, listTeachInfo } from '@/api/appointmentRequest/teachInfo';
import { TeachInfoVO, TeachInfoQuery, TeachInfoForm } from '@/api/appointmentRequest/teachInfo/types';
import router from '@/router';
import { listTenant } from '@/api/system/tenant';
const personalInfoFormRef = ref(null);

const rulestetst = ref({
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }]
  // 可以根据需要添加更多验证规则
});

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const appointmentList = ref<TeachInfoVO[]>([]);
const packageList = ref<TeachInfoVO[]>([]);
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

const initFormData: TeachInfoForm = {
  id: undefined,
  userid: undefined,
  positionid: undefined,
  info1: undefined,
  info2: undefined,
  info3: undefined,
  status: undefined,
  extJson: undefined,
  standby1: undefined,
  standby2: undefined
};

const data = reactive<PageData<TeachInfoForm, TeachInfoQuery>>({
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

const handleSyncTeachInfo = async (row: TeachInfoVO) => {
  const res = await addTeachInfoData(form.value).finally(() => (buttonLoading.value = false));
  const id = res.data;
  proxy?.$modal.msgSuccess('操作成功');
  dialog.visible = false;
  // await getList();
  sendDataToParent(id);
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
  // getList();
};

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

// 多选框选中数据
const handleSelectionChange = (selection: TeachInfoVO[]) => {
  ids.value = selection.map((item) => item.positionId);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const props = defineProps({
  achievementData: {
    type: Number,
    required: true
  },
  applyData: {
    type: Object,
    required: false
  }
});
onMounted(() => {
  form.value.positionid = props.achievementData;
  console.log('test' + form.value.positionid);
});
// 处理接收到的数据
const handleReceivedData = (data) => {
  if (data.index === 1) {
    form.value.info1 = JSON.stringify(data.ids);
  } else if (data.index === 2) {
    form.value.info2 = JSON.stringify(data.ids);
  } else if (data.index === 3) {
    form.value.info3 = JSON.stringify(data.ids);
  }
};

import tch1 from './teaching/tch1.vue';
import tch2 from './teaching/tch2.vue';
import tch3 from './teaching/tch3.vue';
import { TeachInfoVO } from '@/api/appointmentRequest/teachInfo/types';

// 定义当前激活的标签页
const activeTab = ref('personInfo');

// 根据激活的标签页返回对应的组件
const getComponent = (tab) => {
  switch (tab) {
    case 'personInfo':
      return tch1;
    case 'tab1':
      return tch2;
    case 'tab2':
      return tch3;
    default:
      return tch1;
  }
};

const emits = defineEmits(['sendData']);

// 触发自定义事件并传递数据
const sendDataToParent = (id: number) => {
  const data = {
    index: 3,
    id: id
  };
  console.log('发送子组件的数据:', data);
  emits('sendData', data);
};
</script>

<style scoped>
.tab-nav2 {
  padding: 10px 8px 0px;
}
.tab-nav2 button {
  padding: 10px 30px;
  gap: 8px;
  border: none;
  background-color: #f0f0f0;
  cursor: pointer;
}

.tab-nav2 button.active {
  background-color: #007bff;
  color: white;
}

.tab-content2 {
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
