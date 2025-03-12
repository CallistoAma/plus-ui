<template>
</template>
<script setup lang="ts">
import { ref, watch } from 'vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const props = defineProps<{
  url: string | null;
  applyId: number;
  id: number;
  projectStatus: number;
}>();

// 定义文件预览方法
const previewFile = () => {
  const fileUrl = import.meta.env.VITE_APP_FILE_ONLINE;
  const base64EncodedUrl = btoa(props.url);
  // window.open(fileUrl + encodeURIComponent(base64EncodedUrl));
  proxy.$router.push({
    path: `/project/academicReview/filePreview`,
    query: {
      url: fileUrl + encodeURIComponent(base64EncodedUrl),
      id: props.id,
      applyId: props.applyId,
      projectStatus: props.projectStatus
    }
  });
};

// 监听 url 的变化并调用 previewFile
watch(
  () => props.url,
  (newUrl) => {
    if (newUrl) {
      previewFile();
    }
  }
);

// 暴露方法给父组件
defineExpose({
  preview: previewFile
});
</script>
