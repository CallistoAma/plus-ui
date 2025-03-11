<template>
    <div class="border">
        <MonacoEditor language="sql" theme="vs-light" :value="sqlCode"  :options="{
            fontSize: 14, minimap: { enabled: false }, lineHeight: 18, scrollBeyondLastLine: false, wordWrap: 'on'}" @editorMounted="onEditorMounted" />
    </div>
</template>

<script setup>
import { ref, defineEmits, defineProps } from 'vue';
import MonacoEditor from '@guolao/vue-monaco-editor';


// Define emits
const emit = defineEmits(['update-content']);

// Define props
const props = defineProps({
    data: String,
});

// Reactive value for editor content
const sqlCode = ref(props.data || '');

// Watch for changes in the data prop
watch(
    () => props.data,
    (newVal) => {
        sqlCode.value = newVal;
    },
    { immediate: true }
);

// 编辑器挂载完成时的回调函数
const onEditorMounted = (editor) => {
  // 监听内容变化事件
  editor.onDidChangeModelContent(() => {
    console.log(editor.getValue())
    sqlCode.value = editor.getValue(); // 更新编辑器内容到 sqlCode
    emit('update-content', sqlCode.value); // 触发事件并发送新内容给父组件
  });
};
</script>

<style scoped>
.border {
    border: 1px solid #e1e4e8;
    /* 边框颜色 */
    border-radius: 4px;
    /* 圆角 */
    width: 680px;
    /* 设置具体宽度 */
    height: 200px;
    /* 设置具体高度 */
    background-color: #ffffff;
    /* 白色背景 */
    padding: 5px;
    /* 内边距，增加内容间距 */
}

/* 调整字体和颜色 */
.monaco-editor .view-lines {
    font-family: 'Courier New', monospace;
    /* 设置等宽字体 */
    color: #333333;
    /* 设置字体颜色为深灰色 */
}
</style>