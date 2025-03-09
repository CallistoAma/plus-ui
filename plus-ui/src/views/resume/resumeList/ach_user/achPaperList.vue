<template>
  <div class="p-2">
    <el-card shadow="never">
      <el-table v-loading="loading" :data="pagerList">
        <!-- <el-table-column label="论文名称" align="center" width="400" prop="paperTitle" fixed />
        <el-table-column label="单位" align="center" prop="unit" />
        <el-table-column label="系部中心" align="center" prop="departmentCenter" />
        <el-table-column label="刊物名称" align="center" prop="journalName" width="200" />
        <el-table-column label="期刊类型" align="center" prop="journalType" />
        <el-table-column label="是否顶刊" align="center" prop="isTopJournal">
          <template #default="scope">
            {{ scope.row.isTopJournal ? '是' : '否' }}
          </template>
        </el-table-column>
        <el-table-column label="文献类型" align="center" prop="documentType" />
        <el-table-column label="JCR大类" align="center" prop="jcrCategory" />
        <el-table-column label="影响因子" align="center" prop="impactFactor" />
        <el-table-column label="是否境外合作" align="center" prop="isInternationalCollaboration">
          <template #default="scope">
            {{ scope.row.isInternationalCollaboration ? '是' : '否' }}
          </template>
        </el-table-column>
        <el-table-column label="第一作者" align="center" prop="firstAuthors" />
        <el-table-column label="第一作者单位" align="center" prop="firstAuthorsUnits" width="300" />
        <el-table-column label="通讯作者" align="center" prop="correspondingAuthors" width="300" />
        <el-table-column label="通讯作者单位" align="center" prop="correspondingAuthorsUnits" width="400" />
        <el-table-column label="所有作者" align="center" width="400" prop="allAuthors" />
        <el-table-column label="发表年份" align="center" prop="publicationYear" />
        <el-table-column label="发表月份" align="center" prop="publicationMonth" />
        <el-table-column label="卷号" align="center" prop="volume" />
        <el-table-column label="期号" align="center" prop="issue" />
        <el-table-column label="起始页码" align="center" prop="startPage" />
        <el-table-column label="结束页码" align="center" prop="endPage" />
        <el-table-column label="DOI" align="center" width="300" prop="doi" />
        <el-table-column label="WOS" align="center" width="150" prop="wos" />
        <el-table-column label="ISSN" align="center" width="130" prop="issn" />
        <el-table-column label="备注" align="center" prop="remarks" /> -->
        <el-table-column label="论文名称" align="center" width="400" prop="paperTitle" fixed />
        <el-table-column label="单位" align="center" prop="unit" />
        <el-table-column label="系部中心" align="center" width="180" prop="departmentCenter" />
        <el-table-column label="出版类型" align="center" prop="publicationType" width="150" />
        <el-table-column label="作者" align="center" width="400" prop="authors" />
        <el-table-column label="刊物名称" align="center" width="200" prop="sourceTitle" />
        <el-table-column label="文献类型" align="center" prop="documentType" width="150" />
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

    <achPaperDetail :handle-form="handleForm" :dialog="paperDialog"></achPaperDetail>
  </div>
</template>

<script setup name="AchPaperList" lang="ts">
import { queryPaperListByUser } from '@/api/resume/achList/index';
import { getPaperHandleDataById } from '@/api/achievement/paper';
import { PaperDataVO } from '@/api/achievement/paper/paperClaim/types';
import { PaperDataQuery, PaperHandleDataVO } from '@/api/achievement/paper/type';
import achPaperDetail from '@/views/resume/resumeList/ach_user/achPaperDetail.vue';
import { number } from 'vue-types';

const pagerList = shallowRef<PaperDataVO[]>([]);
const loading = ref(true);
const total = ref(0);

const props = defineProps({
  userId: number
});

const queryParams = ref<PaperDataQuery>({
  pageSize: 10,
  pageNum: 1
});

const handleForm = ref<PaperHandleDataVO>({
  allAuthors: '',
  claimState: 0,
  correspondingAuthors: '',
  correspondingAuthorsUnits: '',
  departmentCenter: '',
  documentType: '',
  doi: '',
  endPage: '',
  firstAuthors: '',
  firstAuthorsUnits: '',
  firstUnitInternalCorrespondingCount: 0,
  id: 0,
  impactFactor: '',
  isFirstUnitXmu: false,
  isFirstUnitXmuMedical: false,
  isGraduatePublished: false,
  isInternationalCollaboration: false,
  isTopJournal: false,
  isXmuOnlyCorrespondingUnit: false,
  issn: '',
  issue: '',
  jcrCategory: '',
  journalName: '',
  journalType: '',
  paperTitle: '',
  publicationMonth: '',
  publicationYear: '',
  remarks: '',
  startPage: '',
  unit: '',
  volume: '',
  wos: '',
  authorsList: '',
  authorList: []
});

const paperDialog = reactive<DialogOption>({
  visible: false,
  title: '数据详情'
});

/** 查询标准数据列表 */
const getList = async () => {
  loading.value = true;
  const res = await queryPaperListByUser({ userId: props.userId }, queryParams.value);
  console.log('论文数据：', res);
  if (!res.data) {
    return;
  }
  const data = res.data;
  pagerList.value = data.records;
  total.value = data.total;
  loading.value = false;
};

const handleView = async (row) => {
  console.log('论文明细数据：', row, handleForm.value);
  // handleForm.value = row;
  // paperDialog.visible = true;
  // row.authorList = JSON.parse(row?.authorsJson);
  await getPaperHandleDataById(row.id).then((res) => {
    //   res.data.authorList = JSON.parse(res.data.authorsList);
    handleForm.value = res.data;
    paperDialog.visible = true;
  });
};

// 监听对象属性的变化
watch(
  () => props.userId,
  (newVal, oldVal) => {
    console.log('props.userId->', newVal);
    getList();
  },
  { deep: true, immediate: true }
);

onMounted(() => {
  // getList();
});
</script>
