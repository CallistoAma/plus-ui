<!-- eslint-disable vue/require-prop-types -->
<template>
  <div class="p-2">
    <el-card shadow="never">
      <el-table v-loading="loading" :data="AwardList">
        <el-table-column label="年份" align="center" prop="year" />
        <el-table-column label="奖项等级" align="center" prop="level" />
        <el-table-column label="奖项类型" align="center" width="200" prop="type" />
        <el-table-column label="项目编号" align="center" width="150" prop="projectCode" />
        <el-table-column label="项目名称" align="center" width="300" prop="projectName" />
        <el-table-column label="主要完成人" align="center" width="400" prop="primaryContributors" />
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="明细" placement="top">
              <el-button link type="primary" icon="view" @click="handleView(scope.row)"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>

    <achAwardDetail :award-form="awardForm" :dialog="awardDialog"></achAwardDetail>
  </div>
</template>

<script setup name="achAwardList" lang="ts">
import { queryAwardListByUser } from '@/api/resume/achList/index';
import { AwardVO, AwardQuery } from '@/api/achievement/award/types';
import { defineEmits } from 'vue';
import achAwardDetail from '@/views/resume/resumeList/ach_user/achAwardDetail.vue';
const emit = defineEmits(['getTotal']);
const AwardList = ref<AwardVO[]>([]);
const loading = ref(true);
const total = ref(0);
// eslint-disable-next-line vue/require-prop-types
const props = defineProps(['userId']);

const awardForm = ref<AwardVO>({
  year: '',
  level: '',
  type: '',
  projectCode: '',
  projectName: '',
  primaryContributors: '',
  recommendOrganization: ''
});

const queryParams = ref<AwardQuery>({
  pageSize: 10,
  pageNum: 1
});

const awardDialog = reactive<DialogOption>({
  visible: false,
  title: '数据详情'
});

/** 查询标准数据列表 */
const getList = async () => {
  loading.value = true;
  const res = await queryAwardListByUser({ userId: props.userId }, queryParams.value);
  console.log('标准数据', res);
  if (!res.data) {
    return;
  }
  const data = res.data;
  AwardList.value = data.records;
  total.value = data.total;
  loading.value = false;
  emit('getTotal', data.total);
};

const handleView = (row: any) => {
  console.log(row);
  awardDialog.visible = true;
  awardForm.value = row;
};

// 监听对象属性的变化
watch(
  () => props.userId,
  (newVal, oldVal) => {
    debugger;
    console.log('props.userId->', newVal);
    getList();
  },
  { deep: true, immediate: true }
);
</script>
