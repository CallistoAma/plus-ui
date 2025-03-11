<template>
  <el-table v-loading="loading" :data="resumeList" style="width: 100%" stripe @sort-change="handleSortChange">
    <!-- 姓名 -->
    <el-table-column prop="name" label="姓名" width="150" align="center"></el-table-column>
    <!-- 单位 -->
    <el-table-column prop="organization" label="单位" width="180" align="center"></el-table-column>
    <!-- 科室 -->
    <el-table-column prop="department" label="科室" width="200" align="center"></el-table-column>
    <!-- 职务 -->
    <el-table-column prop="position" label="职务" width="150" align="center"></el-table-column>
    <!-- 电话 -->
    <el-table-column prop="telephone" label="电话" width="150" align="center"></el-table-column>
    <!-- 邮箱 -->
    <el-table-column prop="email" label="邮箱" width="180" align="center"></el-table-column>
    <!-- 出生年月 -->
    <el-table-column prop="birth" label="出生年月" width="150" align="center"></el-table-column>
    <!-- 研究方向 -->
    <el-table-column prop="researchDirection" label="研究方向" align="center"></el-table-column>
    <!-- 成果统计数 -->
    <el-table-column
      v-for="item in achTypeList"
      :key="item.countName"
      sortable="custom"
      :prop="item.countName"
      :label="item.dictLabel + '统计数'"
      align="center"
    ></el-table-column>
    <!-- 操作 -->
    <el-table-column label="操作" width="180" align="center" fixed="right">
      <template #default="scope">
        <el-button link type="primary" size="small" @click="handleView(scope.row)">详情</el-button>
      </template>
    </el-table-column>
  </el-table>
</template>
<script setup lang="ts">
import { UserVO, UserQueryDto, pageQuery } from '@/api/resume/achList/types';
import { queryInfoList } from '@/api/resume/achList/index';
import { ref } from 'vue';
import { getDicts } from '@/api/system/dict/data';

const loading = ref(false);
let achTypeList = ref([]); // 统计数列表项
const resumeList = ref<UserVO[]>([]);

const props = defineProps(['getTotal']);
const emit = defineEmits(['on-view', 'on-sort', 'on-query']);

// 获取人员信息列表
const getUserInfoList = async (queryParams: UserQueryDto, pageParams: pageQuery) => {
  loading.value = true;
  const res = await queryInfoList(queryParams, pageParams);
  res.data.records?.forEach((item: UserVO) => {
    for (let k in item.countMap) {
      item[k] = item.countMap[k];
    }
  });
  resumeList.value = res.data.records;
  loading.value = false;
  // 组件定一个属性，使用函数将参数子传父
  props.getTotal(res.data.total);
};

// 查看明细
const handleView = (row: UserVO) => {
  emit('on-view', row);
};

// 监听排序
const handleSortChange = (args = { prop: '', order: '' }) => {
  const { prop, order } = { ...args };
  const queryParams = {
    orderByColumn: prop,
    orderByType: order != null ? (order == 'ascending' ? 'asc' : 'desc') : null
  };
  emit('on-sort', { ...queryParams });
};

// 获取成功类型字典
const initAchTypeColumns = async () => {
  const res: any = await getDicts('sys_ach_type');
  let list = [];
  res.data?.forEach((item: any) => {
    item.countName = item.dictValue.split('_')[1] + 'Count';
    list.push(item);
  });
  achTypeList.value = list;
  emit('on-query');
};

// 对外暴露列表查询接口
defineExpose({ getUserInfoList });

onMounted(() => {
  initAchTypeColumns();
});
</script>
<style lang="scss" scoped></style>
