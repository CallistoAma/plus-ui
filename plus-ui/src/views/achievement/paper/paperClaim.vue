<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="search" style="margin-top: 15px">
        <el-form ref="queryFormRef" :model="queryParams" :inline="true">
          <el-form-item label="论文名称" prop="paperTitle">
            <el-input v-model="queryParams.paperTitle" placeholder="请输入论文名称" clearable
                      @keyup.enter="handleQuery" />
          </el-form-item>
          <el-form-item label="DOI" prop="doi">
            <el-input v-model="queryParams.doi" placeholder="请输入DOI" clearable
                      @keyup.enter="handleQuery" />
          </el-form-item>
          <!-- 新增筛选条件：单位 -->
          <el-form-item label="单位" prop="unit">
            <el-input v-model="queryParams.unit" placeholder="请输入单位" clearable
                      @keyup.enter="handleQuery" />
          </el-form-item>
          <!-- 新增筛选条件：系部中心 -->
          <el-form-item label="系部中心" prop="departmentCenter">
            <el-input v-model="queryParams.departmentCenter" placeholder="请输入系部中心" clearable
                      @keyup.enter="handleQuery" />
          </el-form-item>
          <el-form-item label="作者" prop="authors">
            <el-input v-model="queryParams.authors" placeholder="请输入作者" clearable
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
      </div>
    </transition>
    <el-card shadow="never">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <span style="margin-right: 15px;display: inline-block;line-height: 30px">已选:{{ ids.length }}</span>
          <el-col :span="1.5">
            <el-button type="primary" plain icon="Plus" @click="handleAdd()">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Download" @click="importTemplate"
                       v-hasPermi="['achievement:paper:downloadTemplate']">下载模板
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Top" @click="handleImport" v-hasPermi="['achievement:paper:import']">
              导入认领数据
            </el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" element-loading-text="数据正在加载中，请耐心等待..." :data="paperDataList"
                @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="论文名称" align="center" prop="paperTitle" fixed />
        <el-table-column label="单位" align="center" prop="unit" />
        <el-table-column label="系部中心" align="center"  prop="departmentCenter" />
        <!--        <el-table-column label="出版类型" align="center" prop="publicationType" width="150"/>-->
        <el-table-column label="作者" align="center"  prop="authors" />
        <!--        <el-table-column label="刊物名称" align="center" width="200" prop="sourceTitle"/>-->
        <!--        <el-table-column label="文献类型" align="center" prop="documentType" width="150"/>-->
        <el-table-column label="认领状态" align="center" width="100" prop="claimState">
          <template #default="scope">
            <el-tag size="small" :type="getTagType(scope.row.claimState)">
              {{ getClaimStateDescription(scope.row.claimState) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center"  class-name="small-padding fixed-width" fixed="right">
          <template #default="scope">
            <el-button icon="View" @click="showOriginDetail(scope.row)" size="small" link type="primary">查看
            </el-button>
            <el-button type="primary"
                       v-if="scope.row.claimState===ClaimStateEnum.DRAFT || scope.row.claimState===ClaimStateEnum.BACK|| scope.row.claimState===ClaimStateEnum.CANCEL"
                       icon="Pointer" @click="handleClaim(scope.row)" size="small" link>认领
            </el-button>
            <br>
            <el-button
              v-if="scope.row.claimState===ClaimStateEnum.DRAFT ||scope.row.claimState===ClaimStateEnum.BACK || scope.row.claimState===ClaimStateEnum.CANCEL"
              type="primary" icon="Edit" @click="handleUpdate(scope.row)" link size="small">修改
            </el-button>
            <el-button v-if="scope.row.claimState===ClaimStateEnum.DRAFT ||
            scope.row.claimState===ClaimStateEnum.BACK || scope.row.claimState===ClaimStateEnum.CANCEL"
            type="danger" icon="Delete" @click="handleDelete(scope.row)"
                       link size="small">删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize"
                  :total="total"
                  @pagination="getList" />
    </el-card>
    <!-- 显示原始数据详情对话框-->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="85%" append-to-body>
      <el-form ref="originFormRef" :model="originForm" :rules="rules" label-width="180px" :disabled="disabled">
        <!-- 论文名称和出版社 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="论文名称" prop="paperTitle">
<!--              <el-input-->
<!--                v-model="originForm.paperTitle"-->
<!--                placeholder="请输入论文名称"-->
<!--                class="input-with-select"-->
<!--              >-->
<!--              </el-input>-->
              <el-autocomplete
                v-model="originForm.paperTitle"
                :fetch-suggestions="searchPapers"
                placeholder="请输入论文名称"
                popper-class="my-autocomplete"
                @select="selectResult"
              >
                <template #default="{ item }">
                  <div class="value">{{ item.paperTitle }}</div>
                </template>
              </el-autocomplete>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出版社" prop="publisher">
              <el-input v-model="originForm.publisher" placeholder="出版社" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <!-- 作者单位和系部中心 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="作者单位" prop="unit">
              <el-input v-model="originForm.unit" placeholder="单位" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="系部中心" prop="departmentCenter">
              <el-input v-model="originForm.departmentCenter" placeholder="系部中心" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>



        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="originForm.file" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 期刊名称和文档类型 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="期刊名称" prop="sourceTitle">
              <el-input v-model="originForm.sourceTitle" placeholder="期刊名称" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="文档类型" prop="documentType">
              <el-input v-model="originForm.documentType" placeholder="文档类型" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 出版类型和被引参考文献数 (数字) -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="出版类型" prop="publicationType">
              <el-input v-model="originForm.publicationType" placeholder="出版类型" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="被引参考文献数" prop="citedReferenceCount">
              <el-input v-model="originForm.citedReferenceCount" placeholder="被引参考文献数" type="number"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <br>
        <!-- 作者和作者全名 -->
        <el-row v-if="isAdd">
          <el-col :span="12">
            <el-form-item label="作者" prop="authors">
              <el-input v-model="originForm.authors" placeholder="作者" type="textarea" :rows="5" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作者全名" prop="authorFullNames">
              <el-input v-model="originForm.authorFullNames" placeholder="作者全名" type="textarea" :rows="5"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="6">
                  <el-form-item :label="'排序: ' + (index + 1)+'  姓名'">
                    <el-input v-model="author.name" placeholder="姓名" />
                  </el-form-item>
                </el-col>
                <el-col :span="6">
                  <el-form-item label="系统用户" prop="sysUserId">
                    <el-select v-model="author.sysUserId" placeholder="请选择系统用户" clearable  filterable>
                      <el-option
                        v-for="user in userOptions"
                        :key="user.userId"
                        :label="user.nickName"
                        :value="user.userId">
                        <template #default>
                          <div>
                            <span>{{ user.nickName }}</span>
                            <span v-if="user.employeeCode" style="margin-left: 10px; color: gray;">教工号：{{ user.employeeCode }}</span>
                            <span v-else-if="user.phonenumber" style="margin-left: 10px; color: gray;">手机号：{{ user.phonenumber }}</span>
                            <span v-else style="margin-left: 10px; color: gray;">暂无教工号、手机号</span>
                          </div>
                        </template>
                      </el-option>
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="6">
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

                <el-col :span="6">
                  <el-form-item label="作者类别">
                    <el-select v-model="author.authorCategory" placeholder="选择类别" clearable multiple>
                      <el-option label="第一作者" value="第一作者" />
                      <el-option label="参与作者" value="参与作者" />
                      <el-option label="通讯作者" value="通讯作者" />
                    </el-select>
                  </el-form-item>
                </el-col>


              </el-row>

              <el-row>
                <el-col :span="6">
                  <el-form-item label="作者第一单位是否为厦门大学医学院">
                    <el-select v-model="author.location" placeholder="请选择" clearable>
                      <el-option label="是" :value="1" />
                      <el-option label="否" :value="0" />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item label="地址">
                    <el-input v-model="author.address" placeholder="地址" type="textarea" />
                  </el-form-item>
                </el-col>

                <el-col :span="1">
                  <el-form-item label="">
                    <el-button @click="removeAuthor(index)" type="danger" icon="Delete" />
                  </el-form-item>
                </el-col>

                <el-col :span="1">
                  <el-form-item label="">
                    <el-button @click="addAuthor" type="primary" icon="Plus"></el-button>
                  </el-form-item>
                </el-col>
              </el-row>
            </div>
          </el-col>
        </el-row>

        <br>
        <!-- 地址和附属机构 -->
        <el-row>
          <el-col :span="12" v-if="isAdd">
            <el-form-item label="地址" prop="addresses">
              <el-input v-model="originForm.addresses" placeholder="地址" type="textarea" :rows="5"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="附属机构" prop="affiliations">
              <el-input v-model="originForm.affiliations" placeholder="附属机构" type="textarea"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 重印地址和资助机构 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="通讯地址" prop="reprintAddresses">
              <el-input v-model="originForm.reprintAddresses" placeholder="通讯地址" type="textarea"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="资助机构" prop="fundingOrgs">
              <el-input v-model="originForm.fundingOrgs" placeholder="资助机构" type="textarea"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 首选资助名称和资助信息 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="首选资助名称" prop="fundingNamePreferred">
              <el-input v-model="originForm.fundingNamePreferred" placeholder="首选资助名称" type="textarea"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="资助信息" prop="fundingText">
              <el-input v-model="originForm.fundingText" placeholder="资助信息" type="textarea"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- WOS核心引用次数和所有数据库引用次数 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="WOS核心引用次数" prop="timesCitedWosCore">
              <el-input v-model="originForm.timesCitedWosCore" placeholder="WOS核心引用次数" type="number"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所有数据库引用次数" prop="timesCitedAllDatabases">
              <el-input v-model="originForm.timesCitedAllDatabases" placeholder="所有数据库引用次数" type="number"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 180日内使用次数和自2013年来使用次数 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="180日内使用次数" prop="dayUsageCount">
              <el-input v-model="originForm.dayUsageCount" placeholder="180日内使用次数" type="number"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="自2013年来使用次数" prop="sinceUsageCount">
              <el-input v-model="originForm.sinceUsageCount" placeholder="自2013年来使用次数" type="number"
                        style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 国际标准刊号 (ISSN) -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="issn/eissn" prop="issn">
              <el-input v-model="originForm.issn" placeholder="issn/eissn" style="width: 100%" />
            </el-form-item>
          </el-col>
          <!-- 论文详情和修改表单中的企业合作字段 -->
            <el-col :span="12">
              <el-form-item label="是否企业合作" prop="isEnterpriseCooperation">
                <el-select v-model="originForm.isEnterpriseCooperation" placeholder="请选择" clearable>
                  <el-option label="是" :value="true" />
                  <el-option label="否" :value="false" />
                </el-select>
              </el-form-item>
            </el-col>
        </el-row>

        <!-- 期刊缩写和期刊ISO缩写 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="期刊缩写" prop="journalAbbreviation">
              <el-input v-model="originForm.journalAbbreviation" placeholder="期刊缩写" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="期刊ISO缩写" prop="journalIsoAbbreviation">
              <el-input v-model="originForm.journalIsoAbbreviation" placeholder="期刊ISO缩写" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 出版年份和出版日期 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="出版年份" prop="publicationYear">
              <el-input v-model="originForm.publicationYear" placeholder="出版年份" type="number" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出版日期" prop="publicationDate">
              <el-date-picker v-model="originForm.publicationDate" placeholder="选择出版日期" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 卷和期 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="卷" prop="volume">
              <el-input v-model="originForm.volume" placeholder="卷" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="期" prop="issue">
              <el-input v-model="originForm.issue" placeholder="期" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 开始页码和结束页码 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="开始页码" prop="startPage">
              <el-input v-model="originForm.startPage" placeholder="开始页码" type="number" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束页码" prop="endPage">
              <el-input v-model="originForm.endPage" placeholder="结束页码" type="number" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 页数和文章编号 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="页数" prop="numberOfPages">
              <el-input v-model="originForm.numberOfPages" placeholder="页数" type="number" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="文章编号" prop="articleNumber">
              <el-input v-model="originForm.articleNumber" placeholder="文章编号" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 最早访问日期和导出日期 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="最早访问日期" prop="earlyAccessDate">
              <el-date-picker v-model="originForm.earlyAccessDate" placeholder="最早访问日期" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="导出日期" prop="dateOfExport">
              <el-date-picker v-model="originForm.dateOfExport" placeholder="导出日期" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 论文唯一标识 (DOI) 和唯一WOS ID -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="doi" prop="doi">
              <el-input v-model="originForm.doi" placeholder="doi" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="wos" prop="uniqueWosId">
              <el-input v-model="originForm.uniqueWosId" placeholder="wos" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 关键词和备注 -->
        <el-row>
          <el-col :span="12">
            <el-form-item label="关键词" prop="keywords">
              <el-input v-model="originForm.keywords" placeholder="关键词" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备注" prop="remarks">
              <el-input v-model="originForm.remarks" placeholder="备注" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <div class="dialog-footer" style="text-align: center" v-if="!disabled">
          <el-button type="primary" @click="submitAddData">确 定</el-button>
          <el-button @click="dialog.visible = false">取 消</el-button>
        </div>
      </template>
    </el-dialog>
    <!-- 用户导入对话框 -->
    <el-dialog v-model="upload.open" :title="upload.title" width="400px" append-to-body>
      <el-upload
        name="paperImportFile"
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
            <!--            <div class="el-upload__tip"><el-checkbox v-model="upload.updateSupport" />是否更新已经存在的用户数据</div>-->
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

    <el-dialog v-model="handlePaperDialog.visible" :title="handlePaperDialog.title" width="85%" append-to-body>
      <HandlePaperDataForm :handle-form="updatePaperData" ref="paperFormRef" />
      <template #footer>
        <div class="dialog-footer" style="text-align: center">
          <el-button type="primary" @click="submitUpdateData">确 定</el-button>
          <el-button @click="handlePaperDialog.visible = false">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="PaperClaim">
import { ElCol, ElForm, ElFormItem, ElRow } from 'element-plus';
import { ArrowDown } from '@element-plus/icons-vue';
import { ComponentInternalInstance, reactive, ref } from 'vue';
import { PaperDataVO } from '@/api/achievement/paper/paperClaim/types';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import {
  addPaperOriginData,
  getPaperHandleDataById,
  getPaperOriginDataList,
  updatePaperHandleData,
  deletePaperOriginData, getPaperOriginDataByPaperTitle
} from '@/api/achievement/paper';
import { PaperDataQuery, PaperHandleDataVO, PaperOriginDataVO } from '@/api/achievement/paper/type';
import { globalHeaders } from '@/utils/request';
import api, { getUserProfile } from '@/api/system/user';
import { ClaimStateConfig, ClaimStateEnum } from '@/api/achievement/type';
import HandlePaperDataForm from '@/views/achievement/paper/components/HandlePaperDataForm.vue';
import { AwardVO } from '@/api/achievement/award/types';
import { delAwardData } from '@/api/achievement/award';
import { UserVO } from '@/api/system/user/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const queryFormRef = ref<ElFormInstance>();

//提交流程数据
const submitFormData = ref<StartProcessBo>({
  businessId: '',
  flowCode: '',
  variables: {}
});
const userOptions = ref<UserVO[]>([]);

const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const paperDataList = ref<PaperOriginDataVO[]>([]);
const uploadRef = ref<ElUploadInstance>();
const disabled = ref(true);
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const handlePaperDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const claimStateOptions = ClaimStateConfig;
const isAdd = ref(false); //如果手动新增则不显示作者信息 否则显示 默认false 不显示
const originInitForm: PaperOriginDataVO = {
  addresses: '',
  affiliations: '',
  articleNumber: '',
  authorFullNames: '',
  authors: '',
  citedReferenceCount: '',
  dateOfExport: '',
  dayUsageCount: '',
  departmentCenter: '',
  documentType: '',
  doi: '',
  earlyAccessDate: '',
  endPage: '',
  fundingNamePreferred: '',
  fundingOrgs: '',
  fundingText: '',
  id: undefined,
  issn: '',
  issue: '',
  journalAbbreviation: '',
  journalIsoAbbreviation: '',
  keywords: '',
  numberOfPages: '',
  orcids: '',
  paperTitle: '',
  publicationDate: '',
  publicationType: '',
  publicationYear: '',
  publisher: '',
  remarks: '',
  reprintAddresses: '',
  sinceUsageCount: '',
  sourceTitle: '',
  startPage: '',
  timesCitedAllDatabases: '',
  timesCitedWosCore: '',
  uniqueWosId: '',
  unit: '',
  volume: '',
  file: '',
  authorsJson: '',
  isEnterpriseCooperation:undefined,
};
const authorList = ref([
  {
    index: 1,
    name: '',
    identity: '',
    address: '',
    location: '',
    authorCategory: '',
    sysUserId:undefined
  }
]);
const originForm = ref(originInitForm);
/*** 论文导入参数 */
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
  url: import.meta.env.VITE_APP_BASE_API + '/ach/paper/import'
});

const rules = {
  unit: [{ required: true, message: '作者单位为必填项', trigger: 'blur' }],
  paperTitle: [{ required: true, message: '论文名称为必填项', trigger: 'blur' }],
  sourceTitle: [{ required: true, message: '期刊名称为必填项', trigger: 'blur' }],
  documentType: [{ required: true, message: '文档类型为必填项', trigger: 'blur' }],
  // authors: [{ required: true, message: '作者为必填项', trigger: 'blur' }],
  publicationYear: [{ required: true, message: '出版年份为必填项', trigger: 'blur' }],
  issn: [{ required: true, message: '国际标准刊号为必填项', trigger: 'blur' }],
  doi: [{ required: true, message: '论文唯一标识为必填项', trigger: 'blur' }],
  uniqueWosId: [{ required: true, message: 'wos为必填项', trigger: 'blur' }],
  keywords: [{ required: true, message: '关键词为必填项', trigger: 'blur' }],
  file: [{ required: true, message: '证明文件必须上传', trigger: 'change' }]
};

const updatePaperData = ref<PaperHandleDataVO>();

const originFormRef = ref(ElForm);
const paperFormRef = ref(ElForm);

const searchResults = ref<PaperOriginDataVO[]>([]); // 用来存储搜索结果

const getPaperAllData = async () => {
  const res = await getPaperOriginDataList();
  searchResults.value = res.rows;
};
let timeout: ReturnType<typeof setTimeout>
// 执行搜索请求的方法
const searchPapers = (queryString: string, cb: (arg: any) => void) => {
  //主要是过滤出符合条件的结果 每一个都是一个论文的信息
  const results = queryString ? searchResults.value.filter(createFilter(queryString)) : searchResults.value;
  clearTimeout(timeout)
  timeout = setTimeout(() => {
    cb(results)
  }, 2000 * Math.random())
};
const createFilter = (queryString: string) => {
  return (paper: PaperOriginDataVO) => {
    return paper.paperTitle.toLowerCase().includes(queryString.toLowerCase());
  };
};

// 选择某个结果
const selectResult = (item:PaperOriginDataVO) => {
  originForm.value = item;
  // console.log(item);
};
// 添加新的作者行
const addAuthor = () => {
  authorList.value.push({
    index: authorList.value.length + 1,
    name: '',
    identity: '',
    address: '',
    location: '',
    authorCategory: '',
    sysUserId: ''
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
// 获取状态对应的描述
const getClaimStateDescription = (claimState) => {
  return ClaimStateConfig[claimState]?.description || '未知状态';
};
// 根据状态返回标签类型
const getTagType = (claimState) => {
  return ClaimStateConfig[claimState]?.tagType || 'info';
};
/** 导入按钮操作 */
const handleImport = () => {
  upload.title = '论文导入';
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
  proxy?.download('/ach/paper/importTemplate', {}, `paper_template_${new Date().getTime()}.xlsx`);
};
/** 检索条件  **/
const queryParams = reactive<PaperDataQuery>({
  pageNum: 1,
  pageSize: 10,
  paperTitle: undefined,
  doi: undefined,
  unit: undefined,
  departmentCenter: undefined,
  claimState: undefined,
  authors: undefined
});

/** 查询列表 */
const getList = async () => {
  loading.value = true;
  const res = await getPaperOriginDataList(queryParams);
  res.rows.forEach((item) => {
    item.authorList = JSON.parse(item.authorsJson);
  });
  paperDataList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

/** 多选框选中数据 */
const handleSelectionChange = (selection: PaperDataVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 显示原始数据详情  **/
const showOriginDetail = async (row?: PaperOriginDataVO) => {
  dialog.visible = true;
  dialog.title = '原始数据详情';
  originForm.value = row;
  isAdd.value = true;
  authorList.value = [{
    index: 1,
    name: '',
    identity: '',
    address: '',
    location: '',
    authorCategory: ''
  }];
  authorList.value = JSON.parse(row.authorsJson);
  disabled.value = true;
};

//新增数据
const handleAdd = () => {
  dialog.visible = true;
  dialog.title = '新增论文';
  isAdd.value = false;
  disabled.value = false;
  authorList.value = [{
    index: 1,
    name: '',
    identity: '',
    address: '',
    location: '',
    authorCategory: ''
  }];
  originForm.value = originInitForm;
};
const submitAddData = () => {
  originFormRef.value.validate(async (valid) => {
    if (valid) {
      originForm.value.authors = authorList.value.map(author => author.name).join(';');
      originForm.value.authorFullNames = authorList.value.map(author => author.name).join(';');
      originForm.value.authorsJson = JSON.stringify(authorList.value);
      const res = await addPaperOriginData(originForm.value);
      if (res.code === 200) {
        dialog.visible = false;
        ElMessage.success('新增成功');
        await getList();
      }
    } else {
      return false;
    }
  });
};

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

/** 认领按钮操作 */
const handleClaim = (row?: any) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/paper/claim`,
    query: {
      id: row.id,
      type: 'claim'
    }
  });
};

/** 修改按钮操作 */
const handleUpdate = async (row?: any) => {
  await getPaperHandleDataById(row.id).then(res => {
    updatePaperData.value = res.data;
    res.data.authorList = JSON.parse(res.data.authorsJson);
    console.log(res.data);
    handlePaperDialog.visible = true;
    handlePaperDialog.title = '修改论文数据';
  });
};

const handleDelete = async (row?: PaperOriginDataVO) => {
  await proxy?.$modal.confirm('是否确认删除记录编号为"' + row.id + '"的数据项？');
  await deletePaperOriginData(row.id);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

const submitUpdateData = async () => {
  paperFormRef.value.$refs.handleFormRef.validate(async (valid) => {
    if (valid) {
      updatePaperData.value.authorsJson = JSON.stringify(updatePaperData.value.authorList);
      const res = await updatePaperHandleData(updatePaperData.value);
      if (res.code === 200) {
        handlePaperDialog.visible = false;
        ElMessage.success('修改成功');
        await getList();
      }
    } else {
      return false;
    }
  });
};
// 查询用户信息 获取到当前用户所属角色
const getUserRoleKey = async () => {    //判断用户权限 发起单位认领 /个人认领流程
  const res = await getUserProfile();
  const roleTableMap = {
    'achunit': '_uclaim',  // 成果部门认领
    'achperson': '_claim'    // 成果个人认领
  };
  const roles = res.data?.user?.roles || [];
  // 默认表名为空
  let tableName = '';
  // 如果有多个角色 优先检查 'achunit' 角色 多个情况下会默认走单位认领流程
  if (roles.some(item => item.roleKey === 'superadmin')) {
    tableName = 'paper' + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achunit')) {
    tableName = 'paper' + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achperson')) {
    tableName = 'paper' + roleTableMap['achperson'];
  }
  // 设置表名
  submitFormData.value.flowCode = tableName;
};
const getUserSelect = async () => {
  const res = await api.listUser();
  userOptions.value = res.rows;
};
onMounted(() => {
  getUserSelect();
  getUserRoleKey();
  getList();
  getPaperAllData();
});
</script>


<style scoped>
.red-text ::v-deep .el-input__inner {
  color: red;
}

.upload-container {
  display: flex;
  align-items: center;
}

.el-upload__tip {
  font-size: 12px;
  color: #999;
  margin-left: 15px; /* 控制tip与按钮之间的间距 */
}


.input-with-select{
  background-color: var(--el-fill-color-blank);
}

.my-autocomplete li {
  line-height: normal;
  padding: 7px;
}
.my-autocomplete li .name {
  text-overflow: ellipsis;
  overflow: hidden;
}
.my-autocomplete li .addr {
  font-size: 12px;
  color: #b4b4b4;
}
.my-autocomplete li .highlighted .addr {
  color: #ddd;
}
</style>
