<template>
  <div class="p-2">
    <div v-if="true" shadow="hover" class="tab-content">
      <el-collapse v-model="activeName" class="my-collapse">
        <el-collapse-item name="1">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('1') }">（一）兼任行政管理服务</div>
          </template>
          <administrative-duty ref="itemRef1"></administrative-duty>
        </el-collapse-item>
        <el-collapse-item name="2">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('2') }">（二）参加学校、学部及学院相关公共服务工作</div>
          </template>
          <public-service ref="itemRef2"></public-service>
        </el-collapse-item>
        <el-collapse-item name="3">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('3') }">（三）参加系部中心内部公共服务工作</div>
          </template>
          <internal-service ref="itemRef3"></internal-service>
        </el-collapse-item>
        <el-collapse-item name="4">
          <template #title>
            <div :class="{ 'active-title': activeName.includes('4') }">（四）无故缺席、推脱学院指定公共服务情况（由归口部门填写）</div>
          </template>
          <service-absence ref="itemRef4"></service-absence>
        </el-collapse-item>
      </el-collapse>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance } from 'vue';
import administrativeDuty from '@/views/annualAssess/fillOut/publicService/AdministrativeDuty.vue';
import internalService from '@/views/annualAssess/fillOut/publicService/InternalService.vue';
import publicService from '@/views/annualAssess/fillOut/publicService/PublicService.vue';
import serviceAbsence from '@/views/annualAssess/fillOut/publicService/ServiceAbsence.vue';

const { proxy } = getCurrentInstance() as any;
const activeName = ref(['1']);

const itemRef1 = ref();
const itemRef2 = ref();
const itemRef3 = ref();
const itemRef4 = ref();

const collectData = () => ({
  adminDuty: JSON.stringify(toRaw(itemRef1.value.realData)),
  schoolService: JSON.stringify(toRaw(itemRef2.value.realData)),
  deptService: JSON.stringify(toRaw(itemRef3.value.realData)),
  serviceMiss: JSON.stringify(toRaw(itemRef4.value.realData))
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
