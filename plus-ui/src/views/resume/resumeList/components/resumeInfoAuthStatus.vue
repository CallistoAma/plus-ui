<template>
  <el-col class="info-status" :span="data && data.status == 3 ? 3 : 1" :style="data && data.status == 3 ? '' : 'position: absolute;right: 0;'">
    <el-tag v-if="data?.status == 1" type="primary" style="margin-bottom: 18px">审核中</el-tag>
    <el-tag v-if="data?.status == 2" type="success" style="margin-bottom: 18px">认证成功</el-tag>
    <el-tag v-if="data?.status == 3" type="danger" style="margin-bottom: 18px">认证失败：{{ data.reason }}</el-tag>
  </el-col>
</template>
<script setup name="resumeInfoAuthStatus" lang="ts">
const props = defineProps(['isAuth', 'data']);
const data = toRef(props.data);
//console.log('data->', data.value?.itemId);
</script>
<style lang="scss" scoped></style>
