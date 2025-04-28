<template>
  <div class="p-2">
    <div v-loading="loading" class="tab" style="padding: 20px 20px; flex: 1">
      <el-form ref="selfEvaluationFormRef" :model="form" :disabled="true" :rules="rules" label-width="200px">
        <el-form-item label="个人思想政治表现、立德树人情况" label-position="top" class="labelTab">
          <el-input v-model="form.politicalAndEducation" type="textarea" placeholder="请输入个人思想政治表现、立德树人情况" :rows="4" />
        </el-form-item>
        <el-form-item label="教学科研、社会服务和继续教育等情况" label-position="top" class="labelTab">
          <el-input v-model="form.researchAndVolutary" type="textarea" placeholder="请输入教学科研、社会服务和继续教育等情况" :rows="4" />
        </el-form-item>
        <el-form-item label="新一聘期教学科研工作计划" label-position="top" class="labelTab">
          <el-input v-model="form.newPlan" type="textarea" placeholder="请输入新一聘期教学科研工作计划" :rows="4" />
        </el-form-item>

        <el-form-item label="申请人承诺" label-position="top" class="labelTab">
          <p style="text-align: left; font-size: 16px">
            本人热爱教育事业，遵守中华人民共和国宪法和各项法律法规，恪守职业道德，严守社会公德，无不良品行和违法违纪记录。保证以上附表一至附表四填写的所有信息和提交的材料真实、准确、有效、完整；承诺遵守学术规范，不存在抄袭剽窃、篡改侵吞他人学术成果等违反道德和学术规范情形；不以任何方式影响评审的客观性、公正性，认同学校评审程序，尊重学校评审结果。如与以上承诺不符，愿意承担相应的一切后果。同时，本人承诺在聘期内认真履行岗位职责，完成聘期目标及工作任务。
          </p>
        </el-form-item>

        <el-form-item class="labelTab" label="申请人签字" prop="signatureOssId" style="justify-content: center" label-position="top">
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
        <el-form-item label="申请时间" class="labelTab" prop="applicationDate" label-position="top">
          <el-date-picker v-model="form.applicationDate" type="date" placeholder="请选择申请时间" />
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref, watch } from 'vue';
import { ResumeInfoVO, SelfEvaluationVO } from '@/api/assess/detail/types.js';

const selfEvaluationFormRef = ref(null);

const props = defineProps<{
  assessData: SelfEvaluationVO;
}>();

const form = ref({ ...props.assessData });
watch(
  () => props.assessData,
  (newVal) => {
    form.value = { ...newVal };
  },
  { immediate: true }
);
const rules = ref({
  politicalAndEducation: [{ required: false, message: '请输入个人思想政治表现、立德树人情况', trigger: 'blur' }],
  researchAndVolutary: [{ required: false, message: '请输入教学科研、社会服务和继续教育等情况', trigger: 'blur' }],
  newPlan: [{ required: false, message: '请输入新一聘期教学科研工作计划', trigger: 'blur' }]
});

const getData = () => form.value;
defineExpose({ getData });

onMounted(() => {
  form.value = { ...props.assessData };
});
</script>

<style scoped>
.labelTab ::v-deep(.el-form-item__label) {
  border-left: 8px solid rgb(20 100 240 / 70%);
  padding-left: 8px;
}

.labelTab {
  margin-bottom: 40px;
}

.el-form-item__content p {
  margin: 0;
}
.button-container {
  display: flex;
  justify-content: left; /* 让按钮靠右 */
  width: 100%;
}
.tab ::v-deep(.el-form-item__label) {
  font-size: 16px;
  font-weight: bolder;
  color: #333;
}

.tab ::v-deep(.el-input) {
  font-size: 16px;
  font-weight: bolder;
  color: #333;
}

::v-deep(.el-input__inner) {
  font-size: 14px;
}
</style>
