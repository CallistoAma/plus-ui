<template>
  <!-- 添加或修改OSS对象存储对话框 -->
  <el-dialog v-model="dialog.visible" :title="dialog?.title" width="500px" append-to-body>
    <el-form ref="fileFormRef" :model="form" :rules="ossRules" label-width="80px">
      <el-form-item>
        <template #label>
          <div>
            附件
            <el-tooltip content="注：若有多个文件，请上传压缩包" placement="top-end">
              <el-icon><WarningFilled /></el-icon>
            </el-tooltip>
          </div>
        </template>
        <fileUpload
          v-model="form.ossId"
          :limit="1"
          :file-type="['png', 'jpg', 'jpeg', 'doc', 'xls', 'ppt', 'txt', 'pdf', 'xlsx', 'docx', 'zip']"
          :file-size="5"
          @update:data="handleUpdateData"
        />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button :loading="buttonLoading" type="primary" @click="ossSubmitForm">确 定</el-button>
        <el-button @click="ossCancel">取 消</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script setup lang="ts">
// 证明文件上传
import { ref, reactive } from 'vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const fileFormRef = ref<ElFormInstance>();
const buttonLoading = ref(false);
// eslint-disable-next-line vue/require-prop-types
const props = defineProps(['dialog', 'form']);
const { form, dialog } = toRefs(props);
console.log('form-->', form, dialog);
const emits = defineEmits(['on-submit', 'on-close']);
const ossRules = ref({
  ossId: [{ required: true, message: '文件不能为空', trigger: 'blur' }]
});
const initForm = {
  ossId: undefined
};

watch(
  () => dialog.value.visible,
  (newValue) => {
    console.log('监听弹框显隐藏：', newValue, form.value);
    if (!newValue) {
      reset();
    }
  }
);
const reset = () => {
  form.value = { ...initForm };
  fileFormRef.value?.resetFields();
};
const ossSubmitForm = async () => {
  const res = await fileFormRef.value?.validate();
  if (!res) {
    proxy?.$modal.msgError('请上传文件！');
    return;
  }
  console.log('ossSubmitForm->validate', props.form);
  //form.value.ossId = '1871894715608596481';
  emits('on-submit', props.form);
};
const ossCancel = () => {
  // dialog.value.visible = false;
  emits('on-close');
};
const handleUpdateData = () => {};

/**
 * 对外暴露子组件方法
 */
defineExpose({ reset });
</script>
