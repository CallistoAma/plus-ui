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
              <span>{{ formattedJobNames }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="岗位编码">
              <span>{{ initFormData.talentProgram }}</span>
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item label="学历要求">
              <span>{{ initFormData.educationalRequirements }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="学位要求">
              <span>{{ initFormData.degreeRequirements }}</span>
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
        <el-row>
          <el-col :span="24">
            <el-form-item label="研究方向">
              <span>{{ initFormData.discipline }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="应聘方式">
              <span>{{ initFormData.applyWay }}</span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="24">
            <el-form-item label="备注">
              <span>{{ initFormData.other }}</span>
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
import { checkAppointment, getAppointment, listAppointment } from "@/api/system/appointment";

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
  // 首先请求后端判断是否能申请

  // 将字符串类型的 positionId 转换为数字
  const positionId = Number(route.params.positionId);

  // 请求后端判断是否能申请
  const res = await checkAppointment(positionId);

  // 检查响应状态和数据（假设 R<Boolean> 结构包含 success 和 data 字段）
  if (res && res.data === true) {
    // 处理可以申请的逻辑
    router.push({
      path: `/system/appointmentRequest/appointmentRequest/index/${route.params.positionId}`,
      query: {
        positionId: initFormData.positionId,
        // postionName: initFormData.positionName,
        param1: 'value1',
        param2: 'value2'
      }
    });
  } else {
    // 处理不能申请的情况
    // ElMessage.warning(res.message || '申请条件不满足');
  }
};
const positionMap = {
  1: '教授',
  2: '副教授',
  3: '助理教授'
};
// Vue 3 Composition API 写法
const formattedJobNames = computed(() => {
  if (!initFormData.jobName) return '';

  const ids = initFormData.jobName.split(',');
  return ids
    .map((id) => positionMap[id] || id) // 映射ID到标签，不存在则显示ID
    .join('、'); // 使用顿号连接多个标签
});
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
