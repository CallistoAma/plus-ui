<template>
  <div class="p-2">
    <div class="tab" style="padding: 20px 20px; flex: 1">
      <el-form ref="selfEvaluationFormRef" :model="form" :rules="rules" label-width="200px">
        <el-form-item label="个人思想政治表现、立德树人情况" label-position="top" class="labelTab">
          <el-input v-model="form.politicalAndEducation" type="textarea" placeholder="请输入个人思想政治表现、立德树人情况" :rows="4" :disabled="isDisabled" />
        </el-form-item>
        <!--    自我评价-->
        <el-form-item label="学术专长及能力评价" label-position="top" class="labelTab">
          <el-input v-model="form.academicExpertise" type="textarea" placeholder="请输入学术专长及能力评价" :rows="4" :disabled="isDisabled" />
        </el-form-item>
        <el-form-item label="教学科研工作计划" label-position="top" class="labelTab">
          <el-input v-model="form.researchPlan" type="textarea" placeholder="请输入教学科研工作计划" :rows="4" :disabled="isDisabled" />
        </el-form-item>
        <el-form-item label="预期目标" label-position="top" class="labelTab">
          <el-input v-model="form.expectedGoals" type="textarea" placeholder="请输入预期目标" :rows="4" :disabled="isDisabled" />
        </el-form-item>
      </el-form>
      <el-row style="display: flex; justify-content: flex-end">
        <!--    <el-button type="primary" @click="handleSyncSelfAppraise">保存</el-button>-->
      </el-row>
    </div>
  </div>
</template>

<script setup name="selfAppraise" lang="ts">
import { ref } from 'vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
import { addSelfAppraiseData, listSelfAppraise } from '@/api/appointmentRequest/selfAppraise';
import { SelfAppraiseVO, SelfAppraiseQuery, SelfAppraiseForm } from '@/api/appointmentRequest/selfAppraise/types';
import router from '@/router';

const appointmentList = ref<SelfAppraiseVO[]>([]);
const packageList = ref<SelfAppraiseVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const isDisabled = ref(true); // 设置为 true 表示表单不可更改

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

const initFormData: SelfAppraiseForm = {
  id: undefined,
  userid: undefined,
  positionid: undefined,
  politicalAndEducation: undefined,
  academicExpertise: undefined,
  researchPlan: undefined,
  expectedGoals: undefined,
  status: undefined,
  extJson: undefined,
  standby1: undefined
};

const data = reactive<PageData<SelfAppraiseForm, SelfAppraiseQuery>>({
  form: { ...initFormData },
  rules: {
    politicalAndEducation: [{ required: true, message: '个人思想政治表现内容不能为空', trigger: 'blur' }],
    academicExpertise: [{ required: true, message: '学术专长及能力评价不能为空', trigger: 'blur' }],
    researchPlan: [{ required: true, message: '教学科研工作计划不能为空', trigger: 'blur' }],
    expectedGoals: [{ required: true, message: '预期目标不能为空', trigger: 'blur' }]
  }
});

const { form, rules } = toRefs(data);

// 表单重置
const reset = () => {
  form.value = { ...initFormData };
  tenantFormRef.value?.resetFields();
};

const handleSyncSelfAppraise = async (row: SelfAppraiseVO) => {
  const res = await addSelfAppraiseData(form.value);
  const id = res.data;
  proxy?.$modal.msgSuccess('操作成功');
  dialog.visible = false;
  // await getList();
  sendDataToParent(id);
};

const emits = defineEmits(['sendData']);

// 触发自定义事件并传递数据
const sendDataToParent = (id: number) => {
  const data = {
    index: 5,
    id: id
  };
  console.log('发送子组件的数据:', data);
  emits('sendData', data);
};
onMounted(() => {
  form.value = props.applyData.selfAppraise;
  // getList();
});
</script>

<style scoped>
.labelTab ::v-deep(.el-form-item__label) {
  border-left: 8px solid rgb(20 100 240 / 70%);
  padding-left: 8px;
}

.labelTab {
  margin-bottom: 40px;
}

.el-form-item__content p {
  margin: 0;
}
.button-container {
  display: flex;
  justify-content: left; /* 让按钮靠右 */
  width: 100%;
}
.tab ::v-deep(.el-form-item__label) {
  font-size: 20px;
  font-weight: bolder;
  color: #333;
}

.tab ::v-deep(.el-input) {
  font-size: 20px;
  font-weight: bolder;
  color: #333;
}

::v-deep(.el-input__inner) {
  font-size: 14px;
}

.tab {
  width: 100%;
  padding: 20px;
}
</style>
