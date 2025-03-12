<template>
  <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
    <div v-show="showSearch" class="search">
      <div v-show="deptNameLabel" class="flex gap-2" style="margin-bottom: 10px">
        <el-text class="mx-1">当前部门：</el-text>
        <el-tag closable type="primary" title="可查询当前部门及其以下部门的人员" @close="handleClose"> {{ deptNameLabel }}</el-tag>
      </div>
      <el-form ref="queryFormRef" class="query-form-inline" :model="queryForm" :rules="rules" :inline="true" label-width="68px">
        <!-- 姓名 -->
        <el-form-item label="姓名" prop="name">
          <el-input v-model="queryForm.name" placeholder="请输入姓名" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <!-- 职称 -->
        <el-form-item label="职称" prop="title">
          <el-input v-model="queryForm.title" placeholder="请输入职称" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <!-- 职务 -->
        <el-form-item label="职务" prop="position">
          <el-input v-model="queryForm.position" placeholder="请输入职务" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <!-- 研究方向 -->
        <el-form-item label="研究方向" prop="researchDirection">
          <el-input v-model="queryForm.researchDirection" placeholder="请输入研究方向" clearable @keyup.enter="handleQuery" />
        </el-form-item>

        <!-- 学位 -->
        <el-form-item label="学位" prop="degree" label-width="">
          <el-select v-model="queryForm.degree" placeholder="请选择学位">
            <el-option v-for="dict in resume_degee" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
          </el-select>
        </el-form-item>

        <!-- 是否获得GCP证书 -->
        <el-form-item label="GCP证书" prop="isGcp" label-width="" class="cond-item">
          <el-select v-model="queryForm.isGcp" placeholder="是否获得GCP证书">
            <el-option v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
          </el-select>
        </el-form-item>
        <!-- 是否参加GCP知识培训 -->
        <el-form-item label="GCP知识培训" prop="isGcpTrain" label-width="" class="cond-item">
          <el-select v-model="queryForm.isGcpTrain" placeholder="是否参加GCP知识培训">
            <el-option v-for="dict in member_yes_no" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
          </el-select>
        </el-form-item>

        <!-- 搜索和重置按钮 -->
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="handleReset">重置</el-button>
        </el-form-item>

        <!-- 年龄 -->
        <el-form-item label="年龄" prop="ageBeg" style="margin-right: 10px">
          <el-input
            v-model.number="queryForm.ageBeg"
            type="number"
            style="width: 110px"
            placeholder="请输入年龄"
            clearable
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item style="margin-right: 10px"> 至 </el-form-item>
        <el-form-item prop="ageEnd">
          <el-input
            v-model.number="queryForm.ageEnd"
            type="number"
            style="width: 110px"
            placeholder="请输入年龄"
            clearable
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <!-- 奖项名称 -->
        <el-form-item label="奖项名称" prop="awardName">
          <el-input v-model="queryForm.awardName" placeholder="请输入奖项名称" clearable @keyup.enter="handleQuery" />
        </el-form-item>
      </el-form>
    </div>
  </transition>
</template>
<script setup lang="ts">
import { ref, reactive } from 'vue';
import { UserQueryDto } from '@/api/resume/achList/types';
import { ElForm, FormRules } from 'element-plus';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { member_yes_no } = toRefs<any>(proxy?.useDict('member_yes_no')); //是否
const { resume_degee } = toRefs<any>(proxy?.useDict('resume_degee')); //学位
const showSearch = ref(true);
const queryFormRef = ref<InstanceType<typeof ElForm>>();
const queryForm = reactive(<UserQueryDto>{
  name: '',
  researchDirection: '',
  position: '',
  title: '',
  birth: '',
  isGcp: '',
  isGcpTrain: '',
  degree: '',
  awardName: '', // 奖项名称
  orderByColumn: '',
  orderByType: '',
  ageBeg: undefined,
  ageEnd: undefined
});
const props = defineProps(['deptName']);
// 接收的属性转为响应式
const deptNameLabel = toRef(props, 'deptName');

// 年龄验证
const checkAge = (rule: any, value: any, callback: any) => {
  if (!value) {
    return callback();
  }
  if (!Number.isInteger(value)) {
    callback(new Error('请输入数字'));
  } else {
    if (value < 20) {
      callback(new Error('输入年龄不小于20岁'));
    } else if (queryForm.ageBeg && queryForm.ageEnd && queryForm.ageBeg > queryForm.ageEnd) {
      callback(new Error('输入的起始年龄不大于结束年龄'));
    } else {
      callback();
    }
  }
};
// 年龄验证规则
const rules = reactive<FormRules<typeof queryForm>>({
  ageBeg: [{ validator: checkAge, trigger: 'blur' }],
  ageEnd: [{ validator: checkAge, trigger: 'blur' }]
});

const emit = defineEmits(['on-query', 'on-reset', 'on-close']);
const handleQuery = async () => {
  await queryFormRef.value?.validate();
  emit('on-query', queryForm);
};
const handleReset = () => {
  queryFormRef.value?.resetFields();
  emit('on-reset', queryForm);
};
const handleClose = () => {
  emit('on-close');
};
</script>
<style lang="scss" scoped>
.query-form-inline .el-input {
  --el-input-width: 220px;
}

.query-form-inline .el-date-picker {
  --el-date-editor-width: 220px;
}

.query-form-inline .el-select {
  --el-select-width: 220px;
}
.cond-item::v-deep(.el-form-item__label) {
  line-height: 16px !important;
}
</style>
