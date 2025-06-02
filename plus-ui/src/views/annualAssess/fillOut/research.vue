<template>
  <div class="p-2">
    <div v-if="true" shadow="hover" class="tab-content">
      <el-collapse v-model="activeName" class="my-collapse">
        <el-collapse-item name="1">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('1') }">（一）新增科研项目及在研研究经费补贴工作量</div>
          </template>
          <research-project v-if="ready" ref="itemRef1" :submit-button-show="submitButtonShow" :data="rch1Data"></research-project>
        </el-collapse-item>
        <el-collapse-item title="（二）科研成果补贴工作量" name="2">
          <el-collapse>
            <el-collapse-item title="1.研究论文" name="1">
              <research-paper v-if="ready" ref="itemRef2" :submit-button-show="submitButtonShow" :data="rch2Data"></research-paper>
            </el-collapse-item>
            <el-collapse-item title="2.知识产权" name="2">
              <intellectual-property v-if="ready" ref="itemRef3" :submit-button-show="submitButtonShow" :data="rch3Data"></intellectual-property>
            </el-collapse-item>
            <el-collapse-item title="3.科研成果转化" name="3">
              <achievement-transfer v-if="ready" ref="itemRef4" :submit-button-show="submitButtonShow" :data="rch4Data"></achievement-transfer>
            </el-collapse-item>
            <el-collapse-item title="4.著作" name="4">
              <publication v-if="ready" ref="itemRef5" :submit-button-show="submitButtonShow" :data="rch5Data"></publication>
            </el-collapse-item>
            <el-collapse-item title="5.科研获奖" name="5">
              <research-award v-if="ready" ref="itemRef6" :submit-button-show="submitButtonShow" :data="rch6Data"></research-award>
            </el-collapse-item>
            <el-collapse-item title="6.学术活动" name="6">
              <academic-activity v-if="ready" ref="itemRef7" :submit-button-show="submitButtonShow" :data="rch7Data"></academic-activity>
            </el-collapse-item>
          </el-collapse>
        </el-collapse-item>
      </el-collapse>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance, watch } from "vue";
import academicActivity from '@/views/annualAssess/fillOut/research/AcademicActivity.vue';
import achievementTransfer from '@/views/annualAssess/fillOut/research/AchievementTransfer.vue';
import intellectualProperty from '@/views/annualAssess/fillOut/research/IntellectualProperty.vue';
import publication from '@/views/annualAssess/fillOut/research/Publication.vue';
import researchAward from '@/views/annualAssess/fillOut/research/ResearchAward.vue';
import researchPaper from '@/views/annualAssess/fillOut/research/ResearchPaper.vue';
import researchProject from '@/views/annualAssess/fillOut/research/ResearchProject.vue';
import { ResearchVO, TeachingAchVO } from "@/api/annualAssess/detail/types";
const { proxy } = getCurrentInstance() as any;
const activeName = ref(['1']);

const itemRef1 = ref();
const itemRef2 = ref();
const itemRef3 = ref();
const itemRef4 = ref();
const itemRef5 = ref();
const itemRef6 = ref();
const itemRef7 = ref();

const collectData = () => ({
  researchFund: toRaw(itemRef1.value.realData),
  researchOutput: {
    researchPaper: toRaw(itemRef2.value.realData),
    intellectualProperty: toRaw(itemRef3.value.realData),
    achievementTransfer: toRaw(itemRef4.value.realData),
    publication: toRaw(itemRef5.value.realData),
    researchAward: toRaw(itemRef6.value.realData),
    academicActivity: toRaw(itemRef7.value.realData)
  }
});

defineExpose({
  collectData
});

const props = defineProps<{
  assessData: ResearchVO;
  submitButtonShow: string;
}>();
const rch = ref<ResearchVO>();
const rch1Data = ref<TeachingProject[]>();
const rch2Data = ref<EliteCourse[]>();
const rch3Data = ref<TeachingGrant[]>();
const rch4Data = ref<TeachingPaper[]>();
const rch5Data = ref<TeachingAchievement[]>();
const rch6Data = ref<TeachingCompetition[]>();
const rch7Data = ref<AcademicContest[]>();
const ready = ref(false);
watch(
  () => props.assessData,
  (newVal) => {
    if (newVal) {
      rch.value = { ...newVal };
      rch1Data.value = rch.value.researchFund;
      if (JSON.parse(rch.value.researchOutput)) {
        rch2Data.value = JSON.parse(rch.value.researchOutput).researchPaper;
        rch3Data.value = JSON.parse(rch.value.researchOutput).intellectualProperty;
        rch4Data.value = JSON.parse(rch.value.researchOutput).achievementTransfer;
        rch5Data.value = JSON.parse(rch.value.researchOutput).publication;
        rch6Data.value = JSON.parse(rch.value.researchOutput).researchAward;
        rch7Data.value = JSON.parse(rch.value.researchOutput).academicActivity;
      }
    }
    ready.value = true;
  },
  { immediate: true }
);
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
