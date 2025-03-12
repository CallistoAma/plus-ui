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

          <el-row style="display: flex; justify-content: flex-end;">
            <el-button type="primary" @click="handleSyncAppointment">去申请</el-button>
          </el-row>
    </el-form>
    </el-card>
  </div>

</template>

<script setup name="Tenant" lang="ts">
import { ref } from 'vue';
import { AppointmentForm, AppointmentQuery, AppointmentVO } from '@/api/system/appointment/types';

import router from "@/router/index.js";
import { useRoute } from 'vue-router';

const route = useRoute();

// 定义初始表单数据
const initFormData : AppointmentForm = {
  positionId: undefined,
  deptId: undefined,
  positionName: undefined,
  creationTime: undefined,
  deadline: undefined,
  unitName: '示例单位',
  jobCategory: '技术类',
  jobName: '前端开发工程师',
  talentProgram: '青年人才计划',
  discipline: '计算机科学与技术',
  contactPerson: '张三',
  contactInfo: '13800138000',
  jobRequirements: '1、具有博土学位;自然科学、工程技术领域A类申报人一般应在1983年1月1日以后出生、B类申报人一般应在1988年1月1日以后出生，人文社会科学领域A类申报人一般应在1978年1月1日以后出生' +
      'B类申报人一般应在1983年1月1日后出生。\n2.A类申报人一般应是近五年获批的高层次青年人才.\n' +
      '\n3、B类申报人应具有突出的创新能力和发展潜力，学术研究方向具有鲜明特色;在本学科领域顶尖期刊发表过高水平学术论文，或在本学科领域一流期刊发表过一系列学术论文，或取得其他高质量的科研成果;在其学术领域崭露头角，为同龄人中的拔尖人才，教学科研业绩符合学校各学科教授职务任职条件，具备在支持期内入选A类人才的实力。',
};

const handleSyncAppointment = async () => {
  // 构建目标路由路径
  const targetPath = `/system/appointmentRequest/appointmentRequest/index/${route.params.positionId}`;
  // 使用路由实例的 push 方法进行跳转
  router.push(targetPath);
};
const init= async () => {

};
onMounted(() => {
  init();
  // getList();
});
</script>

<style scoped>
/* 可以根据需要添加样式 */
</style>
