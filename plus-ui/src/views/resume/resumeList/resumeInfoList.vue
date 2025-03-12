<template>
  <div class="p-2" style="display: flex; flex-direction: column; min-height: 90vh">
    <el-row :gutter="20">
      <!-- 部门树 -->
      <el-col :lg="4" :xs="24" style="">
        <el-card shadow="hover">
          <el-input v-model="deptName" placeholder="请输入部门名称" prefix-icon="Search" clearable />
          <el-tree
            ref="deptTreeRef"
            class="mt-2"
            node-key="id"
            :data="deptOptions"
            :props="{ label: 'label', children: 'children' }"
            :expand-on-click-node="false"
            :filter-node-method="filterNode"
            highlight-current
            default-expand-all
            @node-click="handleNodeClick"
          />
        </el-card>
      </el-col>
      <el-col :lg="20" :xs="24">
        <!-- 查询条件 -->
        <ResumeInfoCond ref="resumeInfoCondRef" :dept-name="currDetpName" @on-query="handleQuery" @on-reset="handleReset" @on-close="handleClose" />
        <el-card shadow="hover">
          <!-- 表格 -->
          <ResumeInfoTable ref="resumeInfoTableRef" :get-total="getTotal" @on-query="handleQuery" @on-sort="handleSortChange" @on-view="handleView" />
          <!-- 分页栏 -->
          <pagination
            v-show="total > 0"
            v-model:page="pageParams.pageNum"
            v-model:limit="pageParams.pageSize"
            :total="total"
            @pagination="getUserInfoList"
          />
        </el-card>
      </el-col>
    </el-row>
    <el-dialog v-model="dialog.visible" modal-class="custom-full-dialog" :title="dialog.title" fullscreen>
      <ResumeInfoDetail :basic-info="resumeData" :disabled="isView" />
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue';
import { getResumeById } from '@/api/resume/resumeList/index';
import { UserQueryDto, pageQuery, UserVO } from '@/api/resume/achList/types';
import ResumeInfoDetail from '@/views/resume/resumeList/resumeInfoDetail.vue';
import ResumeInfoTable from '@/views/resume/resumeList/components/resumeInfoTable.vue';
import ResumeInfoCond from '@/views/resume/resumeList/components/resumeInfoCond.vue';
import useDeptTree from '@/api/resume/achList/hooks/useDeptTree';

const { deptTreeRef, filterNode, deptName, deptOptions } = useDeptTree();
const loading = ref(false);
const isView = ref(true); //默认是查看详情 此时表单禁用

const resumeInfoCondRef = ref<InstanceType<typeof ResumeInfoCond>>();
const resumeInfoTableRef = ref<InstanceType<typeof ResumeInfoTable>>();
const total = ref(0);
const currDetpName = ref('');

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

// 分页属性
const pageParams = ref<pageQuery>({
  pageSize: 10,
  pageNum: 1
});

// 查询条件属性
const queryForm = ref<UserQueryDto>({
  name: '',
  researchDirection: '',
  position: '',
  title: '',
  orderByColumn: '',
  orderByType: ''
});

// 定义明细数据
const resumeData = reactive<UserVO>({
  userId: -1,
  name: '',
  organization: '',
  department: '',
  title: '',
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
  ],
  ossId: 0,
  gcpOssId: 0,
  gender: '',
  isGcp: 0,
  eduExperience: [],
  workExperience: [],
  address: '',
  postcode: '',
  signatureOssId: '',
  deptId: ''
});

// 调用resumeInfoTable组件的查询方法
const getUserInfoList = async () => {
  resumeInfoTableRef.value?.getUserInfoList(queryForm.value, pageParams.value);
};

// 查询方法
const handleQuery = (data?: UserQueryDto) => {
  Object.assign(queryForm.value, data);
  pageParams.value.pageNum = 1;
  getUserInfoList();
};

// 重置查询方法
const handleReset = (data: UserQueryDto) => {
  Object.assign(queryForm.value, data);
  handleQuery();
};

// 总页数
function getTotal(val: any) {
  total.value = val;
}

// 查看简历详情
const handleView = (row: any) => {
  loading.value = true;
  // 弹出详情对话框前获取数据
  dialog.title = '查看人员信息';
  getResumeById(row.id).then((res) => {
    loading.value = false;
    Object.assign(resumeData, res.data);
    dialog.visible = true; // 数据加载完成后再显示对话框
  });
};

// 监听排序
const handleSortChange = (data: UserQueryDto) => {
  Object.assign(queryForm.value, data);
  handleQuery();
};

/** 节点单击事件 */
const handleNodeClick = (data) => {
  queryForm.value.deptId = data.id;
  currDetpName.value = data.label;
  handleQuery();
  const a = deptTreeRef.value?.getCurrentNode();
};

const handleClose = () => {
  queryForm.value.deptId = '';
  currDetpName.value = '';
  handleQuery();
};
</script>

<style scoped>
.search {
  margin-bottom: 20px;
}
</style>
