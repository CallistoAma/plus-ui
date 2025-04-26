<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <!--      <div v-show="showSearch" class="mb-[10px]">-->
      <!--        <el-card shadow="hover">-->
      <!--          <el-form ref="queryFormRef" :model="queryParams" :inline="true">-->
      <!--            <el-form-item label="testes" prop="positionId">-->
      <!--              <el-input v-model="queryParams.positionId" placeholder="请输入岗位Id" clearable @keyup.enter="handleQuery" />-->
      <!--            </el-form-item>-->
      <!--            <el-form-item label="所属学院" prop="unitName">-->
      <!--              <el-input v-model="queryParams.unitName" placeholder="请输入部门" clearable @keyup.enter="handleQuery" />-->
      <!--            </el-form-item>-->
      <!--            <el-form-item label="岗位类别" prop="jobCategory">-->
      <!--              <el-input v-model="queryParams.jobCategory" placeholder="请输入岗位类别" clearable @keyup.enter="handleQuery" />-->
      <!--            </el-form-item>-->
      <!--            <el-form-item label="岗位名称" prop="jobName">-->
      <!--              <el-input v-model="queryParams.jobName" placeholder="请输入岗位名称" clearable @keyup.enter="handleQuery" />-->
      <!--            </el-form-item>-->
      <!--            <el-form-item label="职位类型" prop="positionName">-->
      <!--              <el-select v-model="queryParams.positionName" filterable clearable :placeholder="getPlaceholder()">-->
      <!--                <el-option key="" label="全部" value="" />-->
      <!--                <el-option v-for="(label, value) in positionMap" :key="value" :label="label" :value="value"></el-option>-->
      <!--              </el-select>-->
      <!--            </el-form-item>-->
      <!--            <el-form-item label="人才计划" prop="talentProgram">-->
      <!--              <el-input v-model="queryParams.talentProgram" placeholder="请输入人才计划" clearable @keyup.enter="handleQuery" />-->
      <!--            </el-form-item>-->
      <!--            <el-form-item label="设岗学科" prop="discipline">-->
      <!--              <el-input v-model="queryParams.discipline" placeholder="请输入设岗学科" clearable @keyup.enter="handleQuery" />-->
      <!--            </el-form-item>-->
      <!--            <el-form-item>-->
      <!--              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>-->
      <!--              <el-button icon="Refresh" @click="resetQuery">重置</el-button>-->
      <!--            </el-form-item>-->
      <!--          </el-form>-->
      <!--        </el-card>-->
      <!--      </div>-->
    </transition>

    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <!--          <el-col :span="1.5">-->
          <!--            <el-button v-hasPermi="['system:tenant:add']" type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>-->
          <!--          </el-col>-->
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              >修改</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()">
              删除
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:export']" type="warning" plain icon="Download" @click="handleExport">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="appointmentTableList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="true" label="序号" align="center" prop="positionId" />
        <!--        <el-table-column label="所属学院" align="center" prop="unitName" />-->
        <el-table-column label="岗位类型" align="center" prop="appointmentType" />
        <el-table-column label="聘任类型" align="center" prop="positionmentType" />
        <el-table-column label="申请人姓名" align="center" prop="userName" />
        <!--        <el-table-column label="设岗学科" align="center" prop="discipline" />-->
        <!--        <el-table-column label="职位类型" align="center" width="180">-->
        <!--        <el-table-column label="租户状态" align="center" prop="status">-->
        <!--          <template #default="scope">-->
        <!--            <span>{{ parseTime(scope.row.expireTime, '{y}-{m}-{d}') }}</span>-->
        <!--          </template>-->
        <!--        </el-table-column>-->
        <el-table-column width="150" label="操作" align="center" fixed="right" class-name="small-padding fixed-width">
          <template #default="scope">
            <!--            <el-tooltip content="修改" placement="top">-->
            <!--              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>-->
            <!--            </el-tooltip>-->
            <el-tooltip content="查看信息" placement="top">
              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Refresh" @click="handleSyncAppointment(scope.row)">
              </el-button>
            </el-tooltip>
            <!--            <el-tooltip content="删除" placement="top">-->
            <!--              <el-button v-hasPermi="['system:tenant:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>-->
            <!--            </el-tooltip>-->
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
    <!-- 添加或修改岗位对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="tenantFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="单位名称" prop="unitName">
          <el-input v-model="form.unitName" placeholder="请输入单位名称" />
        </el-form-item>
        <el-form-item label="职位类别" prop="jobCategory">
          <el-input v-model="form.jobCategory" placeholder="请输入职位类别" />
        </el-form-item>
        <el-form-item label="职位名称" prop="jobName">
          <el-input v-model="form.jobName" placeholder="请输入职位类别" />
        </el-form-item>
        <!--        <el-form-item label="部门id" prop="jobName">-->
        <!--          <el-input v-model="form.jobCategory" placeholder="请输入职位类别" />-->
        <!--        </el-form-item>-->
        <el-form-item label="职位类型" prop="positionName">
          <el-select v-model="queryParams.positionName" filterable clearable placeholder="请选择/输入数据源名称">
            <el-option key="" label="全部" value="" />
            <el-option v-for="(label, value) in positionMap" :key="value" :label="label" :value="value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="人才计划" prop="talentProgram">
          <el-input v-model="form.talentProgram" placeholder="请输入人才计划" />
        </el-form-item>
        <el-form-item label="设岗学科" prop="discipline">
          <el-input v-model="form.discipline" placeholder="请输入设岗学科" />
        </el-form-item>
        <el-form-item label="岗位要求" prop="jobRequirements">
          <el-input v-model="form.jobRequirements" placeholder="岗位要求" />
        </el-form-item>
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="请输入联系人" />
        </el-form-item>
        <el-form-item label="联系电话" prop="contactInfo">
          <el-input v-model="form.contactInfo" placeholder="请输入联系电话" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Tenant" lang="ts">
import { ref, reactive, onMounted, toRefs, getCurrentInstance } from 'vue';

import { AppointmentTableForm, AppointmentTableVO } from '@/api/appointmentRequest/types';
import { useRoute } from 'vue-router';
import { listAppointmentTable, listAppointmentTableByPostionId } from '@/api/appointmentRequest';
import { AppointmentForm, AppointmentQuery, AppointmentVO } from '@/api/system/appointment/types';
import router from '@/router';
import { getTask } from "@/api/workflow/task";
import { getAppointmentFlow } from "@/api/workflow/appointmentFlow";
import { RouterJumpVo2 } from "@/api/workflow/workflowCommon/types";
import workflowCommon from "@/api/workflow/workflowCommon";
const { proxy } = getCurrentInstance() as any;
const route = useRoute();

const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const appointmentTableList = ref<AppointmentTableVO[]>([]);

const dialog = reactive<{ visible: boolean; title: string }>({
  visible: false,
  title: ''
});

const initFormData: AppointmentTableForm = {
  appointmentId: undefined, // 主键（创建时不需要传）
  positionId: undefined, // 申请的职位id
  positionName: undefined, // 职位名称
  appointmentType: undefined, // 聘任类型
  positionmentType: undefined,
  userId: undefined, // 用户id
  userName: undefined, // 用户名
  teachingWorkloadId: undefined,
  achievementId: undefined,
  selfEvaluationId: undefined,
  applicantCommitmentId: undefined,
  hospitalQualificationReviewId: undefined,
  teachingAffairsReviewId: undefined,
  hospitalRecommendationId: undefined,
  status: undefined, // 状态
  standby1: undefined, // 备用字段1
  standby2: undefined, // 备用字段2
  reservedField: undefined // 预留字段
};
const data = reactive<PageData<appointmentTableForm, appointmentTableQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10
  },
  rules: {
    appointmentId: [{ required: false, true: '租户编号不能为空', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

const handleSyncAppointment = async (row?: AppointmentTableVO) => {
  const routerJumpVo = reactive<RouterJumpVo2>({
    businessId: row.standby2,
    taskId: '',
    type: 'view',
    formCustom: '',
    formPath: '',
    appointmentId: String(row.appointmentId)
  });
  workflowCommon.routerJump2(routerJumpVo, proxy);
};
const getList = async () => {
  loading.value = true;
  const id = route.query.positionId;
  console.log('id:' + id);
  const res = await listAppointmentTableByPostionId(Number(id));
  appointmentTableList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
const getPlaceholder = () => {
  const selectedValue = queryParams.value.positionName;
  if (selectedValue === 0) {
    return '请选择/输入数据源名称';
  }
  return positionMap[selectedValue] || '未知职位';
};

// 取消按钮
const cancel = () => {
  reset();
  dialog.visible = false;
};

// 表单重置
const reset = () => {
  form.value = { ...initFormData };
  tenantFormRef.value?.resetFields();
};

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

// 多选框选中数据
const handleSelectionChange = (selection: AppointmentVO[]) => {
  ids.value = selection.map((item) => item.positionId);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

onMounted(() => {
  console.log('test' + route.query.positionId);
  getList();
});
</script>
