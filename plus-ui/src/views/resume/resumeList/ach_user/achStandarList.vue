<template>
  <div class="p-2">
    <el-card shadow="never">
      <el-table v-loading="loading" :data="standardList">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="类型" align="center" width="55" prop="type" />
        <el-table-column label="标准号" align="center" prop="code" />
        <el-table-column label="标准名" align="center" prop="name" />
        <el-table-column label="起草单位" align="center" prop="organization" />
        <el-table-column label="起草人" align="center" prop="draftsman" />
        <el-table-column label="发布日期" align="center" width="150" prop="publishDate" />
        <el-table-column label="实施日期" align="center" width="150" prop="implementationDate" />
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
    <achStandarDetail :standard-form="standardForm" :dialog="standardDialog"></achStandarDetail>
  </div>
</template>

<script setup name="Notice" lang="ts">
import { queryStandardListByUser } from '@/api/resume/achList/index';
import { StandardVO, StandardQuery } from '@/api/achievement/standard/types';
import achStandarDetail from '@/views/resume/resumeList/ach_user/achStandarDetail.vue';
// 向父组件传递数据
const emit = defineEmits(['getTotal']);

const standardList = ref<StandardVO[]>([]);
const loading = ref(true);
const total = ref(0);
const props = defineProps({
  // eslint-disable-next-line vue/require-default-prop
  'userId': Number,
  'visiable': Boolean
});

const queryParams = ref<StandardQuery>({
  pageSize: 10,
  pageNum: 1
});

const standardForm = ref<StandardVO>({
  type: '',
  code: '',
  name: '',
  publishDate: '',
  implementationDate: '',
  organization: '',
  draftsman: '',
  url: ''
});

const standardDialog = reactive<DialogOption>({
  visible: false,
  title: '标准数据详情'
});

/** 查询标准数据列表 */
const getList = async () => {
  loading.value = true;
  const res = await queryStandardListByUser({ userId: props.userId }, queryParams.value);
  console.log('标准数据', res);
  if (!res.data) {
    loading.value = false;
    return;
  }
  const data = res.data;
  standardList.value = data.records;
  total.value = data.total;
  loading.value = false;
  emit('getTotal', data.total);
};

/** 查看明细 */
const handleView = (row) => {
  standardForm.value = row;
  standardDialog.visible = true;
};

// 监听对象属性的变化
watch(
  () => props.userId,
  (val) => {
    console.log('props.userId->', val);
    getList();
  },
  { immediate: true }
);

onMounted(() => {
  // getList();
});
</script>
