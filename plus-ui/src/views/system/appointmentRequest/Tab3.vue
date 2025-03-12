<template>
  <el-form ref="selfEvaluationFormRef" :model="form" :rules="rules" label-width="200px">
    <el-form-item label="个人思想政治表现、立德树人情况">
      <el-input
          v-model="form.politicalAndEducation"
          type="textarea"
          placeholder="请输入个人思想政治表现、立德树人情况"
          :rows="4"
      />
    </el-form-item>
    <el-form-item label="学术专长及能力评价">
      <el-input
          v-model="form.academicExpertise"
          type="textarea"
          placeholder="请输入学术专长及能力评价"
          :rows="4"
      />
    </el-form-item>
    <el-form-item label="教学科研工作计划">
      <el-input
          v-model="form.researchPlan"
          type="textarea"
          placeholder="请输入教学科研工作计划"
          :rows="4"
      />
    </el-form-item>
    <el-form-item label="预期目标">
      <el-input
          v-model="form.expectedGoals"
          type="textarea"
          placeholder="请输入预期目标"
          :rows="4"
      />
    </el-form-item>
  </el-form>
  <el-row style="display: flex; justify-content: flex-end;">
    <el-button type="primary" @click="handleSyncAppointment">保存</el-button>
  </el-row>
</template>

<script setup>
import { ref } from 'vue';

const selfEvaluationFormRef = ref(null);
const form = ref({
  politicalAndEducation: '',
  academicExpertise: '',
  researchPlan: '',
  expectedGoals: ''
});

const rules = ref({
  politicalAndEducation: [
    { required: false, message: '请输入个人思想政治表现、立德树人情况', trigger: 'blur' }
  ],
  academicExpertise: [
    { required: false, message: '请输入学术专长及能力评价', trigger: 'blur' }
  ],
  researchPlan: [
    { required: false, message: '请输入教学科研工作计划', trigger: 'blur' }
  ],
  expectedGoals: [
    { required: false, message: '请输入预期目标', trigger: 'blur' }
  ]
});
</script>

<style scoped>

</style>
