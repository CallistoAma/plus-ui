<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
<!--教学信息-->
    </transition>

    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col><h4 class="panel-title">课堂教学</h4></el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:add']" type="primary" plain icon="Plus" @click="handleAdd">添加</el-button>
          </el-col>
          <el-col :span="1.5" >
            <el-button v-hasPermi="['system:tenant:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
            >选择</el-button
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
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList">

          </right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="appointmentList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="true" label="序号" align="center" prop="positionId" />
        <el-table-column label="课程名称" align="center" prop="unitName" />
        <el-table-column label="授课对象" align="center" prop="jobCategory" />
        <el-table-column label="授课专业" align="center" prop="jobName" />
        <el-table-column label="授课年级" align="center" prop="talentProgram" />
        <el-table-column label="课程类型" align="center" prop="discipline" />
        <el-table-column label="课程学期" align="center" prop="discipline" />
        <el-table-column label="课程学时" align="center" prop="discipline" />
<!--        <el-table-column width="150" label="操作" align="center" fixed="right" class-name="small-padding fixed-width">-->
<!--          <template #default="scope">-->
<!--            <el-tooltip content="修改" placement="top">-->
<!--              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>-->
<!--            </el-tooltip>-->
<!--            <el-tooltip content="查看投递情况" placement="top">-->
<!--              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Refresh" @click="handleSyncAppointment(scope.row)">-->
<!--              </el-button>-->
<!--            </el-tooltip>-->
<!--            <el-tooltip content="删除" placement="top">-->
<!--              <el-button v-hasPermi="['system:tenant:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>-->
<!--            </el-tooltip>-->
<!--          </template>-->
<!--        </el-table-column>-->
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>



    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col><h4 class="panel-title">课堂外教学</h4></el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:add']" type="primary" plain icon="Plus" @click="handleAdd">添加</el-button>
          </el-col>
          <el-col :span="1.5" >
            <el-button v-hasPermi="['system:tenant:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
            >选择</el-button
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
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList">

          </right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="appointmentList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="true" label="序号" align="center" prop="positionId" />
        <el-table-column label="工作类型" align="center" prop="unitName" />
        <el-table-column label="工作内容" align="center" prop="jobCategory" />
        <el-table-column label="指导学生专业" align="center" prop="jobName" />
        <el-table-column label="指导学生人数" align="center" prop="talentProgram" />
        <el-table-column label="周期" align="center" prop="discipline" />
        <el-table-column label="折算学时" align="center" prop="discipline" />
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>




    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col><h4 class="panel-title">其他教学工作</h4></el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:add']" type="primary" plain icon="Plus" @click="handleAdd">添加</el-button>
          </el-col>
          <el-col :span="1.5" >
            <el-button v-hasPermi="['system:tenant:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
            >选择</el-button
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
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList">

          </right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="appointmentList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="true" label="序号" align="center" prop="positionId" />
        <el-table-column label="工作类型" align="center" prop="unitName" />
        <el-table-column label="工作内容" align="center" prop="jobCategory" />
        <el-table-column label="指导学生专业" align="center" prop="jobName" />
        <el-table-column label="指导学生人数" align="center" prop="talentProgram" />
        <el-table-column label="周期" align="center" prop="discipline" />
        <el-table-column label="折算学时" align="center" prop="discipline" />
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>

    <el-row style="display: flex; justify-content: flex-end;">
      <el-button type="primary" @click="handleSyncTeachInfo">保存</el-button>
    </el-row>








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

<script setup name="AppointRequest" lang="ts">
import { ref } from 'vue';
import {addTeachInfoData, listTeachInfo} from '@/api/appointmentRequest/teachInfo';
import { TeachInfoVO,TeachInfoQuery,TeachInfoForm } from '@/api/appointmentRequest/teachInfo/types';
import router from "@/router";
import {listTenant} from "@/api/system/tenant";
const personalInfoFormRef = ref(null);


const rulestetst = ref({
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ]
  // 可以根据需要添加更多验证规则
});



const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const appointmentList = ref<TeachInfoVO[]>([]);
const packageList = ref<TeachInfoVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const tenantFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: TeachInfoForm = {
  id: undefined,
  userid: undefined,
  positionid: undefined,
  info1: undefined,
  info2: undefined,
  info3: undefined,
  status: undefined,
  extJson: undefined,
  standby1: undefined,
  standby2: undefined
};
// 定义本地数据源映射
const positionMap = {
  1: '教授',
  2: '副教授'
};
const data = reactive<PageData<TeachInfoForm,TeachInfoQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    // positionId: undefined,
    // unitName: undefined,
    // jobCategory: undefined,
    // jobName: undefined,
    // discipline: undefined,
    // positionName: undefined,
    // talentProgram: undefined,
  },
  rules: {
    // appointmentId: [{ required: false, true: '租户编号不能为空', trigger: 'blur' }],
    // unitName: [{ required: true, message: '联系人不能为空', trigger: 'blur' }],
    // jobCategory: [{ required: true, message: '联系电话不能为空', trigger: 'blur' }],
    // jobName: [{ required: true, message: '企业名称不能为空', trigger: 'blur' }],
    // discipline:[
    //   { required: true, message: '用户名不能为空', trigger: 'blur' },
    //   { min: 2, max: 20, message: '用户名称长度必须介于 2 和 20 之间', trigger: 'blur' }
    // ],

  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询所有租户套餐 */
const getTenantPackage = async () => {
  // const res = await selectTenantPackage();
  // packageList.value = res.data;
};

/** 查询租户列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTeachInfo(queryParams.value);
  appointmentList.value = res.rows;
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
// 租户套餐状态修改
const handleStatusChange = async (row: TeachInfoVO) => {
  // let text = row.status === '0' ? '启用' : '停用';
  // try {
  //   await proxy?.$modal.confirm('确认要"' + text + '""' + row.companyName + '"租户吗？');
  //   await changeTenantStatus(row.id, row.tenantId, row.status);
  //   proxy?.$modal.msgSuccess(text + '成功');
  // } catch {
  //   row.status = row.status === '0' ? '1' : '0';
  // }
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
const handleSelectionChange = (selection: TeachInfoVO[]) => {
  ids.value = selection.map((item) => item.positionId);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加岗位';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: TeachInfoVO) => {
  reset();
  const _id = row?.positionId || ids.value[0];
  const res = await getTeachInfo(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改岗位信息';
};

/** 提交按钮 */
const submitForm = () => {
  tenantFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.positionId) {
        await updateTeachInfo(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addTeachInfo(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: TeachInfoVO) => {
  const _ids = row?.positionId || ids.value;
  await proxy?.$modal.confirm('是否确认删除岗位id为"' + _ids + '"的数据项？');
  loading.value = true;
  await delTeachInfo(_ids).finally(() => (loading.value = false));
  await getList();
  proxy?.$modal.msgSuccess('删除成功');
};

/** 同步租户套餐按钮操作 */
const handleSyncTenantPackage = async (row: TeachInfoVO) => {
  try {
    await proxy?.$modal.confirm('是否确认同步租户套餐租户编号为"' + row.positionId + '"的数据项？');
    loading.value = true;
    // await syncTenantPackage(row.positionIdId, row.packageId);
    await getList();
    proxy?.$modal.msgSuccess('同步成功');
  } catch {
    return;
  } finally {
    loading.value = false;
  }
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
      'system/tenant/export',
      {
        ...queryParams.value
      },
      `tenant_${new Date().getTime()}.xlsx`
  );
};
const handleSyncTeachInfo = async (row: TeachInfoVO) => {


  await addTeachInfoData(form.value).finally(() => (buttonLoading.value = false));

  proxy?.$modal.msgSuccess('操作成功');
  dialog.visible = false;
  await getList();

};

const getPositionLabel = (positionValue) => {
  return positionMap[positionValue] || '未知职位';
};
onMounted(() => {
  getList();
});
</script>

<style scoped>

</style>
