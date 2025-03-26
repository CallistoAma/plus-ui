<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="��λid" prop="positionId">
              <el-input v-model="queryParams.positionId" placeholder="�������λId" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="����ѧԺ" prop="unitName">
              <el-input v-model="queryParams.unitName" placeholder="�����벿��" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="��λ���" prop="jobCategory">
              <el-input v-model="queryParams.jobCategory" placeholder="�������λ���" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="��λ����" prop="jobName">
              <el-input v-model="queryParams.jobName" placeholder="�������λ����" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="ְλ����" prop="positionName">
              <el-select v-model="queryParams.positionName" filterable clearable :placeholder="getPlaceholder()">
                <el-option key="" label="ȫ��" value="" />
                <el-option v-for="(label, value) in positionMap" :key="value" :label="label" :value="value"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="�˲żƻ�" prop="talentProgram">
              <el-input v-model="queryParams.talentProgram" placeholder="�������˲żƻ�" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="���ѧ��" prop="discipline">
              <el-input v-model="queryParams.discipline" placeholder="���������ѧ��" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="Search" @click="handleQuery">����</el-button>
              <el-button icon="Refresh" @click="resetQuery">����</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </div>
    </transition>

    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:add']" type="primary" plain icon="Plus" @click="handleAdd">����</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
            >�޸�</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()">
              ɾ��
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:tenant:export']" type="warning" plain icon="Download" @click="handleExport">����</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="appointmentList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="true" label="���" align="center" prop="positionId" />
        <el-table-column label="����ѧԺ" align="center" prop="unitName" />
        <el-table-column label="��λ����" align="center" prop="jobCategory" />
        <el-table-column label="��λ����" align="center" prop="jobName" />
        <el-table-column label="���е��˲żƻ�" align="center" prop="talentProgram" />
        <el-table-column label="���ѧ��" align="center" prop="discipline" />
        <el-table-column label="ְλ����" align="center" width="180">
          <template #default="scope">
            {{ getPositionLabel(scope.row.positionName) }}
          </template>
        </el-table-column>
        <!--        <el-table-column label="�⻧״̬" align="center" prop="status">-->
        <!--          <template #default="scope">-->
        <!--            <span>{{ parseTime(scope.row.expireTime, '{y}-{m}-{d}') }}</span>-->
        <!--          </template>-->
        <!--        </el-table-column>-->
        <el-table-column width="150" label="����" align="center" fixed="right" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="�޸�" placement="top">
              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="�鿴Ͷ�����" placement="top">
              <el-button v-hasPermi="['system:tenant:edit']" link type="primary" icon="Refresh" @click="handleSyncAppointment(scope.row)">
              </el-button>
            </el-tooltip>
            <el-tooltip content="ɾ��" placement="top">
              <el-button v-hasPermi="['system:tenant:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
    <!-- ���ӻ��޸ĸ�λ�Ի��� -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="tenantFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="��λ����" prop="unitName">
          <el-input v-model="form.unitName" placeholder="�����뵥λ����" />
        </el-form-item>
        <el-form-item label="ְλ���" prop="jobCategory">
          <el-input v-model="form.jobCategory" placeholder="������ְλ���" />
        </el-form-item>
        <el-form-item label="ְλ����" prop="jobName">
          <el-input v-model="form.jobName" placeholder="������ְλ���" />
        </el-form-item>
        <!--        <el-form-item label="����id" prop="jobName">-->
        <!--          <el-input v-model="form.jobCategory" placeholder="������ְλ���" />-->
        <!--        </el-form-item>-->
        <el-form-item label="ְλ����" prop="positionName">
          <el-select v-model="queryParams.positionName" filterable clearable placeholder="��ѡ��/��������Դ����">
            <el-option key="" label="ȫ��" value="" />
            <el-option v-for="(label, value) in positionMap" :key="value" :label="label" :value="value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="�˲żƻ�" prop="talentProgram">
          <el-input v-model="form.talentProgram" placeholder="�������˲żƻ�" />
        </el-form-item>
        <el-form-item label="���ѧ��" prop="discipline">
          <el-input v-model="form.discipline" placeholder="���������ѧ��" />
        </el-form-item>
        <el-form-item label="��λҪ��" prop="jobRequirements">
          <el-input v-model="form.jobRequirements" placeholder="��λҪ��" />
        </el-form-item>
        <el-form-item label="��ϵ��" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="��������ϵ��" />
        </el-form-item>
        <el-form-item label="��ϵ�绰" prop="contactInfo">
          <el-input v-model="form.contactInfo" placeholder="��������ϵ�绰" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">ȷ ��</el-button>
          <el-button @click="cancel">ȡ ��</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Tenant" lang="ts">
import {
  listAppointment,
  getAppointment,
  delAppointment,
  addAppointment,
  updateAppointment,
  changeAppointmentStatus,
  syncAppointmentPackage,
} from '@/api/system/appointment';
import { AppointmentForm, AppointmentQuery, AppointmentVO } from '@/api/system/appointment/types';
import router from "@/router";

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const appointmentList = ref<AppointmentVO[]>([]);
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

const initFormData: AppointmentForm = {
  positionId: undefined,
  unitName : undefined,
  jobCategory : undefined,
  jobName: undefined,
  deptId: undefined,
  positionName: undefined,
  talentProgram: undefined,
  discipline: undefined,
  contactPerson: undefined,
  contactInfo: undefined,
  creationTime: undefined,
  deadline: undefined,
  jobRequirements: undefined,
};
// ���屾������Դӳ��
const positionMap = {
  1: '����',
  2: '������'
};
const data = reactive<PageData<AppointmentForm, AppointmentQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    positionId: undefined,
    unitName: undefined,
    jobCategory: undefined,
    jobName: undefined,
    discipline: undefined,
    positionName: undefined,
    talentProgram: undefined,
  },
  rules: {
    appointmentId: [{ required: false, true: '', trigger: 'blur' }],
    unitName: [{ required: true, message: '', trigger: 'blur' }],
    jobCategory: [{ required: true, message: '', trigger: 'blur' }],
    jobName: [{ required: true, message: '', trigger: 'blur' }],
    discipline:[
      { required: true, message: '', trigger: 'blur' },
      { min: 0, max: 20, message: '', trigger: 'blur' }
    ],

  }
});

const { queryParams, form, rules } = toRefs(data);


/** ��ѯ�⻧�б� */
const getList = async () => {
  loading.value = true;
  const res = await listAppointment(queryParams.value);
  appointmentList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
const getPlaceholder = () => {
  const selectedValue = queryParams.value.positionName;
  if (selectedValue === 0) {
    return '��ѡ��/��������Դ����';
  }
  return positionMap[selectedValue] || 'δְ֪λ';
};
// �⻧�ײ�״̬�޸�
const handleStatusChange = async (row: AppointmentVO) => {
  // let text = row.status === '0' ? '����' : 'ͣ��';
  // try {
  //   await proxy?.$modal.confirm('ȷ��Ҫ"' + text + '""' + row.companyName + '"�⻧��');
  //   await changeTenantStatus(row.id, row.tenantId, row.status);
  //   proxy?.$modal.msgSuccess(text + '�ɹ�');
  // } catch {
  //   row.status = row.status === '0' ? '1' : '0';
  // }
};

// ȡ����ť
const cancel = () => {
  reset();
  dialog.visible = false;
};

// ��������
const reset = () => {
  form.value = { ...initFormData };
  tenantFormRef.value?.resetFields();
};

/** ������ť���� */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

/** ���ð�ť���� */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

// ��ѡ��ѡ������
const handleSelectionChange = (selection: AppointmentVO[]) => {
  ids.value = selection.map((item) => item.positionId);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** ������ť���� */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '���Ӹ�λ';
};

/** �޸İ�ť���� */
const handleUpdate = async (row?: AppointmentVO) => {
  reset();
  const _id = row?.positionId || ids.value[0];
  const res = await getAppointment(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '�޸ĸ�λ��Ϣ';
};

/** �ύ��ť */
const submitForm = () => {
  tenantFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.positionId) {
        await updateAppointment(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addAppointment(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('�����ɹ�');
      dialog.visible = false;
      await getList();
    }
  });
};

/** ɾ����ť���� */
const handleDelete = async (row?: AppointmentVO) => {
  const _ids = row?.positionId || ids.value;
  await proxy?.$modal.confirm('�Ƿ�ȷ��ɾ����λidΪ"' + _ids + '"�������');
  loading.value = true;
  await delAppointment(_ids).finally(() => (loading.value = false));
  await getList();
  proxy?.$modal.msgSuccess('ɾ���ɹ�');
};

const handleSyncAppointment = async () => {
  // ����Ŀ��·��·��
  const targetPath = `/system/appointmentRequest/appointmentRequest/index/1`;
  // ʹ��·��ʵ���� push ����������ת
  router.push(targetPath);
};

/** ������ť���� */
const handleExport = () => {
  proxy?.download(
    'system/tenant/export',
    {
      ...queryParams.value
    },
    `tenant_${new Date().getTime()}.xlsx`
  );
};
const getPositionLabel = (positionValue) => {
  return positionMap[positionValue] || 'δְ֪λ';
};
onMounted(() => {
  getList();
});
</script>
