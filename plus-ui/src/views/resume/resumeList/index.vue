<template>
  <div class="p-2" style="display: flex; flex-direction: column; min-height: 90vh">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div class="search" v-show="showSearch">
        <el-form :model="queryParams" ref="queryFormRef" :inline="true" label-width="68px">
          <!-- 姓名 -->
          <el-form-item label="姓名" prop="name">
            <el-input v-model="queryParams.name" placeholder="请输入姓名" clearable @keyup.enter="handleQuery" />
          </el-form-item>
          <!-- 科室 -->
          <el-form-item label="科室" prop="department">
            <el-input v-model="queryParams.department" placeholder="请输入科室" clearable @keyup.enter="handleQuery" />
          </el-form-item>
          <!-- 职务 -->
          <el-form-item label="职务" prop="position">
            <el-input v-model="queryParams.position" placeholder="请输入职务" clearable @keyup.enter="handleQuery" />
          </el-form-item>
          <!-- 研究方向 -->
          <el-form-item label="研究方向" prop="researchDirection">
            <el-input v-model="queryParams.researchDirection" placeholder="请输入研究方向" clearable @keyup.enter="handleQuery" />
          </el-form-item>
          <!-- 教育经历-->
          <!-- <el-form-item label="教育经历" prop="eduExperienceList" label-width="85px">
            <el-input v-model="queryParams.eduExperienceList" placeholder="请输入教育经历" clearable
                      @keyup.enter="handleQuery"/>
          </el-form-item> -->
          <!-- 工作经历 -->
          <!-- <el-form-item label="工作经历" prop="workExperienceList">
            <el-input v-model="queryParams.workExperienceList" placeholder="请输入工作经历" clearable
                      @keyup.enter="handleQuery"/>
          </el-form-item> -->
          <!-- 获奖 -->
          <!-- <el-form-item label="获奖" prop="awardList">
            <el-input v-model="queryParams.awardList" placeholder="请输入获奖" clearable @keyup.enter="handleQuery"/>
          </el-form-item> -->
          <!-- 学术任职 -->
          <!-- <el-form-item label="学术任职" prop="academicPositionList" label-width="85px">
            <el-input v-model="queryParams.academicPositionList" placeholder="请输入学术任职" clearable
                      @keyup.enter="handleQuery"/>
          </el-form-item> -->
          <!-- 搜索和重置按钮 -->
          <el-form-item>
            <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
            <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
    </transition>
    <el-card shadow="hover">
      <el-table v-loading="loading" :data="resumeList" style="width: 100%" stripe>
        <!-- 姓名 -->
        <el-table-column prop="name" label="姓名" width="150" align="center"></el-table-column>
        <!-- 单位 -->
        <el-table-column prop="organization" label="单位" width="180" align="center"></el-table-column>
        <!-- 科室 -->
        <el-table-column prop="department" label="科室" width="200" align="center"></el-table-column>
        <!-- 职务 -->
        <el-table-column prop="position" label="职务" width="150" align="center"></el-table-column>
        <!-- 电话 -->
        <el-table-column prop="telephone" label="电话" width="150" align="center"></el-table-column>
        <!-- 邮箱 -->
        <el-table-column prop="email" label="邮箱" width="180" align="center"></el-table-column>
        <!-- 出生年月 -->
        <el-table-column prop="birth" label="出生年月" width="150" align="center"></el-table-column>
        <!-- 研究方向 -->
        <el-table-column prop="researchDirection" label="研究方向" align="center"></el-table-column>
        <!-- 操作 -->
        <el-table-column label="操作" width="180" align="center" fixed="right">
          <template #default="scope">
            <el-button @click="viewResume(scope.row)" link type="primary" size="small">详细</el-button>
            <el-button @click="editResume(scope.row)" link type="primary" size="small">修改</el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination
        v-show="total > 0"
        :total="total"
        v-model:page="pageParams.pageNum"
        v-model:limit="pageParams.pageSize"
        @pagination="getResumeList"
      />
    </el-card>
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="90%" append-to-body style="padding: 40px">
      <ResumeInfoForm
        :basicInfo="resumeData"
        @basicInfoFormRef="handleBasicInfoFormRef"
        @workForm="handleWorkForm"
        @eduForm="handleEduForm"
        @awardForm="handleAwardForm"
        @clinicalForm="handleClinicalForm"
        @positionForm="handlePositionForm"
        :disabled="isView"
        @updateBasicInfo="handleUpdateBasicInfo"
      />
      <div class="dialog-footer" style="text-align: center; width: 100%; margin: 20px" v-if="!isView">
        <el-button type="primary" @click="updateForm" style="width: 80px"> 确定 </el-button>
        <el-button @click="cancel" style="width: 80px">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, ComponentInternalInstance } from 'vue';
import { ElForm, ElMessage } from 'element-plus';
import { addResume, getResumeById, listResume, updateResume } from '@/api/resume/resumeList/index';
import { ResumeVO, ResumeQuery } from '@/api/resume/resumeList/types';
import ResumeInfoForm from '@/views/resume/resumeList/resumeInfoForm.vue';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const loading = ref(false);
const isView = ref(true); //默认是查看详情 此时表单禁用
const showSearch = ref(true);
const resumeList = ref<ResumeVO[]>([]);
const queryFormRef = ref(ElForm);
const basicInfoFormRef = ref<ElFormInstance>();
const workForm = ref<ElFormInstance>();
const eduForm = ref<ElFormInstance>();
const awardForm = ref<ElFormInstance>();
const clinicalForm = ref<ElFormInstance>();
const positionForm = ref<ElFormInstance>();
const total = ref(0);
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const pageParams = ref({
  pageSize: 10,
  pageNum: 1
});
const queryParams = ref({
  name: '', // 姓名
  department: '', // 科室
  position: '', // 职务
  researchDirection: '', // 研究方向
  eduExperienceList: [], // 教育经历
  workExperienceList: [], // 工作经历
  awardList: [], // 获奖
  academicPositionList: [] // 学术任职
});

const resumeData = reactive<ResumeVO>({
  userId: -1,
  name: '',
  organization: '',
  department: '',
  position: '',
  telephone: '',
  email: '',
  birth: '',
  researchDirection: '',
  eduExperienceList: [
    {
      beginDate: '',
      endDate: '',
      school: '',
      degree: '',
      mentor: ''
    }
  ],
  clinicalExperienceList: [
    {
      beginDate: '',
      endDate: '',
      organization: '',
      projectName: ''
    }
  ],
  workExperienceList: [
    {
      beginDate: '',
      endDate: '',
      organization: '',
      department: '',
      position: ''
    }
  ],
  awardList: [
    {
      beginDate: '',
      name: ''
    }
  ],
  academicPositionList: [
    {
      beginDate: '',
      endDate: '',
      organization: '',
      position: ''
    }
  ]
});
const getResumeList = async () => {
  loading.value = true;
  const res = await listResume(queryParams.value, pageParams.value);
  resumeList.value = res.data.records;
  total.value = res.data.total;
  loading.value = false;
};
const handleUpdateBasicInfo = (newBasicInfo: ResumeVO) => {
  Object.assign(resumeData, newBasicInfo);
};
const handleFormRef = (eventName) => {
  return (formRef: ElFormInstance) => {
    // 根据事件名称将 formRef 存储到对应的状态中
    if (eventName === 'basicInfoFormRef') {
      basicInfoFormRef.value = formRef;
    } else if (eventName === 'workForm') {
      workForm.value = formRef;
    } else if (eventName === 'eduForm') {
      eduForm.value = formRef; 
    } else if (eventName === 'awardForm') {
      awardForm.value = formRef;
    } else if (eventName === 'clinicalForm') {
      clinicalForm.value = formRef;
    } else if (eventName === 'positionForm') {
      positionForm.value = formRef;
    }
  };
};
// 监听子组件发来的事件
const handleBasicInfoFormRef = handleFormRef('basicInfoFormRef');
const handleWorkForm = handleFormRef('workForm');
const handleEduForm = handleFormRef('eduForm');
const handleAwardForm = handleFormRef('awardForm');
const handleClinicalForm = handleFormRef('clinicalForm');
const handlePositionForm = handleFormRef('positionForm');
// 查询方法
const handleQuery = () => {
  pageParams.value.pageNum = 1;
  getResumeList();
};

// 重置查询方法
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

// 查看简历详情
const viewResume = (row: any) => {
  // 弹出详情对话框前获取数据
  dialog.title = '查看简历详情';
  getResumeById(row.id).then((res) => {
    Object.assign(resumeData, res.data);
    dialog.visible = true; // 数据加载完成后再显示对话框
  });
};

// 修改简历信息
const editResume = (row: any) => {
  dialog.title = '修改简历';
  getResumeById(row.id).then((res) => {
    Object.assign(resumeData, res.data);
    isView.value = false;
    dialog.visible = true;
  });
};

// 提交更新简历表单
const updateForm = async () => {
  loading.value = true;

  const validatePromises = [
    basicInfoFormRef.value ? basicInfoFormRef.value.validate() : Promise.resolve(false), // 添加基本信息表单的验证
    workForm.value ? workForm.value.validate() : Promise.resolve(false),
    eduForm.value ? eduForm.value.validate() : Promise.resolve(false),
    clinicalForm.value ? clinicalForm.value.validate() : Promise.resolve(false),
    awardForm.value ? awardForm.value.validate() : Promise.resolve(false),
    positionForm.value ? positionForm.value.validate() : Promise.resolve(false)
  ];

  try {
    const results = await Promise.all(validatePromises.map((p) => p.catch(() => false)));
    const isValid = results.every((result) => result === true);

    if (!isValid) {
      proxy?.$modal.msgError('请检查表单信息！');
      loading.value = false;
      return;
    }

    const res = await updateResume(resumeData);
    if (res.code === 200) {
      ElMessage.success('简历更新成功');
      dialog.visible = false;
      getResumeList();
    } else {
      ElMessage.error('简历更新失败，请重试');
    }
  } finally {
    loading.value = false;
  }
};



const cancel = () => {
  dialog.visible = false;
};

onMounted(() => {
  getResumeList();
});
</script>

<style scoped>
.search {
  margin-bottom: 20px;
}
</style>
