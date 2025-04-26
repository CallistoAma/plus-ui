<template>
  <div class="p-2">
    <div class="tab" style="padding: 20px 20px; flex: 1">
      <el-form ref="commitmentFormRef" :model="form" :rules="rules" label-width="220px">
        <el-form-item label="申请人" prop="applicant" label-position="top" class="labelTab">
          <el-input v-model="form.applicant" placeholder="请输入申请人姓名" :disabled="isDisabled" />
        </el-form-item>
        <el-form-item label="应聘职称" prop="appliedTitle" label-position="top" class="labelTab">
          <el-input v-model="form.appliedTitle" placeholder="请输入应聘职称" :disabled="isDisabled" />
        </el-form-item>
        <el-form-item label="应聘学科" prop="appliedSubject" label-position="top" class="labelTab">
          <el-input v-model="form.appliedSubject" placeholder="请输入应聘学科" :disabled="isDisabled" />
        </el-form-item>
        <el-form-item label="如无法符合应聘职称的要求，能否接受职称低聘" prop="canAcceptLowerTitle" label-position="top" class="labelTab">
          <el-radio-group v-model="form.canAcceptLowerTitle" :disabled="isDisabled">
            <el-radio :label="true">能</el-radio>
            <el-radio :label="false">不能</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="申请人承诺" label-position="top" class="labelTab">
          <p>
            本人热爱教育事业，遵守中华人民共和国宪法和各项法律法规，恪守职业道德，严守社会公德，无不良品行和违法违纪记录。保证以上附表一至附表四填写的所有信息和提交的材料真实、准确、有效、完整；承诺遵守学术规范，不存在抄袭剽窃、篡改侵吞他人学术成果等违反道德和学术规范情形；不以任何方式影响评审的客观性、公正性，认同学校评审程序，尊重学校评审结果。如与以上承诺不符，愿意承担相应的一切后果。同时，本人承诺在聘期内认真履行岗位职责，完成聘期目标及工作任务。
          </p>
        </el-form-item>
        <el-form-item label="申请人签字" prop="applicantSignature" label-position="top" class="labelTab">
          <el-input v-model="form.applicantSignature" placeholder="请输入申请人签字" :disabled="isDisabled" />
        </el-form-item>
        <el-form-item label="申请时间" prop="applicationDate" label-position="top" class="labelTab">
          <el-date-picker v-model="form.applicationDate" type="date" placeholder="请选择申请时间" :disabled="isDisabled" />
        </el-form-item>
      </el-form>
    </div>
  </div>
  <el-row style="display: flex; justify-content: flex-end; padding: 10px 10px">
    <!--    <el-button type="primary" @click="handleSyncPromise">保存</el-button>-->
  </el-row>
</template>

<script setup name="AppointRequest" lang="ts">
import { ref } from 'vue';
import { addPromiseData, listPromise } from '@/api/appointmentRequest/promise';
import moment from 'moment';
import { PromiseVO, PromiseQuery, PromiseForm } from '@/api/appointmentRequest/promise/types';
import { AppointmentTableVO } from "@/api/appointmentRequest/types";
const personalInfoFormRef = ref(null);
const isDisabled = ref(true); // 设置为 true 表示表单不可更改

const rulestetst = ref({
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }]
  // 可以根据需要添加更多验证规则
});

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const appointmentList = ref<PromiseVO[]>([]);
const packageList = ref<PromiseVO[]>([]);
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

const initFormData: PromiseForm = {
  id: undefined,
  userid: undefined,
  positionid: undefined,
  applicant: undefined,
  appliedTitle: undefined,
  appliedSubject: undefined,
  canAcceptLowerTitle: undefined,
  applicantSignature: undefined,
  applicationDate: undefined,
  status: undefined,
  extJson: undefined,
  standby1: undefined,
  standby2: undefined
};

const data = reactive<PageData<PromiseForm, PromiseQuery>>({
  form: { ...initFormData },
  rules: {
    applicant: [{ required: true, message: '申请人姓名不能为空', trigger: 'blur' }],
    appliedTitle: [{ required: true, message: '应聘职称不能为空', trigger: 'blur' }],
    appliedSubject: [{ required: true, message: '应聘学科不能为空', trigger: 'blur' }],
    canAcceptLowerTitle: [
      { required: true, message: '请选择是否接受低聘', trigger: 'change' } // 单选框建议用 change 触发
    ],
    applicantSignature: [{ required: true, message: '申请人签字不能为空', trigger: 'blur' }],
    applicationDate: [
      { required: true, message: '请选择申请时间', trigger: 'change' } // 日期选择器建议用 change 触发
    ]
  }
});

const { form, rules } = toRefs(data);

// 表单重置
const reset = () => {
  form.value = { ...initFormData };
  tenantFormRef.value?.resetFields();
};

const handleSyncPromise = async (row: PromiseVO) => {
  const res = addPromiseData(form.value).finally(() => (buttonLoading.value = false));
  const id = res.data;
  proxy?.$modal.msgSuccess('操作成功');
  dialog.visible = false;
  await getList();
  sendDataToParent(id);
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
  console.log('rttt', props.applyData.promise);
  form.value = props.applyData.promise;
  // getList();
});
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
</script>

<style scoped>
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
  font-size: 16px;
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
</style>
