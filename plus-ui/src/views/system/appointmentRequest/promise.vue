<template>
  <el-form ref="commitmentFormRef" :model="form" :rules="rules" label-width="220px">
    <el-form-item label="申请人" prop="applicant">
      <el-input v-model="form.applicant" placeholder="请输入申请人姓名" />
    </el-form-item>
    <el-form-item label="应聘职称" prop="appliedTitle">
      <el-input v-model="form.appliedTitle" placeholder="请输入应聘职称" />
    </el-form-item>
    <el-form-item label="应聘学科" prop="appliedSubject">
      <el-input v-model="form.appliedSubject" placeholder="请输入应聘学科" />
    </el-form-item>
    <el-form-item label="如无法符合应聘职称的要求，能否接受职称低聘" prop="canAcceptLowerTitle">
      <el-radio-group v-model="form.canAcceptLowerTitle">
        <el-radio :label="true">能</el-radio>
        <el-radio :label="false">不能</el-radio>
      </el-radio-group>
    </el-form-item>
    <el-form-item label="申请人承诺">
      <p>本人热爱教育事业，遵守中华人民共和国宪法和各项法律法规，恪守职业道德，严守社会公德，无不良品行和违法违纪记录。保证以上附表一至附表四填写的所有信息和提交的材料真实、准确、有效、完整；承诺遵守学术规范，不存在抄袭剽窃、篡改侵吞他人学术成果等违反道德和学术规范情形；不以任何方式影响评审的客观性、公正性，认同学校评审程序，尊重学校评审结果。如与以上承诺不符，愿意承担相应的一切后果。同时，本人承诺在聘期内认真履行岗位职责，完成聘期目标及工作任务。</p>
    </el-form-item>
    <el-form-item label="申请人签字" prop="applicantSignature">
      <el-input v-model="form.applicantSignature" placeholder="请输入申请人签字" />
    </el-form-item>
    <el-form-item label="申请时间" prop="applicationDate">
      <el-date-picker
          v-model="form.applicationDate"
          type="date"
          placeholder="请选择申请时间"
      />
    </el-form-item>
  </el-form>
  <el-row style="display: flex; justify-content: flex-end;">
    <el-button type="primary" @click="handleSyncPromise">保存</el-button>
  </el-row>
</template>


<script setup name="AppointRequest" lang="ts">
import { ref } from 'vue';
import {addPromiseData, listPromise} from '@/api/appointmentRequest/promise';
import moment from 'moment';
import { PromiseVO,PromiseQuery,PromiseForm } from '@/api/appointmentRequest/promise/types';
const personalInfoFormRef = ref(null);


const rulestetst = ref({
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ]
  // 可以根据需要添加更多验证规则
});



const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const appointmentList = ref<PromiseVO[]>([]);
const packageList = ref<PromiseVO[]>([]);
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

const initFormData: PromiseForm = {
  id: undefined,
  userid: undefined,
  positionid: undefined,
  applicant: undefined,
  appliedTitle: undefined,
  appliedSubject: undefined,
  canAcceptLowerTitle: undefined,
  applicantSignature: undefined,
  applicationDate: undefined,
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
const data = reactive<PageData<PromiseForm,PromiseQuery>>({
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
  const res = await listPromise(queryParams.value);
  appointmentList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

// 租户套餐状态修改
const handleStatusChange = async (row: PromiseVO) => {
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
const handleSelectionChange = (selection: PromiseVO[]) => {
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
const handleUpdate = async (row?: PromiseVO) => {
  reset();
  const _id = row?.positionId || ids.value[0];
  const res = await getPromise(_id);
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
        await updatePromise(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addPromise(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: PromiseVO) => {
  const _ids = row?.positionId || ids.value;
  await proxy?.$modal.confirm('是否确认删除岗位id为"' + _ids + '"的数据项？');
  loading.value = true;
  await delPromise(_ids).finally(() => (loading.value = false));
  await getList();
  proxy?.$modal.msgSuccess('删除成功');
};

/** 同步租户套餐按钮操作 */
const handleSyncTenantPackage = async (row: PromiseVO) => {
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
const handleSyncPromise = async (row: PromiseVO) => {
  // form.value.applicationDate = moment(form.value.applicationDate).format('YYYY-MM-DD'); //转化时间格式
  await addPromiseData(form.value).finally(() => (buttonLoading.value = false));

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
