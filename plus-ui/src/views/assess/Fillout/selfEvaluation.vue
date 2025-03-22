<template>
  <el-form ref="selfEvaluationFormRef" :model="form" :rules="rules" label-width="200px">
    <el-form-item label="个人思想政治表现、立德树人情况">
      <el-input v-model="form.politicalAndEducation" type="textarea" placeholder="请输入个人思想政治表现、立德树人情况" :rows="4" />
    </el-form-item>
    <el-form-item label="教学科研、社会服务和继续教育等情况">
      <el-input v-model="form.academicExpertise" type="textarea" placeholder="请输入教学科研、社会服务和继续教育等情况" :rows="4" />
    </el-form-item>
    <el-form-item label="新一聘期教学科研工作计划">
      <el-input v-model="form.researchPlan" type="textarea" placeholder="请输入新一聘期教学科研工作计划" :rows="4" />
    </el-form-item>
    <h2 style="text-align: center; font-size: 20px">申请人承诺</h2>
    <el-form-item>
      <p style="text-align: center">
        本人热爱教育事业，遵守中华人民共和国宪法和各项法律法规，恪守职业道德，严守社会公德，无不良品行和违法违纪记录。保证以上附表一至附表四填写的所有信息和提交的材料真实、准确、有效、完整；承诺遵守学术规范，不存在抄袭剽窃、篡改侵吞他人学术成果等违反道德和学术规范情形；不以任何方式影响评审的客观性、公正性，认同学校评审程序，尊重学校评审结果。如与以上承诺不符，愿意承担相应的一切后果。同时，本人承诺在聘期内认真履行岗位职责，完成聘期目标及工作任务。
      </p>
    </el-form-item>
    <el-form-item label="申请人签字" prop="signatureOssId" style="display: flex; justify-content: center">
      <el-image :src="imageUrl" :fit="fit" :style="{ width: '500px', height: '250px' }" />
      <vueEsign v-if="!hasImage" :basic-info="basicInfo" @update-basic-info="handleUpdateBasicInfo" />
      <el-button v-if="hasImage" style="margin-left: 10px" @click="changeImage">修改</el-button>
      <vueEsign
        v-if="!isView"
        :basic-info="basicInfo"
        :is-view="isView"
        @update-basic-info="handleUpdateBasicInfo"
        @update-is-view="handleUpdateIsView"
      />
      <br />
      <br />
      <div class="button-container">
        <el-button v-if="!hasImage" style="margin-top: 20px" type="primary" plain icon="Upload" @click="handleSimageN">上传签名</el-button>
      </div>
      <el-button v-if="hasImage" type="primary" plain icon="Upload" @click="handleSimage">更换签名</el-button>
    </el-form-item>
    <!--    <el-form-item label="申请人签字" prop="applicantSignature">-->
    <!--      <el-input v-model="form.applicantSignature" placeholder="请输入申请人签字" />-->
    <!--    </el-form-item>-->
    <el-form-item label="申请时间" prop="applicationDate">
      <el-date-picker v-model="form.applicationDate" type="date" placeholder="请选择申请时间" />
    </el-form-item>
  </el-form>
  <el-row style="display: flex; justify-content: flex-end">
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
  politicalAndEducation: [{ required: false, message: '请输入个人思想政治表现、立德树人情况', trigger: 'blur' }],
  academicExpertise: [{ required: false, message: '请输入学术专长及能力评价', trigger: 'blur' }],
  researchPlan: [{ required: false, message: '请输入教学科研工作计划', trigger: 'blur' }],
  expectedGoals: [{ required: false, message: '请输入预期目标', trigger: 'blur' }]
});
</script>

<style scoped>
.el-form-item__content p {
  margin: 0;
}
.button-container {
  display: flex;
  justify-content: left; /* 让按钮靠右 */
  width: 100%;
}
</style>
