<template>
  <div class="editor" ref="editorContainer"></div>
</template>

<script setup>
import { ref, watch, onMounted, defineProps, onBeforeUnmount } from 'vue';
import JSONEditor from 'jsoneditor';
import 'jsoneditor/dist/jsoneditor.css';

// Props
const props = defineProps({
  json: {
    type: [Object, String],
    default: () => ({}),
  },
});

// 响应式数据
const hasJsonFlag = ref(true);
const value = ref(props.json);

// JSONEditor 实例
let editorInstance = null;
const editorContainer = ref(null);

// 初始化 JSONEditor
onMounted(() => {
  editorInstance = new JSONEditor(editorContainer.value, {
    mode: 'code',
    onChange: () => {
      try {
        const json = editorInstance.get();
        value.value = json;
        hasJsonFlag.value = true;
        emit('on-input', json); // 触发事件
      } catch (error) {
        hasJsonFlag.value = false; // 捕获错误
      }
    },
  });

  // 设置初始值
  editorInstance.set(value.value);
});

// 在组件销毁时清除实例
onBeforeUnmount(() => {
  if (editorInstance) {
    editorInstance.destroy();
  }
});

// 监听 props.json 的变化
watch(
  () => props.json,
  (newJson) => {
    value.value = newJson;
    if (editorInstance) {
      editorInstance.update(newJson);
    }
  },
  { immediate: true }
);

// 方法 - 处理 JSON 保存
const onJsonSave = (jsonValue) => {
  value.value = jsonValue;
  hasJsonFlag.value = true;
  emit('on-input', jsonValue);
};

const onError = () => {
  hasJsonFlag.value = false;
};
</script>

<style scoped>
.editor {
  border: 1px solid #ddd;
  border-radius: 4px;
  width:680px;
  height:500px;
}
</style>
