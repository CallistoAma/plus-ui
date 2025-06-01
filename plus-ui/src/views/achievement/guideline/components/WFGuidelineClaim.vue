<template>
  <div class="p-2" style="display: flex; flex-direction: column; min-height: 90vh">
    <el-card shadow="never">
      <div style="display: flex; justify-content: space-between">
        <div>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="info" @click="submitForm('draft')">暂存 </el-button>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="primary" @click="submitForm('submit')">提 交 </el-button>
          <el-button v-if="approvalButtonShow" :loading="buttonLoading" type="primary" @click="approvalVerifyOpen"> 审批 </el-button>
          <el-button
            v-if="
              guidelineForm &&
              guidelineForm.id &&
              guidelineForm.claimState &&
              guidelineForm.claimState !== ClaimStateEnum.DRAFT &&
              guidelineForm.claimState !== ClaimStateEnum.ADMIN
            "
            type="primary"
            @click="handleApprovalRecord"
            >流程进度
          </el-button>
        </div>
        <div>
          <el-button style="float: right" @click="goBack()">返回</el-button>
        </div>
      </div>
    </el-card>
    <el-card v-if="routeParams.type !== 'add'" shadow="never">
      <b style="font-size: 18px">关联信息</b>
      <el-form :model="achUserForm" label-width="110px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="所属个人:">
              <el-input v-model="achUserForm.userNames" readonly>
                <el-tag v-for="(userName, index) in achUserForm.userNames" :key="index" type="success" size="small" style="margin: 2px">
                  {{ userName }}
                </el-tag>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属部门:">
              <el-input v-model="achUserForm.deptNames" readonly>
                <el-tag v-for="(deptName, index) in achUserForm.deptNames" :key="index" type="warning" size="small" style="margin: 2px">
                  {{ deptName }}
                </el-tag>
              </el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-card>
    <el-card shadow="never">
      <b style="font-size: 18px">指南信息</b>
      <el-form
        ref="guidelineFormRef"
        :model="guidelineForm"
        align-center
        label-width="auto"
        style="padding: 20px"
        :disabled="routeParams.type === 'view'"
        :rules="rules"
      >
        <el-row>
          <el-col :span="12">
            <el-form-item label="类型" prop="type">
              <el-select
                v-model="guidelineForm.type"
                placeholder="请选择类型"
                clearable
                :style="{ color: isFieldChanged('TYPE') ? 'red' : 'inherit' }"
              >
                <el-option label="指南" value="指南" />
                <el-option label="共识" value="共识" />
                <el-option label="建议" value="建议" />
                <el-option label="规范" value="规范" />
                <el-option label="其他" value="其他" />
              </el-select>
              <span v-if="isFieldChanged('TYPE')" style="color: red; font-size: 14px"> 修改前: {{ getOldValue('TYPE') }} </span>
            </el-form-item>
          </el-col>
          <!-- 指南名称 -->
          <el-col :span="12">
            <el-form-item label="名称" prop="name">
              <el-input v-model="guidelineForm.name" placeholder="名称" :style="{ color: isFieldChanged('NAME') ? 'red' : 'inherit' }" />
              <span v-if="isFieldChanged('NAME')" style="color: red; font-size: 14px"> 修改前: {{ getOldValue('NAME') }} </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 期刊 -->
          <el-col :span="12">
            <el-form-item label="期刊" prop="periodical">
              <el-input v-model="guidelineForm.periodical" placeholder="期刊" :style="{ color: isFieldChanged('PERIODICAL') ? 'red' : 'inherit' }" />
              <span v-if="isFieldChanged('PERIODICAL')" style="color: red; font-size: 14px"> 修改前: {{ getOldValue('PERIODICAL') }} </span>
            </el-form-item>
          </el-col>
          <!-- 发表年份 -->
          <el-col :span="12">
            <el-form-item label="发表年份" prop="year">
              <el-date-picker
                v-model="guidelineForm.year"
                type="year"
                value-format="YYYY"
                laceholder="发表年份"
                :style="{ color: isFieldChanged('YEAR') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('YEAR')" style="color: red; font-size: 14px"> 修改前: {{ getOldValue('YEAR') }} </span>
            </el-form-item>
          </el-col>

          <!-- 署名作者 -->
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="署名作者" prop="namedAuthor">-->
          <!--              <el-input-->
          <!--                v-model="guidelineForm.namedAuthor"-->
          <!--                placeholder="署名作者"-->
          <!--                :style="{ color: isFieldChanged('NAMED_AUTHOR') ? 'red' : 'inherit' }"-->
          <!--              />-->
          <!--              <span v-if="isFieldChanged('NAMED_AUTHOR')" style="color: red; font-size: 14px;">-->
          <!--        修改前: {{ getOldValue('NAMED_AUTHOR') }}-->
          <!--      </span>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="机构" prop="organization">
              <el-input
                v-model="guidelineForm.organization"
                placeholder="机构"
                :style="{ color: isFieldChanged('ORGANIZATION') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('ORGANIZATION')" style="color: red; font-size: 14px"> 修改前: {{ getOldValue('ORGANIZATION') }} </span>
            </el-form-item>
          </el-col>

          <!-- 作者 -->
          <el-col :span="12">
            <el-form-item label="作者" prop="author">
              <el-input
                v-model="guidelineForm.author"
                placeholder="作者"
                :style="{ color: isFieldChanged('AUTHOR') ? 'red' : 'inherit' }"
                :value="authorNames"
                disabled
              />
              <span v-if="isFieldChanged('AUTHOR')" style="color: red; font-size: 14px"> 修改前: {{ getOldValue('AUTHOR') }} </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="12">
                  <el-form-item :label="'排序: ' + (index + 1) + '  姓名'">
                    <el-input v-model="author.name" placeholder="姓名" />
                  </el-form-item>
                </el-col>

                <el-col :span="12">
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
              </el-row>

              <el-row>
                <el-col :span="8">
                  <el-form-item label="作者类别">
                    <el-select v-model="author.authorCategory" placeholder="选择类别" clearable multiple>
                      <el-option label="通讯作者" value="通讯作者" />
                      <el-option label="主要撰稿人" value="主要撰稿人" />
                      <el-option label="执笔" value="执笔" />
                      <el-option label="主要起草人" value="主要起草人" />
                      <el-option label="牵头" value="牵头" />
                      <el-option label="参与" value="参与" />
                      <el-option label="其他" value="其他" />
                    </el-select>
                  </el-form-item>
                </el-col>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <el-button type="danger" icon="Delete" @click="removeAuthor(index)" />
                <el-button type="primary" icon="Plus" @click="addAuthor"></el-button>

                <!--                <el-col :span="4">-->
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
          <!-- 学组 -->
          <el-col :span="12">
            <el-form-item label="学组" prop="researchGroup">
              <el-input
                v-model="guidelineForm.researchGroup"
                placeholder="学组"
                :style="{ color: isFieldChanged('RESEARCH_GROUP') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('RESEARCH_GROUP')" style="color: red; font-size: 14px"> 修改前: {{ getOldValue('RESEARCH_GROUP') }} </span>
            </el-form-item>
          </el-col>
          <!--          &lt;!&ndash; 作者类型 &ndash;&gt;-->
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="作者类型" prop="authorType">-->
          <!--              <el-input-->
          <!--                v-model="guidelineForm.authorType"-->
          <!--                placeholder="作者类型"-->
          <!--                :style="{ color: isFieldChanged('AUTHOR_TYPE') ? 'red' : 'inherit' }"-->
          <!--              />-->
          <!--              <span v-if="isFieldChanged('AUTHOR_TYPE')" style="color: red; font-size: 14px;">-->
          <!--        修改前: {{ getOldValue('AUTHOR_TYPE') }}-->
          <!--      </span>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->

          <!-- 机构 -->
        </el-row>

        <el-row>
          <!-- 一级学会 -->
          <el-col :span="12">
            <el-form-item label="一级学会" prop="primarySocietyr">
              <el-input
                v-model="guidelineForm.primarySocietyr"
                placeholder="一级学会"
                :style="{ color: isFieldChanged('PRIMARY_SOCIETYR') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PRIMARY_SOCIETYR')" style="color: red; font-size: 14px">
                修改前: {{ getOldValue('PRIMARY_SOCIETYR') }}
              </span>
            </el-form-item>
          </el-col>

          <!-- 二级学会 -->
          <el-col :span="12">
            <el-form-item label="二级学会" prop="secondarySociety">
              <el-input
                v-model="guidelineForm.secondarySociety"
                placeholder="二级学会"
                :style="{ color: isFieldChanged('SECONDARY_SOCIETY') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('SECONDARY_SOCIETY')" style="color: red; font-size: 14px">
                修改前: {{ getOldValue('SECONDARY_SOCIETY') }}
              </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 网址 -->
          <el-col :span="12">
            <el-form-item label="网址" prop="url">
              <el-input v-model="guidelineForm.url" placeholder="网址" :style="{ color: isFieldChanged('URL') ? 'red' : 'inherit' }" />
              <span v-if="isFieldChanged('URL')" style="color: red; font-size: 14px"> 修改前: {{ getOldValue('URL') }} </span>
            </el-form-item>
          </el-col>

          <!-- 被替代指南名称 -->
          <el-col :span="12">
            <el-form-item label="被替代指南名称" prop="replacedName">
              <el-input
                v-model="guidelineForm.replacedName"
                placeholder="被替代指南名称"
                :style="{ color: isFieldChanged('REPLACED_NAME') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('REPLACED_NAME')" style="color: red; font-size: 14px"> 修改前: {{ getOldValue('REPLACED_NAME') }} </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 被替代年份 -->
          <el-col :span="12">
            <el-form-item label="被替代年份" prop="replacedYear">
              <el-date-picker
                v-model="guidelineForm.replacedYear"
                type="year"
                value-format="YYYY"
                laceholder="被替代年份"
                :style="{ color: isFieldChanged('REPLACED_YEAR') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('REPLACED_YEAR')" style="color: red; font-size: 14px"> 修改前: {{ getOldValue('REPLACED_YEAR') }} </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="guidelineForm.file" />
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
<script setup lang="ts" name="StandardClaimComponent">
import { ElButton, ElCol, ElDatePicker, ElForm, ElFormItem, ElInput, ElRow } from 'element-plus';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import { ComponentInternalInstance, nextTick, ref } from 'vue';
import { startWorkFlow } from '@/api/workflow/task';
import { getUserProfile } from '@/api/system/user';
import { AxiosResponse } from 'axios';
import { GuidelineVO } from '@/api/achievement/guideline/types';
import { addGuidelineData, getGuidelineDetail, updateGuidelineData } from '@/api/achievement/guideline';
import { getAchHistoryLastByAchId, getAchUser } from '@/api/achievement';
import { AchievementTypeEnum, ClaimStateEnum, TableNameEnum } from '@/api/achievement/type';
import useUserStore from '@/store/modules/user';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const buttonLoading = ref(false);
const loading = ref(true);
const guidelineFormRef = ref<ElFormInstance>();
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

const taskVariables = ref<Record<string, any>>({});
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
//审批记录组件
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();

const initFormData: GuidelineVO = {
  author: '',
  authorJson: '',
  name: '',
  namedAuthor: '',
  organization: '',
  periodical: '',
  year: '',
  file: ''
};
const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值

const guidelineForm = ref(initFormData);
const getRelation = async () => {
  const res = await getAchUser(routeParams.value.id, AchievementTypeEnum.GUIDELINE);
  Object.assign(achUserForm.value, res.data);
};

const authorList = ref([
  {
    index: 1,
    name: '',
    identity: '',
    location: '',
    authorCategory: ''
  }
]);
// 添加新的作者行
const addAuthor = () => {
  authorList.value.push({
    index: authorList.value.length + 1,
    name: '',
    identity: '',
    location: '',
    authorCategory: ''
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

const authorNames = computed(() => {
  return authorList.value.map((author) => author.name).join('、');
});
const rules = ref({
  name: [{ required: true, message: '请输入名称', trigger: 'blur' }],
  periodical: [{ required: true, message: '请输入期刊', trigger: 'blur' }],
  year: [{ required: true, message: '请输入发表年份', trigger: 'blur' }],
  // author: [{ required: true, message: '请输入作者', trigger: 'blur' }],
  type: [{ required: true, message: '请选择类型', trigger: 'blur' }],
  // authorType: [{ required: true, message: '请输入作者类型', trigger: 'blur' }],
  organization: [{ required: true, message: '请输入机构', trigger: 'blur' }]
});

/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getGuidelineDetail(routeParams.value.id);
    authorList.value = JSON.parse(res.data.authorJson);
    Object.assign(guidelineForm.value, res.data);
    loading.value = false;
    buttonLoading.value = false;
  });

  getAchHistoryLastByAchId(routeParams.value.id, { tableName: TableNameEnum.ACH_GUIDELINE }).then((res) => {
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
  guidelineForm.value = initFormData;
};
/* 认领按钮 */
const submitForm = async (status: string) => {
  guidelineForm.value.author = authorNames.value;

  const valid = await new Promise<boolean>((resolve) => {
    guidelineFormRef.value?.validate((valid: boolean) => resolve(valid));
  });
  if (!valid) return;

  buttonLoading.value = true;
  try {
    guidelineForm.value.authorJson = JSON.stringify(authorList.value);
    let res: AxiosResponse<GuidelineVO>;

    if (guidelineForm.value.id) {
      await updateGuidelineData(guidelineForm.value);
    } else {
      res = await addGuidelineData(guidelineForm.value);
      guidelineForm.value.id = res.data.id;
    }

    if (status === 'draft') {
      proxy?.$modal.msgSuccess('暂存成功');
      proxy.$tab.closePage(proxy.$route);
      proxy.$router.go(-1);
    } else {
      await handleStartWorkFlow(guidelineForm.value);
    }
  } catch (err) {
    proxy?.$modal.msgError('提交失败，请检查数据或接口');
    console.error(err);
  } finally {
    buttonLoading.value = false;
  }
};

const deptId: any = ref(useUserStore().deptId)?.value;

//发起流程
const handleStartWorkFlow = async (data: GuidelineVO) => {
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
const getUserRoleKey = async () => {
  //判断用户权限 发起单位认领 /个人认领流程
  const res = await getUserProfile();
  const roleTableMap = {
    'achunit': '_uclaim', // 成果部门认领
    'achperson': '_claim' // 成果个人认领
  };
  const roles = res.data?.user?.roles || [];
  // 默认表名为空
  let tableName = '';
  // let achName = 'award';
  let achName = 'ach';
  // 如果有多个角色 优先检查 'achunit' 角色 多个情况下会默认走单位认领流程
  if (roles.some((item) => item.roleKey === 'superadmin')) {
    tableName = achName + roleTableMap['achunit'];
  } else if (roles.some((item) => item.roleKey === 'achunit')) {
    tableName = achName + roleTableMap['achunit'];
  } else if (roles.some((item) => item.roleKey === 'achperson')) {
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
  approvalRecordRef.value.init(guidelineForm.value.id);
};
//提交回调
const submitCallback = async () => {
  await proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
//校验认领按钮是否显示
const submitButtonShow = computed(() => {
  return (
    routeParams.value.type === 'claim' ||
    routeParams.value.type === 'add' ||
    (routeParams.value.type === 'update' &&
      guidelineForm.value.claimState &&
      (guidelineForm.value.claimState === ClaimStateEnum.DRAFT ||
        guidelineForm.value.claimState === ClaimStateEnum.CANCEL ||
        guidelineForm.value.claimState === ClaimStateEnum.BACK))
  );
});

//校验审批按钮是否显示
const approvalButtonShow = computed(() => {
  return routeParams.value.type === 'approval' && guidelineForm.value.claimState && guidelineForm.value.claimState === ClaimStateEnum.WAITING;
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
    if (
      routeParams.value.type === 'claim' ||
      routeParams.value.type === 'approval' ||
      routeParams.value.type === 'view' ||
      routeParams.value.type === 'update'
    ) {
      getInfo();
      await getRelation();
    }
  });
});
</script>
<style scoped lang="scss"></style>
