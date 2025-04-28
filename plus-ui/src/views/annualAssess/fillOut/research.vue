<template>
  <div class="p-2">
    <div v-if="true" shadow="hover" class="tab-content">
      <el-collapse v-model="activeName" class="my-collapse">
        <el-collapse-item name="1">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('1') }">（一）新增科研项目及在研研究经费补贴工作量</div>
          </template>
          <research-project></research-project>
        </el-collapse-item>
        <el-collapse-item title="（二）科研成果补贴工作量" name="2">
          <el-collapse>
            <el-collapse-item title="1.研究论文" name="1">
              <research-paper></research-paper>
            </el-collapse-item>
            <el-collapse-item title="2.知识产权" name="2">
              <intellectual-property></intellectual-property>
            </el-collapse-item>
            <el-collapse-item title="3.科研成果转化" name="3">
              <achievement-transfer></achievement-transfer>
            </el-collapse-item>
            <el-collapse-item title="4.著作" name="4">
              <publication></publication>
            </el-collapse-item>
            <el-collapse-item title="5.科研获奖" name="5">
              <research-award></research-award>
            </el-collapse-item>
            <el-collapse-item title="6.学术活动" name="6">
              <academic-activity></academic-activity>
            </el-collapse-item>
          </el-collapse>
        </el-collapse-item>
      </el-collapse>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance } from 'vue';
import academicActivity from '@/views/annualAssess/fillOut/research/AcademicActivity.vue';
import achievementTransfer from '@/views/annualAssess/fillOut/research/AchievementTransfer.vue';
import intellectualProperty from '@/views/annualAssess/fillOut/research/IntellectualProperty.vue';
import publication from '@/views/annualAssess/fillOut/research/Publication.vue';
import researchAward from '@/views/annualAssess/fillOut/research/ResearchAward.vue';
import researchPaper from '@/views/annualAssess/fillOut/research/ResearchPaper.vue';
import researchProject from '@/views/annualAssess/fillOut/research/ResearchProject.vue';
const { proxy } = getCurrentInstance() as any;
const activeName = ref(['1']);
</script>

<style scoped>
::v-deep .el-collapse-item__header {
  font-size: 1.1em;
  font-weight: bold;
  color: #333;
}

.active-title {
  color: #409eff; /* Element Plus 主色 */
  font-weight: bold;
}

.my-collapse .el-collapse-item {
  margin-bottom: 20px;
}
</style>
