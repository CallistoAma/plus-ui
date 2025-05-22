<template>
  <div class="p-2">
    <div v-if="true" shadow="hover" class="tab-content">
      <el-collapse v-model="activeName" class="my-collapse">
        <el-collapse-item name="1">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('1') }">（一）教学项目和成果申报及奖励补贴工作量</div>
          </template>
          <el-collapse>
            <el-collapse>
              <el-collapse-item title="1.教学改革、教学改革研究、课程思政类项目" name="1">
                <teaching-project ref="itemRef1"></teaching-project>
              </el-collapse-item>
              <el-collapse-item title="2.一流课程" name="2">
                <elite-course ref="itemRef2"></elite-course>
              </el-collapse-item>
              <el-collapse-item title="3.校级以上教学项目经费" name="3">
                <teaching-grant ref="itemRef3"></teaching-grant>
              </el-collapse-item>
              <el-collapse-item title="4.教学论文" name="4">
                <teaching-paper ref="itemRef4"></teaching-paper>
              </el-collapse-item>
              <el-collapse-item title="5.教学成果" name="5">
                <teaching-achievement ref="itemRef5"></teaching-achievement>
              </el-collapse-item>
              <el-collapse-item title="6.参加教学比赛" name="6">
                <teaching-competition ref="itemRef6"></teaching-competition>
              </el-collapse-item>
            </el-collapse>
          </el-collapse>
        </el-collapse-item>
        <el-collapse-item name="2">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('2') }">（二）组织竞赛或指导大创、学业竞赛补贴工作量</div>
          </template>
          <el-collapse>
            <el-collapse>
              <el-collapse-item title="1.组织学业竞赛" name="1">
                <academic-contest ref="itemRef7"></academic-contest>
              </el-collapse-item>
              <el-collapse-item title="2.指导“大学生创新创业训练计划”项目" name="2">
                <innovation-training ref="itemRef8"></innovation-training>
              </el-collapse-item>
              <el-collapse-item title="3.指导学生参加挑战杯、互联网+或其他学业竞赛" name="3">
                <competition-guidance ref="itemRef9"></competition-guidance>
              </el-collapse-item>
              <el-collapse-item title="4.指导研究生获得优秀论文及其他情况" name="4">
                <graduate-award ref="itemRef10"></graduate-award>
              </el-collapse-item>
            </el-collapse>
          </el-collapse>
        </el-collapse-item>
        <el-collapse-item name="3">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('3') }">（三）获得荣誉称号及评优类补贴工作量</div>
          </template>
          <honors ref="itemRef11"></honors>
        </el-collapse-item>
        <el-collapse-item name="4">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('4') }">（四）编著出版教材类补贴工作量</div>
          </template>
          <textbook-writing ref="itemRef12"></textbook-writing>
        </el-collapse-item>
      </el-collapse>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance } from 'vue';
import academicContest from '@/views/annualAssess/fillOut/teachingAch/AcademicContest.vue';
import competitionGuidance from '@/views/annualAssess/fillOut/teachingAch/CompetitionGuidance.vue';
import eliteCourse from '@/views/annualAssess/fillOut/teachingAch/EliteCourse.vue';
import graduateAward from '@/views/annualAssess/fillOut/teachingAch/GraduateAward.vue';
import honors from '@/views/annualAssess/fillOut/teachingAch/Honors.vue';
import innovationTraining from '@/views/annualAssess/fillOut/teachingAch/InnovationTraining.vue';
import teachingAchievement from '@/views/annualAssess/fillOut/teachingAch/TeachingAchievement.vue';
import teachingCompetition from '@/views/annualAssess/fillOut/teachingAch/TeachingCompetition.vue';
import teachingGrant from '@/views/annualAssess/fillOut/teachingAch/TeachingGrant.vue';
import teachingPaper from '@/views/annualAssess/fillOut/teachingAch/TeachingPaper.vue';
import teachingProject from '@/views/annualAssess/fillOut/teachingAch/TeachingProject.vue';
import textbookWriting from '@/views/annualAssess/fillOut/teachingAch/TextbookWriting.vue';

const { proxy } = getCurrentInstance() as any;

const activeName = ref(['1']);

const itemRef1 = ref();
const itemRef2 = ref();
const itemRef3 = ref();
const itemRef4 = ref();
const itemRef5 = ref();
const itemRef6 = ref();
const itemRef7 = ref();
const itemRef8 = ref();
const itemRef9 = ref();
const itemRef10 = ref();
const itemRef11 = ref();
const itemRef12 = ref();

const collectData = () => ({
  teachProject: JSON.stringify({
    project: toRaw(itemRef1.value.realData),
    eliteCourse: toRaw(itemRef2.value.realData),
    teachingGrant: toRaw(itemRef3.value.realData),
    teachingPaper: toRaw(itemRef4.value.realData),
    teachingAchievement: toRaw(itemRef5.value.realData),
    teachingCompetition: toRaw(itemRef6.value.realData)
  }),
  contestGuide: JSON.stringify({
    academicContest: toRaw(itemRef7.value.realData),
    innovationTraining: toRaw(itemRef8.value.realData),
    competitionGuidance: toRaw(itemRef9.value.realData),
    graduateAward: toRaw(itemRef10.value.collectData())
  }),
  honorAward: JSON.stringify(toRaw(itemRef11.value.realData)),
  textbook: JSON.stringify(toRaw(itemRef12.value.realData))
});

defineExpose({
  collectData
});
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
