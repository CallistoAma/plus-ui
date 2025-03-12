<!--<template>-->
<!--  <div class="p-2">-->
<!--    <el-card v-loading="loading" style="margin: 10px 10px; padding: 20px 20px; flex: 1">-->
<!--      <div style="display: flex; justify-content: flex-end; gap: 10px">-->
<!--        <div v-if="!isAllView" class="dialog-footer">-->
<!--          <el-button type="primary" style="width: 100px" @click="submitForm">确定修改</el-button>-->
<!--          <el-button @click="handleCancel">取消编辑</el-button>-->
<!--        </div>-->
<!--        <el-button v-if="isAllView" type="primary" @click="handleEdit()">编辑</el-button>-->
<!--        <el-button v-show="isAllView" v-hasPermi="['user:info:auth']" type="primary" @click="handleAuth()">信息认证</el-button>-->
<!--      </div>-->
<!--      <h3 style="text-align: center">个人信息维护</h3>-->
<!--      <el-collapse v-model="activeNames" @change="handleChange">-->
<!--        &lt;!&ndash; 基本信息 &ndash;&gt;-->
<!--        <el-collapse-item name="1">-->
<!--          <template #title>-->
<!--            <b style="font-size: 18px">基本信息</b>-->
<!--          </template>-->
<!--          <el-form-->
<!--            ref="basicInfoFormRef"-->
<!--            :model="basicInfo"-->
<!--            :rules="rules.basicInfoRules"-->
<!--            label-width="auto"-->
<!--            :disabled="isAllView"-->
<!--            style="padding: 20px 50px"-->
<!--          >-->
<!--            <el-descriptions :column="4" border label-position="left" class="descriptions-table" label-width="120px">-->
<!--              &lt;!&ndash; 姓名 &ndash;&gt;-->
<!--              <el-descriptions-item align="center">-->
<!--                <template #label><span style="color: red">*</span>姓名</template>-->
<!--                <el-form-item prop="name">-->
<!--                  <el-input v-model="basicInfo.name" placeholder="请填写姓名" />-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 性别 &ndash;&gt;-->
<!--              <el-descriptions-item align="center">-->
<!--                <template #label><span style="color: red">*</span>性别</template>-->
<!--                <el-form-item prop="gender">-->
<!--                  <el-select v-model="basicInfo.gender" placeholder="请选择性别">-->
<!--                    <el-option v-for="dict in sys_user_sex" :key="dict.value" :label="dict.label" :value="dict.value" />-->
<!--                  </el-select>-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 单位 &ndash;&gt;-->
<!--              <el-descriptions-item align="center">-->
<!--                <template #label><span style="color: red">*</span>单位</template>-->
<!--                <el-form-item prop="organization">-->
<!--                  <el-input v-model="basicInfo.organization" placeholder="请填写单位" disabled />-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 科室 &ndash;&gt;-->
<!--              <el-descriptions-item align="center">-->
<!--                <template #label><span style="color: red">*</span>科室</template>-->
<!--                <el-form-item prop="department">-->
<!--                  <el-tree-select-->
<!--                    v-model="basicInfo.department"-->
<!--                    :data="treeData"-->
<!--                    placeholder="请选择科室"-->
<!--                    filterable-->
<!--                    style="width: 300px"-->
<!--                    disabled-->
<!--                    @node-click="handleSelect1"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 职务 &ndash;&gt;-->
<!--              <el-descriptions-item label="职务" align="center">-->
<!--                <el-form-item prop="position">-->
<!--                  <el-input v-model="basicInfo.position" placeholder="请填写职务" />-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 职称 &ndash;&gt;-->
<!--              <el-descriptions-item label="职称" align="center">-->
<!--                <el-form-item prop="title">-->
<!--                  <el-select v-model="basicInfo.title" placeholder="请填写职称" clearable>-->
<!--                    <el-option v-for="dict in resume_position_title" :key="dict.value" :label="dict.label" :value="dict.value" />-->
<!--                  </el-select>-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 电话 &ndash;&gt;-->
<!--              <el-descriptions-item label="手机号码" align="center">-->
<!--                <el-form-item prop="telephone">-->
<!--                  <el-input v-model="basicInfo.telephone" placeholder="请填写手机号码" />-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 邮箱 &ndash;&gt;-->
<!--              <el-descriptions-item align="center" width="60">-->
<!--                <template #label> <span style="color: red">*</span>邮箱</template>-->
<!--                <el-form-item prop="email">-->
<!--                  <el-input v-model="basicInfo.email" placeholder="请填写邮箱" />-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 出生年月 &ndash;&gt;-->
<!--              <el-descriptions-item label="出生年月" align="center">-->
<!--                <el-form-item prop="birth">-->
<!--                  <el-date-picker v-model="basicInfo.birth" type="month" format="YYYY年MM月" value-format="YYYY年M月" placeholder="请选择出生年月" />-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 研究方向 &ndash;&gt;-->
<!--              <el-descriptions-item label="研究方向" width="80" align="center">-->
<!--                <el-form-item prop="researchDirection">-->
<!--                  <el-input v-model="basicInfo.researchDirection" type="textarea" :rows="3" style="width: 200px" placeholder="请填写研究方向" />-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 地址 &ndash;&gt;-->
<!--              <el-descriptions-item label="地址" align="center" width="">-->
<!--                <el-form-item prop="address">-->
<!--                  <el-input v-model="basicInfo.address" type="textarea" :rows="3" style="width: 200px" placeholder="请填写地址" />-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 邮编 &ndash;&gt;-->
<!--              <el-descriptions-item label="邮编" align="center">-->
<!--                <el-form-item prop="postcode">-->
<!--                  <el-input v-model="basicInfo.postcode" placeholder="请填写邮编" />-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; 是否获得GCP证书 &ndash;&gt;-->
<!--              &lt;!&ndash; <el-descriptions-item align="center" width="100">-->
<!--                <template #label><span style="color: red">*</span>是否获得GCP证书</template>-->
<!--                <el-form-item prop="isGcp">-->
<!--                  <el-select v-model="basicInfo.isGcp" placeholder="请选择">-->
<!--                    <el-option v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />-->
<!--                  </el-select>-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item> &ndash;&gt;-->

<!--              &lt;!&ndash; GCP证书 &ndash;&gt;-->
<!--              &lt;!&ndash; <el-descriptions-item v-if="basicInfo.isGcp === 1" width="100" align="center">-->
<!--                <template #label><span style="color: red">*</span>GCP证书</template>-->
<!--                <el-form-item :rules="gcpOssIdRules" prop="gcpOssId" style="justify-content: center">-->
<!--                  <el-image v-if="hasGCPImage" :src="GCPimageUrl" :fit="fit" :style="{ width: '200px', height: '100px', 'margin-bottom': '5px' }" />-->
<!--                  <el-button v-if="!hasGCPImage" type="primary" plain icon="Upload" @click="handleImageN">上传GCP证书</el-button>-->
<!--                  <el-button v-if="hasGCPImage" type="primary" plain icon="Upload" @click="handleImage">更换GCP证书</el-button>-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->
<!--              <el-descriptions-item v-else></el-descriptions-item> &ndash;&gt;-->

<!--              &lt;!&ndash; 参加GCP知识培训 &ndash;&gt;-->
<!--              <el-descriptions-item align="center" width="100">-->
<!--                <template #label><span style="color: red">*</span>参加GCP知识培训</template>-->
<!--                <el-form-item prop="isGcpTrain">-->
<!--                  <el-select v-model="basicInfo.isGcpTrain" placeholder="请选择">-->
<!--                    <el-option v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />-->
<!--                  </el-select>-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->

<!--              &lt;!&ndash; GCP知识培训情况 &ndash;&gt;-->
<!--              <el-descriptions-item v-if="basicInfo.isGcpTrain === 1" align="center" width="100">-->
<!--                <template #label><span style="color: red">*</span>GCP知识培训情况</template>-->
<!--                <el-form-item v-if="basicInfo.isGcpTrain === 1" prop="gcpTrainType">-->
<!--                  <el-select v-model="basicInfo.gcpTrainType" placeholder="请选择">-->
<!--                    <el-option v-for="dict in resume_gcp_train_type" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />-->
<!--                  </el-select>-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->
<!--              <el-descriptions-item v-else> </el-descriptions-item>-->
<!--              <el-descriptions-item> </el-descriptions-item>-->
<!--              <el-descriptions-item> </el-descriptions-item>-->

<!--              &lt;!&ndash; 电子签名 &ndash;&gt;-->
<!--              <el-descriptions-item align="center">-->
<!--                <template #label><span style="color: red">*</span>电子签名</template>-->
<!--                <el-form-item prop="signatureOssId">-->
<!--                  <el-image v-if="hasImage" :src="imageUrl" :fit="fit" :style="{ width: '200px', height: '100px' }" />-->
<!--                  <vueEsign v-if="!hasImage" :basic-info="basicInfo" @update-basic-info="handleUpdateBasicInfo" />-->
<!--                  <el-button v-if="hasImage" style="margin-left: 10px" @click="changeImage">修改</el-button>-->
<!--                  <vueEsign-->
<!--                    v-if="!isView"-->
<!--                    :basic-info="basicInfo"-->
<!--                    :is-view="isView"-->
<!--                    @update-basic-info="handleUpdateBasicInfo"-->
<!--                    @update-is-view="handleUpdateIsView"-->
<!--                  />-->
<!--                  <el-button v-if="!hasImage" type="primary" plain icon="Upload" @click="handleSimageN">上传签名</el-button>-->
<!--                  <el-button v-if="hasImage" type="primary" plain icon="Upload" @click="handleSimage">更换签名</el-button>-->
<!--                </el-form-item>-->
<!--              </el-descriptions-item>-->
<!--            </el-descriptions>-->
<!--          </el-form>-->
<!--        </el-collapse-item>-->

<!--        &lt;!&ndash; 教育经历 &ndash;&gt;-->
<!--        <el-collapse-item name="2">-->
<!--          <template #title>-->
<!--            <b style="font-size: 18px">教育经历</b>-->
<!--          </template>-->
<!--          <el-form ref="eduForm" :model="basicInfo.eduExperienceList" :disabled="isAllView" :rules="rules" label-width="auto" style="margin: 10px">-->
<!--            <el-row v-for="(edu, index) in basicInfo.eduExperienceList" :key="index" align="middle" class="mb-2">-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="开始时间" :prop="`[${index}].beginDate`">-->
<!--                  <el-date-picker-->
<!--                    v-model="edu.beginDate"-->
<!--                    type="month"-->
<!--                    placeholder="选择月份"-->
<!--                    format="YYYY年MM月"-->
<!--                    value-format="YYYY年M月"-->
<!--                    :disabled="userInfoAuthStatusMap[edu.uid]?.disable"-->
<!--                    @change="(value) => handleStartDateChange(value, 'eduExperienceList', index)"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="结束时间" :prop="`[${index}].endDate`">-->
<!--                  <el-date-picker-->
<!--                    v-model="edu.endDate"-->
<!--                    type="month"-->
<!--                    format="YYYY年MM月"-->
<!--                    value-format="YYYY年M月"-->
<!--                    :disabled-date="(time) => disabledDate(time, 'eduExperienceList', index)"-->
<!--                    placeholder="选择月份"-->
<!--                    :disabled="userInfoAuthStatusMap[edu.uid]?.disable"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="学校" :prop="`[${index}].school`">-->
<!--                  <el-input v-model="edu.school" placeholder="请填写学校" :disabled="userInfoAuthStatusMap[edu.uid]?.disable" />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="学位" :prop="`[${index}].degree`">-->
<!--                  <el-select v-model="edu.degree" placeholder="请选择学位" clearable :disabled="userInfoAuthStatusMap[edu.uid]?.disable">-->
<!--                    <el-option v-for="dict in resume_degee" :key="dict.value" :label="dict.label" :value="dict.value" />-->
<!--                  </el-select>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="导师" :prop="`[${index}].mentor`">-->
<!--                  <el-input v-model="edu.mentor" placeholder="请填写导师" :disabled="userInfoAuthStatusMap[edu.uid]?.disable" />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="2">-->
<!--                <el-form-item style="margin-bottom: 0">-->
<!--                  <fileItem-->
<!--                    :show-upload="!userInfoAuthStatusMap[edu.uid]?.disable"-->
<!--                    :oss-id="edu.ossId"-->
<!--                    :list="basicInfo.eduExperienceList"-->
<!--                    :list-name="'eduExperienceList'"-->
<!--                    :index="index"-->
<!--                    @on-open="handleOpenUpload"-->
<!--                    @on-view="handleFilePreview"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button type="primary" icon="el-icon-plus" @click="addEduExperienceAtIndex(index)"></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button-->
<!--                    v-if="!userInfoAuthStatusMap[edu.uid]?.disable"-->
<!--                    type="danger"-->
<!--                    icon="el-icon-delete"-->
<!--                    :disabled="userInfoAuthStatusMap[edu.uid]?.disable"-->
<!--                    @click="removeEduExperience(index)"-->
<!--                  ></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <resumeInfoAuthStatus v-if="userInfoAuthStatusMap[edu.uid]" :is-auth="isAuth" :data="userInfoAuthStatusMap[edu.uid]" />-->
<!--            </el-row>-->
<!--          </el-form>-->
<!--        </el-collapse-item>-->

<!--        &lt;!&ndash; 工作经历 &ndash;&gt;-->
<!--        <el-collapse-item name="3">-->
<!--          <template #title>-->
<!--            <b style="font-size: 18px">工作经历</b>-->
<!--          </template>-->
<!--          <el-form ref="workForm" :model="basicInfo.workExperienceList" :disabled="isAllView" :rules="rules" label-width="auto" style="margin: 10px">-->
<!--            <el-row v-for="(work, index) in basicInfo.workExperienceList" :key="index" align="middle" class="mb-2">-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="开始时间" :prop="`[${index}].beginDate`">-->
<!--                  <el-date-picker-->
<!--                    v-model="work.beginDate"-->
<!--                    type="month"-->
<!--                    format="YYYY年MM月"-->
<!--                    value-format="YYYY年M月"-->
<!--                    placeholder="选择月份"-->
<!--                    :disabled="userInfoAuthStatusMap[work.uid]?.disable"-->
<!--                    @change="(value) => handleStartDateChange(value, 'workExperienceList', index)"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="结束时间" :prop="`[${index}].endDate`">-->
<!--                  <el-date-picker-->
<!--                    v-model="work.endDate"-->
<!--                    type="month"-->
<!--                    format="YYYY年MM月"-->
<!--                    value-format="YYYY年M月"-->
<!--                    :disabled-date="(time) => disabledDate(time, 'workExperienceList', index)"-->
<!--                    placeholder="选择月份"-->
<!--                    :disabled="userInfoAuthStatusMap[work.uid]?.disable"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="单位" :prop="`[${index}].organization`">-->
<!--                  <el-input v-model="work.organization" placeholder="请填写单位" :disabled="userInfoAuthStatusMap[work.uid]?.disable" />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="科室" :prop="`[${index}].department`">-->
<!--                  <el-input v-model="work.department" placeholder="请填写科室" :disabled="userInfoAuthStatusMap[work.uid]?.disable" />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="职务" :prop="`[${index}].position`">-->
<!--                  <el-input v-model="work.position" placeholder="请填写职务" :disabled="userInfoAuthStatusMap[work.uid]?.disable" />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="2">-->
<!--                <el-form-item style="margin-bottom: 0">-->
<!--                  <fileItem-->
<!--                    :show-upload="!userInfoAuthStatusMap[work.uid]?.disable"-->
<!--                    :oss-id="work.ossId"-->
<!--                    :list="basicInfo.workExperienceList"-->
<!--                    :list-name="'workExperienceList'"-->
<!--                    :index="index"-->
<!--                    @on-open="handleOpenUpload"-->
<!--                    @on-view="handleFilePreview"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button type="primary" icon="el-icon-plus" @click="addWorkExperienceAtIndex(index)"></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button-->
<!--                    v-if="!userInfoAuthStatusMap[work.uid]?.disable"-->
<!--                    type="danger"-->
<!--                    icon="el-icon-delete"-->
<!--                    :disabled="userInfoAuthStatusMap[work.uid]?.disable"-->
<!--                    @click="removeWorkExperience(index)"-->
<!--                  ></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              &lt;!&ndash; 显示认证信息 &ndash;&gt;-->
<!--              <resumeInfoAuthStatus v-if="userInfoAuthStatusMap[work.uid]" :is-auth="isAuth" :data="userInfoAuthStatusMap[work.uid]" />-->
<!--            </el-row>-->
<!--          </el-form>-->
<!--        </el-collapse-item>-->

<!--        &lt;!&ndash; 临床研究经历 &ndash;&gt;-->
<!--        <el-collapse-item name="4">-->
<!--          <template #title>-->
<!--            <b style="font-size: 18px">临床研究经历</b>-->
<!--          </template>-->
<!--          <el-form-->
<!--            ref="clinicalForm"-->
<!--            :model="basicInfo.clinicalExperienceList"-->
<!--            label-width="auto"-->
<!--            :rules="clinicalRules"-->
<!--            :disabled="isAllView"-->
<!--            style="margin: 10px"-->
<!--          >-->
<!--            <el-row v-for="(clinical, index) in basicInfo.clinicalExperienceList" :key="index" align="middle" class="mb-2">-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="开始时间" :prop="`[${index}].beginDate`">-->
<!--                  <el-date-picker-->
<!--                    v-model="clinical.beginDate"-->
<!--                    type="month"-->
<!--                    format="YYYY年MM月"-->
<!--                    value-format="YYYY年M月"-->
<!--                    placeholder="选择月份"-->
<!--                    :disabled="userInfoAuthStatusMap[clinical.uid]?.disable"-->
<!--                    @change="(value) => handleStartDateChange(value, 'clinicalExperienceList', index)"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="结束时间" :prop="`[${index}].endDate`">-->
<!--                  <el-date-picker-->
<!--                    v-model="clinical.endDate"-->
<!--                    type="month"-->
<!--                    format="YYYY年MM月"-->
<!--                    value-format="YYYY年M月"-->
<!--                    :disabled-date="(time) => disabledDate(time, 'clinicalExperienceList', index)"-->
<!--                    placeholder="选择月份"-->
<!--                    :disabled="userInfoAuthStatusMap[clinical.uid]?.disable"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="单位" :prop="`[${index}].organization`">-->
<!--                  <el-input v-model="clinical.organization" placeholder="请填写单位" :disabled="userInfoAuthStatusMap[clinical.uid]?.disable" />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="8">-->
<!--                <el-form-item label="项目名称" :prop="`[${index}].projectName`">-->
<!--                  <el-input v-model="clinical.projectName" placeholder="请填写项目名称" :disabled="userInfoAuthStatusMap[clinical.uid]?.disable" />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="2">-->
<!--                <el-form-item style="margin-bottom: 0">-->
<!--                  <fileItem-->
<!--                    :show-upload="!userInfoAuthStatusMap[clinical.uid]?.disable"-->
<!--                    :oss-id="clinical.ossId"-->
<!--                    :list="basicInfo.clinicalExperienceList"-->
<!--                    :list-name="'clinicalExperienceList'"-->
<!--                    :index="index"-->
<!--                    @on-open="handleOpenUpload"-->
<!--                    @on-view="handleFilePreview"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button type="primary" icon="el-icon-plus" @click="addClinicalAtIndex(index)"></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button-->
<!--                    v-if="!userInfoAuthStatusMap[clinical.uid]?.disable"-->
<!--                    type="danger"-->
<!--                    icon="el-icon-delete"-->
<!--                    :disabled="userInfoAuthStatusMap[clinical.uid]?.disable"-->
<!--                    @click="removeClinical(index)"-->
<!--                  ></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              &lt;!&ndash; 显示认证信息 &ndash;&gt;-->
<!--              <resumeInfoAuthStatus v-if="userInfoAuthStatusMap[clinical.uid]" :is-auth="isAuth" :data="userInfoAuthStatusMap[clinical.uid]" />-->
<!--            </el-row>-->
<!--          </el-form>-->
<!--        </el-collapse-item>-->

<!--        &lt;!&ndash; GCP证书 &ndash;&gt;-->
<!--        <el-collapse-item name="5">-->
<!--          <template #title>-->
<!--            <b style="font-size: 18px">GCP证书</b>-->
<!--          </template>-->
<!--          <el-form-->
<!--            ref="gcpForm"-->
<!--            class="gcp-form"-->
<!--            :model="basicInfo.gcpList"-->
<!--            :rules="gcpRules"-->
<!--            label-width="auto"-->
<!--            :disabled="isAllView"-->
<!--            style="margin: 10px"-->
<!--          >-->
<!--            <el-row v-for="(gcp, index) in basicInfo.gcpList" :key="index" align="middle" class="mb-2">-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="获得时间" :prop="`[${index}].beginDate`">-->
<!--                  <el-date-picker-->
<!--                    v-model="gcp.beginDate"-->
<!--                    type="date"-->
<!--                    format="YYYY年MM月DD日"-->
<!--                    value-format="YYYY-MM-DD"-->
<!--                    placeholder="选择时间"-->
<!--                    :disabled="userInfoAuthStatusMap[gcp.uid]?.disable"-->
<!--                    @change="handleChangeDate"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="6">-->
<!--                <el-form-item label="证书级别" :prop="`[${index}].level`">-->
<!--                  <el-select-->
<!--                    v-model="gcp.level"-->
<!--                    placeholder="请选择证书级别"-->
<!--                    clearable-->
<!--                    :disabled="userInfoAuthStatusMap[gcp.uid]?.disable"-->
<!--                    @change="handleChangeGcpLevel"-->
<!--                  >-->
<!--                    <el-option v-for="dict in gcp_level" :key="dict.value" :label="dict.label" :value="dict.value" />-->
<!--                  </el-select>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="5">-->
<!--                <el-form-item label="有效期（年）" :prop="`[${index}].expirationDate`" class="ml-5">-->
<!--                  <el-input v-model="gcp.expirationDate" placeholder="证书有效期" disabled />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="5">-->
<!--                <el-form-item label="是否到期" :prop="`[${index}].isExpiration`" label-position="right" class="ml-5">-->
<!--                  <el-radio-group v-model="gcp.isExpiration" disabled>-->
<!--                    <el-radio v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="dict.value">{{ dict.label }}</el-radio>-->
<!--                  </el-radio-group>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="2">-->
<!--                <el-form-item style="margin-bottom: 0">-->
<!--                  <fileItem-->
<!--                    :show-upload="!userInfoAuthStatusMap[gcp.uid]?.disable"-->
<!--                    :oss-id="gcp.ossId"-->
<!--                    :list="basicInfo.gcpList"-->
<!--                    :list-name="'gcpList'"-->
<!--                    :index="index"-->
<!--                    @on-open="handleOpenUpload"-->
<!--                    @on-view="handleFilePreview"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->

<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button type="primary" icon="el-icon-plus" @click="addGcpAtIndex(index)"></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button-->
<!--                    v-if="!userInfoAuthStatusMap[gcp.uid]?.disable"-->
<!--                    type="danger"-->
<!--                    icon="el-icon-delete"-->
<!--                    :disabled="userInfoAuthStatusMap[gcp.uid]?.disable"-->
<!--                    @click="removeGcp(index)"-->
<!--                  ></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              &lt;!&ndash; 显示认证信息 &ndash;&gt;-->
<!--              <resumeInfoAuthStatus v-if="userInfoAuthStatusMap[gcp.uid]" :is-auth="isAuth" :data="userInfoAuthStatusMap[gcp.uid]" />-->
<!--            </el-row>-->
<!--          </el-form>-->
<!--        </el-collapse-item>-->

<!--        &lt;!&ndash; 获奖 &ndash;&gt;-->
<!--        <el-collapse-item name="6">-->
<!--          <template #title>-->
<!--            <b style="font-size: 18px">获奖</b>-->
<!--          </template>-->
<!--          <el-form ref="awardForm" :model="basicInfo.awardList" :rules="AwardRules" label-width="auto" :disabled="isAllView" style="margin: 10px">-->
<!--            <el-row v-for="(award, index) in basicInfo.awardList" :key="index" align="middle" class="mb-2">-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="获得时间" :prop="`[${index}].beginDate`">-->
<!--                  <el-date-picker-->
<!--                    v-model="award.beginDate"-->
<!--                    type="month"-->
<!--                    format="YYYY年MM月"-->
<!--                    value-format="YYYY年M月"-->
<!--                    placeholder="选择月份"-->
<!--                    :disabled="userInfoAuthStatusMap[award.uid]?.disable"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="16">-->
<!--                <el-form-item label="奖项名称" :prop="`[${index}].name`">-->
<!--                  <el-input v-model="award.name" placeholder="请填写奖项名称" :disabled="userInfoAuthStatusMap[award.uid]?.disable" />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="2">-->
<!--                <el-form-item style="margin-bottom: 0">-->
<!--                  <fileItem-->
<!--                    :show-upload="!userInfoAuthStatusMap[award.uid]?.disable"-->
<!--                    :oss-id="award.ossId"-->
<!--                    :list="basicInfo.awardList"-->
<!--                    :list-name="'awardList'"-->
<!--                    :index="index"-->
<!--                    @on-open="handleOpenUpload"-->
<!--                    @on-view="handleFilePreview"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button type="primary" icon="el-icon-plus" @click="addAwardAtIndex(index)"></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button-->
<!--                    v-if="!userInfoAuthStatusMap[award.uid]?.disable"-->
<!--                    type="danger"-->
<!--                    icon="el-icon-delete"-->
<!--                    :disabled="userInfoAuthStatusMap[award.uid]?.disable"-->
<!--                    @click="removeAward(index)"-->
<!--                  ></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->

<!--              &lt;!&ndash; 显示认证信息 &ndash;&gt;-->
<!--              <resumeInfoAuthStatus v-if="userInfoAuthStatusMap[award.uid]" :is-auth="isAuth" :data="userInfoAuthStatusMap[award.uid]" />-->
<!--            </el-row>-->
<!--          </el-form>-->
<!--        </el-collapse-item>-->

<!--        &lt;!&ndash; 学术任职 &ndash;&gt;-->
<!--        <el-collapse-item name="7">-->
<!--          <template #title>-->
<!--            <b style="font-size: 18px">学术任职</b>-->
<!--          </template>-->
<!--          <el-form-->
<!--            ref="positionForm"-->
<!--            :model="basicInfo.academicPositionList"-->
<!--            :rules="positionRules"-->
<!--            label-width="auto"-->
<!--            :disabled="isAllView"-->
<!--            style="margin: 10px"-->
<!--          >-->
<!--            <el-row v-for="(position, index) in basicInfo.academicPositionList" :key="index" align="middle" class="mb-2">-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="开始时间" :prop="`[${index}].beginDate`">-->
<!--                  <el-date-picker-->
<!--                    v-model="position.beginDate"-->
<!--                    type="month"-->
<!--                    format="YYYY年MM月"-->
<!--                    value-format="YYYY年M月"-->
<!--                    placeholder="选择月份"-->
<!--                    :disabled="userInfoAuthStatusMap[position.uid]?.disable"-->
<!--                    @change="(value) => handleStartDateChange(value, 'academicPositionList', index)"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="4">-->
<!--                <el-form-item label="结束时间" :prop="`[${index}].endDate`">-->
<!--                  <el-date-picker-->
<!--                    v-model="position.endDate"-->
<!--                    type="month"-->
<!--                    format="YYYY年MM月"-->
<!--                    value-format="YYYY年M月"-->
<!--                    :disabled-date="(time) => disabledDate(time, 'academicPositionList', index)"-->
<!--                    placeholder="选择月份"-->
<!--                    :disabled="userInfoAuthStatusMap[position.uid]?.disable"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="6">-->
<!--                <el-form-item label="单位" :prop="`[${index}].organization`">-->
<!--                  <el-input v-model="position.organization" placeholder="请填写单位" :disabled="userInfoAuthStatusMap[position.uid]?.disable" />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="6">-->
<!--                <el-form-item label="职务" :prop="`[${index}].position`">-->
<!--                  <el-input v-model="position.position" placeholder="请填写职务" :disabled="userInfoAuthStatusMap[position.uid]?.disable" />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="2">-->
<!--                <el-form-item style="margin-bottom: 0">-->
<!--                  <fileItem-->
<!--                    :show-upload="!userInfoAuthStatusMap[position.uid]?.disable"-->
<!--                    :oss-id="position.ossId"-->
<!--                    :list="basicInfo.academicPositionList"-->
<!--                    :list-name="'academicPositionList'"-->
<!--                    :index="index"-->
<!--                    @on-open="handleOpenUpload"-->
<!--                    @on-view="handleFilePreview"-->
<!--                  />-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button type="primary" icon="el-icon-plus" @click="addAcademicPositionAtIndex(index)"></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              <el-col :span="1">-->
<!--                <el-form-item>-->
<!--                  <el-button-->
<!--                    v-if="!userInfoAuthStatusMap[position.uid]?.disable"-->
<!--                    type="danger"-->
<!--                    icon="el-icon-delete"-->
<!--                    :disabled="userInfoAuthStatusMap[position.uid]?.disable"-->
<!--                    @click="removeAcademicPosition(index)"-->
<!--                  ></el-button>-->
<!--                </el-form-item>-->
<!--              </el-col>-->
<!--              &lt;!&ndash; 显示认证信息 &ndash;&gt;-->
<!--              <resumeInfoAuthStatus v-if="userInfoAuthStatusMap[position.uid]" :is-auth="isAuth" :data="userInfoAuthStatusMap[position.uid]" />-->
<!--            </el-row>-->
<!--          </el-form>-->
<!--        </el-collapse-item>-->

<!--        <el-collapse-item name="8">-->
<!--          <template #title>-->
<!--            <b style="font-size: 18px">个人成果</b>-->
<!--          </template>-->
<!--          <div>-->
<!--            &lt;!&ndash; 个人成果列表 &ndash;&gt;-->
<!--            <el-tabs v-model="editableTabsValue" type="card" class="demo-tabs">-->
<!--              <el-tab-pane-->
<!--                v-for="item in editableTabs"-->
<!--                :key="item.name"-->
<!--                :label="item.title + '(' + (item.count > -1 ? item.count : 0) + ')'"-->
<!--                :name="item.name"-->
<!--              >-->
<!--                <component :is="item.commpent" v-if="editableTabsValue == item.name" :user-id="userId"></component>-->
<!--              </el-tab-pane>-->
<!--            </el-tabs>-->
<!--          </div>-->
<!--        </el-collapse-item>-->
<!--      </el-collapse>-->
<!--      &lt;!&ndash; <div class="dialog-footer" style="text-align: center; width: 100%; margin: 20px">-->
<!--        <el-button type="primary" @click="submitForm" :disabled="disabled" style="width: 100px">确定修改</el-button>-->
<!--       !&#45;&#45;        <el-button @click="cancel" :disabled="disabled" style="width: 80px">取 消</el-button>&#45;&#45;-->
<!--      </div> &ndash;&gt;-->

<!--      &lt;!&ndash; 添加或修改OSS对象存储对话框 &ndash;&gt;-->
<!--      <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>-->
<!--        <el-form ref="ossFormRef" :model="form" :rules="ossRules" label-width="80px">-->
<!--          <el-form-item label="文件名">-->
<!--            <imageUpload v-model="form.file" accept=".jpg,.jpeg,.png" @update:data="handleUpdateData" />-->
<!--          </el-form-item>-->
<!--        </el-form>-->
<!--        <template #footer>-->
<!--          <div class="dialog-footer">-->
<!--            <el-button :loading="buttonLoading" type="primary" @click="ossSubmitForm">确 定</el-button>-->
<!--            <el-button @click="ossCancel">取 消</el-button>-->
<!--          </div>-->
<!--        </template>-->
<!--      </el-dialog>-->
<!--    </el-card>-->
<!--    <el-dialog v-model="applyDialog.visible" modal-class="custom-full-dialog" :title="applyDialog.title" fullscreen append-to-body>-->
<!--      <resumeInfoApply ref="userInfoAuthApply" :info="basicInfo" @on-complate="handleInfoApplyComplate" />-->
<!--    </el-dialog>-->
<!--    &lt;!&ndash; 上传证明材料 &ndash;&gt;-->
<!--    <UploadEvidence ref="uploadEvidenceRef" :dialog="uploadDialog" :form="infoItemForm" @on-submit="handleUpload" @on-close="closeUploadDialog" />-->
<!--    &lt;!&ndash; 文件预览 &ndash;&gt;-->
<!--    <el-dialog v-model="filePreviewDialog.visible" modal-class="file-preview custom-full-dialog" :title="filePreviewDialog.title" fullscreen>-->
<!--      <iframe :src="iframeSrc" frameborder="0" class="preview-iframe"></iframe>-->
<!--    </el-dialog>-->
<!--  </div>-->
<!--</template>-->

<!--<script setup lang="ts">-->
<!--import { ref, watch, reactive, computed, onMounted, ComponentInternalInstance } from 'vue';-->
<!--import { ResumeVO, EduExperienceVo, WorkExperienceVo, AwardVo, AcademicPositionVo, GcpVo, ClinicalExperienceVo } from '@/api/resume/resumeList/types';-->
<!--import useAch from '@/api/resume/achList/hooks/useAch';-->
<!--import useUserAuth from '@/api/resume/achList/hooks/useUserAuth';-->
<!--import { listByIds } from '@/api/system/oss';-->
<!--import { getUserProfile, updateUser } from '@/api/system/user/index';-->
<!--import { addResume, getResumeByUserId, updateResume } from '@/api/resume/resumeList/index';-->
<!--import resumeInfoApply from '@/views/resume/resumeList/components/resumeInfoApply.vue';-->
<!--import { formatDateFromBackend } from '@/utils/formatTime';-->
<!--import { UserForm } from '@/api/system/user/types';-->
<!--import vueEsign from '@/views/resume/resumeList/vueEsign.vue';-->
<!--import { OssForm, OssQuery, OssVO } from '@/api/system/oss/types';-->
<!--import { listDept, getDept } from '@/api/system/dept';-->
<!--import { useUserStore } from '@/store/modules/user';-->
<!--import { setInfoId, genId } from '@/views/resume/utils/common';-->
<!--import resumeInfoAuthStatus from '@/views/resume/resumeList/components/resumeInfoAuthStatus.vue';-->
<!--import UploadEvidence from '@/views/resume/resumeList/components/UploadEvidence.vue';-->
<!--import fileItem from '@/views/resume/resumeList/components/fileItem.vue';-->
<!--import useUpload from '@/api/resume/achList/hooks/useUpload';-->

<!--const ossFormRef = ref<ElFormInstance>();-->
<!--const basicInfoFormRef = ref<ElFormInstance>();-->
<!--const workForm = ref<ElFormInstance>();-->
<!--const eduForm = ref<ElFormInstance>();-->
<!--const awardForm = ref<ElFormInstance>();-->
<!--const gcpForm = ref<ElFormInstance>();-->
<!--const clinicalForm = ref<ElFormInstance>();-->
<!--const positionForm = ref<ElFormInstance>();-->
<!--const isAllView = ref(true);-->
<!--const loading = ref(false);-->
<!--const buttonLoading = ref(false);-->
<!--const { proxy } = getCurrentInstance() as ComponentInternalInstance;-->
<!--const { sys_user_sex } = toRefs<any>(proxy?.useDict('sys_user_sex')); //性别-->
<!--const { member_yes_no } = toRefs<any>(proxy?.useDict('member_yes_no')); //是否-->
<!--const { resume_degee } = toRefs<any>(proxy?.useDict('resume_degee')); //学位-->
<!--const { resume_gcp_train_type } = toRefs<any>(proxy?.useDict('resume_gcp_train_type')); //GCP知识培训-->
<!--const { resume_position_title } = toRefs<any>(proxy?.useDict('resume_position_title')); //职称-->
<!--const { gcp_level } = toRefs<any>(proxy?.useDict('gcp_level')); //gcp级别-->

<!--const isView = ref(true); //默认是查看详情 此时表单禁用-->
<!--const imageUrl = ref(''); // 用于存储图片的 URL-->
<!--const GCPimageUrl = ref(''); // 用于存储图片的 URL-->
<!--const oldImageUrl = ref('');-->
<!--const oldsignatureOssId = ref('');-->
<!--const oldGCPimageUrl = ref('');-->
<!--const oldGcpOssId = ref('');-->
<!--const hasImage = computed(() => !!basicInfo.signatureOssId); // 计算属性判断是否有图片-->
<!--const hasGCPImage = computed(() => !!basicInfo.gcpOssId); // 计算属性判断是否有图片-->
<!--const fit = 'contain'; // el-image 的适配方式-->
<!--const options = ref([]); // 存储接口返回的选项数据-->
<!--const isAuth = ref(true); // 是否需要认证-->
<!--// 从pinia获取用户ID-->
<!--const userId: any = ref(useUserStore().userId)?.value;-->
<!--// 个人成果数据相关-->
<!--const { editableTabs, editableTabsValue, initAchCountMap, achCountMap } = useAch();-->
<!--// 获取用户信息的认证状态-->
<!--const { initUserInfoAuthStatusMap, userInfoAuthStatusMap } = useUserAuth();-->
<!--const { uploadDialog, handleOpenUpload, infoItemForm, resetDialog, handleFilePreview, iframeSrc, filePreviewDialog } = useUpload();-->

<!--// 使用 ResumeVO 作为表单的基础数据结构-->
<!--const basicInfo = reactive<ResumeVO>({-->
<!--  userId: -1,-->
<!--  signatureOssId: '',-->
<!--  // gcpOssId: '',-->
<!--  name: '',-->
<!--  gender: '',-->
<!--  organization: '',-->
<!--  department: '',-->
<!--  position: '',-->
<!--  telephone: '',-->
<!--  email: '',-->
<!--  birth: '',-->
<!--  researchDirection: '',-->
<!--  isGcp: '0',-->
<!--  isGcpTrain: '',-->
<!--  gcpTrainType: '',-->
<!--  eduExperienceList: [-->
<!--    {-->
<!--      beginDate: '',-->
<!--      endDate: '',-->
<!--      school: '',-->
<!--      degree: '',-->
<!--      mentor: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    }-->
<!--  ],-->
<!--  workExperienceList: [-->
<!--    {-->
<!--      beginDate: '',-->
<!--      endDate: '',-->
<!--      organization: '',-->
<!--      department: '',-->
<!--      position: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    }-->
<!--  ],-->
<!--  clinicalExperienceList: [-->
<!--    {-->
<!--      beginDate: '',-->
<!--      endDate: '',-->
<!--      organization: '',-->
<!--      projectName: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    }-->
<!--  ],-->
<!--  awardList: [-->
<!--    {-->
<!--      beginDate: '',-->
<!--      name: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    }-->
<!--  ],-->
<!--  gcpList: [-->
<!--    {-->
<!--      beginDate: '',-->
<!--      level: '',-->
<!--      expirationDate: '',-->
<!--      isExpiration: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    }-->
<!--  ],-->
<!--  academicPositionList: [-->
<!--    {-->
<!--      beginDate: '',-->
<!--      endDate: '',-->
<!--      organization: '',-->
<!--      position: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    }-->
<!--  ],-->
<!--  gcpOssId: 0-->
<!--});-->
<!--const userForm = reactive<UserForm>({-->
<!--  signatureOssId: undefined,-->
<!--  gcpOssId: undefined,-->
<!--  userId: undefined,-->
<!--  deptId: undefined,-->
<!--  userName: '',-->
<!--  nickName: undefined,-->
<!--  password: '',-->
<!--  phonenumber: undefined,-->
<!--  email: undefined,-->
<!--  sex: undefined,-->
<!--  status: '0',-->
<!--  remark: '',-->
<!--  postIds: [],-->
<!--  roleIds: []-->
<!--});-->
<!--const parseDate = (dateString) => {-->
<!--  // 使用正则匹配 'YYYY年MM月' 格式-->
<!--  const parts = dateString.match(/(\d{4})年(\d{1,2})月/);-->
<!--  if (parts) {-->
<!--    const year = parseInt(parts[1], 10);-->
<!--    const month = parseInt(parts[2], 10) - 1;-->
<!--    return new Date(year, month, 1);-->
<!--  }-->
<!--  return null;-->
<!--};-->

<!--// 通用禁用日期方法，检查结束日期是否早于开始日期-->
<!--const disabledDate = (time, listName, index) => {-->
<!--  const beginDate = parseDate(basicInfo[listName][index].beginDate);-->
<!--  return beginDate ? time.getTime() < beginDate.getTime() : false;-->
<!--};-->

<!--const handleStartDateChange = (value, listName, index) => {-->
<!--  const startDate = parseDate(value);-->
<!--  const endDate = parseDate(basicInfo[listName][index].endDate);-->

<!--  // 如果结束日期在新开始日期之前，则重置结束日期-->
<!--  if (startDate && endDate && endDate.getTime() < startDate.getTime()) {-->
<!--    basicInfo[listName][index].endDate = ''; // 重置结束日期-->
<!--  }-->
<!--};-->

<!--const rules = computed(() => {-->
<!--  const eduRules = {};-->
<!--  basicInfo.eduExperienceList.forEach((edu, index) => {-->
<!--    eduRules[`[${index}].beginDate`] = [{ required: true, message: '开始时间必填', trigger: 'change' }];-->
<!--    eduRules[`[${index}].endDate`] = [{ required: true, message: '结束时间必填', trigger: 'change' }];-->
<!--    eduRules[`[${index}].school`] = [{ required: true, message: '学校必填', trigger: 'blur' }];-->
<!--    eduRules[`[${index}].degree`] = [{ required: true, message: '学位必填', trigger: 'blur' }];-->
<!--    eduRules[`[${index}].mentor`] = [{ required: true, message: '导师必填', trigger: 'blur' }];-->
<!--  });-->

<!--  const workRules = {};-->
<!--  basicInfo.workExperienceList.forEach((work, index) => {-->
<!--    workRules[`[${index}].beginDate`] = [{ required: true, message: '开始时间必填', trigger: 'change' }];-->
<!--    workRules[`[${index}].endDate`] = [{ required: true, message: '结束时间必填', trigger: 'change' }];-->
<!--    workRules[`[${index}].organization`] = [{ required: true, message: '单位必填', trigger: 'blur' }];-->
<!--    workRules[`[${index}].department`] = [{ required: true, message: '科室必填', trigger: 'blur' }];-->
<!--    workRules[`[${index}].position`] = [{ required: true, message: '职务必填', trigger: 'blur' }];-->
<!--  });-->

<!--  return {-->
<!--    basicInfoRules: {-->
<!--      name: [{ required: true, message: '姓名必填', trigger: 'blur' }],-->
<!--      gender: [{ required: true, message: '性别必填', trigger: 'change' }],-->
<!--      organization: [{ required: true, message: '单位必填', trigger: 'blur' }],-->
<!--      department: [{ required: true, message: '科室必填', trigger: 'blur' }],-->
<!--      signatureOssId: [{ required: true, message: '电子签名必填', trigger: ['blur', 'change'] }],-->
<!--      isGcp: [{ required: true, message: '是否有Gcp证书必填', trigger: ['blur', 'change'] }],-->
<!--      isGcpTrain: [{ required: true, message: '是否参加GCP知识培训必填', trigger: ['blur', 'change'] }],-->
<!--      gcpTrainType: [{ required: true, message: 'GCP知识培训情况必填', trigger: ['blur', 'change'] }],-->
<!--      email: [-->
<!--        { required: true, message: '邮箱必填', trigger: 'blur' },-->
<!--        { type: 'email', message: '请输入有效的邮箱', trigger: ['blur', 'change'] }-->
<!--      ],-->
<!--      telephone: [{ pattern: /^1[3-9]\d{9}$/, message: '请输入有效的手机号码', trigger: ['blur', 'change'] }],-->
<!--      postcode: [{ pattern: /^[0-9]{6}$/, message: '请输入有效的邮编', trigger: ['blur', 'change'] }]-->
<!--    },-->
<!--    ...eduRules,-->
<!--    ...workRules-->
<!--  };-->
<!--});-->
<!--const gcpOssIdRules = computed(() => {-->
<!--  return basicInfo.isGcp === 1 ? [{ required: true, message: '请上传GCP证书', trigger: 'change' }] : [];-->
<!--});-->
<!--// 通用校验规则生成函数-->
<!--const createValidationRules = (list, rules) => {-->
<!--  const ruleSet = {};-->
<!--  list.forEach((item, index) => {-->
<!--    const isAnyFieldFilled = rules.some((rule) => item[rule]);-->

<!--    rules.forEach((rule) => {-->
<!--      let message;-->
<!--      switch (rule) {-->
<!--        case 'beginDate':-->
<!--          message = '开始时间必填';-->
<!--          break;-->
<!--        case 'endDate':-->
<!--          message = '结束时间必填';-->
<!--          break;-->
<!--        case 'organization':-->
<!--          message = '单位必填';-->
<!--          break;-->
<!--        case 'projectName':-->
<!--          message = '项目名称必填';-->
<!--          break;-->
<!--        case 'name':-->
<!--          message = '奖项名称必填';-->
<!--          break;-->
<!--        case 'position':-->
<!--          message = '职位名称必填';-->
<!--          break;-->
<!--        case 'level':-->
<!--          message = '证书级别必填';-->
<!--          break;-->
<!--        default:-->
<!--          message = `${rule}必填`;-->
<!--      }-->
<!--      ruleSet[`[${index}].${rule}`] = isAnyFieldFilled ? [{ required: true, message, trigger: 'change' }] : [];-->
<!--    });-->
<!--  });-->
<!--  return ruleSet;-->
<!--};-->

<!--// 动态校验规则-->
<!--const clinicalRules = computed(() => {-->
<!--  return createValidationRules(basicInfo.clinicalExperienceList, ['beginDate', 'endDate', 'organization', 'projectName']);-->
<!--});-->
<!--// 监听数据变化，清除校验状态-->
<!--watch(-->
<!--  () => basicInfo.clinicalExperienceList,-->
<!--  (newList, oldList) => {-->
<!--    newList.forEach((clinical, index) => {-->
<!--      const isEmpty = !clinical.beginDate && !clinical.endDate && !clinical.organization && !clinical.projectName;-->
<!--      if (isEmpty && oldList[index]) {-->
<!--        // 清除该条目的所有校验状态-->
<!--        clinicalForm.value?.clearValidate(`[${index}].beginDate`);-->
<!--        clinicalForm.value?.clearValidate(`[${index}].endDate`);-->
<!--        clinicalForm.value?.clearValidate(`[${index}].organization`);-->
<!--        clinicalForm.value?.clearValidate(`[${index}].projectName`);-->
<!--      }-->
<!--    });-->
<!--  },-->
<!--  { deep: true }-->
<!--);-->

<!--const AwardRules = computed(() => {-->
<!--  return createValidationRules(basicInfo.awardList, ['beginDate', 'name']);-->
<!--});-->
<!--watch(-->
<!--  () => basicInfo.awardList,-->
<!--  (newList, oldList) => {-->
<!--    newList.forEach((award, index) => {-->
<!--      const isEmpty = !award.beginDate && !award.name;-->
<!--      if (isEmpty && oldList[index]) {-->
<!--        // 清除该条目的所有校验状态-->
<!--        awardForm.value?.clearValidate(`[${index}].beginDate`);-->
<!--        awardForm.value?.clearValidate(`[${index}].name`);-->
<!--      }-->
<!--    });-->
<!--  },-->
<!--  { deep: true }-->
<!--);-->

<!--const gcpMap = {-->
<!--  0: 5,-->
<!--  1: 3-->
<!--};-->

<!--const gcpRules = computed(() => {-->
<!--  return createValidationRules(basicInfo.gcpList, ['beginDate', 'level']);-->
<!--});-->

<!--watch(-->
<!--  () => basicInfo.gcpList,-->
<!--  (newList, oldList) => {-->
<!--    newList.forEach((gcp, index) => {-->
<!--      const isEmpty = !gcp.beginDate && !gcp.level;-->
<!--      if (isEmpty && oldList[index]) {-->
<!--        gcpForm.value?.clearValidate(`[${index}].beginDate`);-->
<!--        gcpForm.value?.clearValidate(`[${index}].level`);-->
<!--      }-->
<!--    });-->
<!--  },-->
<!--  { deep: true }-->
<!--);-->

<!--const positionRules = computed(() => {-->
<!--  return createValidationRules(basicInfo.academicPositionList, ['beginDate', 'endDate', 'organization', 'position']);-->
<!--});-->
<!--watch(-->
<!--  () => basicInfo.academicPositionList,-->
<!--  (newList, oldList) => {-->
<!--    newList.forEach((position, index) => {-->
<!--      const isEmpty = !position.beginDate && !position.endDate && !position.organization && !position.position;-->
<!--      if (isEmpty && oldList[index]) {-->
<!--        positionForm.value?.clearValidate(`[${index}].beginDate`);-->
<!--        positionForm.value?.clearValidate(`[${index}].endDate`);-->
<!--        positionForm.value?.clearValidate(`[${index}].organization`);-->
<!--        positionForm.value?.clearValidate(`[${index}].position`);-->
<!--      }-->
<!--    });-->
<!--  },-->
<!--  { deep: true }-->
<!--);-->

<!--const activeNames = ref(['1', '2', '3', '4', '5', '6', '7', '8']);-->
<!--const handleChange = (val: string[]) => {-->
<!--  // 处理折叠面板的状态变化-->
<!--};-->

<!--const initFormData = {-->
<!--  file: undefined-->
<!--};-->
<!--const treeData = ref([]); // 树形结构数据-->
<!--// 将扁平数据转换为树结构的函数-->
<!--const buildTree = (data: any[], parentId = 0) => {-->
<!--  return data-->
<!--    .filter((item) => item.parentId === parentId)-->
<!--    .map((item) => ({-->
<!--      value: item.deptName,-->
<!--      label: item.deptName,-->
<!--      director: item.deptId,-->
<!--      children: buildTree(data, item.deptId)-->
<!--    }));-->
<!--};-->
<!--// 获取数据并处理成树形结构-->
<!--const fetchOptions = async () => {-->
<!--  try {-->
<!--    const res = await listDept(queryParams.value);-->
<!--    options.value = res.data;-->
<!--    treeData.value = buildTree(options.value); // 转换为树结构-->
<!--  } catch (error) {-->
<!--    console.error('获取数据失败：', error);-->
<!--  }-->
<!--};-->
<!--// 选中选项后的回调-->
<!--const handleSelect1 = async (item) => {-->
<!--  basicInfo.department = item.label;-->
<!--};-->
<!--// 默认排序-->
<!--const defaultSort = ref({ prop: 'createTime', order: 'ascending' });-->
<!--const data = reactive<PageData<OssForm, OssQuery>>({-->
<!--  form: { ...initFormData },-->
<!--  // 查询参数-->
<!--  queryParams: {-->
<!--    pageNum: 1,-->
<!--    pageSize: 10,-->
<!--    fileName: '',-->
<!--    originalName: '',-->
<!--    fileSuffix: '',-->
<!--    createTime: '',-->
<!--    service: '',-->
<!--    orderByColumn: defaultSort.value.prop,-->
<!--    isAsc: defaultSort.value.order-->
<!--  },-->
<!--  ossRules: {-->
<!--    file: [{ required: true, message: '文件不能为空', trigger: 'blur' }]-->
<!--  }-->
<!--});-->
<!--const { queryParams, form, ossRules } = toRefs(data);-->
<!--const dialog = reactive<DialogOption>({-->
<!--  visible: false,-->
<!--  title: ''-->
<!--});-->
<!--const changeImageId = ref(undefined);-->
<!--/** 图片按钮操作 */-->
<!--const handleImageN = () => {-->
<!--  reset();-->
<!--  dialog.visible = true;-->
<!--  dialog.title = '上传GCP证书';-->
<!--  changeImageId.value = 3;-->
<!--  console.log('我再上传证书');-->
<!--};-->
<!--const handleSimageN = () => {-->
<!--  reset();-->
<!--  dialog.visible = true;-->
<!--  dialog.title = '上传签名';-->
<!--  changeImageId.value = 4;-->
<!--};-->
<!--const handleImage = () => {-->
<!--  reset();-->
<!--  dialog.visible = true;-->
<!--  dialog.title = '更换GCP证书';-->
<!--  changeImageId.value = 2;-->
<!--};-->
<!--const handleSimage = () => {-->
<!--  reset();-->
<!--  console.log('handleSimage->', form.value.file);-->
<!--  dialog.visible = true;-->
<!--  dialog.title = '更换签名';-->
<!--  changeImageId.value = 1;-->
<!--};-->
<!--/** 表单重置 */-->
<!--function reset() {-->
<!--  form.value = { ...initFormData };-->
<!--  ossFormRef.value?.resetFields();-->
<!--}-->
<!--/** 文件取消按钮 */-->
<!--function ossCancel() {-->
<!--  dialog.visible = false;-->
<!--  reset();-->
<!--}-->
<!--/** 文件提交按钮 */-->
<!--const ossSubmitForm = () => {-->
<!--  dialog.visible = false;-->
<!--  if (data) {-->
<!--    let updatedBasicInfo;-->
<!--    if (changeImageId.value === 1) {-->
<!--      updatedBasicInfo = { ...basicInfo, signatureOssId: basicInfo.signatureOssId, Url: imageUrl.value };-->
<!--      updateResume(updatedBasicInfo).then((res) => {-->
<!--        if (res.code === 200) {-->
<!--          proxy?.$modal.msgSuccess('修改信息成功！');-->
<!--        } else {-->
<!--          proxy?.$modal.msgError('修改信息失败！请联系管理员解决！');-->
<!--        }-->
<!--      });-->
<!--    } else if (changeImageId.value === 2) {-->
<!--      updatedBasicInfo = { ...basicInfo, gcpOssId: basicInfo.gcpOssId, Url: GCPimageUrl.value };-->
<!--      updateResume(updatedBasicInfo).then((res) => {-->
<!--        if (res.code === 200) {-->
<!--          proxy?.$modal.msgSuccess('修改信息成功！');-->
<!--          getResumeInfoByUserId();-->
<!--        } else {-->
<!--          proxy?.$modal.msgError('修改信息失败！请联系管理员解决！');-->
<!--        }-->
<!--      });-->
<!--    } else if (changeImageId.value === 3) {-->
<!--      updatedBasicInfo = { ...basicInfo, gcpOssId: basicInfo.gcpOssId, Url: GCPimageUrl.value };-->
<!--    } else if (changeImageId.value === 4) {-->
<!--      updatedBasicInfo = { ...basicInfo, signatureOssId: basicInfo.signatureOssId, Url: imageUrl.value };-->
<!--    }-->
<!--    // updateResume(updatedBasicInfo).then((res) => {-->
<!--    // if (res.code === 200) {-->
<!--    //     proxy?.$modal.msgSuccess('修改信息成功！');-->
<!--    //   } else {-->
<!--    //     proxy?.$modal.msgError('修改信息失败！请联系管理员解决！');-->
<!--    //   }-->
<!--    // });-->
<!--  }-->
<!--};-->
<!--const handleUpdateData = (data) => {-->
<!--  if (data) {-->
<!--    if (changeImageId.value === 1) {-->
<!--      basicInfo.signatureOssId = data.ossId; //更换签名-->
<!--      imageUrl.value = data.url;-->
<!--    } else if (changeImageId.value === 2) {-->
<!--      basicInfo.gcpOssId = data.ossId; //更换GCP证书图片-->
<!--      GCPimageUrl.value = data.url;-->
<!--    } else if (changeImageId.value === 3) {-->
<!--      basicInfo.gcpOssId = data.ossId; //上传GCP证书图片-->
<!--      GCPimageUrl.value = data.url;-->
<!--    } else {-->
<!--      basicInfo.signatureOssId = data.ossId; //上传GCP证书图片-->
<!--      imageUrl.value = data.url;-->
<!--    }-->
<!--  } else {-->
<!--    // 当 data 为 undefined 时清空对应的值-->
<!--    if (changeImageId.value === 1 || changeImageId.value === 4) {-->
<!--      basicInfo.signatureOssId = oldsignatureOssId.value;-->
<!--      imageUrl.value = oldImageUrl.value;-->
<!--    } else if (changeImageId.value === 2 || changeImageId.value === 3) {-->
<!--      // basicInfo.gcpOssId = oldGcpOssId.value;-->
<!--      //  GCPimageUrl.value = oldGCPimageUrl.value;-->
<!--    }-->
<!--  }-->
<!--};-->
<!--const addEduExperienceAtIndex = (index: number) => {-->
<!--  basicInfo.eduExperienceList.splice(-->
<!--    index + 1,-->
<!--    0,-->
<!--    reactive<EduExperienceVo>({-->
<!--      beginDate: '',-->
<!--      endDate: '',-->
<!--      school: '',-->
<!--      degree: '',-->
<!--      mentor: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    })-->
<!--  );-->
<!--};-->

<!--const removeEduExperience = async (index: number) => {-->
<!--  if (basicInfo.eduExperienceList.length > 1) {-->
<!--    await proxy?.$modal.confirm(`是否确认删除该教育经历？`);-->
<!--    basicInfo.eduExperienceList.splice(index, 1);-->
<!--  }-->
<!--};-->

<!--const addWorkExperienceAtIndex = (index: number) => {-->
<!--  basicInfo.workExperienceList.splice(-->
<!--    index + 1,-->
<!--    0,-->
<!--    reactive<WorkExperienceVo>({-->
<!--      beginDate: '',-->
<!--      endDate: '',-->
<!--      organization: '',-->
<!--      department: '',-->
<!--      position: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    })-->
<!--  );-->
<!--};-->

<!--const removeWorkExperience = async (index: number) => {-->
<!--  if (basicInfo.workExperienceList.length > 1) {-->
<!--    await proxy?.$modal.confirm(`是否确认删除该工作经历？`);-->
<!--    basicInfo.workExperienceList.splice(index, 1);-->
<!--  }-->
<!--};-->

<!--const addClinicalAtIndex = (index: number) => {-->
<!--  basicInfo.clinicalExperienceList.splice(-->
<!--    index + 1,-->
<!--    0,-->
<!--    reactive<ClinicalExperienceVo>({-->
<!--      beginDate: '',-->
<!--      endDate: '',-->
<!--      organization: '',-->
<!--      projectName: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    })-->
<!--  );-->
<!--};-->
<!--const removeClinical = async (index: number) => {-->
<!--  if (basicInfo.clinicalExperienceList.length > 1) {-->
<!--    await proxy?.$modal.confirm(`是否确认删除该临床研究经历？`);-->
<!--    basicInfo.clinicalExperienceList.splice(index, 1);-->
<!--  }-->
<!--};-->

<!--const addGcpAtIndex = (index: number) => {-->
<!--  basicInfo.gcpList.splice(-->
<!--    index + 1,-->
<!--    0,-->
<!--    reactive<GcpVo>({-->
<!--      beginDate: '',-->
<!--      level: '',-->
<!--      expirationDate: '',-->
<!--      isExpiration: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    })-->
<!--  );-->
<!--};-->

<!--const removeGcp = async (index: number) => {-->
<!--  if (basicInfo.gcpList.length > 1) {-->
<!--    await proxy?.$modal.confirm(`是否确认删除该Gcp证书？`);-->
<!--    basicInfo.gcpList.splice(index, 1);-->
<!--  }-->
<!--};-->

<!--const addAwardAtIndex = (index: number) => {-->
<!--  basicInfo.awardList.splice(-->
<!--    index + 1,-->
<!--    0,-->
<!--    reactive<AwardVo>({-->
<!--      beginDate: '',-->
<!--      name: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    })-->
<!--  );-->
<!--};-->

<!--const removeAward = async (index: number) => {-->
<!--  if (basicInfo.awardList.length > 1) {-->
<!--    await proxy?.$modal.confirm(`是否确认删除该成果？`);-->
<!--    basicInfo.awardList.splice(index, 1);-->
<!--  }-->
<!--};-->

<!--const addAcademicPositionAtIndex = (index: number) => {-->
<!--  basicInfo.academicPositionList.splice(-->
<!--    index + 1,-->
<!--    0,-->
<!--    reactive<AcademicPositionVo>({-->
<!--      beginDate: '',-->
<!--      endDate: '',-->
<!--      organization: '',-->
<!--      position: '',-->
<!--      uid: '',-->
<!--      state: '',-->
<!--      ossId: ''-->
<!--    })-->
<!--  );-->
<!--};-->

<!--const removeAcademicPosition = async (index: number) => {-->
<!--  if (basicInfo.academicPositionList.length > 1) {-->
<!--    await proxy?.$modal.confirm(`是否确认删除该学术任职？`);-->
<!--    basicInfo.academicPositionList.splice(index, 1);-->
<!--  }-->
<!--};-->

<!--// 个人信息数据回显 保存-->
<!--const getResumeInfoByUserId = async () => {-->
<!--  try {-->
<!--    loading.value = true; // 开始加载时设置 loading 为 true-->

<!--    // 获取用户信息-->
<!--    const userRes = await getUserProfile();-->
<!--    const { user } = userRes.data;-->
<!--    Object.assign(userForm, user);-->

<!--    // 设置 basicInfo-->
<!--    Object.assign(basicInfo, {-->
<!--      userId: user.userId,-->
<!--      name: user.nickName,-->
<!--      gender: user.sex,-->
<!--      email: user.email,-->
<!--      telephone: user.phonenumber,-->
<!--      department: user.deptName,-->
<!--      organization: user.tenantName-->
<!--    });-->

<!--    // 获取简历信息-->
<!--    const resumeRes = await getResumeByUserId(basicInfo.userId);-->
<!--    if (resumeRes.data) {-->
<!--      // Object.assign(basicInfo, resumeRes.data);-->
<!--      Object.entries(resumeRes.data).forEach(([key, value]) => {-->
<!--        if (value !== null) {-->
<!--          if (key === 'gender') {-->
<!--            basicInfo[key] = String(value); // 确保 gender 为 string 类型-->
<!--          } else {-->
<!--            basicInfo[key] = value;-->
<!--          }-->
<!--        }-->
<!--      });-->

<!--      const signatureOssId = resumeRes.data.signatureOssId;-->
<!--      // 原来gcp的上传先不用了。-->
<!--      //const gcpOssId = resumeRes.data.gcpOssId;-->
<!--      // 同时获取 signature 和 gcp 的图片（如果存在）-->
<!--      // const [signatureData, gcpData] = await Promise.all([-->
<!--      //   signatureOssId ? listByIds(signatureOssId) : Promise.resolve(null),-->
<!--      //      gcpOssId ? listByIds(gcpOssId) : Promise.resolve(null)-->
<!--      // ]);-->

<!--      const signatureData = await (signatureOssId ? listByIds(signatureOssId) : Promise.resolve(null));-->
<!--      oldsignatureOssId.value = signatureOssId;-->
<!--      //      oldGcpOssId.value = gcpOssId;-->
<!--      // 处理 signature 图片 URL-->
<!--      if (signatureData?.data?.length > 0) {-->
<!--        imageUrl.value = signatureData.data[0].url;-->
<!--        oldImageUrl.value = signatureData.data[0].url;-->
<!--      }-->
<!--      // 处理 gcp 图片 URL-->
<!--      // if (gcpData?.data?.length > 0) {-->
<!--      //   GCPimageUrl.value = oldGCPimageUrl.value = gcpData.data[0].url;-->
<!--      // }-->
<!--    }-->
<!--  } catch (error) {-->
<!--    console.error('获取用户数据或简历信息失败:', error);-->
<!--  } finally {-->
<!--    loading.value = false; // 无论请求成功还是失败，最后都关闭 loading-->
<!--  }-->
<!--};-->

<!--const handleUpdateBasicInfo = async (updatedBasicInfo) => {-->
<!--  imageUrl.value = updatedBasicInfo.Url;-->
<!--  Object.assign(basicInfo, updatedBasicInfo); // 更新 basicInfo 对象-->
<!--};-->

<!--const handleUpdateIsView = (newIsView) => {-->
<!--  isView.value = newIsView; // 更新 isView 的值-->
<!--};-->
<!--// 监听 isView 的变化-->
<!--watch(isView, (newValue) => {-->
<!--  if (newValue) {-->
<!--    getResumeInfoByUserId();-->
<!--  }-->
<!--});-->
<!--const handleEdit = () => {-->
<!--  isAllView.value = false;-->
<!--};-->
<!--const handleCancel = () => {-->
<!--  isAllView.value = true;-->
<!--};-->
<!--//提交保存按钮-->
<!--const submitForm = async () => {-->
<!--  loading.value = true;-->
<!--  const validatePromises = [-->
<!--    basicInfoFormRef.value?.validate(),-->
<!--    workForm.value?.validate(),-->
<!--    eduForm.value?.validate(),-->
<!--    clinicalForm.value?.validate(),-->
<!--    awardForm.value?.validate(),-->
<!--    gcpForm.value?.validate(),-->
<!--    positionForm.value?.validate()-->
<!--  ];-->
<!--  try {-->
<!--    const results = await Promise.all(validatePromises.map((p) => p.catch(() => false)));-->
<!--    const isValid = results.every((result) => result === true);-->
<!--    if (!isValid) {-->
<!--      proxy?.$modal.msgError('请检查表单信息！');-->
<!--      loading.value = false;-->
<!--      return; // 直接退出，不再提交表单-->
<!--    }-->
<!--    const confirmed = await proxy?.$modal.confirm('是否确认提交个人信息？');-->
<!--    if (!confirmed) {-->
<!--      loading.value = false;-->
<!--      return;-->
<!--    }-->
<!--    // 设置json信息项的ID-->
<!--    setInfoId(basicInfo);-->
<!--    console.log('basicInfo->', basicInfo);-->
<!--    if (basicInfo.id === undefined) {-->
<!--      const res = await addResume(basicInfo);-->
<!--      if (res.code === 200) {-->
<!--        proxy?.$modal.msgSuccess('新增信息成功！');-->
<!--        await getResumeInfoByUserId(); // 重新加载表单数据-->
<!--      } else {-->
<!--        proxy?.$modal.msgError('新增信息失败！请联系管理员解决！');-->
<!--      }-->
<!--    } else {-->
<!--      const res = await updateResume(basicInfo);-->
<!--      if (res.code === 200) {-->
<!--        proxy?.$modal.msgSuccess('修改信息成功！');-->
<!--        await getResumeInfoByUserId(); // 重新加载表单数据-->
<!--      } else {-->
<!--        proxy?.$modal.msgError('修改信息失败！请联系管理员解决！');-->
<!--      }-->
<!--    }-->
<!--  } catch (error) {-->
<!--  } finally {-->
<!--    loading.value = false; // 确保加载状态关闭-->
<!--  }-->
<!--};-->

<!--/** 修改按钮操作 */-->
<!--const changeImage = () => {-->
<!--  isView.value = false;-->
<!--};-->

<!--const applyDialog = reactive<DialogOption>({-->
<!--  visible: false,-->
<!--  title: '信息认证申请'-->
<!--});-->

<!--/**-->
<!-- * 去认证-->
<!-- */-->
<!--const userInfoAuthApply = ref();-->
<!--const handleAuth = async () => {-->
<!--  applyDialog.visible = true;-->
<!--  await nextTick();-->
<!--  userInfoAuthApply.value.getInfo();-->
<!--};-->

<!--const handleInfoApplyComplate = async () => {-->
<!--  applyDialog.visible = false;-->
<!--  // await getResumeInfoByUserId(); // 重新加载表单数据-->
<!--  await initUserInfoAuthStatusMap(userId); // 初始化用户信息的认证状态-->
<!--};-->

<!--watch(-->
<!--  () => applyDialog.visible,-->
<!--  (newValue) => {-->
<!--    if (!newValue) {-->
<!--      userInfoAuthApply.value.reset();-->
<!--    }-->
<!--  }-->
<!--);-->
<!--/**-->
<!-- * 关闭证明文件上传窗口-->
<!-- */-->
<!--const closeUploadDialog = () => {-->
<!--  uploadDialog.visible = false;-->
<!--};-->
<!--/**-->
<!-- * 上传证明文件-->
<!-- */-->
<!--const handleUpload = (form) => {-->
<!--  const newForm = { ...form };-->
<!--  Object.assign(basicInfo[uploadDialog.infoItemName][uploadDialog.index], newForm);-->
<!--  console.log('handleUpload->basicInfo', basicInfo);-->
<!--  resetDialog();-->
<!--  closeUploadDialog();-->
<!--};-->

<!--/**-->
<!-- * handleChangeDate-->
<!-- */-->
<!--const handleChangeDate = (value) => {-->
<!--  console.log('handleChangeDate->', value);-->
<!--  updGcpExpiration();-->
<!--};-->
<!--const handleChangeGcpLevel = (level) => {-->
<!--  updGcpExpiration();-->
<!--};-->

<!--const checkGcpIsExpiration = (dateStr, expirationDate) => {-->
<!--  const currentDate = new Date();-->
<!--  const gcpDate = new Date(dateStr);-->
<!--  // 计算N年后的日期-->
<!--  const expiryDate = new Date(gcpDate.getFullYear() + expirationDate, gcpDate.getMonth(), gcpDate.getDate());-->
<!--  // 如果过期返回true ,否则false-->
<!--  return currentDate > expiryDate;-->
<!--};-->
<!--const updGcpExpiration = () => {-->
<!--  basicInfo.gcpList?.forEach((item) => {-->
<!--    if (item.level) {-->
<!--      item.expirationDate = gcpMap[item.level];-->
<!--    }-->
<!--    if (item.beginDate && item.expirationDate && item.state != 1 && item.state != 2) {-->
<!--      item.isExpiration = String(checkGcpIsExpiration(item.beginDate, item.expirationDate) ? 1 : 0);-->
<!--    }-->
<!--  });-->
<!--};-->

<!--onMounted(() => {-->
<!--  getResumeInfoByUserId();-->
<!--  fetchOptions();-->
<!--  initAchCountMap(userId); // 初始化个人成果统计数-->
<!--  initUserInfoAuthStatusMap(userId); // 初始化用户信息的认证状态-->
<!--});-->
<!--// 表单提交和取消-->
<!--</script>-->

<!--<style lang="scss" scoped>-->
<!--.mb-2 {-->
<!--  margin-bottom: 20px;-->
<!--}-->
<!--.file-preview::v-deep .el-dialog__body {-->
<!--  height: calc(100% - 10px);-->
<!--  overflow-y: hidden !important;-->
<!--}-->

<!--.preview-iframe {-->
<!--  width: 100%;-->
<!--  height: 100%;-->
<!--}-->

<!--.gcp-form::v-deep .el-form-item__label-wrap {-->
<!--  margin-left: 0 !important;-->
<!--}-->
<!--</style>-->
