<template>
  <el-form ref="selfEvaluationFormRef" :model="form" :rules="rules" label-width="200px">
    <el-form-item label="个人思想政治表现、立德树人情况">
      <el-input
          v-model="form.politicalAndEducation"
          type="textarea"
          placeholder="请输入个人思想政治表现、立德树人情况"
          :rows="4"
      />
    </el-form-item>
<!--    自我评价-->
    <el-form-item label="学术专长及能力评价">
      <el-input
          v-model="form.academicExpertise"
          type="textarea"
          placeholder="请输入学术专长及能力评价"
          :rows="4"
      />
    </el-form-item>
    <el-form-item label="教学科研工作计划">
      <el-input
          v-model="form.researchPlan"
          type="textarea"
          placeholder="请输入教学科研工作计划"
          :rows="4"
      />
    </el-form-item>
    <el-form-item label="预期目标">
      <el-input
          v-model="form.expectedGoals"
          type="textarea"
          placeholder="请输入预期目标"
          :rows="4"
      />
    </el-form-item>
  </el-form>
  <el-row style="display: flex; justify-content: flex-end;">
    <el-button type="primary" @click="handleSyncSelfAppraise">保存</el-button>
  </el-row>
</template>


<script setup name="selfAppraise" lang="ts">
import { ref } from 'vue';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
import {addSelfAppraiseData, listSelfAppraise} from '@/api/appointmentRequest/selfAppraise';
  import { SelfAppraiseVO,SelfAppraiseQuery,SelfAppraiseForm } from '@/api/appointmentRequest/selfAppraise/types';
  import router from "@/router";
  import {listTenant} from "@/api/system/tenant";
  const personalInfoFormRef = ref(null);


  const rulestetst = ref({
  name: [
        { required: true, message: '请输入姓名', trigger: 'blur' }
          ]
  // 可以根据需要添加更多验证规则
});

  const appointmentList = ref<SelfAppraiseVO[]>([]);
  const packageList = ref<SelfAppraiseVO[]>([]);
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

      const initFormData: SelfAppraiseForm = {
        id: undefined,
        userid: undefined,
        positionid: undefined,
        politicalAndEducation: undefined,
        academicExpertise: undefined,
        researchPlan: undefined,
        expectedGoals: undefined,
        status: undefined,
        extJson: undefined,
        standby1: undefined
      };
      // 定义本地数据源映射
      const positionMap = {
        1: '教授',
        2: '副教授'
      };
      const data = reactive<PageData<SelfAppraiseForm,SelfAppraiseQuery>>({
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
        const res = await listSelfAppraise(queryParams.value);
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
      const handleStatusChange = async (row: SelfAppraiseVO) => {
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
      const handleSelectionChange = (selection: SelfAppraiseVO[]) => {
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
      const handleUpdate = async (row?: SelfAppraiseVO) => {
        reset();
        const _id = row?.positionId || ids.value[0];
        const res = await getSelfAppraise(_id);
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
              await updateSelfAppraise(form.value).finally(() => (buttonLoading.value = false));
            } else {
              await addSelfAppraise(form.value).finally(() => (buttonLoading.value = false));
            }
            proxy?.$modal.msgSuccess('操作成功');
            dialog.visible = false;
            await getList();
          }
        });
      };

      /** 删除按钮操作 */
      const handleDelete = async (row?: SelfAppraiseVO) => {
        const _ids = row?.positionId || ids.value;
        await proxy?.$modal.confirm('是否确认删除岗位id为"' + _ids + '"的数据项？');
        loading.value = true;
        await delSelfAppraise(_ids).finally(() => (loading.value = false));
        await getList();
        proxy?.$modal.msgSuccess('删除成功');
      };

      /** 同步租户套餐按钮操作 */
      const handleSyncTenantPackage = async (row: SelfAppraiseVO) => {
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
      const handleSyncSelfAppraise = async (row: SelfAppraiseVO) => {


        await addSelfAppraiseData(form.value).finally(() => (buttonLoading.value = false));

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
