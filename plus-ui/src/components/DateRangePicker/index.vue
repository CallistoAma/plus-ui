<template>
  <div>
    <el-date-picker
      v-model="startDate"
      type="date"
      placeholder="开始日期"
      @change="handleStartDateChange"
    ></el-date-picker>
    <el-date-picker
      v-model="endDate"
      type="date"
      placeholder="结束日期"
      :disabled-date="disabledDate"
    ></el-date-picker>
  </div>
</template>

<script setup>
import { ref } from 'vue';

const startDate = ref(null);
const endDate = ref(null);

// 禁用开始日期之前的日期
const disabledDate = (time) => {
  return time.getTime() < new Date(startDate.value).getTime();
};

// 当开始日期变化时，更新结束日期选择器的禁用状态
const handleStartDateChange = (value) => {
  if (value) {
    // 如果结束日期在开始日期之前，则重置结束日期
    if (endDate.value && new Date(endDate.value).getTime() < new Date(value).getTime()) {
      endDate.value = '';
    }
  }
};
</script>

<style scoped>
/* 你可以在这里添加一些样式 */
</style>
