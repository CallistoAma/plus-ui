<template>
  <div>
    <el-table :data="businessList" style="width: 100%" v-loading="loading">
<!--      <el-table-column prop="businessId" label="业务ID" width="200" />-->
      <el-table-column prop="name" label="业务名称" align="center" />
      <el-table-column prop="businessModule" label="业务模块" align="center">
        <template #default="scope">
          {{ BusinessModuleMap[scope.row.businessModule]|| '未知模块' }}
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
      <template #default="scope">
        <el-tooltip content="取消" placement="top">
          <el-button link type="danger" icon="Delete" @click="handleDelete(scope.row)">取消关联</el-button>
        </el-tooltip>
      </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { ref, watch, onMounted } from 'vue';
import { BusinessModuleMap, BussinessModuleEnum, deleteBusinessAch, getAchBusiness } from '@/api/pro_ach';
import useUserStore from '@/store/modules/user';

const props = defineProps<{
  achType: number,
  originalId: string,
}>()
const userId: any = ref(useUserStore().userId)?.value;

const businessList = ref<any[]>([]);
const loading = ref(false);

const getBusinessList = async () => {
  // console.log(props.originalId);
  // console.log(props.achType);
  if (!props.originalId) return;
  loading.value = true;
  const res = await getAchBusiness({
    achType: props.achType,
    originalId: props.originalId
  });
  businessList.value = res.data || [];
  loading.value = false;
};

// // 可选：根据 props 变化自动刷新
// watch(
//   () => [props.achType, props.originalId],
//   ([achType, originalId]) => {
//     if (achType && originalId) {
//       getBusinessList();
//     }
//   },
//   { immediate: true }
// )
const handleDelete = async (row: any) => {
  // 显示确认对话框
  ElMessageBox.confirm(
    '是否取消关联?',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    const res = await deleteBusinessAch(userId,
      row.businessModule,
      row.businessId,
      props.achType,
      props.originalId)
    if (res.code === 200) {
      ElMessage.success('取消关联成功！');
      await getBusinessList();
    }
  }).catch(()=>{
    ElMessage.info('取消关联操作已取消');
  })
}
onMounted(() => {
  // if (props.originalId) {
  getBusinessList()
  // }
})

</script>
