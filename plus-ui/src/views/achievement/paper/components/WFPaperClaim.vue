<template>
  <div class="p-2" style="display: flex; flex-direction: column; min-height: 90vh;">
    <el-card shadow="never">
      <div style="display: flex; justify-content: space-between">
        <div>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="primary" @click="submitForm">认领
          </el-button>
          <el-button v-if="approvalButtonShow" :loading="buttonLoading" type="primary" @click="approvalVerifyOpen">
            审批
          </el-button>
          <el-button v-if="paperForm && paperForm.id && paperForm.status" type="primary"
                     @click="handleApprovalRecord">流程进度
          </el-button>
        </div>
        <div>
          <el-button style="float: right" @click="goBack()">返回</el-button>
        </div>
      </div>
    </el-card>
    <el-card shadow="never">
      <b style="font-size: 18px">关联信息</b>
      <el-form :model="achUserForm" label-width="180px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="所属个人:">
              <el-input v-model="achUserForm.userNames" readonly>
                <el-tag
                  v-for="(userName, index) in achUserForm.userNames"
                  :key="index"
                  type="success"
                  size="small"
                  style="margin: 2px;"
                >
                  {{ userName }}
                </el-tag>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门:">
              <el-input v-model="achUserForm.deptNames" readonly>
                <el-tag
                  v-for="(deptName, index) in achUserForm.deptNames"
                  :key="index"
                  type="warning"
                  size="small"
                  style="margin: 2px;"
                >
                  {{ deptName }}
                </el-tag>
              </el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
    <el-card shadow="never">
      <b style="font-size: 18px">论文信息</b>
      <el-form ref="paperFormRef" :model="paperForm" align-center label-width="auto"
               :disabled="routeParams.type === 'view'"
               style="height: 78vh; overflow-y: auto">
        <el-row>
          <el-col :span="12">
            <el-form-item label="作者单位" prop="UNIT" >
              <el-input
                v-model="paperForm.unit"
                placeholder="单位"
                style="width: 100%;"
                :style="{ color: isFieldChanged('UNIT') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('UNIT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('UNIT') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="系部中心" prop="DEPARTMENT_CENTER">
              <el-input
                v-model="paperForm.departmentCenter"
                placeholder="系部中心"
                style="width: 100%;"
                :style="{ color: isFieldChanged('DEPARTMENT_CENTER') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('DEPARTMENT_CENTER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('DEPARTMENT_CENTER') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="论文名称" prop="PAPER_TITLE">
              <el-input
                v-model="paperForm.paperTitle"
                placeholder="论文名称"
                type="textarea"
                :rows="5"
                style="width: 100%;"
                :style="{ color: isFieldChanged('PAPER_TITLE') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('PAPER_TITLE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PAPER_TITLE') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所有作者" prop="ALL_AUTHORS">
              <el-input
                v-model="paperForm.allAuthors"
                placeholder="所有作者"
                type="textarea"
                :rows="5"
                style="width: 100%;"
                :style="{ color: isFieldChanged('ALL_AUTHORS') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('ALL_AUTHORS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('ALL_AUTHORS') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="期刊类型" prop="JOURNAL_TYPE">
              <el-select
                v-model="paperForm.journalType"
                placeholder="请选择期刊类型"
                clearable
                :style="{ color: isFieldChanged('JOURNAL_TYPE') ? 'red' : 'inherit' }"
                disabled
              >
                <el-option
                  v-for="option in journalTypeOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
              <span v-if="isFieldChanged('JOURNAL_TYPE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('JOURNAL_TYPE') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="文献类型" prop="DOCUMENT_TYPE">
              <el-input
                v-model="paperForm.documentType"
                placeholder="文献类型"
                style="width: 100%;"
                :style="{ color: isFieldChanged('DOCUMENT_TYPE') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('DOCUMENT_TYPE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('DOCUMENT_TYPE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row >
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="paperForm.file" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="JCR大类" prop="JCR_CATEGORY">
              <el-input
                v-model="paperForm.jcrCategory"
                placeholder="JCR大类"
                style="width: 100%;"
                :style="{ color: isFieldChanged('JCR_CATEGORY') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('JCR_CATEGORY')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('JCR_CATEGORY') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否顶刊" prop="IS_TOP_JOURNAL">
              <el-input
                :value="paperForm.isTopJournal ? '是' : '否'"
                style="width: 100%;"
                :style="{ color: isFieldChanged('IS_TOP_JOURNAL') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('IS_TOP_JOURNAL')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('IS_TOP_JOURNAL') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="是否企业合作" prop="IS_ENTERPRISE_COOPERATION">
              <el-input
                :value="paperForm.isEnterpriseCooperation ? '是' : '否'"
                style="width: 100%;"
                :style="{ color: isFieldChanged('IS_ENTERPRISE_COOPERATION') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('IS_ENTERPRISE_COOPERATION')" style="color: red; font-size: 14px;">
      修改前: {{ getOldValue('IS_ENTERPRISE_COOPERATION') ? '是' : '否' }}
    </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="第一单位是否厦门大学" prop="isFirstUnitXmu">
              <el-input :value="paperForm.isFirstUnitXmu ? '是' : '否'" style="width: 100%;"
                        :style="{ color: isFieldChanged('IS_FIRST_UNIT_XMU') ? 'red' : 'inherit' }" readonly/>
              <span v-if="isFieldChanged('IS_FIRST_UNIT_XMU')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('IS_FIRST_UNIT_XMU') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第一单位是否有厦门大学医学院" prop="isFirstUnitXmuMedical">
              <el-input :value="paperForm.isFirstUnitXmuMedical ? '是' : '否'" style="width: 100%;"
                        :style="{ color: isFieldChanged('IS_FIRST_UNIT_XMU_MEDICAL') ? 'red' : 'inherit' }" readonly/>
              <span v-if="isFieldChanged('IS_FIRST_UNIT_XMU_MEDICAL')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('IS_FIRST_UNIT_XMU_MEDICAL') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="我校唯一通讯单位" prop="IS_XMU_ONLY_CORRESPONDING_UNIT" disabled>
              <el-input
                :value="paperForm.isXmuOnlyCorrespondingUnit ? '是' : '否'"
                style="width: 100%;"
                :style="{ color: isFieldChanged('IS_XMU_ONLY_CORRESPONDING_UNIT') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('IS_XMU_ONLY_CORRESPONDING_UNIT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('IS_XMU_ONLY_CORRESPONDING_UNIT')===true? '是' : '否' }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="境外合作" prop="IS_INTERNATIONAL_COLLABORATION"  disabled>
              <el-input
                :value="paperForm.isInternationalCollaboration ? '是' : '否'"
                style="width: 100%;"
                :style="{ color: isFieldChanged('IS_INTERNATIONAL_COLLABORATION') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('IS_INTERNATIONAL_COLLABORATION')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('IS_INTERNATIONAL_COLLABORATION')===true? '是' : '否' }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row>
      <el-col :span="24">
        <div v-for="(author, index) in paperForm.authorList" :key="index" class="author-row">
          <el-row>
            <el-col :span="6">
              <el-form-item :label="'排序: ' + (index + 1)+'  姓名'">
                <el-input v-model="author.name" placeholder="姓名" readonly/>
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
                <el-select v-model="author.identity" placeholder="选择身份" clearable multiple disabled>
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
                <el-select v-model="author.authorCategory" placeholder="选择类别" clearable multiple disabled>
                  <el-option label="第一作者" value="第一作者" />
                  <el-option label="参与作者" value="参与作者" />
                  <el-option label="通讯作者" value="通讯作者" />
                </el-select>
              </el-form-item>
            </el-col>


          </el-row>

          <el-row>
            <el-col :span="6">
              <el-form-item label="作者第一单位是否为本单位">
                <el-select v-model="author.location" placeholder="请选择" clearable disabled>
                  <el-option label="是" :value="1" />
                  <el-option label="否" :value="0" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="地址">
                <el-input v-model="author.address" placeholder="地址" type="textarea" readonly/>
              </el-form-item>
            </el-col>

<!--            <el-col :span="1">-->
<!--              <el-form-item label="">-->
<!--                <el-button @click="removeAuthor(index)" type="danger" icon="el-icon-delete" />-->
<!--              </el-form-item>-->
<!--            </el-col>-->

<!--            <el-col :span="1">-->
<!--              <el-form-item label="">-->
<!--                <el-button @click="addAuthor" type="primary" icon="el-icon-plus"></el-button>-->
<!--              </el-form-item>-->
<!--            </el-col>-->
          </el-row>
        </div>
      </el-col>
    </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="第一作者" prop="FIRST_AUTHORS">
              <el-input
                v-model="paperForm.firstAuthors"
                placeholder="第一作者"
                style="width: 100%;"
                :style="{ color: isFieldChanged('FIRST_AUTHORS') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('FIRST_AUTHORS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('FIRST_AUTHORS') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="第一作者单位" prop="FIRST_AUTHORS_UNITS">
              <el-input
                v-model="paperForm.firstAuthorsUnits"
                placeholder="第一作者单位"
                style="width: 100%;"
                :style="{ color: isFieldChanged('FIRST_AUTHORS_UNITS') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('FIRST_AUTHORS_UNITS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('FIRST_AUTHORS_UNITS') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="通讯作者" prop="CORRESPONDING_AUTHORS">
              <el-input
                v-model="paperForm.correspondingAuthors"
                placeholder="通讯作者"
                style="width: 100%;"
                :style="{ color: isFieldChanged('CORRESPONDING_AUTHORS') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('CORRESPONDING_AUTHORS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('CORRESPONDING_AUTHORS') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="通讯作者第一单位" prop="CORRESPONDING_AUTHORS_UNITS">
              <el-input
                v-model="paperForm.correspondingAuthorsUnits"
                placeholder="通讯作者单位"
                style="width: 100%;"
                :style="{ color: isFieldChanged('CORRESPONDING_AUTHORS_UNITS') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('CORRESPONDING_AUTHORS_UNITS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('CORRESPONDING_AUTHORS_UNITS') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="影响因子" prop="IMPACT_FACTOR">
              <el-input
                v-model="paperForm.impactFactor"
                placeholder="影响因子"
                style="width: 100%;"
                :style="{ color: isFieldChanged('IMPACT_FACTOR') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('IMPACT_FACTOR')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('IMPACT_FACTOR') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="刊物名称" prop="JOURNAL_NAME">
              <el-input
                v-model="paperForm.journalName"
                placeholder="刊物名称"
                style="width: 100%;"
                :style="{ color: isFieldChanged('JOURNAL_NAME') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('JOURNAL_NAME')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('JOURNAL_NAME') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="年度" prop="PUBLICATION_YEAR">
              <el-input
                v-model="paperForm.publicationYear"
                placeholder="年度"
                style="width: 100%;"
                :style="{ color: isFieldChanged('PUBLICATION_YEAR') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('PUBLICATION_YEAR')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PUBLICATION_YEAR') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="月份" prop="PUBLICATION_MONTH">
              <el-input
                v-model="paperForm.publicationMonth"
                placeholder="月份"
                style="width: 100%;"
                :style="{ color: isFieldChanged('PUBLICATION_MONTH') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('PUBLICATION_MONTH')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PUBLICATION_MONTH') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row>
          <el-col :span="12">
            <el-form-item label="卷" prop="VOLUME">
              <el-input
                v-model="paperForm.volume"
                placeholder="卷"
                style="width: 100%;"
                :style="{ color: isFieldChanged('VOLUME') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('VOLUME')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('VOLUME') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="期" prop="ISSUE">
              <el-input
                v-model="paperForm.issue"
                placeholder="期"
                style="width: 100%;"
                :style="{ color: isFieldChanged('ISSUE') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('ISSUE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('ISSUE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="开始页码" prop="START_PAGE">
              <el-input
                v-model="paperForm.startPage"
                placeholder="开始页码"
                style="width: 100%;"
                :style="{ color: isFieldChanged('START_PAGE') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('START_PAGE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('START_PAGE') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束页码" prop="END_PAGE">
              <el-input
                v-model="paperForm.endPage"
                placeholder="结束页码"
                style="width: 100%;"
                :style="{ color: isFieldChanged('END_PAGE') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('END_PAGE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('END_PAGE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="WOS" prop="WOS">
              <el-input
                v-model="paperForm.wos"
                placeholder="WOS"
                style="width: 100%;"
                :style="{ color: isFieldChanged('WOS') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('WOS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('WOS') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="ISSN" prop="ISSN">
              <el-input
                v-model="paperForm.issn"
                placeholder="ISSN"
                style="width: 100%;"
                :style="{ color: isFieldChanged('ISSN') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('ISSN')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('ISSN') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="DOI" prop="DOI">
              <el-input
                v-model="paperForm.doi"
                placeholder="DOI"
                style="width: 100%;"
                :style="{ color: isFieldChanged('DOI') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('DOI')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('DOI') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备注" prop="REMARKS">
              <el-input
                v-model="paperForm.remarks"
                placeholder="备注"
                style="width: 100%;"
                :style="{ color: isFieldChanged('REMARKS') ? 'red' : 'inherit' }"
                readonly
              />
              <span v-if="isFieldChanged('REMARKS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('REMARKS') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>


      </el-form>
    </el-card>
    <!-- 提交组件 -->
    <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
    <!-- 审批记录 -->
    <approvalRecord ref="approvalRecordRef" />
  </div>
</template>

<script setup lang="ts" name="PaperClaimComponent">
import { nextTick, ref } from 'vue';
import { ComponentInternalInstance } from 'vue';
import { defineProps } from 'vue';

import { ElForm, ElFormItem, ElInput, ElButton, ElCol, ElRow, ElDatePicker } from 'element-plus';

import { startWorkFlow } from '@/api/workflow/task';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import { PaperDataVO, PaperForm } from '@/api/achievement/paper/paperClaim/types';
import { AxiosResponse } from 'axios';
import { getPaperHandleDataById } from '@/api/achievement/paper';
import api, { getUserProfile } from '@/api/system/user';
import HandleAchUserDataForm from '@/views/achievement/achuser/HandleAchUserDataForm.vue';
import { getAchHistoryLastByAchId, getAchUser } from '@/api/achievement';
import { AchievementTypeEnum, TableNameEnum } from '@/api/achievement/type';
import { getDicts } from '@/api/system/dict/data';
import { UserVO } from '@/api/system/user/types';
import useUserStore from '@/store/modules/user';
const userOptions = ref<UserVO[]>([]);
const deptId: any = ref(useUserStore().deptId)?.value;

const achUserForm = ref({
  userNames: undefined,
  deptNames: undefined
});
const paperFormRef = ref(ElForm);
const buttonLoading = ref(false);
const loading = ref(true);
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
//路由参数
const routeParams = ref<Record<string, any>>({});
//提交流程数据
const submitFormData = ref<StartProcessBo>({
  businessId: '',
  flowCode: '',
  variables: {}
});
const journalTypeOptions = ref([]);

const taskVariables = ref<Record<string, any>>({});
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
//审批记录组件
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();

const initFormData: PaperForm = {
  id: 0,
  unit: '',
  departmentCenter: '',
  paperTitle: '',
  journalName: '',
  journalType: '',
  isTopJournal: false,
  jcrCategory: '',
  impactFactor: '',
  documentType: '',
  isGraduatePublished: false,
  isFirstUnitXmu: false,
  isFirstUnitXmuMedical: false,
  firstUnitInternalCorrespondingCount: 0,
  isXmuOnlyCorrespondingUnit: false,
  isInternationalCollaboration: false,
  firstAuthors: '',
  firstAuthorsUnits: '',
  correspondingAuthors: '',
  correspondingAuthorsUnits: '',
  allAuthors: '',
  publicationYear: '',
  publicationMonth: '',
  volume: '',
  file:'',
  issue: '',
  startPage: '',
  endPage: '',
  doi: '',
  wos: '',
  issn: '',
  remarks: '',
  status: '',
  paperId: 0,
  authorsJson: '',
  authorList:[],
  isEnterpriseCooperation:undefined,
};
const paperForm = ref(initFormData);
const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值


const getRelation = async () => {
  const res = await getAchUser(routeParams.value.id, AchievementTypeEnum.PAPER);
  Object.assign(achUserForm.value, res.data);
};
/** 表单重置 */
const reset = () => {
  paperForm.value = initFormData;
};

/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getPaperHandleDataById(routeParams.value.id);
    paperForm.value.authorList = JSON.parse(res.data.authorsJson);
    Object.assign(paperForm.value, res.data);
    loading.value = false;
    buttonLoading.value = false;
    if(paperForm.value.id!=null){
      getAchHistoryLastByAchId(paperForm.value.id, { tableName: TableNameEnum.ACH_PAPER }).then(res => {
        if (res.data.changedData) {
          changedData.value = JSON.parse(res.data.changedData);
        }
      });
    }

  });
};
// 获取修改前的值
const getOldValue = (key: string) => {
  if (changedData.value[key] && changedData.value[key].includes('->')) {
    if(key==='AUTHORS_JSON'){
      return JSON.parse(changedData.value[key].split('->')[0].trim()); // 获取修改前的值
    }
    return changedData.value[key].split('->')[0].trim(); // 获取修改前的值
  }
  return null;
};

const isFieldChanged = (key: string) => {
  return !!changedData.value[key]; // 检查字段是否被修改
};
/* 认领按钮 */
const submitForm = async () => {
  const valid = await new Promise<boolean>((resolve) => {
    paperFormRef.value?.validate((v: boolean) => resolve(v));
  });
  if (!valid) return;

  buttonLoading.value = true;
  try {
    let res: AxiosResponse<PaperDataVO>;
    await handleStartWorkFlow(paperForm.value);
  } catch (err) {
    proxy?.$modal.msgError('启动流程失败，请稍后重试');
    console.error(err);
  } finally {
    buttonLoading.value = false;
  }
};


//发起流程
const handleStartWorkFlow = async (data: any) => {
  try {

    submitFormData.value.businessId = data.paperId;
    //流程变量
    taskVariables.value = {
      entity: data,
      deptId: deptId
    };
    submitFormData.value.variables = taskVariables.value;

    const resp = await startWorkFlow(submitFormData.value);
    if (submitVerifyRef.value) {
      buttonLoading.value = false;
      submitVerifyRef.value.openDialog(resp.data.taskId);
    }
  } finally {
    buttonLoading.value = false;
  }
};

//审批
const approvalVerifyOpen = async () => {
  submitVerifyRef.value.openDialog(routeParams.value.taskId);
};

//审批记录
const handleApprovalRecord = () => {
  // 流程中的业务id存的是处理后论文的id 而不是原始论文的id
  approvalRecordRef.value.init(paperForm.value.paperId);
};
//提交回调
const submitCallback = async () => {
  await proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
//校验认领按钮是否显示
const submitButtonShow = computed(() => {
  return (
    routeParams.value.type === 'claim'
  );
});

//校验审批按钮是否显示
const approvalButtonShow = computed(() => {
  return routeParams.value.type === 'approval' && paperForm.value.status && paperForm.value.status === 'waiting';
});

//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};


// 查询用户信息 获取到当前用户所属角色
const getUserRoleKey = async () => {    //判断用户权限 发起单位认领 /个人认领流程
  const res = await getUserProfile();
  const roleTableMap = {
    'achunit': 'paper_uclaim',  // 成果部门认领
    'achperson': 'paper_claim'    // 成果个人认领
  };
  const roles = res.data?.user?.roles || [];
  // 默认表名为空
  let tableName = '';
  // console.log(roles);
  // 如果有多个角色 优先检查 'achunit' 角色 多个情况下会默认走单位认领流程
  if (roles.some(item => item.roleKey === 'superadmin')) {
    tableName = roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achunit')) {
    tableName = roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achperson')) {
    tableName = roleTableMap['achperson'];
  }
  // 设置表名
  submitFormData.value.flowCode = tableName;
};

const initDictData = async () => {
  getDicts('journal_level').then(res => {
    journalTypeOptions.value = res.data;
  });
};
const getUserSelect = async () => {
  const res = await api.listUser();
  userOptions.value = res.rows;
};
onMounted(() => {
  getUserRoleKey();
  getUserSelect();
  initDictData();
  nextTick(async () => {
    routeParams.value = proxy.$route.query;
    reset();
    loading.value = false;
    if (routeParams.value.type === 'claim' || routeParams.value.type === 'approval' || routeParams.value.type === 'view') {
      getInfo();
      await getRelation();
    }
    if (routeParams.value.type === 'claim') {
      paperForm.value.status = 'claim';
    }
  });
});
</script>

<style lang="scss" scoped>
.el-collapse-item.large-title .el-collapse-item__header {
  font-size: 30px !important; /* 使用 !important 确保样式被应用 */
}

.mb-2 {
  margin-bottom: 20px;
}

.budget-form {
  max-width: 600px;
  margin: auto;
}
</style>
