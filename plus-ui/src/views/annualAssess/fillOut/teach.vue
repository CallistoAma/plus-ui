<template>
  <div class="p-2">
    <div v-if="true" shadow="always" class="tab-content">
      <el-collapse v-model="activeName" class="my-collapse">
        <el-collapse-item name="1">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('1') }">（一）课堂教学</div>
          </template>
          <classroom></classroom>
        </el-collapse-item>
        <el-collapse-item title="（二）临床实习带教及临床工作" name="2">
          <el-collapse>
            <el-collapse-item title="1.临床实习带教" name="1">
              <template #title>
                <div :class="{ 'active-title': activeName.includes('1') }">1.临床实习带教</div>
              </template>
              <clinical1></clinical1>
            </el-collapse-item>
            <el-collapse-item title="2.临床工作" name="2">
              <clinical2></clinical2>
            </el-collapse-item>
          </el-collapse>
        </el-collapse-item>
        <el-collapse-item title="（三）本科生导师及毕业论文指导" name="3">
          <supervision></supervision>
        </el-collapse-item>
        <el-collapse-item title="（四）听课工作" name="4">
          <course-audit></course-audit>
        </el-collapse-item>
        <el-collapse-item title="（五）其他教学相关工作" name="5">
          <other-teaching></other-teaching>
        </el-collapse-item>
      </el-collapse>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance } from 'vue';
import classroom from '@/views/annualAssess/fillOut/teach/Classroom.vue';
import supervision from '@/views/annualAssess/fillOut/teach/Supervision.vue';
import courseAudit from '@/views/annualAssess/fillOut/teach/CourseAudit.vue';
import otherTeaching from '@/views/annualAssess/fillOut/teach/OtherTeaching.vue';
import clinical1 from '@/views/annualAssess/fillOut/teach/Clinical1.vue';
import clinical2 from '@/views/annualAssess/fillOut/teach/Clinical2.vue';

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
