<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="100px">
            <el-form-item label="专利号" style="width: 350px" prop="publishId">
              <el-input v-model="queryParams.publishId" placeholder="请输入专利号" clearable
                        @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="专利标题" style="width: 350px" prop="title">
              <el-input v-model="queryParams.title" placeholder="请输入专利标题" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="发明人" style="width: 350px" prop="authorFullNames">
              <el-input v-model="queryParams.authorFullNames" placeholder="请输入发明人" clearable
                        @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="专利码" prop="code">
              <el-input v-model="queryParams.code" placeholder="请输入专利码" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="专利类型" prop="type">
              <el-select v-model="queryParams.type" placeholder="请选择专利类型" @change="handleQuery" clearable>
                <el-option label="授权发明" value="授权发明"></el-option>
                <el-option label="发明申请" value="发明申请"></el-option>
                <el-option label="发明专利" value="发明专利"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="受理机构" style="width: 350px" prop="office">
              <el-input v-model="queryParams.office" placeholder="请输入受理机构" clearable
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
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Download" @click="importTemplate"
                       v-hasPermi="['achievement:patent:downloadTemplate']">下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Top" @click="handleImport" v-hasPermi="['achievement:patent:import']">
              导入数据
            </el-button>
          </el-col>

          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" v-hasPermi="['achievement:patent:export']"
                       @click="handleExport">导出
            </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>
      <el-table v-loading="loading" :data="patentList" @selection-change="handlePatentSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="专利号" align="center" prop="publishId" width="150" />
        <el-table-column label="专利标题" align="center" width="300" prop="title" />
        <el-table-column label="发明人" align="center" width="350" prop="authorFullNames" />
        <el-table-column label="首次公开日期" align="center" width="150" prop="firstPubDate" />
        <!--        <el-table-column label="专利摘要" align="center" width="600" prop="summary" />-->
        <el-table-column label="专利码" align="center" prop="code" />
        <el-table-column label="专利类型" align="center" prop="type" />
        <!--        <el-table-column label="IPC" align="center" width="250" prop="ipc" />-->
        <!--        <el-table-column label="法律状态" align="center" width="250" prop="legalStatus" />-->
        <!--        <el-table-column label="价值估算" align="center" width="150" prop="worth" />-->
        <!--        <el-table-column label="受理机构" align="center" width="150" prop="office" />-->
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
            scope.row.claimState===ClaimStateEnum.BACK || scope.row.claimState===ClaimStateEnum.CANCEL" type="primary"
                       icon="Pointer" @click="handleClaim(scope.row)" link size="small">认领
            </el-button>
            <el-button v-if="scope.row.claimState===ClaimStateEnum.DRAFT ||
            scope.row.claimState===ClaimStateEnum.BACK || scope.row.claimState===ClaimStateEnum.CANCEL
            || scope.row.claimState===ClaimStateEnum.ADMIN" type="primary" icon="Edit" @click="handleUpdate(scope.row)"
                       link size="small">修改
            </el-button>
            <el-button v-if="scope.row.claimState===ClaimStateEnum.DRAFT ||
            scope.row.claimState===ClaimStateEnum.BACK || scope.row.claimState===ClaimStateEnum.CANCEL
            || scope.row.claimState===ClaimStateEnum.ADMIN" type="danger" icon="Delete" @click="handleDelete(scope.row)"
                       link size="small">删除
            </el-button>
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

    <!--    显示/修改对话框-->
    <el-dialog :title="patentDialog.title" v-model="patentDialog.visible" width="1400px" append-to-body>
      <el-form ref="patentFormRef" :model="patentForm" align-center label-width="180px" :disabled="updateOrView"
               :rules="rules">
        <el-row>
          <el-col :span="12">
            <el-form-item label="专利号" prop="publishId">
              <el-input v-model="patentForm.publishId" placeholder="专利号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="专利标题" prop="title">
              <el-input v-model="patentForm.title" placeholder="专利标题" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="申请日期" prop="applicationDate">
              <el-date-picker
                v-model="patentForm.applicationDate"
                placeholder="申请日期"
                type="date"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="公布日期" prop="pubDate">
              <el-date-picker
                v-model="patentForm.pubDate"
                placeholder="公布日期"
                type="date"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="当前申请人" prop="tcurrentProposer">
              <el-input v-model="patentForm.tcurrentProposer" placeholder="当前申请人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="原申请人（组织）" prop="origProposer">
              <el-input v-model="patentForm.origProposer" placeholder="原申请人（组织）" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="首次公开日期 " prop="firstPubDate">
              <el-date-picker
                v-model="patentForm.firstPubDate"
                placeholder="首次公开日期"
                type="date"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="申请号" prop="applicationId">
              <el-input v-model="patentForm.applicationId" placeholder="申请号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="专利摘要" prop="summary">
              <el-input v-model="patentForm.summary" placeholder="专利摘要" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="专利码" prop="code">
              <el-input v-model="patentForm.code" placeholder="专利码" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="专利类型" prop="type">
              <el-select
                v-model="patentForm.type"
                placeholder="请选择专利类型"
                clearable
              >
                <el-option label="授权发明" value="授权发明"></el-option>
                <el-option label="发明申请" value="发明申请"></el-option>
                <el-option label="发明专利" value="发明专利"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
<!--          <el-col :span="12">-->
<!--            <el-form-item label="发明人" prop="authorFullNames">-->
<!--              <el-input v-model="patentForm.authorFullNames" placeholder="发明人" type="textarea" :rows="5" />-->
<!--            </el-form-item>-->
<!--          </el-col>-->
        </el-row>

        <el-row>
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="12">
                  <el-form-item :label="'排序: ' + (index + 1)+'  发明人'">
                    <el-input v-model="author.name" placeholder="发明人" />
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

<!--                <el-col :span="6">-->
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
            <el-form-item label="当前第一申请人" prop="curFirstProposer">
              <el-input v-model="patentForm.curFirstProposer" placeholder="当前第一申请人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="当前第一申请人地址" prop="curFirstProposerAddress">
              <el-input v-model="patentForm.curFirstProposerAddress" placeholder="当前第一申请人地址" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="IPC" prop="ipc">
              <el-input v-model="patentForm.ipc" placeholder="IPC" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="非专利引用文献" prop="nonPatentReference">
              <el-input v-model="patentForm.nonPatentReference" placeholder="非专利引用文献" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="非专利引用文献数量" prop="nnonPatentReference">
              <el-input v-model="patentForm.nnonPatentReference" placeholder="非专利引用文献数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="被引用的专利列表" prop="patentCited">
              <el-input v-model="patentForm.patentCited" placeholder="被引用的专利列表" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="被引用的专利数量" prop="npatentCited">
              <el-input v-model="patentForm.npatentCited" placeholder="被引用的专利数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="引用专利" prop="patentCite">
              <el-input v-model="patentForm.patentCite" placeholder="引用专利" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="引用的专利数量" prop="npatentCite">
              <el-input v-model="patentForm.npatentCite" placeholder="引用的专利数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="3年内被引用数量" prop="ncited3year">
              <el-input v-model="patentForm.ncited3year" placeholder="3年内被引用数量" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="5年内被引用数量" prop="ncited5year">
              <el-input v-model="patentForm.ncited5year" placeholder="5年内被引用数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="专利的法律状态" prop="legalStatus">
              <el-input v-model="patentForm.legalStatus" placeholder="专利的法律状态" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="专利价值估算" prop="worth">
              <el-input v-model="patentForm.worth" placeholder="专利价值估算" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="原申请人的文本描述" prop="torigProposer">
              <el-input v-model="patentForm.torigProposer" placeholder="原申请人的文本描述" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="原申请人所属国家" prop="origProposerNation">
              <el-input v-model="patentForm.origProposerNation" placeholder="原申请人所属国家" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="当前申请人所属国家" prop="currentProposerNation">
              <el-input v-model="patentForm.currentProposerNation" placeholder="当前申请人所属国家" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="专利申请的受理机构" prop="office">
              <el-input v-model="patentForm.office" placeholder="专利申请的受理机构" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="专利权人" prop="patentOwner">
              <el-input v-model="patentForm.patentOwner" placeholder="专利权人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="授权国家或地区" prop="grantCountryOrRegion">
              <el-input v-model="patentForm.grantCountryOrRegion" placeholder="授权国家或地区" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="是否转化" prop="isTransformed">
              <el-radio-group v-model="patentForm.isTransformed">
                <el-radio :label="1">是</el-radio>
                <el-radio :label="0">否</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="patentForm.isTransformed === 1">
          <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-input v-model="patentForm.unit" placeholder="单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="patentForm.projectName" placeholder="项目名称" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="patentForm.isTransformed === 1">
          <el-col :span="12">
            <el-form-item label="项目负责人" prop="projectLeader">
              <el-input v-model="patentForm.projectLeader" placeholder="项目负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="签订时间" prop="signingDate">
              <el-date-picker
                v-model="patentForm.signingDate"
                type="date"
                placeholder="选择签订时间"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="patentForm.isTransformed === 1">
          <el-col :span="12">
            <el-form-item label="转化方式" prop="transformationMethod">
              <el-input v-model="patentForm.transformationMethod" placeholder="转化方式" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合同金额（万元）" prop="contractAmount">
              <el-input-number v-model="patentForm.contractAmount" :precision="2" placeholder="合同金额（万元）" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="patentForm.isTransformed === 1">
          <el-col :span="12">
            <el-form-item label="合作单位/转化单位" prop="cooperatingUnit">
              <el-input v-model="patentForm.cooperatingUnit" placeholder="合作单位/转化单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="到账情况" prop="paymentStatus">
              <el-input v-model="patentForm.paymentStatus" placeholder="到账情况" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="patentForm.isTransformed === 1">
          <el-col :span="12">
            <el-form-item label="学院分配（万元）" prop="collegeDistribution">
              <el-input-number v-model="patentForm.collegeDistribution" :precision="2" placeholder="学院分配（万元）" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="课题组分配（万元）" prop="groupDistribution">
              <el-input-number v-model="patentForm.groupDistribution" :precision="2" placeholder="课题组分配（万元）" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-form-item label="备注" prop="remarks" style="width: 1500px">
            <el-input v-model="patentForm.remarks" placeholder="备注" type="textarea" :rows="5" />
          </el-form-item>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="patentForm.file" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-form-item label="专利说明书" prop="tutorial" style="width: 1500px">
            <el-input v-model="patentForm.tutorial" placeholder="专利说明书" type="textarea" :rows="5" />
          </el-form-item>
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
        name="patentImportFile"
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
import {
  listPatentData,
  updatePatentData,
  delPatentData
} from '@/api/achievement/patent';
import { PatentQuery, PatentVO } from '@/api/achievement/patent/types';
import { ref } from 'vue';
import { globalHeaders } from '@/utils/request';
import { updateStandardData } from '@/api/achievement/standard';
import { ClaimStateConfig, ClaimStateEnum } from '@/api/achievement/type';
import { ElCol, ElDatePicker, ElFormItem, ElInput, ElRow } from 'element-plus';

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
const patentFormRef = ref<ElFormInstance>();
const uploadRef = ref<ElUploadInstance>();
const updateOrView = ref(true);

const patentList = ref<PatentVO[]>([]);
const claimStateOptions = ClaimStateConfig;
// 获取状态对应的描述
const getClaimStateDescription = (claimState) => {
  return ClaimStateConfig[claimState]?.description || '未知状态';
};
// 根据状态返回标签类型
const getTagType = (claimState:any) => {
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
  isReview: false,
  // 是否更新已经存在的用户数据
  updateSupport: 0,
  // 设置上传的请求头部
  headers: globalHeaders(),
  // 上传的地址
  url: import.meta.env.VITE_APP_BASE_API + '/ach/patent/import'
});

const queryParams = ref<PatentQuery>({
  pageNum: 1,
  pageSize: 10,
  publishId: '',
  title: '',
  authorFullNames: '',
  code: '',
  type: '',
  office: '',
  claimState: undefined
});

const patentForm = ref<PatentVO>({
  applicationDate: '',
  applicationId: '',
  authorFullNames: '',
  authorFullNamesJson: '',
  code: '',
  collegeDistribution: 0,
  contractAmount: 0,
  cooperatingUnit: '',
  curFirstProposer: '',
  curFirstProposerAddress: '',
  currentProposerNation: '',
  file: undefined,
  firstPubDate: '',
  groupDistribution: 0,
  id: 0,
  ipc: '',
  isTransformed: 0,
  legalStatus: '',
  ncited3year: 0,
  ncited5year: 0,
  nnonPatentReference: 0,
  nonPatentReference: '',
  npatentCite: 0,
  npatentCited: 0,
  office: '',
  origProposer: '',
  origProposerNation: '',
  patentCite: '',
  patentCited: '',
  paymentStatus: '',
  projectLeader: '',
  projectName: '',
  pubDate: '',
  publishId: '',
  remarks: '',
  signingDate: '',
  summary: '',
  tcurrentProposer: '',
  title: '',
  torigProposer: '',
  transformationMethod: '',
  tutorial: '',
  type: '',
  unit: '',
  worth: '',
  patentOwner: '',
  grantCountryOrRegion: ''
});
const validateIsTransformed = (rule, value, callback) => {
  if (patentForm.value.isTransformed === 1 && !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};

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
    ElMessage.warning('至少保留一行发明人信息');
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
  publishId: [{ required: true, message: '请输入专利号', trigger: 'blur' }],
  title: [{ required: true, message: '请输入专利标题', trigger: 'blur' }],
  applicationDate: [{ required: true, message: '请输入申请日期', trigger: 'blur' }],
  pubDate: [{ required: true, message: '请输入公布日期', trigger: 'blur' }],
  tCurrentProposer: [{ required: true, message: '请输入当前申请人', trigger: 'blur' }],
  origProposer: [{ required: true, message: '请输入原申请人', trigger: 'blur' }],
  // authorFullNames: [{ required: true, message: '请输入发明人', trigger: 'blur' }],
  firstPubDate: [{ required: true, message: '请输入首次公开日期', trigger: 'blur' }],
  applicationId: [{ required: true, message: '请输入申请号', trigger: 'blur' }],
  summary: [{ required: true, message: '请输入专利摘要', trigger: 'blur' }],
  code: [{ required: true, message: '请输入专利码', trigger: 'blur' }],
  type: [{ required: true, message: '请输入专利类型', trigger: 'change' }],
  office: [{ required: true, message: '请输入受理机构', trigger: 'blur' }],
  isTransformed: [{ required: true, message: '请选择是否转化', trigger: 'change' }],
  unit: [{ required: true, validator: validateIsTransformed, message: '请输入单位', trigger: 'blur' }],
  projectName: [{ required: true, validator: validateIsTransformed, message: '请输入项目名称', trigger: 'blur' }],
  projectLeader: [{ required: true, validator: validateIsTransformed, message: '请输入项目负责人', trigger: 'blur' }],
  signingDate: [{ required: true, validator: validateIsTransformed, message: '请选择签订时间', trigger: 'change' }],
  transformationMethod: [{
    required: true,
    validator: validateIsTransformed,
    message: '请输入转化方式',
    trigger: 'blur'
  }],
  contractAmount: [{ required: true, validator: validateIsTransformed, message: '请输入合同金额', trigger: 'blur' }],
  cooperatingUnit: [{
    required: true,
    validator: validateIsTransformed,
    message: '请输入合作单位/转化单位',
    trigger: 'blur'
  }],
  paymentStatus: [{ required: true, validator: validateIsTransformed, message: '请输入到账情况', trigger: 'blur' }],
  collegeDistribution: [{
    required: true,
    validator: validateIsTransformed,
    message: '请输入学院分配金额',
    trigger: 'blur'
  }],
  groupDistribution: [{
    required: true,
    validator: validateIsTransformed,
    message: '请输入课题组分配金额',
    trigger: 'blur'
  }],
  remarks: [{ required: false, message: '请输入备注', trigger: 'blur' }]
});

const patentDialog = reactive<DialogOption>({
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
const handlePatentSelectionChange = (selection: PatentVO[]) => {
  ids.value = selection.map((item) => item.id);
  console.log(ids.value);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const getList = async () => {
  loading.value = true;
  // const res = await listPatentData(queryParams.value);
  // patentList.value = res.rows;
  patentList.value = null;
  // total.value = res.total;
  total.value = 0;
  loading.value = false;
};

/**查询专利详情 */
const handleDetail = async (row?: PatentVO) => {
  updateOrView.value = true;
  patentDialog.visible = true;
  patentDialog.title = '专利详情';
  patentForm.value = row;
  authorList.value = JSON.parse(row.authorFullNamesJson);
};

//修改专利
const handleUpdate = (row?: PatentVO) => {
  patentDialog.visible = true;
  patentDialog.title = '修改专利';
  if(row?.authorFullNamesJson){
    authorList.value = JSON.parse(row.authorFullNamesJson);
  }else{
    authorList.value = [
      {
        index: 1,
        name: '',
        identity: '',
        location: ''
      }
    ];
  }
  patentForm.value = row;
  updateOrView.value = false;
};

//添加专利
const handleAdd = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/patent/claim`,
    query: {
      type: 'add'
    }
  });
};

const handleDelete = async (row?: PatentVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  await delPatentData(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};


const submitForm = () => {
  patentForm.value.authorFullNames = authorNames.value;
  patentFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      patentForm.value.authorFullNamesJson = JSON.stringify(authorList.value);
      await updatePatentData(patentForm.value).finally(() => (buttonLoading.value = false));
      proxy?.$modal.msgSuccess('操作成功');
      patentDialog.visible = false;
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
  patentDialog.visible = false;
};

/** 导入按钮操作 */
const handleImport = () => {
  upload.title = '专利导入';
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
  proxy?.download('/ach/patent/importTemplate', {}, `patent_template_${new Date().getTime()}.xlsx`);
};

const handleExport = async () => {
  proxy?.download('ach/patent/export', {
    ...queryParams.value
  }, `patent_${new Date().getTime()}.xlsx`);
};

/** 认领按钮操作 */
const handleClaim = (row?: any) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/patent/claim`,
    query: {
      id: row.id,
      type: 'claim'
    }
  });
};

/** 查看按钮操作 */
const handleView = (row?: PatentVO) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/patent/claim`,
    query: {
      id: row.id,
      type: 'view'
    }
  });
};
onMounted(() => {
  getList();
});
</script>
