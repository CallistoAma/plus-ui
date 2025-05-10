<template>
  <div class="p-2">
    <!-- Search Panel -->
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="机构名称" prop="name">
              <el-input v-model="queryParams.name" placeholder="请输入机构名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="依托单位" prop="name">
              <el-input v-model="queryParams.name" placeholder="请输入依托单位" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="负责人" prop="leader">
              <el-input v-model="queryParams.leader" placeholder="请输入负责人" clearable @keyup.enter="handleQuery" />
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
            <el-button v-hasPermi="['achievement:researchPlatform:add']" type="primary" plain icon="Plus"
                       @click="handleAdd">新增
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:researchPlatform:edit']" type="success" plain icon="Edit"
                       :disabled="single" @click="handleUpdate">修改
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:researchPlatform:remove']" type="danger" plain icon="Delete"
                       :disabled="multiple" @click="handleDelete">删除
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Download" @click="importTemplate"
                       v-hasPermi="['achievement:researchPlatform:downloadTemplate']">下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Top" @click="handleImport"
                       v-hasPermi="['achievement:researchPlatform:import']">
              导入
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:researchPlatform:export']" type="warning" plain icon="Download"
                       @click="handleExport()">导出
            </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="platformList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="机构名称" align="center" prop="name" />
        <el-table-column label="依托单位" align="center" prop="affiliatedUnit" />
        <el-table-column label="所在院系所" align="center" prop="department" />
        <el-table-column label="批准部门" align="center" prop="approvalDepartment" />
        <el-table-column label="负责人" align="center" prop="leader" />
        <el-table-column label="批准时间" align="center" prop="approvalDate" />
        <el-table-column label="认领状态" align="center" prop="claimState">
          <template #default="scope">
            <el-tag size="small" :type="getTagType(scope.row.claimState)">
              {{ getClaimStateDescription(scope.row.claimState) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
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
                  :total="total" @pagination="getList" />
    </el-card>

    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1000px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="机构名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入机构名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="依托单位" prop="affiliatedUnit">
              <el-select v-model="form.affiliatedUnit" placeholder="请选择依托单位" clearable filterable
                         allow-create
                         default-first-option>
                <el-option v-for="unit in affiliatedUnits" :key="unit" :label="unit" :value="unit" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="所在院系所" prop="department">
              <template v-if="isMedicalSchool">
                <el-cascader
                  style="width: 100%;"
                  :options="medicalSchoolOptions"
                  :props="{ checkStrictly: true }"
                  :model-value="departmentCascaderValue"
                  placeholder="请选择所在院系所"
                  @change="handleDepartmentChange"
                />
              </template>
              <template v-else>
                <el-input v-model="form.department" placeholder="请输入所在院系所" />
              </template>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批准部门" prop="approvalDepartment">
              <el-input v-model="form.approvalDepartment" placeholder="请输入批准部门" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="负责人" prop="leader">
              <el-input v-model="form.leader" placeholder="请输入负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批准时间" prop="approvalDate">
              <el-date-picker v-model="form.approvalDate" type="date" value-format="YYYY-MM-DD"
                              placeholder="请选择批准时间" />
            </el-form-item>
          </el-col>
        </el-row>
        <div v-for="(assessment, index) in assessmentList" :key="index" class="author-row">
          <el-row  :gutter="20">
              <el-col :span="12">
                <el-form-item label="考核年份" prop="assessmentYear">
                  <el-date-picker v-model="assessment.year" type="year" value-format="YYYY"
                                  placeholder="请选择考核年份" />
                  &nbsp;&nbsp;&nbsp;&nbsp;
                  <el-button @click="removeAssessment(index)" type="danger" icon="el-icon-delete" />
                  <el-button @click="addAssessment" type="primary" icon="el-icon-plus"></el-button>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="考核结果" prop="assessmentResult">
                  <el-input v-model="assessment.result" placeholder="请输入考核结果" />
                </el-form-item>
              </el-col>
          </el-row>
        </div>
        <el-form-item label="备注" prop="remarks">
          <el-input v-model="form.remarks" type="textarea" placeholder="请输入备注" />
        </el-form-item>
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
import { ref, reactive, onMounted } from 'vue';
import {
  getResearchPlatformList,
  getResearchPlatformDetail,
  addResearchPlatform,
  updateResearchPlatform,
  deleteResearchPlatform
} from '@/api/achievement/info/researchPlatform';
import { ElCol, ElFormItem, ElInput, ElMessageBox, ElRow } from 'element-plus';
import { ResearchPlatformQuery, ResearchPlatformVO } from '@/api/achievement/info/researchPlatform/type.js';
import { globalHeaders } from '@/utils/request';
import {ClaimStateConfig, ClaimStateEnum} from "@/api/achievement/type";
import useUserStore from "@/store/modules/user";

const platformList = ref([]);
const loading = ref(false);
const buttonLoading = ref(false);
const showSearch = ref(true);
const ids = ref<Array<number | string>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const queryFormRef = ref<ElFormInstance>();
const formRef = ref<ElFormInstance>();

const queryParams = ref<ResearchPlatformQuery>({
  pageNum: 1,
  pageSize: 10,
  name: '',
  leader: '',
  department: '',
  affiliatedUnit: ''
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
  url: import.meta.env.VITE_APP_BASE_API + '/ach/research/platform/import'

});
const getClaimStateDescription = (claimState) => {
  return ClaimStateConfig[claimState]?.description || '未知状态';
};
// 根据状态返回标签类型
const getTagType = (claimState) => {
  return ClaimStateConfig[claimState]?.tagType || 'info';
};

const initFormData: ResearchPlatformVO = {
  id: null,
  name: '',
  affiliatedUnit: '',
  department: '',
  approvalDepartment: '',
  leader: '',
  approvalDate: '',
  assessment:'',
  remarks: '',
  claimState:null
};
const form = ref<ResearchPlatformVO>(initFormData);
const assessmentList = ref([
  {
    index: 0,
    year: '',
    result: ''
  }
]);

// 添加新的作者行
const addAssessment = () => {
  assessmentList.value.push({
    index: assessmentList.value.length + 1,
    year: '',
    result: ''
  });
};

// 删除某一行作者信息
const removeAssessment = (index) => {
  if (assessmentList.value.length === 1) {
    ElMessage.warning('至少保留一行考核信息');
    return;
  }
  assessmentList.value.splice(index, 1);
  // 更新排序
  assessmentList.value.forEach((item, idx) => {
    item.index = idx + 1;
  });
};

const rules = {
  name: [{ required: true, message: '机构名称不能为空', trigger: 'blur' }],
  affiliatedUnit: [{ required: true, message: '依托单位不能为空', trigger: 'blur' }],
  department: [{ required: true, message: '所在院系所不能为空', trigger: 'blur' }],
  approvalDepartment: [{ required: true, message: '批准部门不能为空', trigger: 'blur' }],
  approvalDate: [{ required: true, message: '批准时间不能为空', trigger: 'blur' }],
  leader: [{ required: true, message: '负责人不能为空', trigger: 'blur' }],
};
const affiliatedUnits = [
  '厦门大学医学院', '附属翔安医院', '附属第一医院', '附属中山医院', '附属厦门眼科中心',
  '附属东南医院', '附属东方医院', '附属成功医院', '附属福州第二医院',
  '附属心血管病医院', '附属妇女儿童医院', '附属龙岩中医院',
  '厦门市中医院', '厦门市仙岳医院', '厦门市儿童医院',
  '厦门市口腔医院', '厦门长庚医院'
]

const medicalSchoolOptions = [
  {
    value: '系部中心',
    label: '系部中心',
    children: [
      { value: '基础医学部', label: '基础医学部' },
      { value: '中医系', label: '中医系' },
      { value: '护理系', label: '护理系' },
      { value: '口腔医学系', label: '口腔医学系' },
      { value: '抗癌研究中心', label: '抗癌研究中心' },
      { value: '创新单元', label: '创新单元' },
      { value: '国家大数据研究院', label: '国家大数据研究院' },
      { value: '眼科研究所', label: '眼科研究所' },
      { value: '神经科学研究所', label: '神经科学研究所' },
      { value: '生殖中心', label: '生殖中心' },
      { value: '器官移植研究所', label: '器官移植研究所' }
    ]
  },
  {
    value: '学院行政',
    label: '学院行政',
    children: [
      { value: '学院办公室', label: '学院办公室' },
      { value: '党务办公室', label: '党务办公室' },
      { value: '人事办公室', label: '人事办公室' },
      { value: '教务办公室', label: '教务办公室' },
      { value: '研究生办公室', label: '研究生办公室' },
      { value: '科研办公室', label: '科研办公室' },
      { value: 'MBBS中心', label: 'MBBS中心' },
      { value: '团委', label: '团委' }
    ]
  },
  {
    value: '教学科研辅助中心',
    label: '教学科研辅助中心',
    children: [
      { value: '科研服务中心', label: '科研服务中心' },
      { value: '实验服务中心', label: '实验服务中心' },
      { value: '临床技能中心', label: '临床技能中心' },
      { value: '基础实验教学中心', label: '基础实验教学中心' }
    ]
  }
]

const isMedicalSchool = computed(() => form.value.affiliatedUnit === '厦门大学医学院')

watch(() => form.value.affiliatedUnit, (newVal) => {
  if (newVal !== '厦门大学医学院') {
    form.value.department = ''
  }
})

const handleDepartmentChange = (val: string[]) => {
  form.value.department = val.join('/')
}
// 显示用的值（string => array）
const departmentCascaderValue = computed(() => {
  return form.value.department ? form.value.department.split('/') : []
})


const dialog = reactive<DialogOption>({
  visible: false,
  title: '',
  submitVisible: true,
});

const getList = async () => {
  loading.value = true;
  const res = await getResearchPlatformList(queryParams.value);
  platformList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
const reset = () => {
  form.value = { ...initFormData };
  formRef.value?.resetFields();
};
const cancel = () => {
  reset();
  dialog.visible = false;
};
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

const handleSelectionChange = (selection: ResearchPlatformVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
const handleAdd = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/info/platform/claim`,
    query: {
      type: 'add'
    }
  });
};
const handleView = async (row) => {
  reset();
  form.value=row;
  if(form.value.assessment){
    assessmentList.value = JSON.parse(form.value.assessment);
  }else{
    assessmentList.value = [
      {
        index: 0,
        year: '',
        result: ''
      }
    ];
  }
  dialog.title = "查看科研平台信息";
  dialog.visible = true;
  dialog.submitVisible = false;
};
const handleUpdate = async (row?: any) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getResearchPlatformDetail(_id);
  if(res.data.assessment){
    assessmentList.value = JSON.parse(res.data.assessment);
  }else{
    assessmentList.value = [
      {
        index: 0,
        year: '',
        result: ''
      }
    ];
  }
  form.value = res.data;
  dialog.visible = true;
  dialog.title = '编辑科研平台信息';
  dialog.submitVisible = true;
};
const handleClaim = (row?: any) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/info/platform/claim`,
    query: {
      id: row.id,
      type: 'claim'
    }
  });
};
const submitForm = () => {
  formRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      form.value.assessment = JSON.stringify(assessmentList.value);
      buttonLoading.value = true;
      if (form.value.id) {
        await updateResearchPlatform(form.value).finally(() => (buttonLoading.value = false));
        proxy?.$modal.msgSuccess('修改成功');
      } else {
        await addResearchPlatform(form.value).finally(() => (buttonLoading.value = false));
        proxy?.$modal.msgSuccess('新增成功');
      }
      dialog.visible = false;
      await getList();
    }
  });
};

const handleDelete = async (row?: ResearchPlatformVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  await proxy?.$modal.confirm('是否确认删除测试单编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await deleteResearchPlatform(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导入按钮操作 */
const handleImport = () => {
  upload.title = '科研平台导入';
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
  proxy?.download('/ach/research/platform/importTemplate', {}, `research_template_${new Date().getTime()}.xlsx`);
};
const handleExport = () => {
  proxy?.download(
    '/ach/research/platform/export',
    {
      ...queryParams.value
    },
    `platform_${new Date().getTime()}.xlsx`
  );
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
