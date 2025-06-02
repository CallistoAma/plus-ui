<template>
  <div class="p-2">
    <div v-if="true" shadow="hover" class="tab-content">
      <el-collapse v-model="activeName" class="my-collapse">
        <el-collapse-item name="1">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('1') }">（一）平台、基地类</div>
          </template>
          <research-platform v-if="ready" ref="itemRef1" :submit-button-show="submitButtonShow" :data="pp1Data"></research-platform>
        </el-collapse-item>
        <el-collapse-item name="2">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('2') }">（二）在职教师入选人才计划</div>
          </template>
          <talent-program v-if="ready" ref="itemRef2" :submit-button-show="submitButtonShow" :data="pp2Data"></talent-program>
        </el-collapse-item>
      </el-collapse>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance, watch } from "vue";
import researchPlatform from '@/views/annualAssess/fillOut/platformAndProgram/ResearchPlatform.vue';
import talentProgram from '@/views/annualAssess/fillOut/platformAndProgram/TalentProgram.vue';
import { PlatformVO, TeachingAchVO } from "@/api/annualAssess/detail/types";

const { proxy } = getCurrentInstance() as any;
const activeName = ref(['1']);

const itemRef1 = ref();
const itemRef2 = ref();

const collectData = () => ({
  platformBase: toRaw(itemRef1.value.realData),
  talentEntry: toRaw(itemRef2.value.realData)
});

defineExpose({
  collectData
});

const pp = ref<PlatformVO>();
const pp1Data = ref<TeachingProject[]>();
const pp2Data = ref<EliteCourse[]>();
const ready = ref(false);

const props = defineProps<{
  assessData: PlatformVO;
  submitButtonShow: string;
}>();

watch(
  () => props.assessData,
  (newVal) => {
    if (newVal) {
      pp.value = { ...newVal };
      pp1Data.value = pp.value.platformBase;
      pp2Data.value = pp.value.talentEntry;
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
