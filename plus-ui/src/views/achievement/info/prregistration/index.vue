<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
<!--            <el-form-item label="归属部门" prop="department">-->
<!--              <el-tree-select-->
<!--                v-model="queryParams.department"-->
<!--                :data="deptOptions"-->
<!--                :props="{ value: 'id', label: 'label', children: 'children' }"-->
<!--                value-key="id"-->
<!--                placeholder="请选择归属部门"-->
<!--                check-strictly-->
<!--              />-->
<!--            </el-form-item>-->
             <el-form-item label="单位" prop="unit">
              <el-input v-model="queryParams.unit" placeholder="请输入单位" clearable
                        @keyup.enter="handleQuery"/>
            </el-form-item>
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="queryParams.projectName" placeholder="请输入项目名称" clearable
                        @keyup.enter="handleQuery"/>
            </el-form-item>
            <el-form-item label="项目来源" prop="projectSource">
              <el-select
                v-model="queryParams.projectSource"
                placeholder="请选择项目来源"
                clearable
                @change="handleQuery"
              >
                <el-option
                  v-for="option in projectSourceOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="项目类别" prop="projectCategory">
              <el-select
                v-model="queryParams.projectCategory"
                placeholder="请选择项目类别"
                clearable
                @change="handleQuery"
              >
                <el-option
                  v-for="option in projectCategoryOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>

<!--            <el-form-item label="项目状态" prop="projectStatus">-->
<!--              <el-select-->
<!--                v-model="queryParams.projectStatus"-->
<!--                placeholder="请选择项目状态"-->
<!--                clearable-->
<!--                @change="handleQuery"-->
<!--              >-->
<!--                <el-option-->
<!--                  v-for="option in projectStatusOptions"-->
<!--                  :key="option.dictCode"-->
<!--                  :label="option.dictLabel"-->
<!--                  :value="option.dictValue"-->
<!--                />-->
<!--              </el-select>-->
<!--            </el-form-item>-->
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
            <el-button v-hasPermi="['achievement:pr_registration:add']" type="primary" plain icon="Plus"
                       @click="handleAdd()">新增
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:pr_registration:edit']" type="success" plain icon="Edit"
                       :disabled="single" @click="handleUpdate()">修改
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:pr_registration:remove']" type="danger" plain icon="Delete"
                       :disabled="multiple" @click="handleDelete()">删除
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Download" @click="importTemplate"
                       v-hasPermi="['achievement:pr_registration:downloadTemplate']">下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Top" @click="handleImport" v-hasPermi="['achievement:pr_registration:import']">
              导入
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:pr_registration:export']" type="warning" plain icon="Download"
                       @click="handleExport()">导出
            </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="registrationList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
<!--        <el-table-column label="单位" align="center" prop="unit"/>-->
        <el-table-column label="项目名称" align="center" prop="projectName" width="350px"/>
        <el-table-column label="项目来源" align="center" prop="projectSource"/>
        <el-table-column label="项目类别" align="center" prop="projectCategory"/>
        <el-table-column label="项目编号" align="center" prop="projectNumber"/>
        <el-table-column label="负责人" align="center" prop="leader"/>
<!--        <el-table-column label="资助经费（万元）" align="center" prop="funding" />-->
<!--        <el-table-column label="牵头单位" align="center" prop="leadingUnit" />-->
<!--        <el-table-column label="合作单位" align="center" prop="cooperatingUnit"/>-->
        <el-table-column label="开始日期" align="center" prop="startDate" :formatter="dateFormatter2" width="120px"/>
        <el-table-column label="结束日期" align="center" prop="endDate" :formatter="dateFormatter2" width="120px"/>
<!--        <el-table-column label="项目状态" align="center" prop="projectStatus" v-hasPermi="['achievement:pr_registration:import']"/>-->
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
<!--            <el-button v-if="scope.row.claimState === ClaimStateEnum.FINISH || scope.row.claimState===ClaimStateEnum.ADMIN"-->
<!--                       icon="Histogram" size="small" link type="primary"-->
<!--                       @click="handleShowBusiness(scope.row)">关联项目</el-button>-->
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize"
                  :total="total" @pagination="getList"/>
    </el-card>

    <el-dialog v-model="dialog.visible" :title="dialog.title" width="950px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="135px">
        <el-row :gutter="20">
           <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-input v-model="form.unit" placeholder="请输入单位" clearable/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属系部" prop="departmentName">
<!--              <el-tree-select-->
<!--                v-model="form.department"-->
<!--                :data="deptOptions"-->
<!--                :props="{ value: 'id', label: 'label', children: 'children' }"-->
<!--                value-key="id"-->
<!--                placeholder="请选择所属系部"-->
<!--                check-strictly-->
<!--                @change="handleDeptChange"-->
<!--              />-->
              <el-input v-model="form.departmentName" placeholder="请输入所属系部" clearable/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="项目来源" prop="projectSource">
              <el-select
                v-model="form.projectSource"
                placeholder="请选择项目来源"
                clearable
              >
                <el-option
                  v-for="option in projectSourceOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目类别" prop="projectCategory">
              <el-select
                v-model="form.projectCategory"
                placeholder="请选择项目类别"
                clearable
              >
                <el-option
                  v-for="option in projectCategoryOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人" prop="leader">
              <el-input v-model="form.leader" placeholder="请输入负责人"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目编号" prop="projectNumber">
              <el-input v-model="form.projectNumber" placeholder="请输入项目编号"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="资助经费（万元）" prop="funding">
              <el-input-number v-model="form.funding" placeholder="请输入资助经费" style="width: 200px"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="外拨经费" prop="externalFund">
              <el-input v-model="form.externalFund" type="number" placeholder="请输入外拨经费（元）" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="form.projectName" placeholder="请输入项目名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12" v-hasPermi="['achievement:pr_registration:downloadTemplate']">
            <el-form-item label="项目状态" prop="projectStatus">
              <el-select
                v-model="form.projectStatus"
                placeholder="请选择项目状态"
                clearable
              >
                <el-option
                  v-for="option in projectStatusOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="牵头单位" prop="leadingUnit">
              <el-input v-model="form.leadingUnit" placeholder="请输入牵头单位"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合作单位" prop="cooperatingUnit">
              <el-input v-model="form.cooperatingUnit" placeholder="请输入合作单位"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="开始日期" prop="startDate">
              <el-date-picker v-model="form.startDate" type="date" value-format="YYYY-M-D"
                              placeholder="请选择开始日期"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束日期" prop="endDate">
              <el-date-picker v-model="form.endDate" type="date" value-format="YYYY-MM-DD"
                              placeholder="请选择结束日期"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="备注" prop="remarks">
              <el-input v-model="form.remarks" type="textarea" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer v-if="isEdit">
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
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

<!--    <el-dialog v-model="showBusinessDialog" title="成果关联项目详情" width="800px">-->
<!--      <AchBusinessList-->
<!--        v-if="showBusinessDialog"-->
<!--        :ach-type="AchievementTypeEnum.BOOK"-->
<!--        :original-id="selectedAch.id"-->
<!--      />-->
<!--    </el-dialog>-->
  </div>
</template>

<script setup lang="ts">
import {ref, reactive, onMounted} from 'vue';
import {
  getProjectRegistrationById,
  getProjectRegistrationList,
  addProjectRegistration,
  deleteProjectRegistration,
  editProjectRegistration
} from '@/api/achievement/info/prregistration';
import {dateFormatter2} from "@/utils/formatTime";
import {DeptVO} from '@/api/system/dept/types';
import api from "@/api/system/user";
import {getDicts} from "@/api/system/dict/data";
import {getDept} from "@/api/system/dept";
import { globalHeaders } from '@/utils/request';
import {AchievementTypeEnum, ClaimStateConfig, ClaimStateEnum} from "@/api/achievement/type";

const registrationList = ref([]);
const loading = ref(false);
const buttonLoading = ref(false);
const showSearch = ref(true);
const ids = ref<Array<number | string>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const deptOptions = ref<DeptVO[]>([]);
const formRef = ref<ElFormInstance>();
const isEdit = ref(true);
const {proxy} = getCurrentInstance() as ComponentInternalInstance;

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  department: '',
  projectSource: '',
  projectCategory: '',
  projectName: '',
  projectStatus: '',
  unit: ''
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
  url: import.meta.env.VITE_APP_BASE_API + '/ach/project/registration/import'

});

const getClaimStateDescription = (claimState) => {
  return ClaimStateConfig[claimState]?.description || '未知状态';
};
// 根据状态返回标签类型
const getTagType = (claimState) => {
  return ClaimStateConfig[claimState]?.tagType || 'info';
};
const form = reactive({
  id: null,
  unit: '',
  departmentName: '',
  projectSource: '',
  projectCategory: '',
  projectNumber: '',
  leader: '',
  projectName: '',
  funding: null,
  startDate: '',
  endDate: '',
  leadingUnit: '',
  cooperatingUnit: '',
  projectStatus: '',
  externalFund:undefined,
  claimState:undefined,
  remarks: ''
});
const projectCategoryOptions = ref([]);
const projectSourceOptions = ref([]);
const projectStatusOptions = ref([]);
const rules = {
  unit: [{required: true, message: '单位不能为空', trigger: 'blur'}],
  department: [{required: true, message: '所属系部不能为空', trigger: 'blur'}],
  projectSource: [{required: true, message: '项目来源不能为空', trigger: 'blur'}],
  projectCategory: [{required: true, message: '项目类别不能为空', trigger: 'blur'}],
  projectNumber: [{required: true, message: '项目编号不能为空', trigger: 'blur'}],
  leader: [{required: true, message: '负责人不能为空', trigger: 'blur'}],
  projectName: [{required: true, message: '项目名称不能为空', trigger: 'blur'}],
  funding: [{required: true, message: '资助经费不能为空', trigger: 'blur', type: 'number'}],
  startDate: [{required: true, message: '开始日期不能为空', trigger: 'change'}],
  endDate: [{required: true, message: '结束日期不能为空', trigger: 'change'}],
  leadingUnit: [{required: true, message: '牵头单位不能为空', trigger: 'blur'}],
  cooperatingUnit: [{required: true, message: '合作单位不能为空', trigger: 'blur'}],
  externalFund: [{required: true, message: '外拨经费不能为空', trigger: 'blur'}],
  // projectStatus: [{required: true, message: '项目状态不能为空', trigger: 'change'}]
};

const dialog = reactive({
  visible: false,
  title: ''
});

const getList = async () => {
  loading.value = true;
  const res = await getProjectRegistrationList(queryParams);
  registrationList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};

const resetQuery = () => {
  Object.keys(queryParams).forEach((key) => {
    if (key !== 'pageNum' && key !== 'pageSize') queryParams[key] = '';
  });
  handleQuery();
};

const handleAdd = () => {
  // proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/info/project/claim`,
    query: {
      type: 'add'
    }
  });
};
const reset = () => {
  // form.value = { ...initFormData };
  formRef.value?.resetFields();
};
const handleView = async (row?:any) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getProjectRegistrationById(_id);
  Object.assign(form, res.data);
  dialog.visible = true;
  isEdit.value = false;
  dialog.title = '查看项目';
};

const handleUpdate = async (row?:any) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getProjectRegistrationById(_id);
  Object.assign(form, res.data);
  isEdit.value = true;
  dialog.visible = true;
  dialog.title = '编辑项目';
};
const handleClaim = (row?: any) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/info/project/claim`,
    query: {
      id: row.id,
      type: 'claim'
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
const cancel = () => {
  dialog.visible = false;
  // reset();
};
//TODO:暂时需要等待具体的单位科室需求 暂不处理
async function handleDeptChange(value: number | string) {
  // // 调用接口获取部门详情
  // const res = await getDept(value);
  // // 检查接口返回值是否有效
  // if (!res || !res.data) {
  //   ElMessage.error('获取部门信息失败');
  //   return;
  // }
  // // 拿到祖先节点字符串，形如 "0,100,101"
  // const ancestors = res.data.ancestors;
  // // 以逗号分隔字符串，生成数组
  // const ancestorArray = ancestors.split(',');
  // let rootDeptId = ancestorArray[1];
  // if(ancestorArray.length < 1){
  //   rootDeptId = ancestorArray[0];
  // }
  // const rootDeptRes = await getDept(rootDeptId);
  // form.unit = rootDeptRes.data.deptName + ',' + res.data.deptName;
}

// 提交表单
const submitForm = async () => {
  buttonLoading.value = true;
  try {
    const valid = await formRef.value.validate();
    if (valid) {
      if (form.id) await editProjectRegistration(form);
      else await addProjectRegistration(form);
      ElMessage.success("操作成功！");
      dialog.visible = false;
      await getList();
    }
  } finally {
    buttonLoading.value = false;
  }
};
const handleSelectionChange = (selection: any[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
const handleDelete = async (row?: any) => {
  const prIds = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  await proxy?.$modal.confirm('是否确认删除记录编号为"' + prIds + '"的数据项？');
  await deleteProjectRegistration(prIds);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};


const initTreeData = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
};

const initDictData = async () => {
  getDicts("pro_registration_category").then(res => {
    projectCategoryOptions.value = res.data;
  });
  getDicts("pro_registration_source").then(res => {
    projectSourceOptions.value = res.data;
  });
  getDicts("pro_registration_status").then(res => {
    projectStatusOptions.value = res.data;
  });

};

/** 导入按钮操作 */
const handleImport = () => {
  upload.title = '项目信息导入';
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
  proxy?.download('/ach/project/registration/importTemplate', {}, `registration_template_${new Date().getTime()}.xlsx`);
};

const handleExport = () => {
  proxy?.download(
    '/ach/project/registration/export',
    {
      ...queryParams
    },
    `registration_${new Date().getTime()}.xlsx`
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
  initTreeData();
  initDictData();
});
</script>
