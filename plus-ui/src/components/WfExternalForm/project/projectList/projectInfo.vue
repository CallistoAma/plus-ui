<template>
  <div class="p-2">
    <el-card v-loading="loading" style="padding: 20px 50px; flex: 1">
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <div class="dialog-footer" v-show="!isView">
          <el-button type="primary" @click="updateForm()"> 保存 </el-button>
          <el-button @click="cancel">取消编辑</el-button>
        </div>
        <el-button v-if="route?.query?.memberRole === '0' && isView" type="primary" @click="editProject()">编辑</el-button>
        <el-button @click="goBack()">返回</el-button>
      </div>
      <h3 style="text-align: center">项目基本信息</h3>
      <el-collapse v-model="activeNames" @change="handleChange">
        <!-- 项目信息 -->
        <el-collapse-item name="1">
          <template #title>
            <b style="font-size: 18px">项目信息</b>
          </template>
          <el-form
            ref="projectInfoFormRef"
            :model="projectInfo"
            :rules="rules.basicInfoRules"
            label-width="auto"
            :disabled="isView"
            style="padding: 20px 50px"
          >
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="项目名称" prop="name" label-width="21%">
                  <el-input v-model="projectInfo.name" type="textarea" :rows="4" placeholder="请填写项目名称" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="研究类型" prop="researchType" label-width="21%">
                  <!-- 第一组 -->
                  <el-col :span="8">
                    <el-radio-group v-model="group1Selection" @change="handleGroupChange(0)">
                      <el-radio :value="0">干预性研究</el-radio>
                    </el-radio-group>
                  </el-col>
                  <el-col :span="8">
                    <el-radio-group v-model="group1Selection" @change="handleGroupChange(0)">
                      <el-radio :value="1">观察性研究</el-radio>
                    </el-radio-group>
                  </el-col>
                  <el-col :span="8"></el-col>
                  <!-- 第二组 -->
                  <el-col :span="8">
                    <el-radio-group v-model="group2Selection" @change="handleGroupChange(1)">
                      <el-radio :value="2">适应症范围内</el-radio>
                    </el-radio-group>
                  </el-col>
                  <el-col :span="8">
                    <el-radio-group v-model="group2Selection" @change="handleGroupChange(1)">
                      <el-radio :value="3">增加适应症研究</el-radio>
                    </el-radio-group>
                  </el-col>
                  <el-col :span="8">
                    <el-radio-group v-model="group2Selection" @change="handleGroupChange(1)">
                      <el-radio :value="4">其他</el-radio>
                    </el-radio-group>
                  </el-col>
                  <!-- 第三组 -->
                  <el-form-item label="风险等级" />
                  <el-col :span="5">
                    <el-radio-group :disabled="group1Selection === 0" v-model="group3Selection" @change="handleGroupChange(2)">
                      <el-radio :value="5">风险1级</el-radio>
                    </el-radio-group>
                  </el-col>
                  <el-col :span="5">
                    <el-radio-group :disabled="group1Selection === 0" v-model="group3Selection" @change="handleGroupChange(2)">
                      <el-radio :value="6">风险2级</el-radio>
                    </el-radio-group>
                  </el-col>
                  <el-col :span="5">
                    <el-radio-group :disabled="group1Selection === 1" v-model="group3Selection" @change="handleGroupChange(2)">
                      <el-radio :value="7">风险3级</el-radio>
                    </el-radio-group>
                  </el-col>
                  <el-col :span="5">
                    <el-radio-group :disabled="group1Selection === 1" v-model="group3Selection" @change="handleGroupChange(2)">
                      <el-radio :value="8">风险4级</el-radio>
                    </el-radio-group>
                  </el-col>
                </el-form-item>
              </el-col>

              <el-col :span="12">
                <el-form-item label="项目类别" prop="type" label-width="21%">
                  <el-select v-model="projectInfo.type" placeholder="请选择项目类别">
                    <el-option label="临床研究" value="0" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12"></el-col>
              <el-col :span="12">
                <el-form-item label="是否我院发起" prop="multiCenter.isInitiateSelf" label-width="21%">
                  <el-radio-group v-model="projectInfo.multiCenter.isInitiateSelf">
                    <el-radio v-for="dict in doc_initiate_enum" :key="dict.value" :value="Number(dict.value)">{{ dict.label }}</el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="多中心" prop="multiCenter.multiCenter" label-width="21%">
                  <el-radio-group v-model="projectInfo.multiCenter.multiCenter">
                    <el-radio label="全世界" :value="0" />
                    <el-radio label="全国" :value="1" />
                    <el-radio :disabled="projectInfo.multiCenter.isInitiateSelf === 1" label="否" :value="2" />
                  </el-radio-group>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item prop="centers" label="预计中心数" label-width="21%">
                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item prop="multiCenter.center0" label="全球" label-width="25%">
                        <el-input v-model="projectInfo.multiCenter.center0" type="number" placeholder="请输入全球中心数" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item prop="multiCenter.center1" label="国内" label-width="25%">
                        <el-input v-model="projectInfo.multiCenter.center1" @blur="validateCenters" type="number" placeholder="请输入国内中心数" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item prop="groups" label="预计入组数" label-width="21%">
                  <el-row :gutter="20">
                    <el-col :span="8">
                      <el-form-item prop="multiCenter.group0" label="全球" label-width="35%">
                        <el-input v-model="projectInfo.multiCenter.group0" type="number" @blur="validateGroup" placeholder="全球数" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item prop="multiCenter.group1" label="国内" label-width="35%">
                        <el-input v-model="projectInfo.multiCenter.group1" type="number" placeholder="国内数" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item prop="multiCenter.group2" label="我院" label-width="35%">
                        <el-input v-model="projectInfo.multiCenter.group2" type="number" @blur="validateGroup" placeholder="我院数" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="承担科室" prop="dept" label-width="21%">
                  <el-tree-select
                    v-model="projectInfo.dept"
                    :data="treeData"
                    placeholder="请选择承担科室"
                    filterable
                    style="width: 300px"
                    @node-click="handleSelect1"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="科主任" prop="director" label-width="21%">
                  <!-- <el-select v-model="projectInfo.director" placeholder="请选择负责人">
                    <el-option v-for="item in deptUserList" :key="item.userId" :label="item.nickName" :value="item.nickName" />
                  </el-select> -->
                  <el-input v-model="projectInfo.director" placeholder="请填写科主任" />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-collapse-item>

        <!-- 临床研究单位 -->
        <el-collapse-item v-if="!(projectInfo.multiCenter.isInitiateSelf === 0 && projectInfo.multiCenter.multiCenter === 2)" name="2">
          <template #title>
            <b style="font-size: 18px">临床研究单位</b>
          </template>
          <el-form
            ref="cooperationFormRef"
            :model="projectInfo"
            :rules="rules.cooperationRules"
            label-width="180px"
            :disabled="isView"
            style="padding: 20px 50px"
          >
            <el-row :gutter="20" align="middle" class="mb-2">
              <el-col :span="12">
                <el-form-item label="组长/参加" prop="leader" label-width="21%">
                  <el-select v-model="projectInfo.leader" placeholder="请选择组长/参加">
                    <el-option label="组长" value="0" />
                    <el-option label="参加" value="1" />
                    <el-option label="其他" value="2" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item
                  label-width="21%"
                  v-if="projectInfo.leader === '2'"
                  label="其他"
                  prop="otherRemark"
                  :rules="projectInfo.leader === '2' ? [{ required: true, message: '请填写具体内容', trigger: 'blur' }] : []"
                >
                  <el-input v-model="projectInfo.otherRemark" placeholder="请填写具体内容" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="组长单位" prop="cooperation.leaderOrganization" label-width="21%">
                  <el-input v-model="projectInfo.cooperation.leaderOrganization" placeholder="请填写组长单位" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="参加单位" prop="cooperation.organization" label-width="21%">
                  <el-input v-model="projectInfo.cooperation.organization" placeholder="请填写参加单位" />
                </el-form-item>
              </el-col>
              <el-divider border-style="dashed" />
              <el-col :span="12">
                <el-form-item label="组长单位项目负责人" prop="cooperation.leaderMainResearcher" label-width="21%">
                  <el-input v-model="projectInfo.cooperation.leaderMainResearcher" placeholder="请填写组长单位项目负责人" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电话" prop="cooperation.phone" label-width="21%">
                  <el-input v-model="projectInfo.cooperation.phone" placeholder="请填写电话" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="邮箱" prop="cooperation.email" label-width="21%">
                  <el-input v-model="projectInfo.cooperation.email" placeholder="请填写邮箱" />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-collapse-item>

        <!-- 项目来源经历 -->
        <el-collapse-item name="3">
          <template #title>
            <b style="font-size: 18px">项目来源信息</b>
          </template>
          <el-form
            ref="sourceFormRef"
            :model="projectInfo.source"
            :rules="rules.sourceRules"
            label-width="180px"
            :disabled="isView"
            style="padding: 20px 50px"
          >
            <el-row :gutter="20" align="middle" class="mb-2">
              <el-col :span="12">
                <el-form-item label="项目来源" prop="name" label-width="21%">
                  <el-input v-model="projectInfo.source.name" placeholder="请填写项目来源" />
                </el-form-item>
              </el-col>
              <el-divider border-style="dashed" />
              <el-col :span="12">
                <el-form-item label="法人代表" prop="legalPerson" label-width="21%">
                  <el-input v-model="projectInfo.source.legalPerson" placeholder="请填写法人代表" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="电话" prop="telephone" label-width="21%">
                  <el-input v-model="projectInfo.source.telephone" placeholder="请填写电话" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="传真" prop="fax" label-width="21%">
                  <el-input v-model="projectInfo.source.fax" placeholder="请填写传真" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="邮政编码" prop="postcode" label-width="21%">
                  <el-input v-model="projectInfo.source.postcode" placeholder="请填写邮政编码" />
                </el-form-item>
              </el-col>
              <el-divider border-style="dashed" />
              <el-col :span="12">
                <el-form-item label="联系人" prop="contact" label-width="21%">
                  <el-input v-model="projectInfo.source.contact" placeholder="请填写联系人" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="联系人手机" prop="contactTelephone" label-width="21%">
                  <el-input v-model="projectInfo.source.contactTelephone" placeholder="请填写联系人手机" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="联系人电话" prop="contactPhone" label-width="21%">
                  <el-input v-model="projectInfo.source.contactPhone" placeholder="请填写联系人电话" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="联系人传真" prop="contactFax" label-width="21%">
                  <el-input v-model="projectInfo.source.contactFax" placeholder="请填写联系人传真" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="联系人邮箱" prop="contactEmail" label-width="21%">
                  <el-input v-model="projectInfo.source.contactEmail" placeholder="请填写联系人邮箱" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="联系人地址" prop="contactAddress" label-width="21%">
                  <el-input v-model="projectInfo.source.contactAddress" placeholder="请填写地址" />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-collapse-item>
      </el-collapse>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ElForm } from 'element-plus';
import { nextTick, reactive, ref, ComponentInternalInstance, onMounted } from 'vue';
import { getUserProfile, getUser, listUserByDeptId } from '@/api/system/user';
import { listDept, getDept } from '@/api/system/dept';
import { UserVO } from '@/api/system/user/types';
import { getProjectData, updateProjectData, getInfo } from '@/api/project/projectList/index';
import { ProjectInfoVo } from '@/api/project/projectList/types';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const router = useRouter();
const route = useRoute();
const loading = ref(false);
const disabled = ref(false);
const isView = ref(true); //默认是查看详情 此时表单禁用
const options = ref([]); // 存储接口返回的选项数据
const deptUserList = ref<UserVO[]>([]);
const UserProFile = ref({});
const projectInfoFormRef = ref<ElFormInstance>();
const sourceFormRef = ref<ElFormInstance>();
const cooperationFormRef = ref<ElFormInstance>();
const routeParams = ref({ projectId: 0 });
const memberRole = route.query.memberRole;
const { doc_initiate_enum } = toRefs<any>(proxy?.useDict('doc_initiate_enum')); //我院发起
const projectInfo = reactive<ProjectInfoVo>({
  id: '',
  name: '',
  type: '',
  leader: '',
  multiCenter: {
    isInitiateSelf: undefined,
    multiCenter: undefined,
    center0: undefined, //预计中心数
    center1: undefined, //预计中心数
    group0: undefined, //预计中心数
    group1: undefined, //预计中心数
    group2: undefined //预计中心数
  },
  otherRemark: '',
  source: [
    {
      name: '',
      legalPerson: '',
      telephone: '',
      fax: '',
      postcode: '',
      contact: '',
      contactTelephone: '',
      contactPhone: '',
      contactFax: '',
      contactEmail: '',
      contactAddress: ''
    }
  ],
  dept: '',
  director: '',
  cooperation: [
    {
      organization: '',
      leaderOrganization: '',
      leaderMainResearcher: '',
      phone: '',
      email: '',
      leaderContact: '',
      contactPhone: '',
      contactEmail: ''
    }
  ],
  researchType: []
});
// 用于每组单选的临时绑定变量
const group1Selection = ref(null);
const group2Selection = ref(null);
const group3Selection = ref(null);

const queryParams = ref<Record<string, any>>({
  pageNum: 1,
  pageSize: 10,
  userName: '',
  nickName: '',
  taskId: ''
});
const rules = computed(() => ({
  basicInfoRules: {
    name: [{ required: true, message: '项目名称必填', trigger: 'blur' }],
    type: [{ required: true, message: '项目类别必填', trigger: 'change' }],
    researchType: [
      {
        validator: (rule, value, callback) => {
          if (group1Selection.value !== null && group2Selection.value !== null && group3Selection.value !== '') {
            callback();
          } else {
            callback(new Error('研究类型、风险等级必填'));
          }
        },
        trigger: ['blur', 'change']
      }
    ],
    'multiCenter.isInitiateSelf': [{ required: true, message: '是否我院发起必填', trigger: ['blur', 'change'] }],
    'multiCenter.multiCenter': [{ required: true, message: '多中心必填', trigger: ['blur', 'change'] }],
    'multiCenter.center0': [
      { required: true, message: '全球必填', trigger: ['blur', 'change'] },
      { validator: validateCenter, trigger: ['blur', 'change'] },
      { pattern: /^(0|[1-9][0-9]*)$/, message: '必须为非负整数', trigger: ['blur', 'change'] }
    ],
    'multiCenter.center1': [
      { required: true, message: '国内必填', trigger: ['blur', 'change'] },
      { pattern: /^(0|[1-9][0-9]*)$/, message: '必须为非负整数', trigger: ['blur', 'change'] }
    ],
    'multiCenter.group0': [
      { required: true, message: '全球必填', trigger: ['blur', 'change'] },
      { pattern: /^(0|[1-9][0-9]*)$/, message: '必须为非负整数', trigger: ['blur', 'change'] }
    ],
    'multiCenter.group1': [
      { required: true, message: '国内必填', trigger: ['blur', 'change'] },
      { validator: validateGroups, trigger: ['blur', 'change'] },
      { pattern: /^(0|[1-9][0-9]*)$/, message: '必须为非负整数', trigger: ['blur', 'change'] }
    ],
    'multiCenter.group2': [
      { required: true, message: '我院必填', trigger: ['blur', 'change'] },
      { pattern: /^(0|[1-9][0-9]*)$/, message: '必须为非负整数', trigger: ['blur', 'change'] }
    ]
  },
  sourceRules: {
    telephone: [{ pattern: /^[0-9\-]{7,15}$/, message: '请输入有效的电话', trigger: ['blur', 'change'] }],
    fax: [{ pattern: /^[0-9\-]{7,15}$/, message: '请输入有效的传真', trigger: ['blur', 'change'] }],
    postcode: [{ pattern: /^[0-9]{6}$/, message: '请输入有效的邮政编码', trigger: ['blur', 'change'] }],
    contactTelephone: [{ pattern: /^1[3-9]\d{9}$/, message: '请输入有效的联系人手机', trigger: ['blur', 'change'] }],
    contactPhone: [{ pattern: /^[0-9\-]{7,15}$/, message: '请输入有效的联系人电话', trigger: ['blur', 'change'] }],
    contactFax: [{ pattern: /^[0-9\-]{7,15}$/, message: '请输入有效的联系人传真', trigger: ['blur', 'change'] }],
    contactEmail: [{ type: 'email', message: '请输入有效的联系人邮箱地址', trigger: ['blur', 'change'] }]
  },
  cooperationRules: {
    leader: [{ required: true, message: '组长/参加必填', trigger: ['blur', 'change'] }],
    'cooperation.leaderOrganization': [{ required: true, message: '组长单位必填', trigger: 'blur' }],
    'cooperation.leaderMainResearcher': [{ required: true, message: '组长单位项目负责人必填', trigger: 'blur' }],
    'cooperation.phone': [
      { required: true, message: '联系电话必填', trigger: 'blur' },
      { pattern: /^[0-9\-]{7,15}$/, message: '请输入有效的电话', trigger: ['blur', 'change'] }
    ],
    'cooperation.email': [
      { required: true, message: '邮箱必填', trigger: 'blur' },
      { type: 'email', message: '请输入有效的联系人邮箱', trigger: ['blur', 'change'] }
    ]
  }
}));
const validateCenter = (rule, value, callback) => {
  if (projectInfo.multiCenter.center1 !== null && value !== null && value < projectInfo.multiCenter.center1) {
    callback(new Error('全球必须大于或等于国内'));
  } else {
    callback();
  }
};
// 触发国内（center0）的校验
const validateCenters = () => {
  nextTick(() => {
    projectInfoFormRef.value?.validateField('multiCenter.center0');
  });
};
const validateGroups = (rule, value, callback) => {
  if (projectInfo.multiCenter.group2 !== null && value !== null && value < projectInfo.multiCenter.group2) {
    callback(new Error('国内必须大于等于我院'));
  } else if (projectInfo.multiCenter.group0 !== null && value !== null && value > projectInfo.multiCenter.group0) {
    callback(new Error('国内必须小于等于全球'));
  } else {
    callback();
  }
};
// 触发国内（group1）的校验
const validateGroup = () => {
  nextTick(() => {
    projectInfoFormRef.value?.validateField('multiCenter.group1');
  });
};
const activeNames = ref(['1', '2', '3']);
const handleChange = (val: string[]) => {
  // 处理折叠面板的状态变化
};
// 处理每组选择变化的函数
function handleGroupChange() {
  const selections = [group1Selection.value, group2Selection.value, group3Selection.value];
  projectInfo.researchType = selections.filter((value) => value !== null);
}
// 查询用户信息
const getUserRoleKey = async () => {
  UserProFile.value = await getUserProfile();
};
//获取项目信息
const getProjectDataList = async () => {
  loading.value = true;
  const res = await getProjectData(routeParams.value.id);
  const curprojectInfo: ProjectInfoVo = res.data;
  curprojectInfo.type = String(curprojectInfo.type); // 确保类型是字符串
  nextTick(async () => {
    // 直接将 curprojectInfo 的数据复制到 projectInfo 中
    Object.assign(projectInfo, curprojectInfo);

    // 检查并处理 researchType
    if (Array.isArray(curprojectInfo.researchType)) {
      projectInfo.researchType = curprojectInfo.researchType.map(String); // 转换为字符串数组
    } else {
      projectInfo.researchType = [String(curprojectInfo.researchType)]; // 确保是数组形式
    }
    setSelections(projectInfo.researchType);
  });
  loading.value = false;
};
const setSelections = (typeList) => {
  typeList.forEach((value) => {
    value = Number(value);
    if (value >= 0 && value <= 1) {
      group1Selection.value = value;
    } else if (value >= 2 && value <= 4) {
      group2Selection.value = value;
    } else if (value >= 5 && value <= 7) {
      group3Selection.value = value;
    }
  });
};
// 监听 leader 值的变化
watch(
  () => projectInfo.leader,
  (newVal) => {
    const user = UserProFile.value.data?.user;
    if (newVal === '0') {
      if (user) {
        projectInfo.cooperation.organization = '';
        projectInfo.cooperation.leaderOrganization = user.tenantName;
        projectInfo.cooperation.leaderMainResearcher = user.nickName;
        projectInfo.cooperation.phone = user.phonenumber;
        projectInfo.cooperation.email = user.email;
      }
    } else if (newVal === '1') {
      if (user) {
        projectInfo.cooperation.leaderOrganization = '';
        projectInfo.cooperation.organization = user.tenantName;
        projectInfo.cooperation.leaderMainResearcher = '';
        projectInfo.cooperation.phone = '';
        projectInfo.cooperation.email = '';
      }
    }
  }
);
watch(
  () => group1Selection.value,
  (newVal) => {
    if (newVal) {
      group3Selection.value = '';
    }
  }
);
watch(
  () => projectInfo.isInner,
  (newVal) => {
    if (newVal) {
      projectInfo.multiCenter = '';
    }
  }
);

const treeData = ref([]); // 树形结构数据
// 将扁平数据转换为树结构的函数
const buildTree = (data: any[], parentId = 0) => {
  return data
    .filter((item) => item.parentId === parentId)
    .map((item) => ({
      value: item.deptName,
      label: item.deptName,
      director: item.leader, //获取科主任的userId
      children: buildTree(data, item.deptId)
    }));
};

// 获取数据并处理成树形结构
const fetchOptions = async () => {
  try {
    const res = await listDept(queryParams.value);
    options.value = res.data;
    treeData.value = buildTree(options.value); // 转换为树结构
  } catch (error) {
    console.error('获取数据失败：', error);
  }
};
// 选中选项后的回调
const handleSelect1 = async (item) => {
  projectInfo.dept = item.label;
  if (item.director) {
    //  const res = await getDept(item.director)
    //  projectInfo.director = res.data.leaderName
    /** 查询当前部门的所有用户 */
    // const leaderList = await listUserByDeptId(item.director);
    // deptUserList.value = leaderList.data;
    /**根据userId查询科主任 */
    const leader = await getUser(item.director);
    projectInfo.director = leader.data.user.nickName;
  } else {
    projectInfo.director = '';
    // projectInfo.director= item.director || '';
  }
};
// 修改项目信息
// const editProject = () => {
//   isView.value = false;
// };
const editProject = () => {
  if (route?.query?.memberRole === '0') {
    isView.value = false;
  } else {
    proxy?.$modal.msgWarning('当前用户非主要研究者无操作权限');
  }
};
const updateForm = async () => {
  loading.value = true;
  try {
    const validatePromises = [];

    if (projectInfoFormRef && projectInfoFormRef.value) {
      validatePromises.push(projectInfoFormRef.value.validate().catch(() => false));
    }
    if (sourceFormRef && sourceFormRef.value) {
      validatePromises.push(sourceFormRef.value.validate().catch(() => false));
    }
    if (cooperationFormRef && cooperationFormRef.value) {
      validatePromises.push(cooperationFormRef.value.validate().catch(() => false));
    }
    const results = await Promise.all(validatePromises);
    const isValid = results.every((result) => result === true);
    if (!isValid) {
      proxy?.$modal.msgError('请检查表单信息！');
      return;
    }
    updateProjectData(projectInfo)
      .then((res) => {
        if (res.code === 200) {
          ElMessage.success('项目更新成功');
          isView.value = true;
          getProjectDataList();
        } else {
          ElMessage.error('项目更新失败，请重试');
        }
      })
      .catch((err) => {
        ElMessage.error('项目更新失败，请联系管理员');
      });
  } catch (error) {
    proxy?.$modal.msgError('提交失败，请联系管理员！');
  } finally {
    loading.value = false;
  }
};

const reset = () => {
  projectInfo.value.id = '';
  projectInfoFormRef.value?.resetFields();
};
//取消
const cancel = () => {
  isView.value = true;
};
//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};

onMounted(() => {
  routeParams.value = proxy.$route.query;
  getProjectDataList();
  projectInfo.researchType;
  route.query.memberRole;
  fetchOptions();
  getUserRoleKey();
});
</script>
