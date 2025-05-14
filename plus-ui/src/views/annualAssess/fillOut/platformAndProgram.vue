<template>
  <div class="p-2">
    <div v-if="true" shadow="hover" class="tab-content">
      <el-collapse v-model="activeName" class="my-collapse">
        <el-collapse-item name="1">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('1') }">（一）平台、基地类</div>
          </template>
          <research-platform ref="itemRef1"></research-platform>
        </el-collapse-item>
        <el-collapse-item name="2">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('2') }">（二）在职教师入选人才计划</div>
          </template>
          <talent-program ref="itemRef2"></talent-program>
        </el-collapse-item>
      </el-collapse>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance } from 'vue';
import researchPlatform from '@/views/annualAssess/fillOut/platformAndProgram/ResearchPlatform.vue';
import talentProgram from '@/views/annualAssess/fillOut/platformAndProgram/TalentProgram.vue';

const { proxy } = getCurrentInstance() as any;
const activeName = ref(['1']);

const itemRef1 = ref();
const itemRef2 = ref();

const collectData = () => ({
  platformBase: JSON.stringify(toRaw(itemRef1.value.realData)),
  talentEntry: JSON.stringify(toRaw(itemRef2.value.realData))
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
