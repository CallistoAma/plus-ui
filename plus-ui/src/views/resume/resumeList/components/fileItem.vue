<template>
  <div class="file-box">
    <el-button v-if="ossId" style="margin-left: 12px" type="primary" icon="View" link size="small" @click="handleFilePreview(ossId)"
      >文件预览</el-button
    >
    <el-button v-show="showUpload" type="primary" icon="UploadFilled" link size="small" @click.stop="handleOpenUpload(listName, list, index)"
      >上传证明文件</el-button
    >
  </div>
</template>
<script setup lang="ts">
const props = defineProps({
  ossId: String,
  listName: String,
  list: Array,
  index: Number,
  showUpload: {
    type: Boolean,
    defualt: true
  }
});
const emits = defineEmits(['on-open', 'on-view']);
const handleFilePreview = (ossId) => {
  emits('on-view', props.ossId);
};
const handleOpenUpload = () => {
  emits('on-open', props.listName, props.list, props.index);
};
</script>
<style lang="scss" scoped>
.file-box {
  display: flex;
  flex-wrap: wrap;
  margin-bottom: 18px;
}
</style>
