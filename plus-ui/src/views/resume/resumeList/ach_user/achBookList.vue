<template>
  <div class="p-2">
    <el-card shadow="never">
      <el-table v-loading="loading" :data="bookList">
        <el-table-column label="著作名称" align="center" prop="bookName" width="150" />
        <el-table-column label="作者" align="center" width="150" prop="author" />
        <el-table-column label="作者署名单位" align="center" prop="authorAffiliation" />
        <el-table-column label="书号" align="center" prop="isbn" />
        <el-table-column label="出版社" align="center" prop="publisher" />
        <el-table-column label="出版日期" align="center" prop="publishDate" />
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
    <achBookDetail :standard-form="bookForm" :dialog="bookDialog"></achBookDetail>
  </div>
</template>

<script setup name="Notice" lang="ts">
import { listBookData, updateBookData, delBookData } from '@/api/achievement/book';
import { queryBookListByUser } from '@/api/resume/achList';
import { BookQuery, BookVO } from '@/api/achievement/book/type';
import achBookDetail from '@/views/resume/resumeList/ach_user/achBookDetail.vue';
// 向父组件传递数据
const emit = defineEmits(['getTotal']);

const bookList = ref<BookVO[]>([]);
const loading = ref(false);
const total = ref(0);
const props = defineProps({
  // eslint-disable-next-line vue/require-default-prop
  'userId': Number,
  'visiable': Boolean
});

const queryParams = ref<BookQuery>({
  pageSize: 10,
  pageNum: 1
});

const bookForm = ref<BookVO>({
  author: '',
  authorAffiliation: '',
  bookName: '',
  bookType: '',
  category: '',
  claimState: 0,
  file: undefined,
  id: 0,
  isbn: '',
  personalWords: 0,
  publishDate: '',
  publishLocation: '',
  publisher: '',
  remarks: '',
  totalWords: 0,
  unit: ''
});

const bookDialog = reactive<DialogOption>({
  visible: false,
  title: '标准数据详情'
});

/** 查询标准数据列表 */
const getList = async () => {
  loading.value = true;
  const res = await queryBookListByUser({ userId: props.userId }, queryParams.value);
  console.log('标准数据', res);
  if (!res.data) {
    loading.value = false;
    return;
  }
  const data = res.data;
  bookList.value = data.records;
  total.value = data.total;
  loading.value = false;
};

/** 查看明细 */
const handleView = (row) => {
  bookForm.value = row;
  bookDialog.visible = true;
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
