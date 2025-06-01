<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="著作名称" prop="bookName">
              <el-input v-model="queryParams.bookName" placeholder="请输入著作名称" clearable
                        @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="认领状态" prop="claimState">
              <el-select v-model="queryParams.claimState" placeholder="请选择认领状态" clearable @change="handleQuery">
                <el-option
                  v-for="(config, code) in claimStateOptions"
                  :key="code"
                  :label="config.description"
                  :value="Number(code)"
                />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
              <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </div>
    </transition>

    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10">
          <el-col :span="1.5">
            <span style="margin-right: 15px">已选:{{ ids.length }}</span>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" plain icon="Plus" @click="handleAdd()">新增</el-button>
          </el-col>
<!--          <el-col :span="1.5">-->
<!--            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()">修改</el-button>-->
<!--          </el-col>-->
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Download" @click="importTemplate"
                       v-hasPermi="['achievement:book:downloadTemplate']">下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Top" @click="handleImport" v-hasPermi="['achievement:book:import']">
              导入数据
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" v-hasPermi="['achievement:book:export']"
                       @click="handleExport">导出
            </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>
      <el-table v-loading="loading" :data="bookList" @selection-change="handleBookSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="著作名称" align="center" prop="bookName" width="350" />
        <el-table-column label="作者" align="center" width="150" prop="author" />
<!--        <el-table-column label="作者署名单位" align="center" prop="authorAffiliation" />-->
        <el-table-column label="书号" align="center" prop="isbn" />
        <el-table-column label="出版社" align="center" prop="publisher" />
        <el-table-column label="出版日期" align="center" prop="publishDate" />
        <el-table-column label="认领状态" align="center" prop="claimState">
          <template #default="scope">
            <el-tag size="small" :type="getTagType(scope.row.claimState)">
              {{ getClaimStateDescription(scope.row.claimState) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
          <template #default="scope">
            <el-button type="primary" icon="View" @click="handleView(scope.row)" link size="small">查看</el-button>
            <el-button v-if="scope.row.claimState===ClaimStateEnum.DRAFT ||
            scope.row.claimState===ClaimStateEnum.BACK || scope.row.claimState===ClaimStateEnum.CANCEL"
                       type="primary" icon="Pointer" @click="handleClaim(scope.row)" link
                       size="small">认领
            </el-button>
            <el-button v-if="canEditOrDelete(scope.row)"
                       type="primary" icon="Edit" @click="handleUpdate(scope.row)" link
                       size="small">修改
            </el-button>
            <el-button v-if="canEditOrDelete(scope.row)"
                       type="danger" icon="Delete" @click="handleDelete(scope.row)" link
                       size="small">删除
            </el-button>
            <el-button v-if="scope.row.claimState === ClaimStateEnum.FINISH"
                       icon="Histogram" size="small" link type="primary"
                       @click="handleShowBusiness(scope.row)">关联项目</el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination
        v-show="total > 0"
        v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize"
        :total="total"
        @pagination="getList"
      />
    </el-card>

    <!-- 显示/修改对话框 -->
    <el-dialog :title="bookDialog.title" v-model="bookDialog.visible" width="1200px" append-to-body>
      <el-form ref="bookFormRef" :model="bookForm" align-center label-width="180px" :disabled="updateOrView"
               :rules="rules">
        <el-row>
          <el-col :span="12">
            <el-form-item label="著作名称" prop="bookName">
              <el-input v-model="bookForm.bookName" placeholder="著作名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-input v-model="bookForm.unit" placeholder="单位" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="作者署名单位" prop="authorAffiliation">
              <el-input v-model="bookForm.authorAffiliation" placeholder="作者署名单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作者" prop="author">
              <el-input v-model="bookForm.author" placeholder="作者"  :value="authorNames"
                        disabled/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="12">
                  <el-form-item :label="'排序: ' + (index + 1)+'  作者'">
                    <el-input v-model="author.name" placeholder="作者" />
                  </el-form-item>
                </el-col>

                <el-col :span="8">
                  <el-form-item label="身份">
                    <el-select v-model="author.identity" placeholder="选择身份" clearable multiple>
                      <el-option label="教师" value="教师" />
                      <el-option label="本科生" value="本科生" />
                      <el-option label="硕士" value="硕士" />
                      <el-option label="博士" value="博士" />
                      <el-option label="博士后" value="博士后" />
                    </el-select>
                  </el-form-item>
                </el-col>
              </el-row>
              <el-row>
                <el-col :span="12">
                  <el-form-item label="类别">
                    <el-select
                      v-model="author.category"
                      placeholder="请选择类别"
                      filterable
                      allow-create
                      default-first-option
                    >
                      <el-option label="主编" value="主编" />
                      <el-option label="副主编" value="副主编" />
                      <el-option label="编委" value="编委" />
                      <el-option label="其他" value="其他" />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="本人撰写字数（千字）">
                    <el-input v-model="author.personalWords" placeholder="本人撰写字数（千字）" />
                  </el-form-item>
                </el-col>
                &nbsp;&nbsp;&nbsp;&nbsp;
                <el-button @click="removeAuthor(index)" type="danger" icon="el-icon-delete" />
                <el-button @click="addAuthor" type="primary" icon="el-icon-plus"></el-button>
              </el-row>
            </div>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="著作总字数（千字）" prop="totalWords">
              <el-input v-model="bookForm.totalWords" placeholder="著作总字数（千字）" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="著作类别" prop="bookType">
              <el-select
                v-model="bookForm.bookType"
                placeholder="请选择著作类别"
                clearable
              >
                <el-option
                  v-for="option in bookTypeOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="出版社" prop="publisher">
              <el-input v-model="bookForm.publisher" placeholder="出版社" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出版地" prop="publishLocation">
              <el-input v-model="bookForm.publishLocation" placeholder="出版地" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="书号" prop="isbn">
              <el-input v-model="bookForm.isbn" placeholder="书号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出版日期" prop="publishDate">
              <el-date-picker v-model="bookForm.publishDate" type="date" value-format="YYYY-MM-DD" laceholder="出版日期"
                              style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="备注" prop="remarks">
              <el-input v-model="bookForm.remarks" placeholder="备注" type="textarea" :rows="5" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="bookForm.file" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer v-if="!updateOrView">
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确认</el-button>
          <el-button @click="cancel">取消</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 用户导入对话框 -->
    <el-dialog v-model="upload.open" :title="upload.title" width="400px" append-to-body>
      <el-upload
        name="bookImportFile"
        ref="uploadRef"
        :limit="1"
        accept=".xlsx, .xls"
        :headers="upload.headers"
        :action="upload.url + '?updateSupport=' + upload.updateSupport+'&isReview='+upload.isReview"
        :disabled="upload.isUploading"
        :on-progress="handleFileUploadProgress"
        :on-success="handleFileSuccess"
        :auto-upload="false"
        drag
      >
        <el-icon class="el-icon--upload">
          <i-ep-upload-filled />
        </el-icon>
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <template #tip>
          <div class="text-center el-upload__tip">
            <div class="el-upload__tip">
              <el-checkbox v-model="upload.isReview" />
              是否需要用户认领审核
            </div>
            <span style="color:red">仅允许导入xls、xlsx格式文件。</span>
            <el-link type="primary" :underline="false" style="font-size: 12px; vertical-align: baseline"
                     @click="importTemplate">下载模板
            </el-link>
          </div>
        </template>
      </el-upload>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitFileForm">确 定</el-button>
          <el-button @click="upload.open = false">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog v-model="showBusinessDialog" title="成果关联项目详情" width="800px">
      <AchBusinessList
        v-if="showBusinessDialog"
        :ach-type="AchievementTypeEnum.BOOK"
        :original-id="selectedAch.id"
      />
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import {
  listBookData,
  updateBookData,
  delBookData
} from '@/api/achievement/book';
import { BookQuery, BookVO } from '@/api/achievement/book/type';
import { ref } from 'vue';
import { globalHeaders } from '@/utils/request';
import { AchievementTypeEnum, ClaimStateConfig, ClaimStateEnum } from '@/api/achievement/type';
import { ElCol, ElDatePicker, ElFormItem, ElInput, ElRow } from 'element-plus';
import { getDicts } from '@/api/system/dict/data';

const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const buttonLoading = ref(false);

const queryFormRef = ref<ElFormInstance>();
const bookFormRef = ref<ElFormInstance>();
const uploadRef = ref<ElUploadInstance>();
const updateOrView = ref(true);

const bookTypeOptions = ref([]);

const bookList = ref<BookVO[]>([]);
const claimStateOptions = ClaimStateConfig;
// 获取状态对应的描述
const getClaimStateDescription = (claimState) => {
  return ClaimStateConfig[claimState]?.description || '未知状态';
};
// 根据状态返回标签类型
const getTagType = (claimState) => {
  return ClaimStateConfig[claimState]?.tagType || 'info';
};
/*** 标准导入参数 */
const upload = reactive<ImportOption>({
  open: false,
  title: '',
  isUploading: false,
  updateSupport: 0,
  isReview:false,
  headers: globalHeaders(),
  url: import.meta.env.VITE_APP_BASE_API + '/ach/book/import'
});

const queryParams = ref<BookQuery>({
  pageNum: 1,
  pageSize: 10,
  bookName: '',
  author: '',
  publisher: '',
  claimState: undefined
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
  unit: '',
  authorJson: ''
});
const authorList = ref([
  {
    index: 1,
    name: '',
    identity: '',
    location: '',
    personalWords:'',
    category:''
  }
]);
// 添加新的作者行
const addAuthor = () => {
  authorList.value.push({
    index: authorList.value.length + 1,
    name: '',
    identity: '',
    location: '',
    personalWords:'',
    category:''
  });
};

// 删除某一行作者信息
const removeAuthor = (index) => {
  if (authorList.value.length === 1) {
    ElMessage.warning('至少保留一行作者信息');
    return;
  }
  authorList.value.splice(index, 1);
  // 更新排序
  authorList.value.forEach((author, idx) => {
    author.index = idx + 1;
  });
};

const authorNames = computed(() => {
  return authorList.value.map(author => author.name).join('、');
});

const rules = ref({
  bookName: [{ required: true, message: '请输入书名', trigger: 'blur' }],
  publisher: [{ required: true, message: '请输入出版社', trigger: 'blur' }],
  publishDate: [{ required: true, message: '请选择出版日期', trigger: 'change' }],
  isbn: [{ required: true, message: '请输入书号', trigger: 'blur' }],
  totalWords: [{ required: true, message: '请输入总字数', trigger: 'blur' }],
  bookType: [{ required: false, message: '请选择著作类别', trigger: 'change' }]
});

const bookDialog = reactive<DialogOption>({
  visible: false,
  title: '数据详情'
});

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};
/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

//多选框选中数据
const handleBookSelectionChange = (selection: BookVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const getList = async () => {
  loading.value = true;
  const res = await listBookData(queryParams.value);
  bookList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

/**查询书籍详情 */
const handleDetail = async (row?: BookVO) => {
  updateOrView.value = true;
  bookDialog.visible = true;
  bookDialog.title = '书籍详情';
  bookForm.value = row;
  authorList.value = JSON.parse(row.authorJson);
};

//修改书籍
const handleUpdate = (row?: BookVO) => {
  bookDialog.visible = true;
  bookDialog.title = '修改书籍';
  if(row?.authorJson){
    authorList.value = JSON.parse(row.authorJson);
  }else{
    authorList.value = [
      {
        index: 1,
        name: '',
        identity: '',
        location: '',
        personalWords:'',
        category:''
      }
    ];
  }
  bookForm.value = row;
  updateOrView.value = false;
};

//添加书籍
const handleAdd = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/book/claim`,
    query: {
      type: 'add'
    }
  });
};

const handleDelete = async (row?: BookVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  await delBookData(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

const submitForm = () => {
  bookForm.value.author = authorNames.value;
  bookFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      bookForm.value.authorJson = JSON.stringify(authorList.value);
      await updateBookData(bookForm.value).finally(() => (buttonLoading.value = false));
      proxy?.$modal.msgSuccess('操作成功');
      bookDialog.visible = false;
      await getList();
    }
  });
};
const reset = () => {
  // modifyForm.value.id = '';
  // modifyFormRef.value?.resetFields();
};
const cancel = () => {
  reset();
  bookDialog.visible = false;
};

/** 导入按钮操作 */
const handleImport = () => {
  upload.title = '书籍导入';
  upload.open = true;
};
/**文件上传中处理 */
const handleFileUploadProgress = () => {
  upload.isUploading = true;
};
/** 文件上传成功处理 */
const handleFileSuccess = (response: any, file: UploadFile) => {
  upload.open = false;
  upload.isUploading = false;
  uploadRef.value?.handleRemove(file);
  ElMessageBox.alert('<div style=\'overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;\'>' + response.msg + '</div>', '导入结果', {
    dangerouslyUseHTMLString: true
  });
  getList();
};

/** 提交上传文件 */
function submitFileForm() {
  uploadRef.value?.submit();
}

/** 下载模板操作 */
const importTemplate = () => {
  proxy?.download('/ach/book/importTemplate', {}, `book_template_${new Date().getTime()}.xlsx`);
};

const handleExport = async () => {
  proxy?.download('ach/book/export', {
    ...queryParams.value
  }, `book_${new Date().getTime()}.xlsx`);
};

/** 认领按钮操作 */
const handleClaim = (row?: any) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/book/claim`,
    query: {
      id: row.id,
      type: 'claim'
    }
  });
};

/** 查看按钮操作 */
const handleView = (row?: BookVO) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/book/claim`,
    query: {
      id: row.id,
      type: 'view'
    }
  });
};

const showBusinessDialog = ref(false);
const selectedAch = reactive<{ id: string }>({ id: '' });

import { nextTick } from 'vue';
import AchBusinessList from '@/views/achievement/ach_project/AchBusinessList.vue';
import useUserStore from "@/store/modules/user";

const handleShowBusiness = async (row: any) => {
  selectedAch.id = row.id;

  await nextTick(); // 等 selectedAch 更新完
  showBusinessDialog.value = true;     // 再打开 dialog

};
const userStore = useUserStore();

const isAdmin = computed(() => {
  return userStore.roles.includes('achunit') || userStore.roles.includes('superadmin')
})

const canEditOrDelete = (row) => {
  if (row.claimState === ClaimStateEnum.ADMIN) {
    return isAdmin.value
  }
  return row.claimState === ClaimStateEnum.DRAFT ||
    row.claimState === ClaimStateEnum.BACK ||
    row.claimState === ClaimStateEnum.CANCEL
}
const initDictData = async () => {
  getDicts('ach_book_type').then(res => {
    bookTypeOptions.value = res.data;
  });
};
onMounted(() => {
  getList();
  initDictData();
});
</script>
