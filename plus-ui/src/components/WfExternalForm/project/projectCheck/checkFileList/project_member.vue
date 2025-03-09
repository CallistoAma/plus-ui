<template>
  <div class="p-2">
    <el-card style="margin: 10px 10px; padding: 20px 50px; flex: 1" v-loading="loading">
      <h3 style="text-align: center">项目组成员表</h3>
      <el-collapse v-model="activeNames" @change="handleChange">
        <!-- 基本信息 -->
        <el-collapse-item name="1">
          <template #title>
            <b style="font-size: 18px">基本信息</b>
          </template>
          <el-form ref="basicInfoFormRef" :model="basicInfo.projectInfo" :rules="rules.basicInfoRules" label-width="auto" :disabled="disabled">
            <el-row :gutter="20">
              <!-- 项目名称 -->
              <el-col :span="12">
                <el-form-item label="项目名称" prop="name">
                  <el-input v-model="basicInfo.projectInfo.name" type="textarea" :rows="4" placeholder="请填写项目名称" />
                </el-form-item>
              </el-col>
              <!-- 研究类型 -->
              <el-col :span="12">
                <el-form-item label="研究种类" prop="researchType">
                  <div>
                    <el-checkbox-group v-model="basicInfo.projectInfo.researchType">
                      <div>
                        <el-row :gutter="48">
                          <el-col :span="8">
                            <el-checkbox value="0" name="researchType">干预性研究</el-checkbox>
                          </el-col>
                          <el-col :span="8">
                            <el-checkbox value="1" name="researchType">观察性研究</el-checkbox>
                          </el-col>
                        </el-row>
                      </div>
                      <div>
                        <el-row :gutter="48">
                          <el-col :span="8">
                            <el-checkbox value="2" name="researchType">适应症范围内</el-checkbox>
                          </el-col>
                          <el-col :span="8">
                            <el-checkbox value="3" name="researchType">增加适应症研究</el-checkbox>
                          </el-col>
                          <el-col :span="8">
                            <el-checkbox value="4" name="researchType">其他</el-checkbox>
                          </el-col>
                        </el-row>
                      </div>
                      <div>
                        <el-form-item label-width="16%">
                          <template #label>风险分级：</template>
                          <el-row :gutter="48">
                            <el-col :span="6">
                              <el-checkbox value="5" name="researchType">风险1级</el-checkbox>
                            </el-col>
                            <el-col :span="6">
                              <el-checkbox value="6" name="researchType">风险2级</el-checkbox>
                            </el-col>
                            <el-col :span="6">
                              <el-checkbox value="7" name="researchType">风险3级</el-checkbox>
                            </el-col>
                            <el-col :span="6">
                              <el-checkbox value="8" name="researchType">风险4级</el-checkbox>
                            </el-col>
                          </el-row>
                        </el-form-item>
                      </div>
                    </el-checkbox-group>
                  </div>
                </el-form-item>
              </el-col>
            </el-row>

            <!-- 科室和本院研究者 -->
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="本院主要研究者" prop="researcher">
                  <el-input v-model="basicInfo.projectInfo.researcher" placeholder="请填写本院主要研究者" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="科室" prop="dept">
                  <el-input v-model="basicInfo.projectInfo.dept" placeholder="请填写科室" />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-collapse-item>

        <!-- 研究组成员 -->
        <el-collapse-item name="2">
          <template #title>
            <b style="font-size: 18px">研究组成员</b>
          </template>
          <el-form ref="membersForm" :model="basicInfo.projectDocInfo.projectMemberList" :rules="rules" label-width="auto" :disabled="disabled">
            <el-row :gutter="20" v-for="(members, index) in basicInfo.projectDocInfo.projectMemberList" :key="index" align="middle" class="mb-2">
              <el-col :span="6">
                <el-form-item label="姓名" :prop="`[${index}].name`">
                  <!--                  <el-input v-model="members.name" placeholder="请填写姓名" />-->
                  <el-autocomplete v-model="members.name" :fetch-suggestions="querySearchAsync" placeholder="请填写姓名" @select="handleSelect" />
                </el-form-item>
              </el-col>
              <el-col :span="4">
                <el-form-item label="是否获得GCP证书" :prop="`[${index}].isGcp`">
                  <el-select v-model="members.isGcp" placeholder="请选择" style="width: 200px">
                    <!--                    <el-option label="是" :value="true"></el-option>-->
                    <!--                    <el-option label="否" :value="false"></el-option>-->
                    <el-option v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="dict.value" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item label="所在单位及科室" :prop="`[${index}].dept`">
                  <el-input v-model="members.dept" type="textarea" :rows="2" placeholder="请填写所在单位及科室" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="项目分工" :prop="`[${index}].assignment`">
                  <el-input v-model="members.assignment" type="textarea" :rows="2" placeholder="请填写项目分工" />
                </el-form-item>
              </el-col>
              <el-divider border-style="dashed" />
            </el-row>
          </el-form>
          <div style="margin-top: 20px; color: red">
            <p>如项目成员有遗漏，请确保成员已接受项目邀请。</p>
            <p>注：研究团队中医护人员、可能接触受试者的相关人员均需接受GCP培训，并获得证书。</p>
          </div>
        </el-collapse-item>
      </el-collapse>
      <div class="dialog-footer" style="text-align: center; width: 100%; margin: 20px">
        <el-button :loading="buttonLoading" type="primary" @click="handleSubmit" style="width: 100px"> 提交 </el-button>
        <el-button @click="handleCancel()" style="width: 100px"> 取消 </el-button>
      </div>
    </el-card>
  </div>
</template>
<script setup lang="ts">
import { getInfo } from '@/api/project/projectList';
import { docQuery, ProjectData, ProjectInfoVo } from '@/api/project/projectCheck/fileList/types';
import { commit, getDoc } from '@/api/project/projectCheck/fileList';
import { MemberVo, ProjectMemberList } from '@/api/project/projectCheck/checkFileList/project_member/types';

const buttonLoading = ref(false);
const loading = ref(true);
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { member_yes_no } = toRefs<any>(proxy?.useDict('member_yes_no')); //研究资助优惠类型
const basicInfoFormRef = ref<ElFormInstance>();
const membersForm = ref<ElFormInstance>();
const disabled = ref(true);
const activeNames = ref(['1', '2', '3', '4']);
const queryData = proxy.$route.query as docQuery;
const getDocData = async () => {
  loading.value = true;
  const res = await getDoc(queryData);
  projectData.value = res.data;
  if (projectData.value.projectDocInfo != null) {
    basicInfo.value.projectDocInfo = projectData.value.projectDocInfo;
  }
  basicInfo.value.projectInfo = projectData.value.projectInfo;
  console.log(res);
  loading.value = false;
};
const handleChange = (val: string[]) => {
  // 处理折叠面板的状态变化
};

const projectInfo = ref<ProjectInfoVo>({
  name: '', //"测试项目"
  researchType: [], //研究类型
  dept: '', //"科室"
  researcher: '' //"研究人员"
});
const projectDocInfo = ref<ProjectMemberList>({
  projectMemberList: [
    {
      userId: undefined, //用户id
      name: '', //姓名
      dept: '', //科室
      isGcp: '', //是否获得GCP证书
      assignment: '' //项目分工
    }
  ]
});
const basicInfo = ref({
  projectDocInfo: projectDocInfo,
  projectInfo: projectInfo
});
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

const queryParams = ref<Record<string, any>>({
  pageNum: 1,
  pageSize: 10,
  userName: '',
  nickName: '',
  taskId: ''
});
const rules = computed(() => {
  const membersRules = {};
  basicInfo.value.projectDocInfo.projectMemberList.forEach((members, index) => {
    membersRules[`[${index}].name`] = [{ required: true, message: '姓名必填', trigger: 'blur' }];
    membersRules[`[${index}].dept`] = [{ required: true, message: '所在单位及科室必填', trigger: 'blur' }];
    membersRules[`[${index}].isGcp`] = [{ required: true, message: '请选择是否获得GCP证书', trigger: 'change' }];
  });
  return {
    basicInfoRules: {
      name: [{ required: true, message: '项目名称必填', trigger: 'blur' }],
      researcher: [{ required: true, message: '本院主要研究者必填', trigger: 'blur' }],
      dept: [{ required: true, message: '科室必填', trigger: 'blur' }],
      // researchType: [
      //   { type: 'array', required: true, min: 1, message: '至少选择一种研究类型', trigger: 'change' } // 修改此处
      // ]
      researchType: [{ required: true, message: '研究类型必填', trigger: 'change' }]
    },
    ...membersRules
  };
});

async function handleSubmit() {
  buttonLoading.value = true;
  try {
    const validatePromises = [basicInfoFormRef.value?.validate().catch(() => false), membersForm.value?.validate().catch(() => false)];
    const results = await Promise.all(validatePromises);
    const isValid = results.every((result) => result === true);
    if (!isValid) {
      proxy?.$modal.msgError('请检查表单信息！');
      return;
    }
    projectData.value.projectDocInfo = basicInfo.value.projectDocInfo;
    await proxy?.$modal.confirm('是否确认提交项目组成员表？');
    const res = await commit(projectData.value);
    proxy.$tab.closePage(proxy.$route);
    proxy.$router.go(-1);
    proxy?.$modal.msgSuccess('提交成功');
  } finally {
    buttonLoading.value = false;
  }
}

const handleCancel = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};

/**
 * 异步查询函数，用于搜索并返回 nickName 列表
 */
const querySearchAsync = async (queryString, callback) => {
  const suggestions = ref([]);

  if (!queryString) {
    callback([]); // 如果没有输入内容，返回空数组
    return;
  }

  try {
    const res = await getInfo(queryParams.value, queryString);
    console.log(res.rows);

    const users = res?.rows || [];

    // 构建建议列表
    suggestions.value = users
      .filter((user) => user?.nickName) // 过滤掉没有昵称的用户
      .map((user) => ({
        value: user.nickName,
        label: user.nickName,
        ...user
      }));

    callback(suggestions.value);
  } catch (error) {
    console.error('Error fetching user info:', error);
    callback([]); // 如果查询出错，也返回空数组
  }
};

// 选中选项后的回调
const handleSelect = (item) => {
  // 通过成员名更新项目成员信息
  const member = projectDocInfo?.projectMemberList?.find((m) => m.name === item.value);
  if (member) {
    Object.assign(member, {
      userId: item.userId,
      dept: item.deptName || '',
      isGcp: item.isGcp || ''
    });
  }
};

onMounted(() => {
  loading.value = false;
  getDocData();
});
</script>
<style scoped lang="scss">
.mb-2 {
  margin-bottom: 20px;
}
</style>