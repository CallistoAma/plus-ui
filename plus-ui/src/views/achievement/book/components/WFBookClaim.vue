<template>
  <div class="p-2" style="display: flex; flex-direction: column; min-height: 90vh;">
    <el-card shadow="never">
      <div style="display: flex; justify-content: space-between">
        <div>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="info" @click="submitForm('draft')">暂存
          </el-button>
          <el-button v-if="submitButtonShow" :loading="buttonLoading" type="primary" @click="submitForm('submit')">提交
          </el-button>
          <el-button v-if="approvalButtonShow" :loading="buttonLoading" type="primary" @click="approvalVerifyOpen">
            审批
          </el-button>
          <el-button v-if="bookForm && bookForm.id && bookForm.claimState && bookForm.claimState!==0"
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
      <b style="font-size: 18px">书籍信息</b>
      <el-form ref="bookFormRef" :model="bookForm" align-center label-width="auto" style="padding:20px;"
               :disabled="routeParams.type === 'view'" :rules="rules">
        <el-row>
          <!-- 著作名称 -->
          <el-col :span="12">
            <el-form-item label="著作名称" prop="bookName">
              <el-input
                v-model="bookForm.bookName"
                placeholder="著作名称"
                :style="{ color: isFieldChanged('BOOK_NAME') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('BOOK_NAME')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('BOOK_NAME') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 单位 -->
          <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-input
                v-model="bookForm.unit"
                placeholder="单位"
                :style="{ color: isFieldChanged('UNIT') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('UNIT')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('UNIT') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 作者署名单位 -->
          <el-col :span="12">
            <el-form-item label="作者署名单位" prop="authorAffiliation">
              <el-input
                v-model="bookForm.authorAffiliation"
                placeholder="作者署名单位"
                :style="{ color: isFieldChanged('AUTHOR_AFFILIATION') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('AUTHOR_AFFILIATION')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('AUTHOR_AFFILIATION') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 作者 -->
          <el-col :span="12">
            <el-form-item label="作者" prop="author">
              <el-input
                v-model="bookForm.author"
                placeholder="作者"
                :style="{ color: isFieldChanged('AUTHOR') ? 'red' : 'inherit' }"
                :value="authorNames"
                disabled
              />
              <span v-if="isFieldChanged('AUTHOR')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('AUTHOR') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="24">
            <div v-for="(author, index) in authorList" :key="index" class="author-row">
              <el-row>
                <el-col :span="12">
                  <el-form-item :label="'排序: ' + (index + 1)+'  作者'">
                    <el-input v-model="author.name" placeholder="作者" />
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
<!--  -->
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
          <!-- 类别 -->
          <el-col :span="12">
            <el-form-item label="类别" prop="category">
              <el-input
                v-model="bookForm.category"
                placeholder="类别"
                :style="{ color: isFieldChanged('CATEGORY') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('CATEGORY')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('CATEGORY') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 著作总字数（千字） -->
          <el-col :span="12">
            <el-form-item label="著作总字数（千字）" prop="totalWords">
              <el-input
                v-model="bookForm.totalWords"
                placeholder="著作总字数（千字）"
                :style="{ color: isFieldChanged('TOTAL_WORDS') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('TOTAL_WORDS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('TOTAL_WORDS') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 本人撰写字数（千字） -->
          <el-col :span="12">
            <el-form-item label="本人撰写字数（千字）" prop="personalWords">
              <el-input
                v-model="bookForm.personalWords"
                placeholder="本人撰写字数（千字）"
                :style="{ color: isFieldChanged('PERSONAL_WORDS') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PERSONAL_WORDS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PERSONAL_WORDS') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 著作类别 -->
          <el-col :span="12">
            <el-form-item label="著作类别" prop="bookType">
              <el-select
                v-model="bookForm.bookType"
                placeholder="请选择著作类别"
                clearable
                :style="{ color: isFieldChanged('BOOK_TYPE') ? 'red' : 'inherit' }"
              >
                <el-option
                  v-for="option in bookTypeOptions"
                  :key="option.dictCode"
                  :label="option.dictLabel"
                  :value="option.dictValue"
                />
              </el-select>
              <span v-if="isFieldChanged('BOOK_TYPE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('BOOK_TYPE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 出版社 -->
          <el-col :span="12">
            <el-form-item label="出版社" prop="publisher">
              <el-input
                v-model="bookForm.publisher"
                placeholder="出版社"
                :style="{ color: isFieldChanged('PUBLISHER') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PUBLISHER')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PUBLISHER') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 出版地 -->
          <el-col :span="12">
            <el-form-item label="出版地" prop="publishLocation">
              <el-input
                v-model="bookForm.publishLocation"
                placeholder="出版地"
                :style="{ color: isFieldChanged('PUBLISH_LOCATION') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PUBLISH_LOCATION')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PUBLISH_LOCATION') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 书号 -->
          <el-col :span="12">
            <el-form-item label="书号" prop="isbn">
              <el-input
                v-model="bookForm.isbn"
                placeholder="书号"
                :style="{ color: isFieldChanged('ISBN') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('ISBN')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('ISBN') }}
      </span>
            </el-form-item>
          </el-col>

          <!-- 出版日期 -->
          <el-col :span="12">
            <el-form-item label="出版日期" prop="publishDate">
              <el-date-picker
                v-model="bookForm.publishDate"
                type="date"
                value-format="YYYY-MM-DD"
                placeholder="出版日期"
                style="width: 100%"
                :style="{ color: isFieldChanged('PUBLISH_DATE') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('PUBLISH_DATE')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('PUBLISH_DATE') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <!-- 备注 -->
          <el-col :span="12">
            <el-form-item label="备注" prop="remarks">
              <el-input
                v-model="bookForm.remarks"
                placeholder="备注"
                type="textarea"
                :rows="5"
                :style="{ color: isFieldChanged('REMARKS') ? 'red' : 'inherit' }"
              />
              <span v-if="isFieldChanged('REMARKS')" style="color: red; font-size: 14px;">
        修改前: {{ getOldValue('REMARKS') }}
      </span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="bookForm.file" />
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

<script setup lang="ts" name="BookClaimComponent">
import { ElButton, ElCol, ElDatePicker, ElForm, ElFormItem, ElInput, ElRow } from 'element-plus';
import { StartProcessBo } from '@/api/workflow/workflowCommon/types';
import SubmitVerify from '@/components/Process/submitVerify.vue';
import ApprovalRecord from '@/components/Process/approvalRecord.vue';
import { ComponentInternalInstance, nextTick, ref } from 'vue';
import { startWorkFlow } from '@/api/workflow/task';
import { getBookDetail, updateBookData, addBookData } from '@/api/achievement/book';
import { getUserProfile } from '@/api/system/user';
import { AxiosResponse } from 'axios';
import { BookVO } from '@/api/achievement/book/type';
import { getAchHistoryLastByAchId, getAchUser } from '@/api/achievement';
import { AchievementTypeEnum, TableNameEnum } from '@/api/achievement/type';
import { getDicts } from '@/api/system/dict/data';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const buttonLoading = ref(false);
const loading = ref(true);
const bookFormRef = ref<ElFormInstance>();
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
  const res = await getAchUser(routeParams.value.id, AchievementTypeEnum.BOOK);
  Object.assign(achUserForm.value, res.data);
};
const taskVariables = ref<Record<string, any>>({});
//提交组件
const submitVerifyRef = ref<InstanceType<typeof SubmitVerify>>();
//审批记录组件
const approvalRecordRef = ref<InstanceType<typeof ApprovalRecord>>();

const initFormData: BookVO = {
  id: 0,
  unit: '',
  bookName: '',
  author: '',
  authorAffiliation: '',
  category: '',
  totalWords: 0,
  personalWords: 0,
  bookType: '',
  publisher: '',
  publishLocation: '',
  isbn: '',
  publishDate: '',
  remarks: '',
  file: '',
  claimState: 0,
  authorJson: ''
};
const changedData = ref<Record<string, string>>({}); // 保存修改的字段及前后值

const bookTypeOptions = ref([]);

const bookForm = ref(initFormData);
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
  return authorList.value.map(author => author.name).join('、');
});
const rules = ref({
  bookName: [{ required: true, message: '请输入书名', trigger: 'blur' }],
  // author: [{ required: true, message: '请输入作者', trigger: 'blur' }],
  publisher: [{ required: true, message: '请输入出版社', trigger: 'blur' }],
  publishDate: [{ required: true, message: '请选择出版日期', trigger: 'change' }],
  isbn: [{ required: true, message: '请输入书号', trigger: 'blur' }],
  category: [{ required: true, message: '请输入分类', trigger: 'blur' }],
  totalWords: [{ required: true, message: '请输入总字数', trigger: 'blur' }],
  personalWords: [{ required: true, message: '请输入个人字数', trigger: 'blur' }],
  bookType: [{ required: true, message: '请选择著作类别', trigger: 'change' }]
});


/** 获取详情 */
const getInfo = () => {
  loading.value = true;
  buttonLoading.value = false;
  nextTick(async () => {
    const res = await getBookDetail(routeParams.value.id);
    authorList.value = JSON.parse(res.data.authorJson);
    Object.assign(bookForm.value, res.data);
    loading.value = false;
    buttonLoading.value = false;
  });

  getAchHistoryLastByAchId(routeParams.value.id, { tableName: TableNameEnum.ACH_BOOK }).then(res => {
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
  bookForm.value = initFormData;
};
/* 认领按钮 */
const submitForm = (status: string) => {
  try {
    bookForm.value.author = authorNames.value;
    bookFormRef.value?.validate(async (valid: boolean) => {
      if (valid) {
        buttonLoading.value = true;
        let res: AxiosResponse<BookVO>;
        bookForm.value.authorJson = JSON.stringify(authorList.value);
        if (bookForm.value.id) {
          await updateBookData(bookForm.value);
        } else {
          res = await addBookData(bookForm.value);
          bookForm.value.id = res.data.id;
        }
        if (status === 'draft') {
          buttonLoading.value = false;
          proxy?.$modal.msgSuccess('暂存成功');
          proxy.$tab.closePage(proxy.$route);
          proxy.$router.go(-1);
        } else {
          await handleStartWorkFlow(bookForm.value);
        }
      }
    });
  } finally {
    buttonLoading.value = false;
  }
};

//发起流程
const handleStartWorkFlow = async (data: BookVO) => {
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
    tableName = 'book' + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achunit')) {
    tableName = 'book' + roleTableMap['achunit'];
  } else if (roles.some(item => item.roleKey === 'achperson')) {
    tableName = 'book' + roleTableMap['achperson'];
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
  approvalRecordRef.value.init(bookForm.value.id);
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
      bookForm.value.claimState &&
      (bookForm.value.claimState === 0 || bookForm.value.claimState === 5 || bookForm.value.claimState === 4))
  );
});

//校验审批按钮是否显示
const approvalButtonShow = computed(() => {
  return routeParams.value.type === 'approval' && bookForm.value.claimState && bookForm.value.claimState === 1;
});

//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};

const initDictData = async () => {
  getDicts('ach_book_type').then(res => {
    bookTypeOptions.value = res.data;
  });
};

onMounted(() => {
  getUserRoleKey();
  initDictData();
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
