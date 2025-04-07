<template>
  <div>
    <el-card shadow="hover">
      <el-row justify="center">
        <h2>岗位详情</h2>
      </el-row>
      <el-form label-width="200px">
        <el-row>
          <el-col :span="8">
            <el-form-item label="单位名称">
              <span>{{ initFormData.unitName }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="岗位类别">
              <span>{{ initFormData.jobCategory }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="岗位名称">
              <span>{{ initFormData.jobName }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="依托的人才计划">
              <span>{{ initFormData.talentProgram }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="设岗专业">
              <span>{{ initFormData.discipline }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="联系人">
              <span>{{ initFormData.contactPerson }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="联系方式">
              <span>{{ initFormData.contactInfo }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="岗位要求">
              <span>{{ initFormData.jobRequirements }}</span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row style="display: flex; justify-content: flex-end">
          <el-button type="primary" @click="handleSyncAppointment">去申请</el-button>
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>

<script setup name="Tenant" lang="ts">
import { reactive, onMounted } from 'vue';
import { AppointmentForm, AppointmentQuery, AppointmentVO } from '@/api/system/appointment/types';

import router from '@/router/index.js';
import { useRoute } from 'vue-router';
import { getAppointment, listAppointment } from '@/api/system/appointment';

const route = useRoute();

// 使用 reactive 创建响应式对象
const initFormData = reactive<AppointmentVO>({
  positionId: undefined,
  unitName: undefined,
  jobCategory: undefined,
  jobName: undefined,
  talentProgram: undefined,
  discipline: undefined,
  contactPerson: undefined,
  contactInfo: undefined,
  creationTime: undefined,
  deadline: undefined,
  jobRequirements: undefined
});

const handleSyncAppointment = async () => {
  router.push({
    path: `/system/appointmentRequest/appointmentRequest/index/${route.params.positionId}`,
    query: {
      positionId: initFormData.positionId,
      // postionName: initFormData.positionName,
      param1: 'value1',
      param2: 'value2'
    }
  });
};
const init = async () => {
  const id = Number(route.params.positionId as string);
  initFormData.positionId = id;
  const res = await getAppointment(id);
  Object.assign(initFormData, res.data);
};
onMounted(() => {
  init();
});
</script>

<style scoped>
/* 可以根据需要添加样式 */
</style>
