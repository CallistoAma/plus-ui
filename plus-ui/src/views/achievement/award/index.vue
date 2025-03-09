<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form :model="queryParams" ref="queryFormRef" :inline="true" label-width="100px">
            <el-form-item label="颁奖日期" style="width: 350px" prop="awardDate">
              <el-date-picker
                v-model="queryParams.awardDate"
                placeholder="请输入颁奖日期"
                type="date"
                clearable
                value-format="YYYY-MM-DD"
                @change="handleQuery"
              />
            </el-form-item>
            <el-form-item label="奖项等级" style="width: 350px" prop="level">
              <el-input v-model="queryParams.level" placeholder="请输入奖项等级" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="奖项类型" style="width: 350px" prop="type">
              <el-input v-model="queryParams.type" placeholder="请输入奖项类型" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="项目名称" style="width: 350px" prop="projectName">
              <el-input v-model="queryParams.projectName" placeholder="请输入项目名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="推荐单位" style="width: 350px" prop="recommendOrganization">
              <el-input v-model="queryParams.recommendOrganization" placeholder="请输入推荐单位" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="主要完成人" style="width: 350px" prop="primaryContributors">
              <el-input v-model="queryParams.primaryContributors" placeholder="请输入主要完成人" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="认领状态" prop="claimState">
              <el-select v-model="queryParams.claimState" placeholder="请选择认领状态" clearable @change="handleQuery">
                <el-option v-for="(config, code) in claimStateOptions" :key="code" :label="config.description" :value="Number(code)" />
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
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <span style="margin-right: 15px">已选:{{ ids.length }}</span>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" plain icon="Plus" @click="handleAdd()">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Download" @click="importTemplate" v-hasPermi="['achievement:award:downloadTemplate']"
              >下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Top" @click="handleImport" v-hasPermi="['achievement:award:import']"> 导入数据 </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" v-hasPermi="['achievement:award:export']" @click="handleExport">导出 </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>
      <el-table v-loading="loading" :data="awardList" @selection-change="handleAwardSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="颁奖日期" align="center" prop="awardDate" />
        <el-table-column label="奖项等级" align="center" prop="level" />
        <el-table-column label="奖项类型" align="center"  prop="type" />
        <el-table-column label="项目编号" align="center" prop="projectCode" />
        <el-table-column label="项目名称" align="center" width="300" prop="projectName" />
        <el-table-column label="所有完成人" align="center" width="400" prop="primaryContributors" />
        <!--        <el-table-column label="推荐单位" align="center" width="250" prop="recommendOrganization" />-->
        <el-table-column label="认领状态" align="center" width="100" prop="claimState">
          <template #default="scope">
            <el-tag size="small" :type="getTagType(scope.row.claimState)">
              {{ getClaimStateDescription(scope.row.claimState) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="200" class-name="small-padding fixed-width" fixed="right">
          <template #default="scope">
            <el-button type="primary" icon="View" @click="handleView(scope.row)" link size="small">查看</el-button>
            <el-button
              v-if="
                scope.row.claimState === ClaimStateEnum.DRAFT ||
                scope.row.claimState === ClaimStateEnum.BACK ||
                scope.row.claimState === ClaimStateEnum.CANCEL
              "
              type="primary"
              icon="Pointer"
              @click="handleClaim(scope.row)"
              link
              size="small"
              >认领
            </el-button>
            <el-button
              v-if="
                scope.row.claimState === ClaimStateEnum.DRAFT ||
                scope.row.claimState === ClaimStateEnum.BACK ||
                scope.row.claimState === ClaimStateEnum.CANCEL ||
                scope.row.claimState === ClaimStateEnum.ADMIN
              "
              type="primary"
              icon="Edit"
              @click="handleUpdate(scope.row)"
              link
              size="small"
              >修改
            </el-button>
            <el-button
              v-if="
                scope.row.claimState === ClaimStateEnum.DRAFT ||
                scope.row.claimState === ClaimStateEnum.BACK ||
                scope.row.claimState === ClaimStateEnum.CANCEL ||
                scope.row.claimState === ClaimStateEnum.ADMIN
              "
              type="danger"
              icon="Delete"
              @click="handleDelete(scope.row)"
              link
              size="small"
              >删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>

    <!-- 查看/修改对话框 -->
    <el-dialog :title="awardDialog.title" v-model="awardDialog.visible" width="1200px" append-to-body>
      <el-form ref="awardFormRef" :model="awardForm" align-center label-width="180px" :disabled="updateOrView" :rules="rules">
        <el-row>
          <el-col :span="12">
            <el-form-item label="颁奖日期" prop="awardDate">
              <el-date-picker v-model="awardForm.awardDate" placeholder="颁奖日期" type="date" value-format="YYYY-MM-DD" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="奖项等级" prop="level">
              <el-input v-model="awardForm.level" placeholder="请输入奖项等级" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="奖项类型" prop="type">
              <el-input v-model="awardForm.type" placeholder="请输入奖项类型" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目编号" prop="projectCode">
              <el-input v-model="awardForm.projectCode" placeholder="请输入项目编号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="所有完成人" prop="primaryContributors">
              <el-input v-model="awardForm.primaryContributors" placeholder="所有完成人" style="width: 100%" disabled type="textarea" :rows="4" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="awardForm.projectName" placeholder="请输入项目名称" type="textarea" :rows="2" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="12">
                  <el-form-item :label="'排序: ' + (index + 1) + '  完成人'">
                    <el-input v-model="author.name" placeholder="完成人" />
                  </el-form-item>
                </el-col>

<!--                <el-col :span="12">-->
<!--                  <el-form-item label="身份">-->
<!--                    <el-select v-model="author.identity" placeholder="选择身份" clearable multiple>-->
<!--                      <el-option label="教师" value="教师" />-->
<!--                      <el-option label="本科生" value="本科生" />-->
<!--                      <el-option label="硕士" value="硕士" />-->
<!--                      <el-option label="博士" value="博士" />-->
<!--                      <el-option label="博士后" value="博士后" />-->
<!--                    </el-select>-->
<!--                  </el-form-item>-->
<!--                </el-col>-->

<!--                <el-col :span="6">-->
<!--                  <el-form-item label="校内外">-->
<!--                    <el-select v-model="author.location" placeholder="请选择" clearable>-->
<!--                      <el-option label="校内" value="校内" />-->
<!--                      <el-option label="校外" value="校外" />-->
<!--                    </el-select>-->
<!--                  </el-form-item>-->
<!--                </el-col>-->

                <el-col :span="1">
                  <el-form-item>
                    <el-button @click="removeAuthor(index)" type="danger" icon="el-icon-delete" />
                  </el-form-item>
                </el-col>

                <el-col :span="1">
                  <el-form-item>
                    <el-button @click="addAuthor" type="primary" icon="el-icon-plus"></el-button>
                  </el-form-item>
                </el-col>
              </el-row>
            </div>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="颁奖机构" prop="organization">
              <el-input v-model="awardForm.organization" placeholder="请输入颁奖机构" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="完成单位" prop="completionUnit">
              <el-input v-model="awardForm.completionUnit" placeholder="请输入完成单位" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="推荐单位" prop="recommendOrganization">
              <el-input v-model="awardForm.recommendOrganization" placeholder="请输入推荐单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="奖项类别" prop="category">
              <el-select v-model="awardForm.category" placeholder="请选择奖项类别">
                <el-option label="国家级" value="国家级"></el-option>
                <el-option label="省部级" value="省部级"></el-option>
                <el-option label="地市级" value="地市级"></el-option>
                <el-option label="社会力量" value="社会力量"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="awardForm.file" />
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
        name="awardImportFile"
        ref="uploadRef"
        :limit="1"
        accept=".xlsx, .xls"
        :headers="upload.headers"
        :action="upload.url + '?updateSupport=' + upload.updateSupport + '&isReview=' + upload.isReview"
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
            <span style="color: red">仅允许导入xls、xlsx格式文件。</span>
            <el-link type="primary" :underline="false" style="font-size: 12px; vertical-align: baseline" @click="importTemplate">下载模板 </el-link>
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
  </div>
</template>
<script setup lang="ts">
import { AwardVO, AwardQuery } from '@/api/achievement/award/types';
import { listAward, getAwardDetail, addAwardData, updateAwardData, delAwardData } from '@/api/achievement/award';
import { ref } from 'vue';
import { ClaimStateConfig, ClaimStateEnum } from '@/api/achievement/type';
import { globalHeaders } from '@/utils/request';
import { ElCol, ElDatePicker, ElFormItem, ElInput, ElRow } from 'element-plus';

const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const loading = ref(false);
const showSearch = ref(true);
const ids = ref<Array<number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const buttonLoading = ref(false);

const awardFormRef = ref<ElFormInstance>();
const queryFormRef = ref<ElFormInstance>();
const uploadRef = ref<ElUploadInstance>();
const updateOrView = ref(true);

const awardList = ref<AwardVO[]>([]);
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
  // 是否需要审核
  isReview: false,
  // 设置上传的请求头部
  headers: globalHeaders(),
  // 上传的地址
  url: import.meta.env.VITE_APP_BASE_API + '/ach/award/import'
});

const queryParams = ref<AwardQuery>({
  awardDate: '',
  level: '',
  type: '',
  projectName: '',
  primaryContributors: '',
  recommendOrganization: '',
  pageSize: 10,
  pageNum: 1,
  claimState: undefined
});

const awardForm = ref<AwardVO>({
  awardDate: '',
  file: undefined,
  level: '',
  primaryContributors: '',
  primaryContributorsJson: '',
  type: ''
});
const authorList = ref([
  {
    index: 1,
    name: '',
    identity: '',
    location: ''
  }
]);
// 添加新的作者行
const addAuthor = () => {
  authorList.value.push({
    index: authorList.value.length + 1,
    name: '',
    identity: '',
    location: ''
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

const primaryContributors = computed(() => {
  return authorList.value.map((author) => author.name).join('、');
});
const rules = ref({
  awardDate: [{ required: true, message: '请输入颁奖日期', trigger: 'blur' }],
  level: [{ required: true, message: '请输入奖项等级', trigger: 'blur' }],
  type: [{ required: true, message: '请输入奖项类型', trigger: 'blur' }],
  primaryContributors: [{ required: true, message: '请输入所有完成人', trigger: 'blur' }],
  projectName: [{ required: true, message: '请输入项目名称', trigger: 'blur' }],
  completionUnit: [{ required: true, message: '请输入完成单位', trigger: 'blur' }],
  organization: [{ required: true, message: '请输入颁奖机构', trigger: 'blur' }],
  recommendOrganization: [{ required: true, message: '请输入推荐单位', trigger: 'blur' }],
  category: [{ required: true, message: '请选择奖项类别', trigger: 'blur' }],
  projectCode: [{ required: true, message: '请输入项目编号', trigger: 'blur' }],
});

const dialog = reactive({
  visible: false,
  title: ''
});
const awardDialog = reactive<DialogOption>({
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
const handleAwardSelectionChange = (selection: AwardVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const getList = async () => {
  loading.value = true;
  const res = await listAward(queryParams.value);
  // awardList.value = res.data.records;
  awardList.value = null;
  total.value = res.data.total;
  loading.value = false;
};

//查询获奖数据详情
const handleDetail = async (row?: AwardVO) => {
  updateOrView.value = true;
  awardDialog.visible = true;
  awardDialog.title = '查看获奖数据';
  awardForm.value = row;
};

//修改获奖数据
const handleUpdate = (row?: AwardVO) => {
  awardDialog.visible = true;
  awardDialog.title = '修改获奖数据';
  if (row?.primaryContributorsJson) {
    authorList.value = JSON.parse(row.primaryContributorsJson);
  } else {
    authorList.value = [
      {
        index: 1,
        name: '',
        identity: ''
      }
    ];
  }
  awardForm.value = row;
  updateOrView.value = false;
};

//新增获奖数据
const handleAdd = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/award/claim`,
    query: {
      type: 'add'
    }
  });
};

//删除获奖数据
const handleDelete = async (row?: AwardVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  await delAwardData(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

const submitForm = () => {
  awardForm.value.primaryContributors = primaryContributors.value;
  awardFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      awardForm.value.primaryContributorsJson = JSON.stringify(authorList.value);
      await updateAwardData(awardForm.value).finally(() => (buttonLoading.value = false));
      proxy?.$modal.msgSuccess('操作成功');
      awardDialog.visible = false;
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
  awardDialog.visible = false;
};

const handleImport = () => {
  upload.title = '获奖数据导入';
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
  ElMessageBox.alert("<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" + response.msg + '</div>', '导入结果', {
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
  proxy?.download('/ach/award/importTemplate', {}, `award_template_${new Date().getTime()}.xlsx`);
};

const handleExport = async () => {
  proxy?.download(
    'ach/award/export',
    {
      ...queryParams.value
    },
    `award_${new Date().getTime()}.xlsx`
  );
};

/** 认领按钮操作 */
const handleClaim = (row?: any) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/award/claim`,
    query: {
      id: row.id,
      type: 'claim'
    }
  });
};
/** 查看按钮操作 */
const handleView = (row?: AwardVO) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/award/claim`,
    query: {
      id: row.id,
      type: 'view'
    }
  });
};
onMounted(() => {
  // getList();
});
</script>
