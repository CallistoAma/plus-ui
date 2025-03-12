<template>
  <el-form :model="achUserForm" label-width="120px">
    <el-form-item label="数据标题">
      <el-input v-model="achUserForm.achTitle" readonly></el-input>
    </el-form-item>
    <el-form-item label="所属个人">
      <el-input v-model="achUserForm.username" readonly></el-input>
    </el-form-item>
    <el-form-item label="所属部门">
      <el-input v-model="achUserForm.deptName" readonly></el-input>
    </el-form-item>
    <el-form-item label="成就类型">
      <el-select v-model="achUserForm.achType" placeholder="请选择成就类型" disabled>
        <el-option label="论文" :value="0"></el-option>
        <el-option label="标准" :value="1"></el-option>
        <el-option label="专利" :value="2"></el-option>
        <el-option label="获奖" :value="3"></el-option>
        <el-option label="指南" :value="4"></el-option>
      </el-select>
    </el-form-item>
    <el-form-item label="权限详情">
      <el-input type="textarea" v-model="achUserForm.permissionDetails" placeholder="显示用户权限的详细信息" readonly></el-input>
    </el-form-item>
    <template #footer>
      <el-button @click="$emit('close')">关闭</el-button>
    </template>
  </el-form>
</template>

<script setup lang="ts">
import { defineProps } from 'vue';

const props = defineProps({
  achUserForm: {
    type: Object,
    required: true
  }
});
</script>
