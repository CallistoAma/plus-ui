<template>
  <div class="p-2">
    <div v-if="true" shadow="always" class="tab-content">
      <el-collapse v-model="activeName" class="my-collapse">
        <el-collapse-item name="1">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('1') }">（一）课堂教学</div>
          </template>
          <classroom v-if="ready" ref="itemRef1" :submit-button-show="submitButtonShow" :data="tch1Data"></classroom>
        </el-collapse-item>
        <el-collapse-item title="（二）临床实习带教及临床工作" name="2">
          <el-collapse>
            <el-collapse-item title="1.临床实习带教" name="1">
              <template #title>
                <div :class="{ 'active-title': activeName.includes('1') }">1.临床实习带教</div>
              </template>
              <clinical1 v-if="ready" ref="itemRef2" :submit-button-show="submitButtonShow" :data="tch2Data"></clinical1>
            </el-collapse-item>
            <el-collapse-item title="2.临床工作" name="2">
              <clinical2 v-if="ready" ref="itemRef3" :submit-button-show="submitButtonShow" :data="tch3Data"></clinical2>
            </el-collapse-item>
          </el-collapse>
        </el-collapse-item>
        <el-collapse-item title="（三）本科生导师及毕业论文指导" name="3">
          <supervision v-if="ready" ref="itemRef4" :submit-button-show="submitButtonShow" :data="tch4Data"></supervision>
        </el-collapse-item>
        <el-collapse-item title="（四）听课工作" name="4">
          <course-audit v-if="ready" ref="itemRef5" :submit-button-show="submitButtonShow" :data="tch5Data"></course-audit>
        </el-collapse-item>
        <el-collapse-item title="（五）其他教学相关工作" name="5">
          <other-teaching v-if="ready" ref="itemRef6" :submit-button-show="submitButtonShow" :data="tch6Data"></other-teaching>
        </el-collapse-item>
      </el-collapse>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance, watch } from 'vue';
import classroom from '@/views/annualAssess/fillOut/teach/Classroom.vue';
import supervision from '@/views/annualAssess/fillOut/teach/Supervision.vue';
import courseAudit from '@/views/annualAssess/fillOut/teach/CourseAudit.vue';
import otherTeaching from '@/views/annualAssess/fillOut/teach/OtherTeaching.vue';
import clinical1 from '@/views/annualAssess/fillOut/teach/Clinical1.vue';
import clinical2 from '@/views/annualAssess/fillOut/teach/Clinical2.vue';

const { proxy } = getCurrentInstance() as any;

const activeName = ref(['1']);

const itemRef1 = ref();
const itemRef2 = ref();
const itemRef3 = ref();
const itemRef4 = ref();
const itemRef5 = ref();
const itemRef6 = ref();

const collectData = () => ({
  teaching: toRaw(itemRef1.value.collectData()),
  clinical: {
    clinical1: toRaw(itemRef2.value.realData),
    clinical2: toRaw(itemRef3.value.realData)
  },
  mentorship: toRaw(itemRef4.value.realData),
  lectureAudit: toRaw(itemRef5.value.realData),
  otherTeaching: toRaw(itemRef6.value.realData)
});
const tch = ref<TeachingVO>();
const props = defineProps<{
  assessData: TeachingVO;
  submitButtonShow: string;
}>();

const tch1Data = ref<{
  part1: Classroom[];
  part2: AccidentData1;
}>();
const tch2Data = ref<Clinical1[]>();
const tch3Data = ref<Clinical2[]>();
const tch4Data = ref<Supervision[]>();
const tch5Data = ref<CourseAudit[]>();
const tch6Data = ref<OtherTeaching[]>();
const ready = ref(false);

watch(
  () => props.assessData,
  (newVal) => {
    if (newVal) {
      tch.value = { ...newVal };
      tch1Data.value = tch.value.teaching;
      if (JSON.parse(tch.value.clinical)) {
        tch2Data.value = JSON.parse(tch.value.clinical).clinical1;
        tch3Data.value = JSON.parse(tch.value.clinical).clinical2;
      }
      tch4Data.value = tch.value.mentorship;
      tch5Data.value = tch.value.lectureAudit;
      tch6Data.value = tch.value.otherTeaching;
    }
    ready.value = true;
  },
  { immediate: true }
);

defineExpose({
  collectData
});
onMounted(() => {});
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
