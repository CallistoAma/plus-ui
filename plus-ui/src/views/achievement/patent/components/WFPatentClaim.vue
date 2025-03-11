<template>
  <div class="p-2" style="display: flex; flex-direction: column; min-height: 90vh;">
    <el-card shadow="never">
      <div style="display: flex; justify-content: space-between">
        <div>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="info" @click="submitForm('draft')">暂存
          </el-button>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="primary" @click="submitForm('submit')">提
            交
          </el-button>
          <el-button v-if="approvalButtonShow" :loading="buttonLoading" type="primary" @click="approvalVerifyOpen">
            审批
          </el-button>
          <el-button
            v-if="patentForm && patentForm.id && patentForm.claimState && patentForm.claimState!==ClaimStateEnum.DRAFT && patentForm.claimState!==ClaimStateEnum.ADMIN"
            type="primary" @click="handleApprovalRecord">流程进度
          </el-button>
        </div>
        <div>
          <el-button style="float: right" @click="goBack()">返回</el-button>
        </div>
      </div>
    </el-card>
    <el-card shadow="never" v-if="routeParams.type !== 'add'">
      <b style="font-size: 18px">关联信息</b>
      <el-form :model="achUserForm" label-width="100px">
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
      <b style="font-size: 18px">专利信息</b>
      <el-form ref="patentFormRef" :model="patentForm" align-center label-width="auto" style="padding:20px;"
               :disabled="routeParams.type === 'view'" :rules="rules">
        <el-row>
          <!-- 专利号 -->
          <el-col :span="12">
            <el-form-item label="专利号" prop="publishId">
              <el-input
                v-model="patentForm.publishId"
                placeholder="专利号"
                :style="{ color: isFieldChanged('PUBLISH_ID') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PUBLISH_ID')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PUBLISH_ID') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 专利标题 -->
          <el-col :span="12">
            <el-form-item label="专利标题" prop="title">
              <el-input
                v-model="patentForm.title"
                placeholder="专利标题"
                :style="{ color: isFieldChanged('TITLE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('TITLE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('TITLE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 申请日期 -->
          <el-col :span="12">
            <el-form-item label="申请日期" prop="applicationDate">
              <el-date-picker
                v-model="patentForm.applicationDate"
                placeholder="申请日期"
                type="date"
                value-format="YYYY-MM-DD"
                :style="{ color: isFieldChanged('APPLICATION_DATE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('APPLICATION_DATE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('APPLICATION_DATE') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 公布日期 -->
          <el-col :span="12">
            <el-form-item label="公布日期" prop="pubDate">
              <el-date-picker
                v-model="patentForm.pubDate"
                placeholder="公布日期"
                type="date"
                value-format="YYYY-MM-DD"
                :style="{ color: isFieldChanged('PUB_DATE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PUB_DATE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PUB_DATE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 当前申请人 -->
          <el-col :span="12">
            <el-form-item label="当前申请人" prop="tcurrentProposer">
              <el-input
                v-model="patentForm.tcurrentProposer"
                placeholder="当前申请人"
                :style="{ color: isFieldChanged('T_CURRENT_PROPOSER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('T_CURRENT_PROPOSER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('T_CURRENT_PROPOSER') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 原申请人（组织） -->
          <el-col :span="12">
            <el-form-item label="原申请人（组织）" prop="origProposer">
              <el-input
                v-model="patentForm.origProposer"
                placeholder="原申请人（组织）"
                :style="{ color: isFieldChanged('ORIG_PROPOSER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('ORIG_PROPOSER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('ORIG_PROPOSER') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 首次公开日期 -->
          <el-col :span="12">
            <el-form-item label="首次公开日期" prop="firstPubDate">
              <el-date-picker
                v-model="patentForm.firstPubDate"
                placeholder="首次公开日期"
                type="date"
                value-format="YYYY-MM-DD"
                :style="{ color: isFieldChanged('FIRST_PUB_DATE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('FIRST_PUB_DATE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('FIRST_PUB_DATE') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 申请号 -->
          <el-col :span="12">
            <el-form-item label="申请号" prop="applicationId">
              <el-input
                v-model="patentForm.applicationId"
                placeholder="申请号"
                :style="{ color: isFieldChanged('APPLICATION_ID') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('APPLICATION_ID')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('APPLICATION_ID') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 专利摘要 -->
          <el-col :span="12">
            <el-form-item label="专利摘要" prop="summary">
              <el-input
                v-model="patentForm.summary"
                placeholder="专利摘要"
                :style="{ color: isFieldChanged('SUMMARY') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('SUMMARY')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('SUMMARY') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 专利码 -->
          <el-col :span="12">
            <el-form-item label="专利码" prop="code">
              <el-input
                v-model="patentForm.code"
                placeholder="专利码"
                :style="{ color: isFieldChanged('CODE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('CODE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('CODE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 专利类型 -->
          <el-col :span="12">
            <el-form-item label="专利类型" prop="type">
              <el-select
                v-model="patentForm.type"
                placeholder="请选择专利类型"
                clearable
                :style="{ color: isFieldChanged('TYPE') ? 'red' : 'inherit' }"
              >
                <el-option label="授权发明" value="授权发明"></el-option>
                <el-option label="发明申请" value="发明申请"></el-option>
                <el-option label="发明专利" value="发明专利"></el-option>
              </el-select>
              <span v-if="isFieldChanged('TYPE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('TYPE') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 发明人 -->
          <el-col :span="12">
            <el-form-item label="发明人" prop="authorFullNames">
              <el-input
                v-model="patentForm.authorFullNames"
                placeholder="发明人"
                :style="{ color: isFieldChanged('AUTHOR_FULL_NAMES') ? 'red' : 'inherit' }"
                :value="authorNames"
                disabled
              />
              <span v-if="isFieldChanged('AUTHOR_FULL_NAMES')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('AUTHOR_FULL_NAMES') }}
      </span>
            </el-form-item>
          </el-col>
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
<!--                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;-->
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
              <el-input
                v-model="patentForm.curFirstProposer"
                placeholder="当前第一申请人"
                :style="{ color: isFieldChanged('CUR_FIRST_PROPOSER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('CUR_FIRST_PROPOSER')" style="color: red; font-size: 14px;">
          修改前: {{ getOldValue('CUR_FIRST_PROPOSER') }}
        </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="当前第一申请人地址" prop="curFirstProposerAddress">
              <el-input
                v-model="patentForm.curFirstProposerAddress"
                placeholder="当前第一申请人地址"
                :style="{ color: isFieldChanged('CUR_FIRST_PROPOSER_ADDRESS') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('CUR_FIRST_PROPOSER_ADDRESS')" style="color: red; font-size: 14px;">
          修改前: {{ getOldValue('CUR_FIRST_PROPOSER_ADDRESS') }}
        </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="IPC" prop="ipc">
              <el-input
                v-model="patentForm.ipc"
                placeholder="IPC"
                :style="{ color: isFieldChanged('IPC') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('IPC')" style="color: red; font-size: 14px;">
          修改前: {{ getOldValue('IPC') }}
        </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="非专利引用文献" prop="nonPatentReference">
              <el-input
                v-model="patentForm.nonPatentReference"
                placeholder="非专利引用文献"
                :style="{ color: isFieldChanged('NON_PATENT_REFERENCE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('NON_PATENT_REFERENCE')" style="color: red; font-size: 14px;">
          修改前: {{ getOldValue('NON_PATENT_REFERENCE') }}
        </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="非专利引用文献数量" prop="nnonPatentReference">
              <el-input
                v-model="patentForm.nnonPatentReference"
                placeholder="非专利引用文献数量"
                :style="{ color: isFieldChanged('NNON_PATENT_REFERENCE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('NNON_PATENT_REFERENCE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('NNON_PATENT_REFERENCE') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="被引用的专利列表" prop="patentCited">
              <el-input
                v-model="patentForm.patentCited"
                placeholder="被引用的专利列表"
                :style="{ color: isFieldChanged('PATENT_CITED') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PATENT_CITED')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PATENT_CITED') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="被引用的专利数量" prop="npatentCited">
              <el-input
                v-model="patentForm.npatentCited"
                placeholder="被引用的专利数量"
                :style="{ color: isFieldChanged('NPATENT_CITED') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('NPATENT_CITED')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('NPATENT_CITED') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="引用专利" prop="patentCite">
              <el-input
                v-model="patentForm.patentCite"
                placeholder="引用专利"
                :style="{ color: isFieldChanged('PATENT_CITE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PATENT_CITE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PATENT_CITE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="引用的专利数量" prop="npatentCite">
              <el-input
                v-model="patentForm.npatentCite"
                placeholder="引用的专利数量"
                :style="{ color: isFieldChanged('NPATENT_CITE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('NPATENT_CITE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('NPATENT_CITE') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="3年内被引用数量" prop="ncited3year">
              <el-input
                v-model="patentForm.ncited3year"
                placeholder="3年内被引用数量"
                :style="{ color: isFieldChanged('NCITED_3_YEAR') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('NCITED_3_YEAR')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('NCITED_3_YEAR') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row>
          <el-col :span="12">
            <el-form-item label="5年内被引用数量" prop="ncited5year">
              <el-input
                v-model="patentForm.ncited5year"
                placeholder="5年内被引用数量"
                :style="{ color: isFieldChanged('NCITED_5_YEAR') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('NCITED_5_YEAR')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('NCITED_5_YEAR') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="专利的法律状态" prop="legalStatus">
              <el-input
                v-model="patentForm.legalStatus"
                placeholder="专利的法律状态"
                :style="{ color: isFieldChanged('LEGAL_STATUS') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('LEGAL_STATUS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('LEGAL_STATUS') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="专利价值估算" prop="worth">
              <el-input
                v-model="patentForm.worth"
                placeholder="专利价值估算"
                :style="{ color: isFieldChanged('WORTH') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('WORTH')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('WORTH') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="原申请人的文本描述" prop="torigProposer">
              <el-input
                v-model="patentForm.torigProposer"
                placeholder="原申请人的文本描述"
                :style="{ color: isFieldChanged('TORIG_PROPOSER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('TORIG_PROPOSER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('TORIG_PROPOSER') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="原申请人所属国家" prop="origProposerNation">
              <el-input
                v-model="patentForm.origProposerNation"
                placeholder="原申请人所属国家"
                :style="{ color: isFieldChanged('ORIG_PROPOSER_NATION') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('ORIG_PROPOSER_NATION')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('ORIG_PROPOSER_NATION') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="当前申请人所属国家" prop="currentProposerNation">
              <el-input
                v-model="patentForm.currentProposerNation"
                placeholder="当前申请人所属国家"
                :style="{ color: isFieldChanged('CURRENT_PROPOSER_NATION') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('CURRENT_PROPOSER_NATION')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('CURRENT_PROPOSER_NATION') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="专利申请的受理机构" prop="office">
              <el-input
                v-model="patentForm.office"
                placeholder="专利申请的受理机构"
                :style="{ color: isFieldChanged('OFFICE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('OFFICE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('OFFICE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

         <el-row>
          <el-col :span="12">
            <el-form-item label="专利权人" prop="patentOwner">
              <el-input v-model="patentForm.patentOwner" placeholder="专利权人"  :style="{ color: isFieldChanged('PATENT_OWNER') ? 'red' : 'inherit' }"/>
              <span v-if="isFieldChanged('PATENT_OWNER')" style="color: red; font-size: 14px;">修改前: {{ getOldValue('PATENT_OWNER') }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="授权国家或地区" prop="grantCountryOrRegion">
              <el-input v-model="patentForm.grantCountryOrRegion" placeholder="授权国家或地区" :style="{ color: isFieldChanged('GRANT_COUNTRY_OR_REGION') ? 'red' : 'inherit' }"/>
              <span v-if="isFieldChanged('GRANT_COUNTRY_OR_REGION')" style="color: red; font-size: 14px;">修改前: {{ getOldValue('GRANT_COUNTRY_OR_REGION') }}</span>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row>
          <el-col :span="12">
            <el-form-item label="是否转化" prop="isTransformed">
              <el-radio-group
                v-model="patentForm.isTransformed"
                :style="{ color: isFieldChanged('IS_TRANSFORMED') ? 'red' : 'inherit' }"
              >
                <el-radio :label="1">是</el-radio>
                <el-radio :label="0">否</el-radio>
              </el-radio-group>
              <span v-if="isFieldChanged('IS_TRANSFORMED')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('IS_TRANSFORMED') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="patentForm.isTransformed === 1">
          <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-input
                v-model="patentForm.unit"
                placeholder="单位"
                :style="{ color: isFieldChanged('UNIT') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('UNIT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('UNIT') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input
                v-model="patentForm.projectName"
                placeholder="项目名称"
                :style="{ color: isFieldChanged('PROJECT_NAME') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PROJECT_NAME')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PROJECT_NAME') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="patentForm.isTransformed === 1">
          <el-col :span="12">
            <el-form-item label="项目负责人" prop="projectLeader">
              <el-input
                v-model="patentForm.projectLeader"
                placeholder="项目负责人"
                :style="{ color: isFieldChanged('PROJECT_LEADER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PROJECT_LEADER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PROJECT_LEADER') }}
      </span>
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
                :style="{ color: isFieldChanged('SIGNING_DATE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('SIGNING_DATE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('SIGNING_DATE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="patentForm.isTransformed === 1">
          <el-col :span="12">
            <el-form-item label="转化方式" prop="transformationMethod">
              <el-input
                v-model="patentForm.transformationMethod"
                placeholder="转化方式"
                :style="{ color: isFieldChanged('TRANSFORMATION_METHOD') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('TRANSFORMATION_METHOD')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('TRANSFORMATION_METHOD') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合同金额（万元）" prop="contractAmount">
              <el-input-number
                v-model="patentForm.contractAmount"
                :precision="2"
                placeholder="合同金额（万元）"
                :style="{ color: isFieldChanged('CONTRACT_AMOUNT') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('CONTRACT_AMOUNT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('CONTRACT_AMOUNT') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="patentForm.isTransformed === 1">
          <el-col :span="12">
            <el-form-item label="合作单位/转化单位" prop="cooperatingUnit">
              <el-input
                v-model="patentForm.cooperatingUnit"
                placeholder="合作单位/转化单位"
                :style="{ color: isFieldChanged('COOPERATING_UNIT') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('COOPERATING_UNIT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('COOPERATING_UNIT') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="到账情况" prop="paymentStatus">
              <el-input
                v-model="patentForm.paymentStatus"
                placeholder="到账情况"
                :style="{ color: isFieldChanged('PAYMENT_STATUS') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PAYMENT_STATUS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PAYMENT_STATUS') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row v-if="patentForm.isTransformed === 1">
          <el-col :span="12">
            <el-form-item label="学院分配（万元）" prop="collegeDistribution">
              <el-input-number
                v-model="patentForm.collegeDistribution"
                :precision="2"
                placeholder="学院分配（万元）"
                :style="{ color: isFieldChanged('COLLEGE_DISTRIBUTION') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('COLLEGE_DISTRIBUTION')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('COLLEGE_DISTRIBUTION') }}
      </span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="课题组分配（万元）" prop="groupDistribution">
              <el-input-number
                v-model="patentForm.groupDistribution"
                :precision="2"
                placeholder="课题组分配（万元）"
                :style="{ color: isFieldChanged('GROUP_DISTRIBUTION') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('GROUP_DISTRIBUTION')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('GROUP_DISTRIBUTION') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row>
          <el-form-item label="备注" prop="remarks" style="width: 1500px">
            <el-input
              v-model="patentForm.remarks"
              placeholder="备注"
              type="textarea"
              :rows="5"
              :style="{ color: isFieldChanged('REMARKS') ? 'red' : 'inherit' }"
            />
            <span v-if="isFieldChanged('REMARKS')" style="color: red; font-size: 14px;">
      修改前: {{ getOldValue('REMARKS') }}
    </span>
          </el-form-item>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="patentForm.file"/>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-form-item label="专利说明书" prop="tutorial" style="width: 1500px">
            <el-input
              v-model="patentForm.tutorial"
              placeholder="专利说明书"
              type="textarea"
              :rows="5"
              :style="{ color: isFieldChanged('TUTORIAL') ? 'red' : 'inherit' }"
            />
            <span v-if="isFieldChanged('TUTORIAL')" style="color: red; font-size: 14px;">
      修改前: {{ getOldValue('TUTORIAL') }}
    </span>
          </el-form-item>
        </el-row>

      </el-form>
    </el-card>
    <!-- 提交组件 -->
    <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback" />
    <!-- 审批记录 -->
    <approvalRecord ref="approvalRecordRef" />

  </div>

</template>
<script setup lang="ts" name="PatentClaimComponent">
import { ElButton, ElCol, ElDatePicker, ElForm, ElFormItem, ElInput, ElRow } from 'element-plus';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import { ComponentInternalInstance, nextTick, ref } from 'vue';
import { startWorkFlow } from '@/api/workflow/task';
import { getPatentDetail, updatePatentData, addPatentData } from '@/api/achievement/patent';
import { getUserProfile } from '@/api/system/user';
import { AxiosResponse } from 'axios';
import { PatentVO } from '@/api/achievement/patent/types';
import { getAchHistoryLastByAchId, getAchUser } from '@/api/achievement';
import { AchievementTypeEnum, ClaimStateEnum, TableNameEnum } from '@/api/achievement/type';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const buttonLoading = ref(false);
const loading = ref(true);
const patentFormRef = ref<ElFormInstance>();
const achUserForm = ref({
  userNames: undefined,
  deptNames: undefined
});
//路由参数
const routeParams = ref<Record<string, any>>({});
//提交流程数据
const submitFormData = ref<StartProcessBo>({
  businessKey: '',
  tableName: '',
  variables: {}
});
const getRelation = async () => {
  const res = await getAchUser(routeParams.value.id, AchievementTypeEnum.PATENT);
  Object.assign(achUserForm.value, res.data);
};
const taskVariables = ref<Record<string, any>>({});
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
//审批记录组件
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();

const initFormData: PatentVO = {
  collegeDistribution: 0,
  contractAmount: 0,
  cooperatingUnit: '',
  groupDistribution: 0,
  isTransformed: 0,
  paymentStatus: '',
  projectLeader: '',
  projectName: '',
  remarks: '',
  signingDate: '',
  transformationMethod: '',
  unit: '',
  applicationDate: '',
  applicationId: '',
  authorFullNames: '',
  authorFullNamesJson: '',
  code: '',
  curFirstProposer: '',
  curFirstProposerAddress: '',
  currentProposerNation: '',
  firstPubDate: '',
  id: 0,
  ipc: '',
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
  pubDate: '',
  publishId: '',
  summary: '',
  tCurrentProposer: '',
  title: '',
  torigProposer: '',
  tutorial: '',
  type: '',
  worth: '',
  file: '',
  patentOwner: '',
  grantCountryOrRegion: ''
};
const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值
const patentForm = ref(initFormData);
const validateIsTransformed = (rule, value, callback) => {
  if (patentForm.meetingType === 1 && !value) {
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


/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getPatentDetail(routeParams.value.id);
    authorList.value = JSON.parse(res.data.authorFullNamesJson)
    Object.assign(patentForm.value, res.data);
    loading.value = false;
    buttonLoading.value = false;
  });

  getAchHistoryLastByAchId(routeParams.value.id, { tableName: TableNameEnum.ACH_PATENT }).then(res => {
    if (res.data.changedData) {
      changedData.value = JSON.parse(res.data.changedData);
    }
  });
};
// 获取修改前的值
const getOldValue = (key: string) => {
  if (changedData.value[key] && changedData.value[key].includes('->')) {
    return changedData.value[key].split('->')[0].trim(); // 获取修改前的值
  }
  return null;
};

const isFieldChanged = (key: string) => {
  return !!changedData.value[key]; // 检查字段是否被修改
};
/** 表单重置 */
const reset = () => {
  patentForm.value = initFormData;
};
/* 认领按钮 */
const submitForm = (status: string) => {
  try {
    patentForm.value.authorFullNames = authorNames.value;
    patentFormRef.value?.validate(async (valid: boolean) => {
      if (valid) {
        buttonLoading.value = true;
        let res: AxiosResponse<PatentVO>;
        patentForm.value.authorFullNamesJson = JSON.stringify(authorList.value);
        if (patentForm.value.id) {
          await updatePatentData(patentForm.value);
        } else {
          res = await addPatentData(patentForm.value);
          patentForm.value.id = res.data.id;
        }
        if (status === 'draft') {
          buttonLoading.value = false;
          proxy?.$modal.msgSuccess('暂存成功');
          proxy.$tab.closePage(proxy.$route);
          proxy.$router.go(-1);
        } else {
          await handleStartWorkFlow(patentForm.value);
        }
      }
    });
  } finally {
    buttonLoading.value = false;
  }
};

//发起流程
const handleStartWorkFlow = async (data: PatentVO) => {
  try {
    submitFormData.value.businessKey = data.id;
    //流程变量
    taskVariables.value = {
      entity: data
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
    tableName = 'patent' + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achunit')) {
    tableName = 'patent' + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achperson')) {
    tableName = 'patent' + roleTableMap['achperson'];
  }
  // 设置表名
  submitFormData.value.tableName = tableName;
};

//审批
const approvalVerifyOpen = async () => {
  submitVerifyRef.value.openDialog(routeParams.value.taskId);
};

//审批记录
const handleApprovalRecord = () => {
  approvalRecordRef.value.init(patentForm.value.id);
};
//提交回调
const submitCallback = async () => {
  await proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
//校验认领按钮是否显示
const submitButtonShow = computed(() => {
  return (
    routeParams.value.type === 'claim' || routeParams.value.type === 'add' ||
    (routeParams.value.type === 'update' &&
      patentForm.value.claimState &&
      (patentForm.value.claimState === ClaimStateEnum.DRAFT || patentForm.value.claimState === ClaimStateEnum.BACK || patentForm.value.claimState === ClaimStateEnum.CANCEL))
  );
});

//校验审批按钮是否显示
const approvalButtonShow = computed(() => {
  return routeParams.value.type === 'approval' && patentForm.value.claimState && patentForm.value.claimState === ClaimStateEnum.WAITING;
});

//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};

onMounted(() => {
  getUserRoleKey();
  nextTick(async () => {
    routeParams.value = proxy.$route.query;
    reset();
    loading.value = false;
    if (routeParams.value.type === 'claim' || routeParams.value.type === 'approval'
      || routeParams.value.type === 'view' || routeParams.value.type === 'update') {
      getInfo();
      await getRelation();
    }
  });
});
</script>
<style scoped lang="scss">

</style>
