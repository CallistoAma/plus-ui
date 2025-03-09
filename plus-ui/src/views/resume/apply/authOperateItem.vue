<template>
  <div class="btn-box">
    <el-tooltip class="box-item" effect="dark" content="通过" placement="top-end">
      <el-button type="success" icon="Check" size="small" circle @click="handleClick(data, 2)"> </el-button>
    </el-tooltip>
    <el-tooltip class="box-item" effect="dark" content="不通过" placement="top-end">
      <el-button type="danger" icon="Close" size="small" circle @click="handleClick(data, 3)"></el-button>
    </el-tooltip>
    <!-- 上一次认证失败原因 -->
    <template v-if="data.lastReason">
      <el-tooltip class="box-item" effect="dark" :content="'上次认证失败原因: ' + data.lastReason" placement="top-end">
        <el-icon style="position: absolute; top: 0; right: 10px"><QuestionFilled /></el-icon>
      </el-tooltip>
    </template>
  </div>
</template>
<script setup name="AuthOperateItem" lang="ts">
const props = defineProps(['data']);
const data = toRef(props, 'data');
const emits = defineEmits(['on-click']);
const handleClick = (data, status) => {
  emits('on-click', data, status);
};
</script>
<style scoped>
.btn-box:v-deep(.el-button) {
  width: 20px;
  height: 20px;
}

.btn-box:v-deep(.el-button--small) {
  --el-button-size: 20px;
}
</style>
