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
    <el-card>
      <el-form ref="patentFormRef" :model="patentForm" align-center label-width="auto" style="padding:20px;"
               :disabled="routeParams.type === 'view'" :rules="rules">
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
              <el-option label="软件著作" value="软件著作"></el-option>
            </el-select>
            <span v-if="isFieldChanged('TYPE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('TYPE') }}
      </span>
          </el-form-item>
        </el-col>
      </el-row>
      </el-form>
    </el-card>
    <el-card shadow="never" v-if="patentForm.type!=='软件著作'">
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
            <el-form-item label="专利名称" prop="title">
              <el-input
                v-model="patentForm.title"
                placeholder="专利名称"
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
          <el-col :span="12">
            <el-form-item label="专利权人" prop="patentOwner">
              <el-input v-model="patentForm.patentOwner" placeholder="专利权人"
                        :style="{ color: isFieldChanged('PATENT_OWNER') ? 'red' : 'inherit' }"/>
              <span v-if="isFieldChanged('PATENT_OWNER')"
                    style="color: red; font-size: 14px;">修改前: {{ getOldValue('PATENT_OWNER') }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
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
                    <el-input v-model="author.name" placeholder="发明人"/>
                  </el-form-item>
                </el-col>

                <el-col :span="8">
                  <el-form-item label="身份">
                    <el-select v-model="author.identity" placeholder="选择身份" clearable multiple>
                      <el-option label="教师" value="教师"/>
                      <el-option label="本科生" value="本科生"/>
                      <el-option label="硕士" value="硕士"/>
                      <el-option label="博士" value="博士"/>
                      <el-option label="博士后" value="博士后"/>
                    </el-select>
                  </el-form-item>
                </el-col>
                &nbsp;&nbsp;&nbsp;&nbsp;
                <el-button @click="removeAuthor(index)" type="danger" icon="Delete"/>
                <el-button @click="addAuthor" type="primary" icon="Plus"></el-button>
              </el-row>
            </div>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="统计单位" prop="staUnit">
              <el-input
                v-model="patentForm.staUnit"
                placeholder="统计单位"
                :style="{ color: isFieldChanged('STA_UNIT') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('STA_UNIT')" style="color: red; font-size: 14px;">
                修改前: {{ getOldValue('STA_UNIT') }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
                <el-form-item label="申请单位" prop="applyUnit">
                  <el-input
                    v-model="patentForm.applyUnit"
                    placeholder="申请单位"
                    :style="{ color: isFieldChanged('APPLY_UNIT') ? 'red' : 'inherit' }"
                  />
                  <span v-if="isFieldChanged('APPLY_UNIT')" style="color: red; font-size: 14px;">
                    修改前: {{ getOldValue('APPLY_UNIT') }}</span>
                </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="国别" prop="country">
              <el-input
                v-model="patentForm.country"
                placeholder="国别"
                :style="{ color: isFieldChanged('COUNTRY') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('COUNTRY')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('COUNTRY') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="授权日期" prop="authorizationDate">
              <el-date-picker
                v-model="patentForm.authorizationDate"
                type="date"
                placeholder="授权日期"
                value-format="YYYY-MM-DD"
                :style="{ color: isFieldChanged('AUTHORIZATION_DATE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('AUTHORIZATION_DATE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('AUTHORIZATION_DATE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="公开号" prop="publicationNumber">
              <el-input
                v-model="patentForm.publicationNumber"
                placeholder="公开号"
                :style="{ color: isFieldChanged('PUBLICATION_NUMBER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PUBLICATION_NUMBER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PUBLICATION_NUMBER') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="申请号" prop="applicationNumber">
              <el-input
                v-model="patentForm.applicationNumber"
                placeholder="申请号"
                :style="{ color: isFieldChanged('APPLICATION_NUMBER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('APPLICATION_NUMBER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('APPLICATION_NUMBER') }}
      </span>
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
      </el-form>
    </el-card>
    <el-card shadow="never" v-if="patentForm.type==='软件著作'">
      <b style="font-size: 18px">软著信息</b>
      <el-form ref="patentFormRef" :model="patentForm" align-center label-width="auto" style="padding:20px;"
               :disabled="routeParams.type === 'view'" :rules="rules">
        <el-row>
          <el-col :span="12">
            <el-form-item label="著作权名称" prop="copyrightName">
              <el-input
                v-model="patentForm.copyrightName"
                placeholder="著作权名称"
                :style="{ color: isFieldChanged('COPYRIGHT_NAME') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('COPYRIGHT_NAME')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('COPYRIGHT_NAME') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="著作权名称（预申请）" prop="preCopyrightName">
              <el-input
                v-model="patentForm.preCopyrightName"
                placeholder="著作权名称（预申请）"
                :style="{ color: isFieldChanged('PRE_COPYRIGHT_NAME') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PRE_COPYRIGHT_NAME')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PRE_COPYRIGHT_NAME') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="软件简称" prop="softwareAbbreviation">
              <el-input
                v-model="patentForm.softwareAbbreviation"
                placeholder="软件简称"
                :style="{ color: isFieldChanged('SOFTWARE_ABBREVIATION') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('SOFTWARE_ABBREVIATION')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('SOFTWARE_ABBREVIATION') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="著作权状态" prop="copyrightStatus">
              <el-select
                v-model="patentForm.copyrightStatus"
                placeholder="著作权状态"
                :style="{ color: isFieldChanged('COPYRIGHT_STATUS') ? 'red' : 'inherit' }"
              >
                <el-option label="预申请" value="预申请" />
                <el-option label="已登记" value="已登记" />
              </el-select>
              <span v-if="isFieldChanged('COPYRIGHT_STATUS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('COPYRIGHT_STATUS') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="预申请时间" prop="preApplyDate">
              <el-date-picker
                v-model="patentForm.preApplyDate"
                type="date"
                placeholder="选择时间"
                value-format="YYYY-MM-DD"
                :style="{ color: isFieldChanged('PRE_APPLY_DATE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PRE_APPLY_DATE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PRE_APPLY_DATE') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="著作权人" prop="copyrightOwner">
              <el-input
                v-model="patentForm.copyrightOwner"
                placeholder="著作权人"
                :style="{ color: isFieldChanged('COPYRIGHT_OWNER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('COPYRIGHT_OWNER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('COPYRIGHT_OWNER') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="是否代理" prop="hasProxy">
              <el-radio-group v-model="patentForm.hasProxy" :style="{ color: isFieldChanged('HAS_PROXY') ? 'red' : 'inherit' }">
                <el-radio :label="1">是</el-radio>
                <el-radio :label="0">否</el-radio>
              </el-radio-group>
              <span v-if="isFieldChanged('HAS_PROXY')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('HAS_PROXY') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="代理机构" prop="proxyAgency">
              <el-input
                v-model="patentForm.proxyAgency"
                placeholder="代理机构"
                :style="{ color: isFieldChanged('PROXY_AGENCY') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PROXY_AGENCY')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PROXY_AGENCY') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="12">
                  <el-form-item :label="'排序: ' + (index + 1)+'  申请人'">
                    <el-input v-model="author.name" placeholder="申请人"/>
                  </el-form-item>
                </el-col>

                <el-col :span="8">
                  <el-form-item label="身份">
                    <el-select v-model="author.identity" placeholder="选择身份" clearable multiple>
                      <el-option label="教师" value="教师"/>
                      <el-option label="本科生" value="本科生"/>
                      <el-option label="硕士" value="硕士"/>
                      <el-option label="博士" value="博士"/>
                      <el-option label="博士后" value="博士后"/>
                    </el-select>
                  </el-form-item>
                </el-col>
                &nbsp;&nbsp;&nbsp;&nbsp;
                <el-button @click="removeAuthor(index)" type="danger" icon="Delete"/>
                <el-button @click="addAuthor" type="primary" icon="Plus"></el-button>
              </el-row>
            </div>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="代理联系人" prop="proxyContact">
              <el-input
                v-model="patentForm.proxyContact"
                placeholder="代理联系人"
                :style="{ color: isFieldChanged('PROXY_CONTACT') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PROXY_CONTACT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PROXY_CONTACT') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="代理联系电话" prop="proxyPhone">
              <el-input
                v-model="patentForm.proxyPhone"
                placeholder="代理联系电话"
                :style="{ color: isFieldChanged('PROXY_PHONE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PROXY_PHONE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PROXY_PHONE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="版本号" prop="versionNumber">
              <el-input
                v-model="patentForm.versionNumber"
                placeholder="版本号"
                :style="{ color: isFieldChanged('VERSION_NUMBER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('VERSION_NUMBER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('VERSION_NUMBER') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="登记号" prop="registerCode">
              <el-input
                v-model="patentForm.registerCode"
                placeholder="登记号"
                :style="{ color: isFieldChanged('REGISTER_CODE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('REGISTER_CODE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('REGISTER_CODE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="登记日期" prop="registerDate">
              <el-date-picker
                v-model="patentForm.registerDate"
                type="date"
                placeholder="登记日期"
                value-format="YYYY-MM-DD"
                :style="{ color: isFieldChanged('REGISTER_DATE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('REGISTER_DATE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('REGISTER_DATE') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="学科门类" prop="disciplineCategory">
              <el-input
                v-model="patentForm.disciplineCategory"
                placeholder="学科门类"
                :style="{ color: isFieldChanged('DISCIPLINE_CATEGORY') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('DISCIPLINE_CATEGORY')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('DISCIPLINE_CATEGORY') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="一级学科" prop="firstLevelSubject">
              <el-input
                v-model="patentForm.firstLevelSubject"
                placeholder="一级学科"
                :style="{ color: isFieldChanged('FIRST_LEVEL_SUBJECT') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('FIRST_LEVEL_SUBJECT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('FIRST_LEVEL_SUBJECT') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="所属单位" prop="softwareUnit">
              <el-input
                v-model="patentForm.softwareUnit"
                placeholder="所属单位"
                :style="{ color: isFieldChanged('SOFTWARE_UNIT') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('SOFTWARE_UNIT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('SOFTWARE_UNIT') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="证书编号" prop="certificateNumber">
              <el-input
                v-model="patentForm.certificateNumber"
                placeholder="证书编号"
                :style="{ color: isFieldChanged('CERTIFICATE_NUMBER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('CERTIFICATE_NUMBER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('CERTIFICATE_NUMBER') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="学校署名" prop="isFirstUnit">
              <el-select
                v-model="patentForm.isFirstUnit"
                placeholder="请选择学校署名"
                :style="{ color: isFieldChanged('IS_FIRST_UNIT') ? 'red' : 'inherit' }"
              >
                <el-option label="第一单位" value="第一单位" />
                <el-option label="非第一单位" value="非第一单位" />
              </el-select>
              <span v-if="isFieldChanged('IS_FIRST_UNIT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('IS_FIRST_UNIT') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="开发形式" prop="developmentForm">
              <el-input
                v-model="patentForm.developmentForm"
                placeholder="开发形式"
                :style="{ color: isFieldChanged('DEVELOPMENT_FORM') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('DEVELOPMENT_FORM')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('DEVELOPMENT_FORM') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="课题组负责人" prop="courseLeader">
              <el-input
                v-model="patentForm.courseLeader"
                placeholder="课题组负责人"
                :style="{ color: isFieldChanged('COURSE_LEADER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('COURSE_LEADER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('COURSE_LEADER') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="联系人" prop="contactName">
              <el-input
                v-model="patentForm.contactName"
                placeholder="联系人"
                :style="{ color: isFieldChanged('CONTACT_NAME') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('CONTACT_NAME')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('CONTACT_NAME') }}
      </span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="联系人电话" prop="contactPhone">
              <el-input
                v-model="patentForm.contactPhone"
                placeholder="联系人电话"
                :style="{ color: isFieldChanged('CONTACT_PHONE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('CONTACT_PHONE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('CONTACT_PHONE') }}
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
            <el-form-item label="证明文件" prop="file">
              <fileUpload v-model="patentForm.file"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>

    <!-- 提交组件 -->
    <submitVerify ref="submitVerifyRef" :task-variables="taskVariables" @submit-callback="submitCallback"/>
    <!-- 审批记录 -->
    <approvalRecord ref="approvalRecordRef"/>

  </div>

</template>
<script setup lang="ts" name="PatentClaimComponent">
import {ElButton, ElCol, ElDatePicker, ElForm, ElFormItem, ElInput, ElRow} from 'element-plus';
import {StartProcessBo} from '@/api/workflow/workflowCommon/types';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import {ComponentInternalInstance, nextTick, ref} from 'vue';
import {startWorkFlow} from '@/api/workflow/task';
import {getPatentDetail, updatePatentData, addPatentData} from '@/api/achievement/patent';
import {getUserProfile} from '@/api/system/user';
import {AxiosResponse} from 'axios';
import {PatentVO} from '@/api/achievement/patent/types';
import {getAchHistoryLastByAchId, getAchUser} from '@/api/achievement';
import {AchievementTypeEnum, ClaimStateEnum, TableNameEnum} from '@/api/achievement/type';
import useUserStore from "@/store/modules/user";
const deptId: any = ref(useUserStore().deptId)?.value;

const {proxy} = getCurrentInstance() as ComponentInternalInstance;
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
  businessId: '',
  flowCode: '',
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
  applicationNumber: "",
  authorizationDate: "",
  certificateNumber: "",
  contactName: "",
  contactPhone: "",
  copyrightName: "",
  copyrightOwner: "",
  copyrightStatus: "",
  country: "",
  courseLeader: "",
  developmentForm: "",
  disciplineCategory: "",
  firstLevelSubject: "",
  hasProxy: 0,
  isFirstUnit: "",
  preApplyDate: "",
  preCopyrightName: "",
  proxyAgency: "",
  proxyContact: "",
  proxyPhone: "",
  publicationNumber: "",
  registerCode: "",
  registerDate: "",
  softwareAbbreviation: "",
  softwareUnit: "",
  versionNumber: "",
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
  authorFullNames: '',
  authorFullNamesJson: '',
  publishId: '',
  title: '',
  type: '',
  file: '',
  patentOwner: '',
  staUnit: '',
  applyUnit: '',
  applyDate: ''
};
const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值
const patentForm = ref(initFormData);
const validateIsTransformed = (rule, value, callback) => {
  if (patentForm.value.isTransformed === 1 && !value) {
    callback(new Error(rule.message));
  } else {
    callback();
  }
};
const validateIsSoftware = (rule, value, callback) => {
  if (patentForm.value.type === "软件著作" && !value) {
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
    ElMessage.warning('至少保留一行申请人信息');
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
  publishId: [{required: true, message: '请输入专利号', trigger: 'blur'}],
  title: [{required: true, message: '请输入专利标题', trigger: 'blur'}],
  applicationDate: [{ required: true, message: '请输入申请日期', trigger: 'blur' }],
  type: [{required: true, message: '请输入专利类型', trigger: 'change'}],
  isTransformed: [{required: true, message: '请选择是否转化', trigger: 'change'}],
  unit: [{required: true, validator: validateIsTransformed, message: '请输入单位', trigger: 'blur'}],
  projectName: [{required: true, validator: validateIsTransformed, message: '请输入项目名称', trigger: 'blur'}],
  projectLeader: [{required: true, validator: validateIsTransformed, message: '请输入项目负责人', trigger: 'blur'}],
  signingDate: [{required: true, validator: validateIsTransformed, message: '请选择签订时间', trigger: 'change'}],
  transformationMethod: [{
    required: true,
    validator: validateIsTransformed,
    message: '请输入转化方式',
    trigger: 'blur'
  }],
  contractAmount: [{required: true, validator: validateIsTransformed, message: '请输入合同金额', trigger: 'blur'}],
  cooperatingUnit: [{
    required: true,
    validator: validateIsTransformed,
    message: '请输入合作单位/转化单位',
    trigger: 'blur'
  }],
  paymentStatus: [{required: true, validator: validateIsTransformed, message: '请输入到账情况', trigger: 'blur'}],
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
  remarks: [{required: false, message: '请输入备注', trigger: 'blur'}],
  // 软著相关字段：如果是软著类型则必填
  copyrightName: [
    { required: true,validator:validateIsSoftware, message: '请输入著作权名称', trigger: 'blur' }
  ],
  preCopyrightName: [
    { required: true,validator:validateIsSoftware, message: '请输入预申请著作权名称', trigger: 'blur' }
  ],
  preApplyDate: [
    { required: true,validator:validateIsSoftware, message: '请输入预申请时间', trigger: 'blur' }
  ],
  copyrightOwner: [
    { required: true,validator:validateIsSoftware, message: '请输入著作权人', trigger: 'blur' }
  ],
  hasProxy: [
    { required: true, message: '请选择是否代理', trigger: 'change' }
  ],
  proxyAgency: [
    { required: true,validator:validateIsSoftware, message: '请输入代理机构', trigger: 'blur' }
  ],
  proxyContact: [
    { required: true,validator:validateIsSoftware, message: '请输入代理联系人', trigger: 'blur' }
  ],
  proxyPhone: [
    { required: true,validator:validateIsSoftware, message: '请输入代理联系电话', trigger: 'blur' }
  ],
  disciplineCategory: [
    { required: true,validator:validateIsSoftware, message: '请输入学科门类', trigger: 'blur' }
  ],
  firstLevelSubject: [
    { required: true,validator:validateIsSoftware, message: '请输入一级学科', trigger: 'blur' }
  ],
  softwareUnit: [
    { required: true,validator:validateIsSoftware, message: '请输入所属单位', trigger: 'blur' }
  ],
  isFirstUnit: [
    { required: true,validator:validateIsSoftware, message: '请选择学校署名', trigger: 'change' }
  ],
  developmentForm: [
    { required: true,validator:validateIsSoftware, message: '请输入开发形式', trigger: 'blur' }
  ],
  courseLeader: [
    { required: true,validator:validateIsSoftware,message: '请输入课题组负责人', trigger: 'blur' }
  ],
  contactName: [
    { required: true,validator:validateIsSoftware, message: '请输入联系人', trigger: 'blur' }
  ],
  contactPhone: [
    { required: true,validator:validateIsSoftware, message: '请输入联系人电话', trigger: 'blur' }
  ]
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

  getAchHistoryLastByAchId(routeParams.value.id, {tableName: TableNameEnum.ACH_PATENT}).then(res => {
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
const submitForm = async (status: string) => {
  patentForm.value.authorFullNames = authorNames.value;
  // 先校验表单
  const valid = await new Promise<boolean>((resolve) => {
    patentFormRef.value?.validate((valid: boolean) => {
      resolve(valid);
    });
  });

  if (!valid) return;

  buttonLoading.value = true;
  try {
    patentForm.value.authorFullNamesJson = JSON.stringify(authorList.value);
    let res: AxiosResponse<PatentVO>;
    if (patentForm.value.id) {
      await updatePatentData(patentForm.value);
    } else {
      res = await addPatentData(patentForm.value);
      patentForm.value.id = res.data.id;
    }

    if (status === 'draft') {
      proxy?.$modal.msgSuccess('暂存成功');
      proxy.$tab.closePage(proxy.$route);
      proxy.$router.go(-1);
    } else {
      await handleStartWorkFlow(patentForm.value);
    }
  } catch (error) {
    proxy?.$modal.msgError('提交失败，请检查后端接口或数据');
    console.error(error);
  } finally {
    buttonLoading.value = false;
  }
};


//发起流程
const handleStartWorkFlow = async (data: PatentVO) => {
  try {
    submitFormData.value.businessId = data.id;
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
  // let achName = 'patent';
  let achName = 'ach';
  // 如果有多个角色 优先检查 'achunit' 角色 多个情况下会默认走单位认领流程
  if (roles.some(item => item.roleKey === 'superadmin')) {
    tableName = achName + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achunit')) {
    tableName = achName + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achperson')) {
    tableName = achName + roleTableMap['achperson'];
  }
  // 设置表名
  submitFormData.value.flowCode = tableName;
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
