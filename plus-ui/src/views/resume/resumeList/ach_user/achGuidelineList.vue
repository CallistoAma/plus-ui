<template>
  <div class="p-2">
    <el-card shadow="never">
      <el-table v-loading="loading" :data="patentList">
        <el-table-column label="指南名称" align="center" prop="name" width="300" />
        <el-table-column label="期刊" align="center" width="200" prop="periodical" />
        <el-table-column label="发表年份" align="center" prop="year" />
        <el-table-column label="署名作者" align="center" width="250" prop="namedAuthor" />
        <el-table-column label="作者" align="center" prop="author" />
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

    <achGuidelineDetail :guideline-form="guidelineForm" :dialog="guidelineDialog"></achGuidelineDetail>
  </div>
</template>

<script setup name="AchGuidelineList" lang="ts">
import { queryGuidelineListByUser } from '@/api/resume/achList/index';
import { GuidelineVO, GuidelineQuery } from '@/api/achievement/guideline/types';
import { defineEmits } from 'vue';
import achGuidelineDetail from '@/views/resume/resumeList/ach_user/achGuidelineDetail.vue';
const emit = defineEmits(['getTotal']);
const patentList = ref<GuidelineVO[]>([]);
const loading = ref(true);
const total = ref(0);
// eslint-disable-next-line vue/require-prop-types
const props = defineProps(['userId']);

const queryParams = ref<GuidelineQuery>({
  pageSize: 10,
  pageNum: 1
});

const guidelineForm = ref<GuidelineVO>({
  name: '',
  periodical: '',
  year: '',
  namedAuthor: '',
  primarySocietyr: '',
  secondarySociety: '',
  researchGroup: '',
  author: '',
  authorType: '',
  organization: '',
  url: '',
  replacedName: '',
  replacedYear: ''
});

const guidelineDialog = reactive<DialogOption>({
  visible: false,
  title: '数据详情'
});

/** 查询标准数据列表 */
const getList = async () => {
  loading.value = true;
  const res = await queryGuidelineListByUser({ userId: props.userId }, queryParams.value);
  console.log('标准数据', res);
  if (!res.data) {
    return;
  }
  const data = res.data;
  patentList.value = data.records;
  total.value = data.total;
  loading.value = false;
  emit('getTotal', data.total);
};

const handleView = (row) => {
  console.log(row);
  guidelineDialog.visible = true;
  guidelineForm.value = row;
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

onMounted(() => {
  // getList();
});
</script>
