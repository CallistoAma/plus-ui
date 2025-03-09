<template>
  <div class="p-2">
    <el-card v-loading="loading" style="margin: 10px 10px; padding: 20px 50px; flex: 1">
      <h3 style="text-align: center">临床研究受理申请表</h3>
      <el-form ref="formRef" :model="form" label-width="auto" :rules="rules" :disabled="disabled" style="padding: 20px 50px">
        <el-row :gutter="20">
          <!-- 项目名称 -->
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectInfo.name">
              <el-input v-model="form.projectInfo.name" type="textarea" :rows="4" disabled placeholder="请填写项目名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <!-- 研究类型 -->
            <el-form-item prop="projectInfo.researchType">
              <template #label> 研究类型/风险分级<br />（请参考附录勾选） </template>
              <div>
                <el-checkbox-group disabled v-model="form.projectInfo.researchType" style="width: 500px">
                  <!--                <el-checkbox-group v-model="form.researchType" style="width: 500px">-->
                  <el-row :gutter="20">
                    <el-col :span="6">
                      <el-checkbox value="0">干预性研究</el-checkbox>
                    </el-col>
                    <el-col :span="6">
                      <el-checkbox value="1">观察性研究</el-checkbox>
                    </el-col>
                  </el-row>
                  <el-row :gutter="20">
                    <el-col :span="6">
                      <el-checkbox value="2">适应症范围内</el-checkbox>
                    </el-col>
                    <el-col :span="6">
                      <el-checkbox value="3">增加适应症研究</el-checkbox>
                    </el-col>
                    <el-col :span="6">
                      <el-checkbox value="4">其他</el-checkbox>
                    </el-col>
                  </el-row>
                  <el-row :gutter="20">
                    <el-col :span="6">
                      <el-checkbox value="5">风险1级</el-checkbox>
                    </el-col>
                    <el-col :span="6">
                      <el-checkbox value="6">风险2级</el-checkbox>
                    </el-col>
                    <el-col :span="6">
                      <el-checkbox value="7">风险3级</el-checkbox>
                    </el-col>
                    <el-col :span="6">
                      <el-checkbox value="8">风险4级</el-checkbox>
                    </el-col>
                  </el-row>
                </el-checkbox-group>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <!-- 是否我院发起 -->
            <el-form-item label="是否我院发起" prop="projectInfo.multiCenter.isInitiateSelf">
              <el-radio-group v-model="form.projectInfo.multiCenter.isInitiateSelf">
                <el-radio disabled v-for="dict in doc_initiate_enum" :key="dict.value" :value="Number(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <!-- 试验预期时间 -->
          <el-col :span="12">
            <el-form-item label="试验预期时间" prop="projectDocInfo.expectedTime">
              <el-date-picker
                v-model="startDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="开始日期"
                :default-time="new Date(2000, 1, 1, 0, 0, 0)"
                @change="handleStartDateChange"
              />
              <span style="margin: 0 8px">至</span>
              <el-date-picker
                v-model="endDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="结束日期"
                :disabled-date="disabledDate"
                :default-time="new Date(2000, 1, 1, 23, 59, 59)"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <!-- 发起单位和发起人 -->
            <el-form-item label="发起单位" prop="projectInfo.leaderOrganization">
              <el-input v-model="form.projectInfo.leaderOrganization" placeholder="请填写发起单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发起人" prop="projectInfo.researcher">
              <el-input v-model="form.projectInfo.researcher" placeholder="请填写发起人" />
            </el-form-item>
          </el-col>

          <!-- 科室和本院研究者 -->
          <el-col :span="12">
            <el-form-item label="科室" prop="projectInfo.dept">
              <el-input v-model="form.projectInfo.dept" placeholder="请填写科室" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="本院研究者" prop="projectInfo.researcher">
              <el-input v-model="form.projectInfo.researcher" placeholder="请填写本院研究者" />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <!--      多中心-->
            <el-form-item label="多中心" prop="projectInfo.multiCenter.multiCenter">
              <el-radio-group disabled v-model="form.projectInfo.multiCenter.multiCenter">
                <el-radio v-for="dict in project_doc_multicenter" :key="dict.value" :value="Number(dict.value)">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>

          <!-- 预计中心数 -->
          <el-col :span="24">
            <el-form-item label="预计中心数">
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-form-item prop="projectInfo.multiCenter.center0" label="全球" label-width="25%">
                    <el-input disabled v-model="form.projectInfo.multiCenter.center0" type="number" placeholder="请输入全球中心数" />
                  </el-form-item>
                </el-col>
                <el-col :span="12">
                  <el-form-item prop="projectInfo.multiCenter.center1" label="国内" label-width="25%">
                    <el-input disabled
                      v-model="form.projectInfo.multiCenter.center1"
                      @blur="validateCenters"
                      type="number"
                      placeholder="请输入国内中心数"
                    />
                  </el-form-item>
                </el-col>
              </el-row>
            </el-form-item>
          </el-col>

          <!-- 预计入组数 -->
          <el-col :span="24">
            <el-form-item label="预计入组数">
              <el-row :gutter="20">
                <el-col :span="8">
                  <el-form-item prop="projectInfo.multiCenter.group0" label="全球" label-width="25%">
                    <el-input disabled v-model="form.projectInfo.multiCenter.group0" @blur="validateGroup" type="number" placeholder="请输入全球入组数" />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item prop="projectInfo.multiCenter.group1" label="国内" label-width="25%">
                    <el-input disabled v-model="form.projectInfo.multiCenter.group1" type="number" placeholder="请输入国内入组数" />
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item prop="projectInfo.multiCenter.group2" label="我院" label-width="25%">
                    <el-input disabled v-model="form.projectInfo.multiCenter.group2" @blur="validateGroup" type="number" placeholder="请输入我院入组数" />
                  </el-form-item>
                </el-col>
              </el-row>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <!-- 人类遗传资源 -->
            <el-form-item label="人类遗传资源" prop="projectDocInfo.humanGeneticResources">
              <span style="width: 100%">
                注：项目申办者、中心实验室或CRO等参与方是否涉及外资，项目总例数是否在500例以上，人类遗传学资源是否涉及特殊家庭遗传。
              </span>
              <el-radio-group v-model="form.projectDocInfo.humanGeneticResources">
                <el-radio v-for="dict in project_doc_genetic_resources" :key="dict.value" :value="dict.value">{{ dict.label }}</el-radio>
              </el-radio-group>
              <el-form-item
                v-if="form.projectDocInfo.humanGeneticResources === '1'"
                label="涉及内容"
                prop="projectDocInfo.humanGeneticResourcesDetails"
              >
                <el-input
                  v-model="form.projectDocInfo.humanGeneticResourcesDetails"
                  type="textarea"
                  placeholder="如涉及，请说明"
                  style="width: 480px"
                />
              </el-form-item>
            </el-form-item>
          </el-col>

          <!-- 研究资助类型 -->
          <el-col :span="24">
            <el-form-item label="研究资助类型" prop="projectDocInfo.fundingType">
              <el-radio-group v-model="form.projectDocInfo.fundingType" @change="handleFundingTypeChange">
                <el-radio v-for="dict in project_doc_funding_type" :key="dict.value" :value="dict.value">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>

          <!-- 无资助申明 -->
          <el-col :span="12">
            <el-form-item
              v-if="form.projectDocInfo.fundingType.includes('2')"
              label="无资助声明"
              style="margin-top: 10px"
              prop="projectDocInfo.noFundingOssId"
            >
              <el-button v-if="!projectDocInfo.noFundingOssId" @click="handlePrview">预览文件</el-button>
              <el-button v-if="!projectDocInfo.noFundingOssId" @click="handleSign">生成电子签版本</el-button>
              <el-button v-model="projectDocInfo.noFundingOssId" v-if="projectDocInfo.noFundingOssId" @click="handleSignFile"
                >预览电子签版本</el-button
              >
              <el-button v-if="projectDocInfo.noFundingOssId" @click="deleteSign">删除文件</el-button>
              <!-- <el-input v-model="form.projectDocInfo.noSelfDeclaration" type="textarea" placeholder="请填写无资助声明" /> -->
            </el-form-item>
          </el-col>
          <el-col :span="12" />

          <!-- 资助方 -->
          <el-col :span="12">
            <el-form-item
              v-if="form.projectDocInfo.fundingType.includes('0') || form.projectDocInfo.fundingType.includes('1')"
              label="资助方"
              style="margin-top: 10px"
              prop="projectDocInfo.fundingSource"
            >
              <el-input v-model="form.projectDocInfo.fundingSource" placeholder="请填写资助方" />
            </el-form-item>
          </el-col>
          <el-col :span="12" />

          <!-- 研究药品/器械选择 -->
          <el-col :span="12">
            <el-form-item
              v-if="form.projectDocInfo.fundingType.includes('0') || form.projectDocInfo.fundingType.includes('1')"
              prop="projectDocInfo.medicalItems"
              label="研究药品/器械"
              style="margin-top: 10px"
            >
              <!-- <el-checkbox-group v-model="form.projectDocInfo.medicalItems" @change="handleMedicalItemsChange"> -->
              <el-checkbox-group v-model="form.projectDocInfo.medicalItems">
                <el-checkbox v-for="dict in project_doc_funding_items" :key="dict.value" :value="dict.value">{{ dict.label }}</el-checkbox>
              </el-checkbox-group>
            </el-form-item>
          </el-col>
          <el-col :span="12"></el-col>

          <!-- 研究药品/器械详情 -->
          <el-col :span="12">
            <el-form-item
              v-if="form.projectDocInfo.fundingType.includes('0') || form.projectDocInfo.fundingType.includes('1')"
              prop="projectDocInfo.fundingFree"
              label="研究药品/器械详情"
              style="margin-top: 10px"
            >
              <el-form-item>
                <el-radio-group v-model="form.projectDocInfo.fundingFree">
                  <el-radio v-for="dict in project_doc_funding_free" :key="dict.value" :value="dict.value">{{ dict.label }}</el-radio>
                </el-radio-group>
              </el-form-item>
              <!-- 优惠价说明 -->
              <!-- <el-form-item style="margin-left: 15px">
            <el-input v-model="form.projectDocInfo.discountDetails" placeholder="请说明优惠价的具体情况" />
          </el-form-item> -->
            </el-form-item>
          </el-col>
          <el-col :span="12"></el-col>

          <el-col :span="12">
            <el-form-item
              v-if="form.projectDocInfo.fundingType.includes('0') || form.projectDocInfo.fundingType.includes('1')"
              prop="projectDocInfo.discountDetails"
              label="药品/器械说明"
            >
              <span>填写说明:本研究涉及到药品/器械品种及各品种优惠方式(免费赠送、正常购买、优惠购买)，若为优惠购买 需要列明优惠价 </span>
              <el-input v-model="form.projectDocInfo.discountDetails" type="textarea" :rows="3" placeholder="请填写药品/器械说明" />
            </el-form-item>
          </el-col>
          <el-col :span="12"></el-col>

          <el-col :span="12">
            <el-form-item v-if="form.projectDocInfo.fundingType.includes('0') || form.projectDocInfo.fundingType.includes('1')">
              <template #label> 其他资助项目<br />（可文字描述） </template>
              <el-input v-model="form.projectDocInfo.noSelfDeclaration" type="textarea" :rows="3" placeholder="其他资助项目" />
            </el-form-item>
          </el-col>

          <!-- 项目负责人声明 -->
          <el-col :span="24">
            <el-form-item label="项目负责人声明">
              <span
                >本项目是以不损害受试者权益为前提，探索病因、预防、诊断、治疗、预后及康复等的优良、科学临床研究，并且不接受有可能影响受试者安全和公平竞争原则的资助。本项目严格按照我院《研究者发起的临床研究管理办法》的规定进行管理。</span
              >
            </el-form-item>
            <el-row :gutter="20" justify="end">
              <el-col :span="24">
                <el-form-item label="日期" prop="projectDocInfo.resercherSignDate">
                  <el-date-picker v-model="form.projectDocInfo.resercherSignDate" value-format="YYYY-MM-DD" type="date" placeholder="选择日期" />
                </el-form-item>
              </el-col>
            </el-row>
          </el-col>

          <el-col :span="24">
            <!-- 科室意见 -->
            <el-form-item label="科室意见" prop="projectDocInfo.deptOpinion">
              <el-radio-group v-model="form.projectDocInfo.deptOpinion">
                <el-radio v-for="dict in project_doc_agree" :key="dict.value" :value="dict.value">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <!-- CRO -->
            <el-form-item label="CRO" prop="projectDocInfo.cro">
              <el-input v-model="form.projectDocInfo.cro" placeholder="CRO" />
            </el-form-item>
          </el-col>
          <el-col :span="12"></el-col>

          <el-col :span="12">
            <!-- 项目联系人 -->
            <el-form-item label="项目联系人" prop="projectInfo.contact">
              <el-input v-model="form.projectInfo.contact" placeholder="项目联系人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <!-- 联系电话 -->
            <el-form-item label="联系电话" prop="projectInfo.contactPhone">
              <el-input v-model="form.projectInfo.contactPhone" placeholder="联系电话" />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <!-- 备注 -->
            <el-form-item label="备注">
              <el-input
                v-model="form.projectDocInfo.remark"
                type="textarea"
                placeholder="根据临床研究的受试者保护原则，研究中涉及的检测项目是否免费？或有其他常规检查外的费用？如有，请注明在该框中。"
              />
            </el-form-item>
          </el-col>

          <div class="dialog-footer" style="text-align: center; width: 100%; margin: 20px">
            <el-button type="primary" @click="handleSubmit()">提交</el-button>
            <!-- <el-button @click="handleReset()">重置</el-button> -->
            <el-button @click="handleCancel()">取消</el-button>
          </div>
        </el-row>
        <Appendix />
      </el-form>
    </el-card>

    <el-dialog v-model="viewDialog.visible" :title="viewDialog.title" style="width: 1000px">
      <iframe v-if="filePreviewUrl" :src="filePreviewUrl" style="width: 100%; height: 600px; border: none"></iframe>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { docQuery, ProjectData, ProjectInfoVo } from '@/api/project/projectCheck/fileList/types';
import { commit, getDoc, getNofunding } from '@/api/project/projectCheck/fileList/index';
import { ClinicalApplyVo } from '@/api/project/projectCheck/checkFileList/clinical_application/types';
import { listByIds, delOss } from '@/api/system/oss';
import Appendix from './appendix.vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { project_doc_agree } = toRefs<any>(proxy?.useDict('project_doc_agree')); //科室意见
const { doc_initiate_enum } = toRefs<any>(proxy?.useDict('doc_initiate_enum')); //我院发起
const { project_doc_multicenter } = toRefs<any>(proxy?.useDict('project_doc_multicenter')); //多中心
const { project_doc_research_type } = toRefs<any>(proxy?.useDict('project_doc_research_type')); //研究类型
const { project_doc_genetic_resources } = toRefs<any>(proxy?.useDict('project_doc_genetic_resources')); //遗传资源
const { project_doc_funding_type } = toRefs<any>(proxy?.useDict('project_doc_funding_type')); //研究资助类型
const { project_doc_funding_items } = toRefs<any>(proxy?.useDict('project_doc_funding_items')); //研究资助物品类型
const { project_doc_funding_free } = toRefs<any>(proxy?.useDict('project_doc_funding_free')); //研究资助优惠类型
const formRef = ref<ElFormInstance>();
const loading = ref(true);
const disabled = ref(false);
const filePreviewRef = ref();
const fileUrl = ref<string | null>(null);
const activeNames = ref(['1', '2', '3', '4']);
const viewDialog = reactive({
  visible: false,
  title: '文件预览'
});
const queryData = proxy.$route.query as docQuery;
const getDocData = async () => {
  loading.value = true;
  const res = await getDoc(queryData);
  projectData.value = res.data;
  if (projectData.value.projectDocInfo != null) {
    form.value.projectDocInfo = projectData.value.projectDocInfo;
  }
  form.value.projectInfo = projectData.value.projectInfo;
  loading.value = false;
};
// 计算属性，用于分离开始日期和结束日期
function formatDate(date) {
  return date ? date.split(' ')[0] : '';
}
const getDate = (index) =>
  computed({
    get() {
      return formatDate(projectDocInfo.value.expectedTime[index]);
    },
    set(value) {
      projectDocInfo.value.expectedTime[index] = value;
    }
  });
const startDate = getDate(0);
const endDate = getDate(1);

const projectInfo = ref<ProjectInfoVo>({
  name: undefined, //"测试项目"
  researchType: undefined, //研究类型
  dept: undefined, //"科室"
  leaderOrganization: undefined, //"发起单位"
  multiCenter: {
    isInitiateSelf: undefined,
    multiCenter: undefined,
    center0: undefined, 
    center1: undefined, 
    group0: undefined, 
    group1: undefined, 
    group2: undefined 
  },
  contact: undefined, //"项目联系人"
  contactPhone: undefined, //"联系电话"
  researcher: undefined //"研究人员"
});
const projectDocInfo = ref<ClinicalApplyVo>({
  acceptCode: '', //受理号
  acceptDate: '', //受理日期
  expectedTime: [], //试验预期时间
  humanGeneticResources: undefined, //人类遗传资源
  humanGeneticResourcesDetails: undefined, //人类遗传资源
  fundingType: '', //研究资助类型
  fundingSource: '', //资助方
  medicalItems: [], // 记录选中的药品/器械
  fundingFree: '', //
  noFundingOssId: '', //无资助声明
  discountDetails: '', //无资助类型
  noSelfDeclaration: '', //其他资助项目
  deptSignDate: '', //签署日期
  deptOpinion: undefined, //科室意见
  cro: '', //cro
  projectContact: '', //项目联系人
  phone: '', //联系电话
  remark: '' //备注
});
const form = ref({
  projectDocInfo: projectDocInfo,
  projectInfo: projectInfo
});
const rules = computed(() => ({
  'projectInfo.name': [{ required: true, message: '项目名称必填', trigger: 'blur' }],
  'projectInfo.dept': [{ required: true, message: '此项必填', trigger: 'blur' }],
  'projectInfo.leaderOrganization': [{ required: true, message: '发起单位必填', trigger: 'blur' }],
  'projectInfo.researcher': [{ required: true, message: '此项必填', trigger: 'blur' }],
  'projectInfo.isInner': [{ required: true, message: '是否我院发起必填', trigger: 'change' }],
  'projectDocInfo.multiCenter': [{ required: true, message: '多中心必填', trigger: 'change' }],
  'projectDocInfo.expectedTime': [{ required: true, message: '试验预期时间必填', trigger: 'change' }],
  'projectInfo.researchType': [{ required: true, message: '研究类型必填', trigger: 'change' }],
  'projectDocInfo.humanGeneticResources': [{ required: true, message: '人类遗传资源必填', trigger: 'change' }],
  'projectDocInfo.humanGeneticResourcesDetails': [
    { required: form.value.projectDocInfo.humanGeneticResources === '1', message: '请说明涉及内容', trigger: 'blur' }
  ],
  'projectInfo.multiCenter.center0': [
    { required: true, message: '全球必填', trigger: ['blur', 'change'] },
    { validator: validateCenter, trigger: ['blur', 'change'] },
    { pattern: /^(0|[1-9][0-9]*)$/, message: '必须为非负整数', trigger: ['blur', 'change'] }
  ],
  'projectInfo.multiCenter.center1': [
    { required: true, message: '国内必填', trigger: ['blur', 'change'] },
    { pattern: /^(0|[1-9][0-9]*)$/, message: '必须为非负整数', trigger: ['blur', 'change'] }
  ],
  'projectInfo.multiCenter.group0': [
    { required: true, message: '全球必填', trigger: ['blur', 'change'] },
    { pattern: /^(0|[1-9][0-9]*)$/, message: '必须为非负整数', trigger: ['blur', 'change'] }
  ],
  'projectInfo.multiCenter.group1': [
    { required: true, message: '国内必填', trigger: ['blur', 'change'] },
    { validator: validateGroups, trigger: ['blur', 'change'] },
    { pattern: /^(0|[1-9][0-9]*)$/, message: '必须为非负整数', trigger: ['blur', 'change'] }
  ],
  'projectInfo.multiCenter.group2': [
    { required: true, message: '我院必填', trigger: ['blur', 'change'] },
    { pattern: /^(0|[1-9][0-9]*)$/, message: '必须为非负整数', trigger: ['blur', 'change'] }
  ],
  'projectDocInfo.fundingType': [{ required: true, message: '资助类型必填', trigger: 'change' }],
  'projectDocInfo.fundingSource': [{ required: form.value.projectDocInfo.fundingType !== '2', message: '资助方必填', trigger: 'blur' }],
  'projectDocInfo.medicalItems': [{ required: form.value.projectDocInfo.fundingType !== '2', message: '研究药品/器械必填', trigger: 'blur' }],
  'projectDocInfo.fundingFree': [{ required: form.value.projectDocInfo.fundingType !== '2', message: '研究药品/器械详情必填', trigger: 'blur' }],
  'projectDocInfo.discountDetails': [
    { required: form.value.projectDocInfo.fundingFree.includes('2'), message: '药品/器械说明必填', trigger: 'blur' }
  ],
  'projectDocInfo.noFundingOssId': [{ required: form.value.projectDocInfo.fundingType === '2', message: '无资助声明必填', trigger: 'blur' }],
  'projectDocInfo.resercherSignDate': [{ required: true, message: '日期必填', trigger: 'change' }],
  'projectDocInfo.deptOpinion': [{ required: true, message: '科室意见必填', trigger: 'change' }],
  'projectDocInfo.cro': [{ required: true, message: 'CRO必填', trigger: 'blur' }],
  'projectInfo.contact': [{ required: true, message: '项目联系人必填', trigger: 'blur' }],
  'projectInfo.contactPhone': [
    { required: true, message: '联系电话必填', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入有效的联系电话', trigger: ['blur', 'change'] }
  ]
}));
const validateCenter = (rule, value, callback) => {
  if (projectInfo.value.multiCenter.center1 !== null && value !== null && value < projectInfo.value.multiCenter.center1) {
    callback(new Error('全球必须大于或等于国内'));
  } else {
    callback();
  }
};
// 触发国内（center0）的校验
const validateCenters = () => {
  nextTick(() => {
    formRef.value?.validateField('projectInfo.multiCenter.center0');
  });
};
const validateGroups = (rule, value, callback) => {
  if (projectInfo.value.multiCenter.group2 !== null && value !== null && value < projectInfo.value.multiCenter.group2) {
    callback(new Error('国内必须大于等于我院'));
  } else if (projectInfo.value.multiCenter.group0 !== null && value !== null && value > projectInfo.value.multiCenter.group0) {
    callback(new Error('国内必须小于等于全球'));
  } else {
    callback();
  }
};
// 触发国内（group1）的校验
const validateGroup = () => {
  nextTick(() => {
    formRef.value?.validateField('projectInfo.multiCenter.group1');
  });
};
// 禁用开始日期之前的日期
const disabledDate = (time) => {
  return time.getTime() < new Date(startDate.value).getTime();
};

// 当开始日期变化时，更新结束日期选择器的禁用状态
const handleStartDateChange = (value) => {
  if (value) {
    // 如果结束日期在开始日期之前，则重置结束日期
    if (endDate.value && new Date(endDate.value).getTime() < new Date(value).getTime()) {
      endDate.value = '';
    }
  }
};
const projectData = reactive<ProjectData>({
  id: '',
  projectId: '',
  applyId: '',
  type: '', // 或 'TYPE_2' 或 'TYPE_3'，取决于默认情况
  ossId: '',
  data: '',
  version: '',
  versionDate: null,
  editRemark: '',
  reviewRemark: '',
  status: '',
  projectInfo: projectInfo,
  projectDocInfo: projectDocInfo
});

const handleFundingTypeChange = () => {
  if (form.value.projectDocInfo.fundingType.includes('1') || form.value.projectDocInfo.fundingType.includes('0')) {
    form.value.projectDocInfo.fundingSource = '';
    form.value.projectDocInfo.medicalItems = [];
    form.value.projectDocInfo.fundingFree = '';
    form.value.projectDocInfo.discountDetails = '';
    form.value.projectDocInfo.noSelfDeclaration = '';
    form.value.projectDocInfo.noFundingOssId = '';
  }
};

// const handleMedicalItemsChange = () => {
//   if (form.value.projectDocInfo.medicalItems.length === 0) {
//     // 如果没有选择任何药品或器械，清空相关字段
//     form.value.projectDocInfo.fundingFree = [];
//     form.value.projectDocInfo.discountDetails = '';
//   }
// };

async function handleSubmit() {
  loading.value = true;
  try {
    const valid = await formRef.value?.validate();
    if (!valid) {
      proxy?.$modal.msgError('请检查表单信息！');
      return;
    }
    projectData.value.projectDocInfo = form.value.projectDocInfo;
    projectData.value.projectDocInfo.medicalItems;
    const confirmation = await proxy?.$modal.confirm('是否确认提交临床研究受理申请表？');
    if (confirmation) {
      form.value.projectInfo.expectedTime = [`${startDate.value}`, `${endDate.value}`];
      const res = await commit(projectData.value);
      proxy.$tab.closePage(proxy.$route);
      proxy.$router.go(-1);
      proxy?.$modal.msgSuccess('提交成功');
    }
  } catch (error) {
    if (error != 'cancel') {
      proxy?.$modal.msgError('请检查表单信息！');
    }
  } finally {
    loading.value = false;
  }
}

function handleReset() {
  formRef.value.resetFields();
}

// function handleDateChange() {
//   console.log(form);
// }

const Url = ref('');
const filePreviewUrl = ref('');
//生成预览链接
const fetchAndGeneratePreviewUrl = async (id) => {
  const res = await listByIds(id);
  Url.value = res.data[0]?.url || '';
  const fileUrl = import.meta.env.VITE_APP_FILE_ONLINE;
  const base64EncodedUrl = btoa(Url.value);
  filePreviewUrl.value = fileUrl + encodeURIComponent(base64EncodedUrl);
  viewDialog.visible = true;
};

// 点击预览文件
const handlePrview = async () => {
  await fetchAndGeneratePreviewUrl('1862056983447773186');
};

const handleSignFile = async () => {
  const fileId = form.value.projectDocInfo.noFundingOssId;
  await fetchAndGeneratePreviewUrl(fileId);
};
const handleSign = async () => {
  const res = await getNofunding(projectData.value.applyId);
  form.value.projectDocInfo.noFundingOssId = res.data;
};
const deleteSign = async () => {
  // const res = await delOss(projectData.value.applyId)
  // console.log(res);
  form.value.projectDocInfo.noFundingOssId = '';
};
const handleCancel = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
onMounted(() => {
  loading.value = false;
  getDocData();
});
</script>

<style></style>
