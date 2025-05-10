<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form :model="queryParams" ref="queryFormRef" :inline="true">
            <el-form-item label="名称"  prop="name">
              <el-input v-model="queryParams.name" placeholder="请输入指南名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="期刊"  prop="periodical">
              <el-input v-model="queryParams.periodical" placeholder="请输入期刊" clearable
                        @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="发表年份"  prop="year">
              <el-date-picker v-model="queryParams.year" type="year" value-format="YYYY" laceholder="发表年份"  clearable
                              @change="handleQuery" />
            </el-form-item>
<!--            <el-form-item label="署名作者"  prop="namedAuthor">-->
<!--              <el-input v-model="queryParams.namedAuthor" placeholder="请输入署名作者" clearable-->
<!--                        @keyup.enter="handleQuery" />-->
<!--            </el-form-item>-->
            <el-form-item label="作者"  prop="author">
              <el-input v-model="queryParams.author" placeholder="请输入作者" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="机构" prop="organization">
              <el-input v-model="queryParams.organization" placeholder="请输入机构" clearable
                        @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="类型" prop="type">
              <el-select v-model="queryParams.type" placeholder="请选择类型" clearable @change="handleQuery">
                <el-option label="指南" value="指南" />
                <el-option label="共识" value="共识" />
                <el-option label="建议" value="建议" />
                <el-option label="规范" value="规范" />
                <el-option label="其他" value="其他" />
              </el-select>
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
                       v-hasPermi="['achievement:guideline:downloadTemplate']">下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Top" @click="handleImport" v-hasPermi="['achievement:guideline:import']">
              导入数据
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" v-hasPermi="['achievement:guideline:export']"
                       @click="handleExport">导出
            </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>
      <el-table v-loading="loading" :data="GuidelineList" @selection-change="handleGuidelineSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="名称" align="center" prop="name" width="300" />
        <el-table-column label="期刊" align="center" width="200" prop="periodical" />
        <el-table-column label="发表年份" align="center" prop="year" />
        <el-table-column label="作者" align="center" prop="author" />
        <el-table-column label="类型" align="center" width="150" prop="type">
          <template #default="scope">
            <el-tag>
              {{ getTagLabel(scope.row.type) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="机构" align="center" width="300" prop="organization" />
        <el-table-column label="认领状态" align="center" prop="claimState">
          <template #default="scope">
            <el-tag size="small" :type="getTagType(scope.row.claimState)">
              {{ getClaimStateDescription(scope.row.claimState) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="200" class-name="small-padding fixed-width" fixed="right">
          <template #default="scope">
            <el-button icon="View" type='primary' @click="handleView(scope.row)" link size="small">查看</el-button>
            <el-button
              v-if="scope.row.claimState===ClaimStateEnum.DRAFT || scope.row.claimState===ClaimStateEnum.BACK || scope.row.claimState===ClaimStateEnum.CANCEL"
              type="primary" icon="Pointer" @click="handleClaim(scope.row)" link
              size="small">认领
            </el-button>
            <el-button v-if="canEditOrDelete(scope.row)"
                       type="primary" icon="Edit" @click="handleUpdate(scope.row)"
                       link size="small">修改
            </el-button>
            <el-button v-if="canEditOrDelete(scope.row)"
                       type="danger" icon="Delete" @click="handleDelete(scope.row)"
                       link size="small">删除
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

    <!-- 查看详情对话框 -->
    <el-dialog :title="guidelineDialog.title" v-model="guidelineDialog.visible" width="1300px" append-to-body>
      <el-form ref="guidelineFormRef" :model="guidelineForm" align-center label-width="150px" :disabled="updateOrView"
               :rules="rules">
        <el-row>
          <el-col :span="12">
            <el-form-item label="类型" prop="type">
              <el-select v-model="guidelineForm.type" placeholder="请选择类型" clearable>
                <el-option label="指南" value="指南" />
                <el-option label="共识" value="共识" />
                <el-option label="建议" value="建议" />
                <el-option label="规范" value="规范" />
                <el-option label="其他" value="其他" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="名称" prop="name">
              <el-input v-model="guidelineForm.name" placeholder="名称" />
            </el-form-item>
          </el-col>

        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="期刊" prop="periodical">
              <el-input v-model="guidelineForm.periodical" placeholder="期刊" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发表年份" prop="year">
              <el-date-picker v-model="guidelineForm.year" type="year" value-format="YYYY" laceholder="发表年份" />
            </el-form-item>
          </el-col>
<!--          <el-col :span="12">-->
<!--            <el-form-item label="署名作者" prop="namedAuthor">-->
<!--              <el-input v-model="guidelineForm.namedAuthor" placeholder="署名作者" />-->
<!--            </el-form-item>-->
<!--          </el-col>-->
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="机构" prop="organization">
              <el-input v-model="guidelineForm.organization" placeholder="机构" />
            </el-form-item>
          </el-col>
<!--          <el-col :span="12" >-->
<!--            <el-form-item label="作者" prop="author">-->
<!--              <el-input v-model="guidelineForm.author" placeholder="作者" disabled/>-->
<!--            </el-form-item>-->
<!--          </el-col>-->
        </el-row>

        <el-row>
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="12">
                  <el-form-item :label="'排序: ' + (index + 1)+'  姓名'">
                    <el-input v-model="author.name" placeholder="姓名" />
                  </el-form-item>
                </el-col>

                <el-col :span="12">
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
                <el-col :span="8">
                  <el-form-item label="作者类别">
                    <el-select v-model="author.authorCategory" placeholder="选择类别" clearable multiple>
                      <el-option label="通讯作者" value="通讯作者" />
                      <el-option label="执笔" value="执笔" />
                      <el-option label="通信作者" value="通信作者" />
                      <el-option label="副主任委员" value="副主任委员" />
                    </el-select>
                  </el-form-item>
                </el-col>
                &nbsp;&nbsp;&nbsp;&nbsp;
                    <el-button @click="removeAuthor(index)" type="danger" icon="el-icon-delete" />
                    <el-button @click="addAuthor" type="primary" icon="el-icon-plus"></el-button>

<!--                <el-col :span="8">-->
<!--                  <el-form-item label="校内外">-->
<!--                    <el-select v-model="author.location" placeholder="请选择" clearable>-->
<!--                      <el-option label="校内" value="校内" />-->
<!--                      <el-option label="校外" value="校外" />-->
<!--                    </el-select>-->
<!--                  </el-form-item>-->
<!--                </el-col>-->
<!--                <el-col :span="1">-->
<!--                  <el-form-item label="">-->
<!--                    <el-button @click="removeAuthor(index)" type="danger" icon="el-icon-delete" />-->
<!--                  </el-form-item>-->
<!--                </el-col>-->

<!--                <el-col :span="1">-->
<!--                  <el-form-item label="">-->
<!--                    <el-button @click="addAuthor" type="primary" icon="el-icon-plus"></el-button>-->
<!--                  </el-form-item>-->
<!--                </el-col>-->
              </el-row>
            </div>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="一级学会" prop="primarySocietyr">
              <el-input v-model="guidelineForm.primarySocietyr" placeholder="一级学会" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="二级学会" prop="secondarySociety">
              <el-input v-model="guidelineForm.secondarySociety" placeholder="二级学会" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="学组" prop="researchGroup">
              <el-input v-model="guidelineForm.researchGroup" placeholder="学组" />
            </el-form-item>
          </el-col>
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="作者" prop="author">-->
          <!--              <el-input v-model="guidelineForm.author" placeholder="作者" />-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="网址" prop="url">
              <el-input v-model="guidelineForm.url" placeholder="网址" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="被替代指南名称" prop="replacedName">
              <el-input v-model="guidelineForm.replacedName" placeholder="被替代指南名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="被替代年份" prop="replacedYear">
              <el-date-picker v-model="guidelineForm.replacedYear" type="year" value-format="YYYY"
                              laceholder="被替代年份" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="guidelineForm.file" />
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
        name="guidelineImportFile"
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
        :ach-type="AchievementTypeEnum.GUIDELINE"
        :original-id="selectedAch.id"
      />
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
import { GuidelineVO, GuidelineQuery } from '@/api/achievement/guideline/types';
import {
  listGuideline,
  getGuidelineDetail,
  addGuidelineData,
  updateGuidelineData,
  delGuidelineData
} from '@/api/achievement/guideline';
import { AchievementTypeEnum, ClaimStateConfig, ClaimStateEnum } from '@/api/achievement/type';
import { globalHeaders } from '@/utils/request';
import { ref } from 'vue';
import { AwardVO } from '@/api/achievement/award/types';
import { ElButton, ElCol, ElDatePicker, ElFormItem, ElInput, ElRow } from 'element-plus';
import AchBusinessList from '@/views/achievement/ach_project/AchBusinessList.vue';

// 返回标签文本
const getTagLabel = (type: string) => {
  switch (type) {
    case '指南': return '指南';
    case '共识': return '共识';
    case '建议': return '建议';
    case '规范': return '规范';
    case '其他': return '其他';
    default: return '未知';
  }
};

const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const loading = ref(false);
const showSearch = ref(true);
const ids = ref<Array<number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const buttonLoading = ref(false);

const guidelineFormRef = ref<ElFormInstance>();
const queryFormRef = ref<ElFormInstance>();
const uploadRef = ref<ElUploadInstance>();
const updateOrView = ref(true);

const GuidelineList = ref<GuidelineVO[]>([]);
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
  // 是否显示弹出层
  open: false,
  // 弹出层标题
  title: '',
  // 是否禁用上传
  isUploading: false,
  // 是否更新已经存在的用户数据
  updateSupport: 0,

  isReview: false,
  // 设置上传的请求头部
  headers: globalHeaders(),
  // 上传的地址
  url: import.meta.env.VITE_APP_BASE_API + '/ach/guideline/import'
});

const queryParams = ref<GuidelineQuery>({
  name: '',
  periodical: '',
  year: '',
  namedAuthor: '',
  author: '',
  organization: '',
  claimState: undefined,
  type:'',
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
  authorJson: '',
  organization: '',
  url: '',
  replacedName: '',
  replacedYear: '',
  file: '',
  type:''
});

const authorList = ref([
  {
    index: 1,
    name: '',
    identity: '',
    location: '',
    authorCategory: ''
  }
]);
// 添加新的作者行
const addAuthor = () => {
  authorList.value.push({
    index: authorList.value.length + 1,
    name: '',
    identity: '',
    location: '',
    authorCategory: ''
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
  name: [{ required: true, message: '请输入指南论文名称', trigger: 'blur' }],
  periodical: [{ required: true, message: '请输入期刊', trigger: 'blur' }],
  year: [{ required: true, message: '请输入发表年份', trigger: 'blur' }],
  namedAuthor: [{ required: true, message: '请输入署名作者', trigger: 'blur' }],
  type: [{ required: true, message: '请选择类型', trigger: 'blur' }],
  organization: [{ required: true, message: '请输入机构', trigger: 'blur' }]
});

const dialog = reactive({
  visible: false,
  title: ''
});
const guidelineDialog = reactive<DialogOption>({
  visible: false,
  title: '数据详情'
});

//搜索按钮操作
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};
//重置按钮操作
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

//多选框选中数据
const handleGuidelineSelectionChange = (selection: GuidelineVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const getList = async () => {
  loading.value = true;
  const res = await listGuideline(queryParams.value);
  GuidelineList.value = res.data.records;
  total.value = res.data.total;
  loading.value = false;
};

//查询指南数据详情
const handleDetail = async (row?: any) => {
  updateOrView.value = true;
  guidelineDialog.visible = true;
  guidelineDialog.title = '查看指南数据';
  guidelineForm.value = row;
  authorList.value = JSON.parse(row.authorJson);
};

//修改指南数据
const handleUpdate = (row?: GuidelineVO) => {
  guidelineDialog.visible = true;
  guidelineDialog.title = '修改指南数据';
  if(row?.authorJson){
      authorList.value = JSON.parse(row.authorJson);
  }else{
    authorList.value = [
      {
        index: 1,
        name: '',
        identity: '',
        location: '',
        authorCategory: ''
      }
    ];
  }
  guidelineForm.value = row;
  updateOrView.value = false;
};

//新增指南数据
const handleAdd = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/guideline/claim`,
    query: {
      type: 'add'
    }
  });
};

//删除指南数据
const handleDelete = async (row?: GuidelineVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  console.log(_ids);
  await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  await delGuidelineData(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

const submitForm = () => {
  guidelineForm.value.author = authorNames.value;
  guidelineFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      guidelineForm.value.authorJson = JSON.stringify(authorList.value);
      await updateGuidelineData(guidelineForm.value).finally(() => (buttonLoading.value = false));
      proxy?.$modal.msgSuccess('操作成功');
      guidelineDialog.visible = false;
      await getList();
    }
  });
};

const reset = () => {
};
const cancel = () => {
  reset();
  guidelineDialog.visible = false;
};

const handleImport = () => {
  upload.title = '指南数据导入';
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
  proxy?.download('/ach/guideline/importTemplate', {}, `guideline_template_${new Date().getTime()}.xlsx`);
};

const handleExport = async () => {
  proxy?.download('ach/guideline/export', {
    ...queryParams.value
  }, `guideline_${new Date().getTime()}.xlsx`);
};

/** 认领按钮操作 */
const handleClaim = (row?: any) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/guideline/claim`,
    query: {
      id: row.id,
      type: 'claim'
    }
  });
};
/** 查看按钮操作 */
const handleView = (row?: GuidelineVO) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/guideline/claim`,
    query: {
      id: row.id,
      type: 'view'
    }
  });
};

const showBusinessDialog = ref(false);
const selectedAch = reactive<{ id: string }>({ id: '' });

import { nextTick } from 'vue';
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
onMounted(() => {
  getList();
});
</script>
