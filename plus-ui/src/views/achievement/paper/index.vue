<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="search">
        <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="85px">
          <el-form-item label="单位" prop="unit">
            <el-input v-model="queryParams.unit" placeholder="请输入单位名字" clearable @keyup.enter="handleQuery" />
          </el-form-item>
          <el-form-item label="系部中心" prop="departmentCenter">
            <el-input v-model="queryParams.departmentCenter" placeholder="请输入系部中心" clearable @keyup.enter="handleQuery" />
          </el-form-item>
          <el-form-item label="论文名称" prop="paperTitle">
            <el-input v-model="queryParams.paperTitle" placeholder="请输入论文名称" clearable @keyup.enter="handleQuery" />
          </el-form-item>

          <el-form-item label="刊物名称" prop="journalName">
            <el-input v-model="queryParams.journalName" placeholder="请输入刊物名称" clearable @keyup.enter="handleQuery" />
          </el-form-item>
          <el-form-item label="期刊类型" prop="journalType">
            <el-input v-model="queryParams.journalType" placeholder="请输入期刊类型" clearable @keyup.enter="handleQuery" />
          </el-form-item>
          <el-form-item label="中科院分区" prop="jcrCategory">
            <el-select v-model="queryParams.jcrCategory" placeholder="请选择中科院分区" clearable @change="handleQuery">
              <el-option label="1" :value="1"></el-option>
              <el-option label="2" :value="2"></el-option>
              <el-option label="3" :value="3"></el-option>
              <el-option label="4" :value="4"></el-option>
              <el-option label="无分类" :value="null"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="顶刊" prop="isTopJournal">
            <el-select v-model="queryParams.isTopJournal" placeholder="请选择" clearable @change="handleQuery">
              <el-option label="是" :value="1"></el-option>
              <el-option label="否" :value="0"></el-option>
            </el-select>
          </el-form-item>
          <!--          <el-form-item label="第一单位厦大" prop="isFirstUnitXmu" style="width: 350px">-->
          <!--            <el-select v-model="queryParams.isFirstUnitXmu" placeholder="请选择" clearable @change="handleQuery">-->
          <!--              <el-option label="是" :value="1"></el-option>-->
          <!--              <el-option label="否" :value="0"></el-option>-->
          <!--            </el-select>-->
          <!--          </el-form-item>-->
          <!--          <el-form-item label="第一单位有厦大医学院" prop="isFirstUnitXmuMedical" style="width: 350px">-->
          <!--            <el-select v-model="queryParams.isFirstUnitXmuMedical" placeholder="请选择" clearable @change="handleQuery">-->
          <!--              <el-option label="是" :value="1"></el-option>-->
          <!--              <el-option label="否" :value="0"></el-option>-->
          <!--            </el-select>-->
          <!--          </el-form-item>-->
          <!--          <el-form-item label="我校唯一通讯单位" prop="isXmuOnlyCorrespondingUnit" style="width: 350px">-->
          <!--            <el-select v-model="queryParams.isXmuOnlyCorrespondingUnit" placeholder="请选择" clearable-->
          <!--                       @change="handleQuery">-->
          <!--              <el-option label="是" :value="1"></el-option>-->
          <!--              <el-option label="否" :value="0"></el-option>-->
          <!--            </el-select>-->
          <!--          </el-form-item>-->
<!--          增加一个影响因子范围-->

          <el-form-item label="境外合作" prop="isInternationalCollaboration">
            <el-select v-model="queryParams.isInternationalCollaboration" placeholder="请选择" clearable @change="handleQuery">
              <el-option label="是" :value="1"></el-option>
              <el-option label="否" :value="0"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="作者类别" prop="authorCategory">
            <el-select v-model="queryParams.authorCategory" placeholder="请选择" clearable @change="handleQuery">
              <el-option label="第一作者" value="第一作者"></el-option>
              <el-option label="通讯作者" value="通讯作者"></el-option>
              <el-option label="参与作者" value="参与作者"></el-option>
              <el-option label="共同第一作者" value="共同第一作者"></el-option>
              <el-option label="共同通讯作者" value="共同通讯作者"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="作者名字" prop="authorName">
            <el-input v-model="queryParams.authorName" placeholder="请输入作者名字" @keyup.enter="handleQuery" />
          </el-form-item>
          <el-form-item>
            <el-col :span="11">
              <el-form-item label="影响因子" prop="impactFactorMin">
                <el-input v-model="queryParams.impactFactorMin" placeholder="请输入最小影响因子" clearable @keyup.enter="handleQuery" />
              </el-form-item>
            </el-col>
            -------
            <el-col :span="11">
              <el-form-item prop="impactFactorMax">
                <el-input v-model="queryParams.impactFactorMax" placeholder="请输入最大影响因子" clearable @keyup.enter="handleQuery" />
              </el-form-item>
            </el-col>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
            <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
    </transition>

    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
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
            <el-button type="primary" icon="Download" @click="importTemplate" v-hasPermi="['achievement:paper:downloadTemplate']"
              >下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" plain icon="Upload" v-hasPermi="['achievement:paper_handle:import']" @click="handleImport"
              >导入收录数据
            </el-button>
          </el-col>

          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" v-hasPermi="['achievement:paper_handle:export']" @click="handleExport">导出 </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="handleList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="论文名称" align="center" width="400" prop="paperTitle" fixed />
<!--        <el-table-column label="单位" align="center" prop="unit" />-->
        <el-table-column label="系部中心" align="center" prop="departmentCenter" />

<!--        <el-table-column label="是否顶刊" align="center" prop="isTopJournal">-->
<!--          <template #default="scope">-->
<!--            {{ scope.row.isTopJournal ? '是' : '否' }}-->
<!--          </template>-->
<!--        </el-table-column>-->
<!--        <el-table-column label="文献类型" align="center" prop="documentType" />-->
<!--        <el-table-column label="JCR大类" align="center" prop="jcrCategory" />-->
<!--        <el-table-column label="影响因子" align="center" prop="impactFactor" />-->
<!--        <el-table-column label="文章第一单位是否厦门大学" align="center" prop="isFirstUnitXmu">-->
<!--          <template #default="scope">-->
<!--            {{ scope.row.isFirstUnitXmu ? '是' : '否' }}-->
<!--          </template>-->
<!--        </el-table-column>-->
<!--        <el-table-column label="文章第一单位内是否有厦门大学医学院" align="center" prop="isFirstUnitXmuMedical">-->
<!--          <template #default="scope">-->
<!--            {{ scope.row.isFirstUnitXmuMedical ? '是' : '否' }}-->
<!--          </template>-->
<!--        </el-table-column>-->
<!--        <el-table-column label="是否我校唯一通讯单位" align="center" prop="isXmuOnlyCorrespondingUnit">-->
<!--          <template #default="scope">-->
<!--            {{ scope.row.isXmuOnlyCorrespondingUnit ? '是' : '否' }}-->
<!--          </template>-->
<!--        </el-table-column>-->
<!--        <el-table-column label="是否境外合作" align="center" prop="isInternationalCollaboration">-->
<!--          <template #default="scope">-->
<!--            {{ scope.row.isInternationalCollaboration ? '是' : '否' }}-->
<!--          </template>-->
<!--        </el-table-column>-->
        <el-table-column label="第一作者" align="center" prop="firstAuthors" width="150"/>
        <el-table-column label="第一作者单位" align="center" prop="firstAuthorsUnits" width="300" />
        <el-table-column label="通讯作者" align="center" prop="correspondingAuthors" width="300" />
        <el-table-column label="通讯作者单位" align="center" prop="correspondingAuthorsUnits" width="400" />
        <el-table-column label="刊物名称" align="center" prop="journalName" width="200" />
        <el-table-column label="期刊类型" align="center" prop="journalType" />
        <el-table-column label="所有作者" align="center" width="400" prop="allAuthors" />
        <el-table-column label="发表年份" align="center" prop="publicationYear" />
        <el-table-column label="发表月份" align="center" prop="publicationMonth" />
        <el-table-column label="卷号" align="center" prop="volume" />
        <el-table-column label="期号" align="center" prop="issue" />
        <el-table-column label="起始页码" align="center" prop="startPage" />
        <el-table-column label="结束页码" align="center" prop="endPage" />
        <el-table-column label="DOI" align="center" width="300" prop="doi" />
        <el-table-column label="WOS" align="center" width="150" prop="wos" />
        <el-table-column label="ISSN" align="center" width="130" prop="issn" />
        <el-table-column label="备注" align="center" prop="remarks" />
        <el-table-column label="操作" align="center" width="200" class-name="small-padding fixed-width" fixed="right">
          <template #default="scope">
            <el-button type="primary" icon="Edit" @click="showDetail(scope.row)" link size="small">详细信息</el-button>
            <!--            <el-button type="danger" icon="Delete" @click="unclaim(scope.row)" link size="small">取消认领</el-button>-->
            <el-button
                       icon="Histogram" size="small" link type="primary" @click="handleShowBusiness(scope.row)">关联项目</el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>

    <!-- 预览详情对话框 -->
    <el-dialog v-model="formDialog.visible" :title="formDialog.title" width="1800px" append-to-body>
      <HandlePaperDataForm :handle-form="handleForm" :is-admin-handle="isAdminHandle"/>
    </el-dialog>

    <!-- 用户导入对话框 -->
    <el-dialog v-model="upload.open" :title="upload.title" width="400px" append-to-body>
      <el-upload
        name="paperHandleImportFile"
        ref="uploadRef"
        :limit="1"
        accept=".xlsx, .xls"
        :headers="upload.headers"
        :action="upload.url + '?updateSupport=' + upload.updateSupport"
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
            <!--            <div class="el-upload__tip"><el-checkbox v-model="upload.isReview" />是否需要用户认领审核</div>-->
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

    <el-dialog v-model="showBusinessDialog" title="成果关联项目详情" width="800px">
      <AchBusinessList
        v-if="showBusinessDialog"
        :ach-type="AchievementTypeEnum.PAPER"
        :original-id=" selectedAch.id"
      />
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ElCol, ElForm } from "element-plus";
import { onMounted, reactive, ref } from 'vue';

import { ComponentInternalInstance } from 'vue';
import { deletePaperOriginData, getPaperHandleDataList } from "@/api/achievement/paper";
import HandlePaperDataForm from '@/views/achievement/paper/components/HandlePaperDataForm.vue';
import { PaperHandleDataVO, PaperHandleQuery } from '@/api/achievement/paper/type';
import { globalHeaders } from '@/utils/request';
import { AchievementTypeEnum, ClaimStateEnum } from '@/api/achievement/type';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const handleList = ref<PaperHandleDataVO[]>([]);

const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const buttonLoading = ref(false);
const downLoading = ref(false);

const queryFormRef = ref(ElForm);
const demoFormRef = ref(ElForm);
const uploadRef = ref<ElUploadInstance>();
const user = ref({});
const claimIdentity = ref(1);

const dialog = reactive({
  visible: false,
  title: ''
});
const formDialog = reactive<DialogOption>({
  visible: false,
  title: '查看详情'
});
const upload = reactive<ImportOption>({
  // 是否显示弹出层
  open: false,
  // 弹出层标题
  title: '',
  // 是否禁用上传
  isUploading: false,
  isReview: false,
  // 是否更新已经存在的用户数据
  updateSupport: 0,
  // 设置上传的请求头部
  headers: globalHeaders(),
  // 上传的地址
  url: import.meta.env.VITE_APP_BASE_API + '/ach/paper/handle/import'
});

const queryParams = reactive<PaperHandleQuery>({
  pageNum: 1,
  pageSize: 10,
  unit: '',
  departmentCenter: '',
  paperTitle: '',
  journalName: '',
  journalType: '',
  jcrCategory: '',
  isTopJournal: null,
  isFirstUnitXmu: null,
  isFirstUnitXmuMedical: null,
  isXmuOnlyCorrespondingUnit: null,
  isInternationalCollaboration: null,
  authorCategory: '',
  authorName: '',
  impactFactorMin:null,
  impactFactorMax:null
});
const isAdminHandle = ref(false);
const handleForm = ref<PaperHandleDataVO>({
  allAuthors: '',
  claimState: 0,
  correspondingAuthors: '',
  correspondingAuthorsUnits: '',
  departmentCenter: '',
  documentType: '',
  doi: '',
  endPage: '',
  firstAuthors: '',
  firstAuthorsUnits: '',
  firstUnitInternalCorrespondingCount: 0,
  id: 0,
  impactFactor: '',
  isFirstUnitXmu: false,
  isFirstUnitXmuMedical: false,
  isGraduatePublished: false,
  isInternationalCollaboration: false,
  isTopJournal: false,
  isXmuOnlyCorrespondingUnit: false,
  issn: '',
  issue: '',
  jcrCategory: '',
  journalName: '',
  journalType: '',
  paperTitle: '',
  publicationMonth: '',
  publicationYear: '',
  remarks: '',
  startPage: '',
  unit: '',
  volume: '',
  wos: '',
  authorsJson: ''
});
const handleAdd = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/paper/claim`,
    query: {
      type: 'add'
    }
  });
};

const handleDelete = async (row?: PaperHandleDataVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  await deletePaperOriginData(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
const getList = async () => {
  loading.value = true;
  const res = await getPaperHandleDataList(queryParams);
  handleList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

const cancel = () => {
  reset();
  dialog.visible = false;
};

const reset = () => {
  // Object.assign(form.value, initFormData);
  demoFormRef.value?.resetFields();
};
const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};

const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

const handleSelectionChange = (selection: any[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length !== 1;
  multiple.value = !selection.length;
};

const showDetail = async (row?: any) => {
  // console.log(row);
  formDialog.visible = true;
  formDialog.title = '查看详情';
  row.authorList = JSON.parse(row?.authorsJson);
  // if(row?.paperId <  0 ){ //如果原始论文id是负数 则是管理员收录
  //   isAdminHandle.value = true;
  //   row.authorList = [
  //     {
  //       index: 1,
  //       name: '',
  //       identity: '',
  //       address: '',
  //       location: '',
  //       authorCategory: ''
  //     }]
  // }else{
  //   isAdminHandle.value = false;
  // }
  handleForm.value = row;
};
const handleExport = async () => {
  proxy?.download(
    'ach/paper/handle/export',
    {
      ...queryParams.value
    },
    `paper_${new Date().getTime()}.xlsx`
  );
};

const handleImport = () => {
  upload.title = '收录导入';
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
  proxy?.download('/ach/paper/importHandleTemplate', {}, `paper_template_${new Date().getTime()}.xlsx`);
};


const showBusinessDialog = ref(false);
const selectedAch = reactive<{ id: string }>({ id: '' });

import { nextTick } from 'vue';
import AchBusinessList from '@/views/achievement/ach_project/AchBusinessList.vue';
import { StandardVO } from "@/api/achievement/standard/types";
import { delStandardData } from "@/api/achievement/standard";
import { delPatentData } from "@/api/achievement/patent";

const handleShowBusiness = async (row: any) => {
  selectedAch.id = row.id;

  await nextTick(); // 等 selectedAch 更新完
  showBusinessDialog.value = true;     // 再打开 dialog

};
onMounted(() => {
  getList();
});
</script>
