<template>
  <div class="p-2">
    <el-card shadow="never">
      <el-table v-loading="loading" :data="patentList">
        <el-table-column label="专利号" align="center" prop="publishId" width="150" />
        <el-table-column label="专利标题" align="center" width="300" prop="title" />
        <el-table-column label="发明人" align="center" width="350" prop="authorFullNames" />
        <el-table-column label="首次公开日期" align="center" width="150" prop="firstPubDate" />
        <el-table-column label="专利码" align="center" prop="code" />
        <el-table-column label="专利类型" align="center" prop="type" />
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
          <template #default="scope">
            <el-tooltip content="明细" placement="top">
              <el-button link type="primary" icon="view" @click="handleView(scope.row)"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
    <achPatentDetail :patent-form="patentForm" :dialog="patentDialog"></achPatentDetail>
  </div>
</template>

<script setup name="Notice" lang="ts">
import achPatentDetail from '@/views/resume/resumeList/ach_user/achPatentDetail.vue';
import { queryPatentListByUser } from '@/api/resume/achList/index';
import { PatentVO, PatentQuery } from '@/api/achievement/patent/types';
import { defineEmits } from 'vue';
import { number } from 'vue-types';
const emit = defineEmits(['getTotal']);
const patentList = ref<PatentVO[]>([]);
const loading = ref(true);
const total = ref(0);
const props = defineProps({
  // eslint-disable-next-line vue/require-default-prop
  userId: number
});

const queryParams = ref<PatentQuery>({
  pageSize: 10,
  pageNum: 1
});

const patentForm = ref<PatentVO>({
  id: 0,
  publishId: '',
  title: '',
  applicationDate: '',
  pubDate: '',
  tcurrentProposer: '',
  origProposer: '',
  authorFullNames: '',
  firstPubDate: '',
  applicationId: '',
  summary: '',
  code: '',
  type: '',
  tutorial: '',
  curFirstProposer: '',
  curFirstProposerAddress: '',
  ipc: '',
  nonPatentReference: '',
  nnonPatentReference: 0,
  patentCited: '',
  npatentCited: 0,
  patentCite: '',
  npatentCite: 0,
  ncited3year: 0,
  ncited5year: 0,
  legalStatus: '',
  worth: '',
  torigProposer: '',
  origProposerNation: '',
  currentProposerNation: '',
  office: '',
  isTransformed: 0,
  unit: '',
  projectName: '',
  projectLeader: '',
  signingDate: '',
  transformationMethod: '',
  contractAmount: 0,
  cooperatingUnit: '',
  paymentStatus: '',
  collegeDistribution: 0,
  groupDistribution: 0,
  remarks: '',
  file: ''
});

/** 查询标准数据列表 */
const getList = async () => {
  console.log('getList-params-userId', props.userId);
  loading.value = true;
  const res = await queryPatentListByUser({ userId: props.userId }, queryParams.value);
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

const patentDialog = reactive<DialogOption>({
  visible: false,
  title: '专利数据详情'
});

const handleView = (row) => {
  console.log('专利明细数据：', row);
  patentForm.value = row;
  patentDialog.visible = true;
};

// 监听对象属性的变化
watch(
  () => props.userId,
  (newVal, oldVal) => {
    console.log('props.userId->', newVal);
    getList();
  },
  { immediate: true }
);
</script>
