<template></template>
<script setup lang="ts">
import { ref, watch } from 'vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const props = defineProps<{ url: string | null; applyId?: number; type?: number; id?: number }>();

// 定义文件预览方法
const previewFile = (params?: { url?: string | null; applyId?: number; type?: number; id?: number; status: number; role: string }) => {
  const fileUrl = import.meta.env.VITE_APP_FILE_ONLINE;
  const base64EncodedUrl = btoa(params?.url || props.url); // 优先使用传入的 url
  const applyId = params?.applyId || props.applyId; // 优先使用传入的 applyId
  const type = params?.type || props.type; // 优先使用传入的 type
  const id = params?.id || props.id; // 优先使用传入的 id
  const status = params?.status || props.status; // 优先使用传入的 status
  const role = params?.role || props.role; // 优先使用传入的 role
  
  if (type == 1) {
    proxy.$router.push({
      path: `/project/academicReview/file`,
      query: { url: fileUrl + encodeURIComponent(base64EncodedUrl) }
    });
  } else if (type == 2) {
    proxy.$router.push({
      path: `/project/academicReview/academicVerdict`,
      query: {
        url: fileUrl + encodeURIComponent(base64EncodedUrl),
        type,
        applyId,
        id,
        status,
        role
      }
    });
  } else {
    proxy.$router.push({
      path: `/project/academicReview/academicVerdict`,
      query: {
        url: fileUrl + encodeURIComponent(base64EncodedUrl),
        type,
        applyId,
        id,
        status,
        role
      }
    });
  }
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
watch(
  () => props.applyId,
  (newApplyId) => {
    if (newApplyId) {
      previewFile(); // 可根据新值处理预览逻辑
    }
  }
);

// 暴露方法给父组件
defineExpose({
  preview: previewFile
});
</script>
