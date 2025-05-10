<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="会议名称" prop="meetingName">
              <el-input v-model="queryParams.meetingName" placeholder="请输入会议名称" clearable
                        @keyup.enter="handleQuery"/>
            </el-form-item>
            <el-form-item label="会议类型" prop="meetingType">
              <el-select v-model="queryParams.meetingType" placeholder="请选择会议类型" clearable @change="handleQuery">
                <el-option
                  v-for="option in meetingTypeOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="会议模式" prop="meetingMode">
              <el-select v-model="queryParams.meetingMode" placeholder="请选择" @change="handleQuery" clearable>
                <el-option
                  v-for="option in meetingCodeOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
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

    <!-- Data Table -->
    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:meeting:add']" type="primary" plain icon="Plus" @click="handleAdd">
              新增
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:meeting:edit']" type="success" plain icon="Edit" :disabled="single"
                       @click="handleUpdate">修改
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:meeting:remove']" type="danger" plain icon="Delete"
                       :disabled="multiple" @click="handleDelete">删除
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Download" @click="importTemplate"
                       v-hasPermi="['achievement:meeting:downloadTemplate']">下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Top" @click="handleImport" v-hasPermi="['achievement:meeting:import']">
              导入
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['achievement:meeting:export']" type="warning" plain icon="Download"
                       @click="handleExport()">导出
            </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="meetingList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center"/>
        <el-table-column label="会议名称" align="center" prop="meetingName"/>
        <el-table-column label="会议时间" align="center" prop="meetingTime" :formatter="dateFormatter2"/>
        <el-table-column label="地点（国家）" align="center" prop="locationCountry"/>
        <el-table-column label="地点（城市）" align="center" prop="locationCity"/>
        <el-table-column label="是否国际会议" align="center" prop="isInternational">
          <template #default="{row}">
            <span>{{ row.isInternational === 1 ? '是' : '否' }}</span>
          </template>
        </el-table-column>
        <el-table-column label="会议类型" align="center" prop="meetingType"/>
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
                  :total="total" @pagination="getList"/>
    </el-card>

    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1000px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="会议名称" prop="meetingName">
              <el-input v-model="form.meetingName" placeholder="请输入会议名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="会议时间" prop="meetingTime">
              <el-date-picker v-model="form.meetingTime" type="date" value-format="YYYY-MM-DD"
                              placeholder="请选择会议时间"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="地点（国家）" prop="locationCountry">
              <el-input v-model="form.locationCountry" placeholder="请输入国家"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="地点（城市）" prop="locationCity">
              <el-input v-model="form.locationCity" placeholder="请输入城市"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="是否国际会议" prop="isInternational">
              <el-select v-model="form.isInternational" placeholder="请选择">
                <el-option label="是" :value="1"/>
                <el-option label="否" :value="0"/>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="会议模式" prop="meetingMode">
              <el-select v-model="form.meetingMode" placeholder="请选择">
                <el-option
                  v-for="option in meetingCodeOptions"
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
            <el-form-item label="会议类型" prop="meetingType">
              <el-select
                v-model="form.meetingType"
                placeholder="请选择会议类型"
                clearable
              >
                <el-option
                  v-for="option in meetingTypeOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item v-if="form.meetingType !== '参会'" label="主办单位" prop="organizer">
              <el-input v-model="form.organizer" placeholder="请输入主办单位"/>
            </el-form-item>
            <el-form-item v-if="form.meetingType === '参会'" label="参会人" prop="attendeeName">
              <el-input v-model="form.attendeeName" placeholder="请输入参会人"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item v-if="form.meetingType !== '参会'" label="承办单位" prop="undertaker">
              <el-input v-model="form.undertaker" placeholder="请输入承办单位"/>
            </el-form-item>
            <el-form-item v-if="form.meetingType === '参会'" label="报告题目" prop="reportTitle">
              <el-input v-model="form.reportTitle" placeholder="请输入报告题目"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item v-if="form.meetingType !== '参会'" label="参会人数" prop="participantsNumber">
              <el-input-number v-model="form.participantsNumber" placeholder="请输入参会人数" style="width: 200px"/>
            </el-form-item>
            <el-form-item v-if="form.meetingType === '参会'" label="备注" prop="remarks">
              <el-input v-model="form.remarks" type="textarea" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item v-if="form.meetingType !== '参会'" label="填写人" prop="filler">
              <el-input v-model="form.filler" placeholder="请输入填写人" style="width: 200px"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item v-if="form.meetingType === '协办'" label="协办单位" prop="coOrganizer">
              <el-input v-model="form.coOrganizer"  placeholder="请输入协办单位"/>
            </el-form-item>
            <el-form-item v-if="form.meetingType !== '参会'&&form.meetingType !== '协办'" label="备注" prop="remarks">
              <el-input v-model="form.remarks" type="textarea" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item v-if="form.meetingType === '协办'" label="备注" prop="remarks">
              <el-input v-model="form.remarks" type="textarea" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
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
          <i-ep-upload-filled/>
        </el-icon>
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <template #tip>
          <div class="text-center el-upload__tip">
            <div class="el-upload__tip">
              <el-checkbox v-model="upload.isReview"/>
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
import {ref, reactive, onMounted} from 'vue';
import {
  listMeetingInfo,
  getMeetingInfo,
  addMeetingInfo,
  updateMeetingInfo,
  deleteMeetingInfo
} from '@/api/achievement/info/meetingInfo';
import {MeetingInfoQuery, MeetingInfoVO} from "@/api/achievement/info/meetingInfo/type";
import {dateFormatter2} from "@/utils/formatTime";
import {getDicts} from "@/api/system/dict/data";
import {globalHeaders} from '@/utils/request';
import {ClaimStateConfig, ClaimStateEnum} from "@/api/achievement/type";
import {ElCol} from "element-plus";
import useUserStore from "@/store/modules/user";

const meetingList = ref<MeetingInfoVO>([]);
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

const queryParams = ref<MeetingInfoQuery>({
  pageNum: 1,
  pageSize: 10,
  meetingName: '',
  meetingType: '',
  meetingMode: ''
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
  url: import.meta.env.VITE_APP_BASE_API + '/ach/meeting/info/import'

});
const getClaimStateDescription = (claimState) => {
  return ClaimStateConfig[claimState]?.description || '未知状态';
};
// 根据状态返回标签类型
const getTagType = (claimState) => {
  return ClaimStateConfig[claimState]?.tagType || 'info';
};
const initFormData: MeetingInfoVO = {
  id: null,
  meetingName: '',
  meetingTime: '',
  locationCountry: '', // 地点（国家）
  locationCity: '', // 地点（城市）
  isInternational: undefined,
  meetingType: '',
  organizer: '',
  undertaker: '',
  participantsNumber: null,
  attendeeName: '',
  reportTitle: '',
  remarks: '',
  meetingMode: '',
  coOrganizer: '',
  claimState: null,
  filler: ''
};

const form = ref<MeetingInfoVO>(initFormData);

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const meetingTypeOptions = ref([]);
const meetingCodeOptions = ref([]);
const validateOrganizerFields = (rule, value, callback) => {
  if (form.value.meetingType !== '参会' && !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};

const validateParticipantFields = (rule, value, callback) => {
  if (form.value.meetingType === '参会' && !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
const validateCoFields = (rule, value, callback) => {
  if (form.value.meetingType === '协办' && !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
const rules = {
  meetingName: [{required: true, message: '会议名称不能为空', trigger: 'blur'}],
  meetingTime: [{required: true, message: '会议时间不能为空', trigger: 'blur'}],
  meetingType: [{required: true, message: '会议类型不能为空', trigger: 'change'}],
  locationCountry: [{required: true, message: '地点（国家）不能为空', trigger: 'blur'}],
  locationCity: [{required: true, message: '地点（城市）不能为空', trigger: 'blur'}],
  isInternational: [{required: true, message: '是否国际会议不能为空', trigger: 'change'}],
  meetingMode: [{required: true, message: '会议模式不能为空', trigger: 'change'}],
  filler: [{required: true, validator: validateOrganizerFields, message: '填写人不能为空', trigger: 'blur'}],
  organizer: [{required: true, validator: validateOrganizerFields, message: '主办单位不能为空', trigger: 'blur'}],
  coOrganizer: [{required: true, validator: validateCoFields, message: '协办单位不能为空', trigger: 'blur'}],
  undertaker: [{required: true, validator: validateOrganizerFields, message: '承办单位不能为空', trigger: 'blur'}],
  participantsNumber: [{
    required: true,
    validator: validateOrganizerFields,
    message: '参会人数不能为空',
    trigger: 'blur'
  }],
  attendeeName: [{required: true, validator: validateParticipantFields, message: '参会人不能为空', trigger: 'blur'}],
  reportTitle: [{required: true, validator: validateParticipantFields, message: '报告题目不能为空', trigger: 'blur'}],
};

const getList = async () => {
  loading.value = true;
  const res = await listMeetingInfo(queryParams.value);
  meetingList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
const cancel = () => {
  reset();
  dialog.visible = false;
};
const reset = () => {
  form.value = {...initFormData};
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

const handleSelectionChange = (selection: MeetingInfoVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};
const handleView = async (row) => {
  reset();
  form.value = row;
  dialog.title = "查看会议信息";
  dialog.visible = true;
  dialog.submitVisible = false;
};
const handleAdd = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/info/meeting/claim`,
    query: {
      type: 'add'
    }
  });
};

const handleUpdate = async (row) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getMeetingInfo(_id);
  form.value = res.data;
  dialog.visible = true;
  dialog.title = '编辑会议信息';
  dialog.submitVisible = true;
};
const handleClaim = (row?: any) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/info/meeting/claim`,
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
        await updateMeetingInfo(form.value).finally(() => (buttonLoading.value = false));
        proxy?.$modal.msgSuccess('修改成功');
      } else {
        await addMeetingInfo(form.value).finally(() => (buttonLoading.value = false));
        proxy?.$modal.msgSuccess('新增成功');
      }
      dialog.visible = false;
      await getList();
    }
  });
};

const handleDelete = async (row?: MeetingInfoVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  await proxy?.$modal.confirm('是否确认删除测试单编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await deleteMeetingInfo(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
/** 导入按钮操作 */
const handleImport = () => {
  upload.title = '会议信息导入';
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
  proxy?.download('/ach/meeting/info/importTemplate', {}, `meeting_template_${new Date().getTime()}.xlsx`);
};
const handleExport = () => {
  proxy?.download(
    '/ach/meeting/info/export',
    {
      ...queryParams.value
    },
    `meeting_${new Date().getTime()}.xlsx`
  );
};

const initDictData = async () => {
  getDicts("meeting_info_code").then(res => {
    meetingCodeOptions.value = res.data;
  });
  getDicts("meeting_info_type").then(res => {
    meetingTypeOptions.value = res.data;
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
onMounted(() => {
  getList();
  initDictData();
});
</script>
