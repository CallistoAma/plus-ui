<template>
  <div class="p-2">
    <el-card shadow="hover" class="mb-4">
      <el-form ref="queryFormRef" :model="queryParams" :inline="true">
        <el-form-item label="单位" prop="unit">
          <el-input v-model="queryParams.unit" placeholder="请输入单位" clearable @keyup.enter="handleQuery"/>
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-select v-model="queryParams.type" placeholder="请选择类型" clearable @change="handleQuery">
            <el-option label="学会任职" value="学会任职"/>
            <el-option label="期刊任职" value="期刊任职"/>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:position:add']"  type="primary" plain icon="Plus" @click="handleAdd()">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button  v-hasPermi="['achievement:position:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button  v-hasPermi="['achievement:position:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()">删除
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Download" @click="importTemplate"
                       v-hasPermi="['achievement:position:downloadTemplate']">下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Top" @click="handleImport" v-hasPermi="['achievement:position:import']">
              导入
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button  v-hasPermi="['achievement:position:export']" type="warning" plain icon="Download" @click="handleExport()">导出
            </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="socialPositionList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center"/>
        <el-table-column label="单位" align="center" prop="unit"/>
        <el-table-column label="类型" align="center" prop="type"/>
        <el-table-column label="所在系部/科室" align="center" prop="department"/>
        <el-table-column label="任职时间" align="center" :formatter="dateFormatter2">
          <template #default="scope">
            {{scope.row.termStartTime}} --- {{scope.row.termEndTime}}
          </template>
        </el-table-column>
        <el-table-column label="认领状态" align="center" prop="claimState">
          <template #default="scope">
            <el-tag size="small" :type="getTagType(scope.row.claimState)">
              {{ getClaimStateDescription(scope.row.claimState) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center">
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
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize"
                  :total="total" @pagination="getList"/>
    </el-card>

    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1000px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="140px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-input v-model="form.unit"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="类型" prop="type">
              <el-select v-model="form.type" @change="handleTypeChange" :disabled="disabled">
                <el-option label="学会任职" value="学会任职"/>
                <el-option label="期刊任职" value="期刊任职"/>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="姓名（中文）" prop="nameCn">
              <el-input v-model="form.nameCn"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="姓名（英文）" prop="nameEn">
              <el-input v-model="form.nameEn"/>
            </el-form-item>
          </el-col>
        </el-row>
        <template v-if="form.type === '学会任职'">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="一级学会" prop="primarySociety">
                <el-input v-model="form.primarySociety"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="二级学会" prop="secondarySociety">
                <el-input v-model="form.secondarySociety"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="所在系部/科室" prop="department">
                <el-input v-model="form.department"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="当选时间" prop="electionTime">
                <el-date-picker v-model="form.electionTime" type="date" value-format="YYYY-MM-DD" placeholder="选择当选时间"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="当选届次" prop="electionTerm">
                <el-input v-model="form.electionTerm"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="学会职务" prop="societyPosition">
                <el-input v-model="form.societyPosition"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="任职时间" prop="termTime">
                <el-date-picker
                  v-model="form.termTime"
                  type="daterange"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                  range-separator="-"
                  value-format="YYYY-MM-DD"
                  unlink-panels
                  style="width: 100%;"
                />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="备注" prop="remarks">
                <el-input v-model="form.remarks" type="textarea"/>
              </el-form-item>
            </el-col>
          </el-row>
        </template>
        <template v-else>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="期刊类型" prop="journalType">
                <el-input v-model="form.journalType"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="期刊英文名称" prop="journalName">
                <el-input v-model="form.journalName"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="ISSN" prop="issn" >
                <el-input v-model="form.issn" placeholder="如果没有可填写无"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="eISSN" prop="eissn">
                <el-input v-model="form.eissn" placeholder="如果没有可填写无"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="职位（英文）" prop="positionEn">
                <el-input v-model="form.positionEn"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="所在系部/科室" prop="department">
                <el-input v-model="form.department"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="研究方向" prop="researchDirection">
                <el-input v-model="form.researchDirection"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="任职时间" prop="termTime">
                <el-date-picker v-model="form.termTime" type="daterange"
                                start-placeholder="开始日期"
                                end-placeholder="结束日期"
                                range-separator="-"
                                value-format="YYYY-MM-DD"
                                unlink-panels
                                style="width: 100%;"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="期刊官网编委会任职链接" prop="officialLink">
                <el-input v-model="form.officialLink"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="备注" prop="remarks">
                <el-input v-model="form.remarks" type="textarea"/>
              </el-form-item>
            </el-col>
          </el-row>
        </template>
      </el-form>
      <template #footer v-if="dialog.submitVisible">
        <el-button @click="dialog.visible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">提交</el-button>
      </template>
    </el-dialog>

    <!-- 用户导入对话框 -->
    <el-dialog v-model="upload.open" :title="upload.title" width="400px" append-to-body>
      <el-upload
        name="importFile"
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
  </div>
</template>

<script setup lang="ts">
import {ref, reactive, onMounted} from "vue";
import {
  getSocialPositionDetail,
  addSocialPosition,
  listSocialPositions,
  deleteSocialPositions,
  updateSocialPosition,
} from "@/api/achievement/info/socialPosition";
import {SocialPositionQuery, SocialPositionVO} from "@/api/achievement/info/socialPosition/type.js";
import {dateFormatter2} from "@/utils/formatTime";
import { globalHeaders } from '@/utils/request';
import {ClaimStateConfig, ClaimStateEnum} from "@/api/achievement/type";
import useUserStore from "@/store/modules/user";


const socialPositionList = ref<SocialPositionVO>();
const loading = ref(false);
const buttonLoading = ref(false);
const showSearch = ref(true);
const ids = ref<Array<number | string>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const {proxy} = getCurrentInstance() as ComponentInternalInstance;

const queryFormRef = ref<ElFormInstance>();
const formRef = ref<ElFormInstance>();
const disabled = ref(true);
const queryParams = ref<SocialPositionQuery>({
  pageNum: 1,
  pageSize: 10,
  unit: "",
  type: "",
});
const uploadRef = ref<ElUploadInstance>();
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
  url: import.meta.env.VITE_APP_BASE_API + '/ach/social/position/import'

});

const getClaimStateDescription = (claimState) => {
  return ClaimStateConfig[claimState]?.description || '未知状态';
};
// 根据状态返回标签类型
const getTagType = (claimState) => {
  return ClaimStateConfig[claimState]?.tagType || 'info';
};

const initFormData:SocialPositionVO = {
  id: null,
  unit: "",
  type: "期刊任职",
  nameCn: "",
  nameEn: "",
  primarySociety: "",
  secondarySociety: "",
  department: "",
  electionTime: null,
  electionTerm: "",
  societyPosition: "",
  journalType: "",
  journalName: "",
  issn: "",
  eissn: "",
  positionEn: "",
  researchDirection: "",
  officialLink: "",
  termTime: null,
  termStartTime: null,
  termEndTime: null,
  claimState:null,
  remarks: "",
};

const form = ref<SocialPositionVO>(initFormData);

const dialog = reactive<DialogOption>({
  visible: false,
  title: "",
  submitVisible: true,
});
const validateJournalFields = (rule, value, callback) => {
  if (form.value.type === "期刊任职" && !value) {
    callback(new Error(`${rule.field}不能为空`));
  } else {
    callback();
  }
};

const validateSocietyFields = (rule, value, callback) => {
  if (form.value.type === "学会任职" && !value) {
    callback(new Error(`${rule.field}不能为空`));
  } else {
    callback();
  }
};
const rules = {
  unit: [{ required: true, message: "单位不能为空", trigger: "blur" }],
  nameCn: [{ required: true, message: "姓名（中文）不能为空", trigger: "blur" }],
  nameEn: [{ required: true, message: "姓名（英文）不能为空", trigger: "blur" }],
  type: [{ required: true, message: "类型不能为空", trigger: "change" }],
  termTime: [{ type: 'array',required: true, message: "请选择任职时间范围", trigger: "change" }],
  journalType: [{  required: true, validator: validateJournalFields, message: "期刊类型不能为空", trigger: "blur" }],
  journalName: [{  required: true, validator: validateJournalFields, message: "期刊英文名称不能为空", trigger: "blur" }],
  issn: [{  required: true, validator: validateJournalFields, message: "ISSN不能为空", trigger: "blur" }],
  eissn: [{  required: true, validator: validateJournalFields, message: "eISSN不能为空", trigger: "blur" }],
  positionEn: [{  required: true, validator: validateJournalFields, message: "职位（英文）不能为空", trigger: "blur" }],
  researchDirection: [{  required: true, validator: validateJournalFields, message: "研究方向不能为空", trigger: "blur" }],
  officialLink: [{  required: true, validator: validateJournalFields, message: "期刊官网编委会任职链接不能为空", trigger: "blur" }],
  primarySociety: [{ required: true, validator: validateSocietyFields, message: "一级学会不能为空", trigger: "blur" }],
  secondarySociety: [{  required: true,validator: validateSocietyFields, message: "二级学会不能为空", trigger: "blur" }],
  department: [{ required: true,  message: "所在系部/科室不能为空", trigger: "blur" }],
  electionTime: [{  required: true,validator: validateSocietyFields, message: "当选时间不能为空", trigger: "blur" }],
  electionTerm: [{  required: true,validator: validateSocietyFields, message: "当选届次不能为空", trigger: "blur" }],
  societyPosition: [{  required: true,validator: validateSocietyFields, message: "学会职务不能为空", trigger: "blur" }],
};

watch(() => form.value.termTime, (newVal) => {
  if (Array.isArray(newVal) && newVal.length === 2) {
    form.value.termStartTime = newVal[0];
    form.value.termEndTime = newVal[1];
  } else {
    form.value.termStartTime = '';
    form.value.termEndTime = '';
  }
});

const getList = async () => {
  loading.value = true;
  const res = await listSocialPositions(queryParams.value);
  socialPositionList.value = res.rows;
  fillTermTime();
  total.value = res.total;
  loading.value = false;
};

const cancel = () => {
  reset();
  dialog.visible = false;
};

const reset = () => {
  form.value = { ...initFormData };
  formRef.value?.resetFields();
};
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

/** 多选框选中数据 */
const handleSelectionChange = (selection: SocialPositionVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const handleAdd = () => {
  // proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/info/social/claim`,
    query: {
      type: 'add'
    }
  });
};
const handleView = async (row) => {
  reset();
  form.value=row;
  fillTermTime();
  dialog.title = "查看社会任职项";
  dialog.visible = true;
  dialog.submitVisible = false;
};

const handleUpdate = async (row?:any) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getSocialPositionDetail(_id);
  disabled.value = true;
  form.value= res.data
  fillTermTime();
  dialog.title = "修改社会任职项";
  dialog.visible = true;
  dialog.submitVisible = true;
};
const handleClaim = (row?: any) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/info/social/claim`,
    query: {
      id: row.id,
      type: 'claim'
    }
  });
};
const submitForm = () => {
  formRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateSocialPosition(form.value).finally(() => (buttonLoading.value = false));
        proxy?.$modal.msgSuccess('修改成功');
      } else {
        await addSocialPosition(form.value).finally(() => (buttonLoading.value = false));
        proxy?.$modal.msgSuccess('新增成功');
      }
      dialog.visible = false;
      await getList();
    }
  });
};

const handleDelete = async (row?: SocialPositionVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  await proxy?.$modal.confirm('是否确认删除编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await deleteSocialPositions(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

/** 导入按钮操作 */
const handleImport = () => {
  upload.title = '社会任职导入';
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
  proxy?.download('/ach/social/position/importTemplate', {}, `social_template_${new Date().getTime()}.xlsx`);
};
const handleExport = () => {
  proxy?.download(
    '/ach/social/position/export',
    {
      ...queryParams.value
    },
    `social_${new Date().getTime()}.xlsx`
  );
};


const handleTypeChange = (value) => {
  if (value === "学会任职") {
    Object.assign(form, {
      journalType: "",
      journalName: "",
      issn: "",
      eissn: "",
      nameCn: "",
      nameEn: "",
      positionEn: "",
      researchDirection: "",
      officialLink: "",
    });
  } else {
    Object.assign(form, {
      nameCn: "",
      nameEn: "",
      primarySociety: "",
      secondarySociety: "",
      department: "",
      electionTime: null,
      electionTerm: "",
      societyPosition: "",
    });
  }
};
const fillTermTime = () => {
  if (form.value.termStartTime && form.value.termEndTime) {
    form.value.termTime = [form.value.termStartTime, form.value.termEndTime];
  } else {
    form.value.termTime = [];
  }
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
