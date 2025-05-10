<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="类型" prop="type">
              <el-select v-model="queryParams.type" placeholder="请选择类型" clearable @change="handleQuery">
                <el-option label="国家标准 (GB)" value="GB"></el-option>
                <el-option label="行业标准 (HB)" value="HB"></el-option>
                <el-option label="地方标准 (DB)" value="DB"></el-option>
                <el-option label="企业标准 (Q)" value="Q"></el-option>
                <el-option label="团体标准 (T)" value="T"></el-option>
                <el-option label="国际标准 (ISO)" value="ISO"></el-option>
                <el-option label="军用标准 (GJB)" value="GJB"></el-option>
              </el-select>
            </el-form-item>

            <el-form-item label="标准名" prop="name">
              <el-input v-model="queryParams.name" placeholder="请输入标准名" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="起草单位" prop="organization">
              <el-input v-model="queryParams.organization" placeholder="请输入起草单位" clearable
                        @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="起草人" prop="draftsman">
              <el-input v-model="queryParams.draftsman" placeholder="请输入起草人" clearable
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
                       v-hasPermi="['achievement:standard:downloadTemplate']">下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Top" @click="handleImport" v-hasPermi="['achievement:standard:import']">
              导入数据
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" v-hasPermi="['achievement:standard:export']"
                       @click="handleExport">导出
            </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="standardList" @selection-change="handleStandardSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="类型" align="center"  prop="type" />
        <el-table-column label="标准号" align="center" prop="code" />
        <el-table-column label="标准名" align="center" prop="name" />

        <el-table-column label="起草单位" align="center" prop="organization" />
        <el-table-column label="起草人" align="center" prop="draftsman" />
        <!--        <el-table-column label="参考链接" align="center"  prop="url" />-->
        <el-table-column label="发布日期" align="center" width="150" prop="publishDate" />
        <el-table-column label="实施日期" align="center" width="150" prop="implementationDate" />
        <el-table-column label="认领状态" align="center" width="100" prop="claimState">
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
            <el-button v-if="scope.row.claimState===ClaimStateEnum.FINISH"
              icon="Histogram" size="small" link type="primary" @click="handleShowBusiness(scope.row)">关联项目</el-button>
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

    <!-- 查看/修改对话框 -->
    <el-dialog :title="standardDialog.title" v-model="standardDialog.visible" width="1200px" append-to-body>
      <el-form ref="standardFormRef" :model="standardForm" align-center label-width="180px" :disabled="updateOrView"
               :rules="rules">
        <el-row>
          <el-col :span="12">
            <el-form-item label="标准号" prop="code">
              <el-input v-model="standardForm.code" placeholder="标准号" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="标准名" prop="name">
              <el-input v-model="standardForm.name" placeholder="标准名" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="发布日期" prop="publishDate">
              <el-date-picker v-model="standardForm.publishDate" placeholder="发布日期" type="date"
                              value-format="YYYY-MM-DD" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="实施日期" prop="implementationDate">
              <el-date-picker v-model="standardForm.implementationDate" placeholder="实施日期" type="date"
                              value-format="YYYY-MM-DD" />
            </el-form-item>

          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="起草单位" prop="organization">
              <el-input v-model="standardForm.organization" placeholder="起草单位" style="width: 100%" type="textarea"
                        :rows="2" />
            </el-form-item>
          </el-col>
<!--          <el-col :span="12">-->
<!--            <el-form-item label="起草人" prop="draftsman">-->
<!--              <el-input v-model="standardForm.draftsman" placeholder="起草人" style="width: 100%" type="textarea"-->
<!--                        :rows="2" />-->
<!--            </el-form-item>-->
<!--          </el-col>-->
        </el-row>

        <el-row>
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="12">
                  <el-form-item :label="'排序: ' + (index + 1)+'  起草人'">
                    <el-input v-model="author.name" placeholder="起草人" />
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
                &nbsp;&nbsp;&nbsp;&nbsp;
                <el-button @click="removeAuthor(index)" type="danger" icon="el-icon-delete" />
                <el-button @click="addAuthor" type="primary" icon="el-icon-plus"></el-button>
              </el-row>
            </div>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="类型" prop="type">
              <el-select v-model="standardForm.type" placeholder="请选择类型" clearable>
                <el-option label="国家标准 (GB)" value="GB"></el-option>
                <el-option label="行业标准 (HB)" value="HB"></el-option>
                <el-option label="地方标准 (DB)" value="DB"></el-option>
                <el-option label="企业标准 (Q)" value="Q"></el-option>
                <el-option label="团体标准 (T)" value="T"></el-option>
                <el-option label="国际标准 (ISO)" value="ISO"></el-option>
                <el-option label="军用标准 (GJB)" value="GJB"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="参考链接" prop="url">
              <el-input v-model="standardForm.url" placeholder="参考链接" style="width: 100%" type="textarea"
                        :rows="3" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="standardForm.file" />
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
        name="standardImportFile"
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
        :ach-type="AchievementTypeEnum.STANDARD"
        :original-id=" selectedAch.id"
      />
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { StandardVO, StandardQuery } from '@/api/achievement/standard/types';
import {
  listStandard,
  updateStandardData,
  delStandardData, checkStandardCodeUnique
} from '@/api/achievement/standard';
import { globalHeaders } from '@/utils/request';
import { ref } from 'vue';
import { ClaimStateEnum, ClaimStateConfig, AchievementTypeEnum } from '@/api/achievement/type';
import {ElCol, ElDatePicker, ElFormItem, ElInput, ElRow} from 'element-plus';
import { getAchBusiness } from '@/api/pro_ach'; // 导入枚举
import AchBusinessList from '@/views/achievement/ach_project/AchBusinessList.vue';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const userOptions = ref<UserVO[]>([]);

const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const buttonLoading = ref(false);

const standardFormRef = ref<ElFormInstance>();
const queryFormRef = ref<ElFormInstance>();
const uploadRef = ref<ElUploadInstance>();
const updateOrView = ref(true);

const standardList = ref<StandardVO[]>([]);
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
  //默认管理员导入直接不审核
  isReview: false,
  // 设置上传的请求头部
  headers: globalHeaders(),
  // 上传的地址
  url: import.meta.env.VITE_APP_BASE_API + '/ach/standard/import'

});

const queryParams = ref<StandardQuery>({
  type: '',
  name: '',
  organization: '',
  draftsman: '',
  pageSize: 10,
  pageNum: 1,
  claimState: undefined
});

const standardForm = ref<StandardVO>({
  code: '',
  draftsman: '',
  file: undefined,
  implementationDate: '',
  name: '',
  organization: '',
  publishDate: '',
  type: '',
  url: '',
  draftsmanJson: ''
});
const authorList = ref([
  {
    index: 1,
    name: '',
    identity: '',
    location: undefined,
    id:undefined
  }
]);
// 添加新的作者行
const addAuthor = () => {
  authorList.value.push({
    index: authorList.value.length + 1,
    name: '',
    identity: '',
    location: undefined,
    id:undefined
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

const draftsmanNames = computed(() => {
  return authorList.value.map(author => author.name).join('、');
});
const validateCodeUnique = async (rule: any, value: string, callback: any) => {
  if (!value) return callback();
  try {
    const res = await checkStandardCodeUnique(value,standardForm.value.id); // 注意传入当前id避免误判
    if (res.data) {
      callback(new Error('该标准号已存在,请重新输入'));
    } else {
      callback();
    }
  } catch (error) {
    console.error('校验失败:', error);
    callback(new Error('校验失败，请稍后重试'));
  }
};

const rules = ref({
  type: [{ required: true, message: '请输入类型', trigger: 'blur' }],
  name: [{ required: true, message: '请输入标准号', trigger: 'blur' }],
  code: [
    { required: true, message: '请输入标准号', trigger: 'blur' },
    { validator: validateCodeUnique, trigger: 'blur' }
  ],
  publishDate: [{ required: true, message: '请输入发布日期', trigger: 'blur' }],
  implementationDate: [{ required: true, message: '请输入实施日期', trigger: 'blur' }],
  organization: [{ required: true, message: '请输入起草单位', trigger: 'blur' }],
  draftsman: [{ required: true, message: '请输入起草人', trigger: 'blur' }]
});

const standardDialog = reactive<DialogOption>({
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
const handleStandardSelectionChange = (selection: StandardVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
const getList = async () => {
  loading.value = true;
  const res = await listStandard(queryParams.value);
  standardList.value = res.data.records;
  total.value = res.data.total;
  loading.value = false;
};

//查询标准数据详情
const handleDetail = async (row?: StandardVO) => {
  updateOrView.value = true;
  standardDialog.visible = true;
  standardDialog.title = '原始数据详情';
  standardForm.value = row;
  authorList.value = JSON.parse(row.draftsmanJson);
};

//修改标准数据
const handleUpdate = (row?: StandardVO) => {
  standardDialog.visible = true;
  standardDialog.title = '修改标准数据';
  if(row?.draftsmanJson){
    authorList.value = JSON.parse(row.draftsmanJson);
  }else{
    authorList.value = [
      {
        index: 1,
        name: '',
        identity: '',
        location: undefined,
        id:undefined
      }
    ];
  }
  standardForm.value = row;
  updateOrView.value = false;
};

//新增标准数据
const handleAdd = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/standard/claim`,
    query: {
      type: 'add'
    }
  });
};

//删除标准数据
const handleDelete = async (row?: StandardVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  await delStandardData(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

const showBusinessDialog = ref(false);
const selectedAch = reactive<{ id: string }>({ id: '' });

import { nextTick } from 'vue';
import {UserVO} from "@/api/system/user/types";
import api from "@/api/system/user";
import useUserStore from "@/store/modules/user";

const handleShowBusiness = async (row: any) => {
  selectedAch.id = row.id;

  await nextTick(); // 等 selectedAch 更新完
  showBusinessDialog.value = true;     // 再打开 dialog

};


const submitForm = () => {
  standardForm.value.draftsman = draftsmanNames.value;
  standardFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      standardForm.value.draftsmanJson = JSON.stringify(authorList.value);
      await updateStandardData(standardForm.value).finally(() => (buttonLoading.value = false));
      proxy?.$modal.msgSuccess('操作成功');
      standardDialog.visible = false;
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
  standardDialog.visible = false;
};

/** 导入按钮操作 */
const handleImport = () => {
  upload.title = '标准导入';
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
  proxy?.download('/ach/standard/importTemplate', {}, `standard_template_${new Date().getTime()}.xlsx`);
};

const handleExport = async () => {
  proxy?.download('ach/standard/export', {
    ...queryParams.value
  }, `standard_${new Date().getTime()}.xlsx`);
};

/** 认领按钮操作 */
const handleClaim = (row?: any) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/standard/claim`,
    query: {
      id: row.id,
      type: 'claim'
    }
  });
};

/** 查看按钮操作 */
const handleView = (row?: StandardVO) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/standard/claim`,
    query: {
      id: row.id,
      type: 'view'
    }
  });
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
const getUserSelect = async () => {
  const res = await api.listUser();
  userOptions.value = res.rows;
};
onMounted(() => {
  // getUserSelect();
  getList();
});
</script>
