<template>
  <div class="p-2">
    <el-card v-loading="loading" style="padding: 20px 50px; flex: 1">
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <div class="dialog-footer" v-show="!isAllView">
          <el-button type="primary" @click="updateForm()">保存</el-button>
          <el-button @click="cancel">取消编辑</el-button>
        </div>
        <el-button v-if="route?.query?.memberRole === '0' && isAllView" type="primary" @click="editMember()">编辑</el-button>
        <el-button @click="goBack()">返回</el-button>
      </div>
      <h3 style="text-align: center">成员信息</h3>
      <el-form
        ref="memberFormRef"
        :model="projectInfo.memberList"
        label-width="auto"
        :rules="rules"
        :disabled="isAllView"
        style="height: 100%; flex-grow: 1"
      >
        <el-row :gutter="20" v-for="(member, index) in projectInfo.memberList" :key="index">
          <!-- <el-col :span="8">
            <el-form-item label="是否院内人员" :prop="`[${index}].isInner`">
              <el-radio-group v-model="member.isInner" :disabled="index === 0" @change="handleInnerChange(index)">
                <el-radio v-for="dict in initiated_by_hospital1" :key="dict.value" :value="Number(dict.value)">
                  {{ dict.label }}
                </el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col> -->
          <el-col :span="6">
            <el-form-item label="姓名" :prop="`[${index}].name`" label-width="30%">
              <el-autocomplete
                :disabled="index === 0"
                v-model="member.name"
                :fetch-suggestions="(queryString, callback) => querySearchAsync(queryString, callback, member)"
                placeholder="请填写姓名"
                @select="handleSelect"
                @input="handleNameChange(index, member)"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="角色" :prop="`[${index}].role`" label-width="30%">
              <el-select v-model="member.role" :disabled="index === 0 || index === 1" placeholder="请选择角色">
                <el-option v-show="index === 0" label="项目负责人" :value="0" />
                <el-option v-show="index === 1" label="项目联系人" :value="1" />
                <el-option label="项目成员" :value="2" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单位" :prop="`[${index}].organization`" label-width="40%">
              <el-input v-model="member.organization" placeholder="请填写单位" disabled />
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="科室" :prop="`[${index}].dept`" label-width="40%">
              <el-input v-model="member.dept" :data="treeData" placeholder="请选择科室" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="电话" :prop="`[${index}].telephone`" label-width="30%">
              <el-input v-model="member.telephone" placeholder="请填写电话" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="邮箱" :prop="`[${index}].email`" label-width="30%">
              <el-input v-model="member.email" placeholder="请填写邮箱" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否获得GCP证书" :prop="`[${index}].isGcp`" label-width="40%">
              <el-select :disabled="member.isInner == YesOrNoEnum.Yes" v-model="member.isGcp">
                <el-option disabled v-for="dict in initiated_by_hospital1" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否学术委员" :prop="`[${index}].isAcademic`" label-width="40%">
              <el-select v-model="member.isAcademic" :disabled="member.isInner == YesOrNoEnum.Yes">
                <el-option disabled v-for="dict in initiated_by_hospital1" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目分工" prop="assignment" label-width="15%">
              <el-input v-model="member.assignment" type="textarea" :rows="2" placeholder="请填写项目分工" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item v-show="member.status" label="成员状态" :prop="`[${index}].status`" label-width="40%">
              <el-select disabled v-model="member.status">
                <el-option v-for="dict in project_merber_status" :key="dict.value" :label="dict.label" :value="Number(dict.value)" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" icon="Plus" @click="addMemberAtIndex(index)" justify="center"></el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-show="member.role !== 0 && member.role !== 1" type="danger" icon="Delete" @click="removeMember(index)"></el-button>
          </el-col>
          <el-divider border-style="dashed" />
        </el-row>
      </el-form>
    </el-card>
  </div>
</template>
<script setup lang="ts">
import { ProjectInfoVo } from '@/api/project/projectList/types';
import { ProjectMemberListVo } from '@/api/project/projectList/types';
import { YesOrNoEnum } from '@/api/project/types';
import { getInfo, getMemberData, updateMemberData, addMemberData, delMemberData } from '@/api/project/projectList/index';
import { MemberVO } from '@/api/resume/academic_member/types';
import { listDept, getDept } from '@/api/system/dept';
import { status } from 'nprogress';
const memberFormRef = ref<ElFormInstance>();
const routeParams = ref({ projectId: 0 });
const loading = ref(false);
const isView = ref(true);
const isAllView = ref(true);
const router = useRouter();
const route = useRoute();
const options = ref([]); // 存储接口返回的选项数据
const memberRole = route.query.memberRole;
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { initiated_by_hospital1 } = toRefs<any>(proxy?.useDict('initiated_by_hospital1')); //我院发起
const { project_merber_status } = toRefs<any>(proxy?.useDict('project_merber_status')); //成员状态
const queryParams = ref<Record<string, any>>({
  pageNum: 1,
  pageSize: 10,
  userName: '',
  nickName: '',
  taskId: ''
});
const projectInfo = reactive<ProjectInfoVo>({
  memberList: [
    {
      id: '',
      projectId: '',
      isInner: '',
      userId: '',
      role: '',
      organization: '',
      dept: '',
      name: '',
      telephone: '',
      email: '',
      isGcp: '',
      isAcademic: '',
      assignment: ''
    }
  ]
});
const rules = computed(() => {
  const memberRules = {};
  projectInfo.memberList.forEach((member, index) => {
    // (memberRules[`[${index}].isInner`] = [{ required: true, message: '请选择是否院内人员', trigger: 'change' }]),
    (memberRules[`[${index}].isGcp`] = [{ required: true, message: '请选择是否获得GCP证书', trigger: 'change' }]),
      (memberRules[`[${index}].isAcademic`] = [{ required: true, message: '请选择是否学术委员', trigger: 'change' }]),
      (memberRules[`[${index}].role`] = [{ required: true, message: '请选择角色', trigger: 'change' }]),
      (memberRules[`[${index}].organization`] = [{ required: true, message: '单位必填', trigger: 'change' }]),
      (memberRules[`[${index}].dept`] = [{ required: true, message: '科室必填', trigger: 'change' }]),
      (memberRules[`[${index}].name`] = [{ required: true, message: '姓名必填', trigger: 'blur' }]),
      (memberRules[`[${index}].email`] = [{ type: 'email', message: '请输入有效的邮箱地址', trigger: ['blur', 'change'] }]),
      (memberRules[`[${index}].telephone`] = [{ pattern: /^[0-9]{10,11}$/, message: '请输入有效的电话', trigger: ['blur', 'change'] }]);
  });

  return {
    ...memberRules
  };
});
const addMemberAtIndex = async (index) => {
  // 新增成员的占位对象
  const newMember = reactive<ProjectMemberListVo>({
    id: null,
    projectId: routeParams.value.id,
    isInner: YesOrNoEnum.Yes,
    userId: '',
    role: 2,
    organization: '',
    dept: '',
    name: '', // 假设用户将输入新成员的名称
    telephone: '',
    email: '',
    isGcp: '',
    isAcademic: '',
    assignment: ''
  });

  // 在成员列表中插入新成员
  projectInfo.memberList.splice(projectInfo.memberList.length + 1, 0, newMember);

  // 调用用户输入的名称查询成员信息
  if (newMember.name) {
    const userInfo = await queryMemberInfo(newMember.name);
    if (userInfo) {
      // 更新新成员的信息
      Object.assign(newMember, {
        userId: userInfo.userId,
        dept: userInfo.deptName || '',
        telephone: userInfo.phonenumber || '',
        email: userInfo.email || '',
        organization: userInfo.tenantName || ''
      });
    }
  }
};

//移除成员
const removeMember = async (index: number) => {
  if (projectInfo.memberList.length > 1) {
    await proxy?.$modal.confirm(`是否确认删除该成员？`);
    projectInfo.memberList.splice(index, 1);
    updateForm();
  }
};
/** 异步查询用户信息 */
const queryMemberInfo = async (memberName) => {
  try {
    const res = await getInfo(routeParams.value.id, memberName);
    return res?.data?.user || null;
  } catch (error) {
    return null;
  }
};
const treeData = ref([]); // 树形结构数据
// 将扁平数据转换为树结构的函数
const buildTree = (data: any[], parentId = 0) => {
  return data
    .filter((item) => item.parentId === parentId)
    .map((item) => ({
      value: item.deptName,
      label: item.deptName,
      director: item.deptId,
      children: buildTree(data, item.deptId)
    }));
};
// 获取数据并处理成树形结构
const fetchOptions = async () => {
  try {
    const res = await listDept(queryParams.value);
    options.value = res.data;
    treeData.value = buildTree(options.value); // 转换为树结构
  } catch (error) {
    console.error('获取数据失败：', error);
  }
};
// 异步查询函数，用于搜索并返回 nickName 列表
const querySearchAsync = async (queryString, callback, member) => {
  const suggestions = ref([]);
  if (!queryString) {
    callback([]); // 如果没有输入内容，返回空数组
    return;
  }
  try {
    const res = await getInfo(queryParams.value, queryString);
    const users = res?.rows || [];
    // 获取已存在的 userId 列表
    const existingUserIds = projectInfo.memberList.map((member) => member.userId);
    // 构建建议列表并过滤掉已存在的 userId
    suggestions.value = users
      .filter((user) => user?.nickName && !existingUserIds.includes(user.userId))
      .map((user) => ({
        value: user.nickName,
        label: user.nickName,
        ...user
      }));
    if (suggestions.value.length === 0) {
      ElMessage({
        message: users.length === 0 ? '查无相关人员' : '此成员已添加',
        type: 'warning'
      });
      // member.name = '';
    }
    callback(suggestions.value);
  } catch (error) {
    callback([]); // 如果查询出错，也返回空数组
  }
};

const handleNameChange = (index, member) => {
  // 清空相关信息
  member.organization = '';  
  member.dept = ''; 
  member.telephone = '';  
  member.email = '';  
  member.isGcp = '';  
  member.isAcademic = '';  
  member.assignment = '';  
  member.status = '';  
  member.userId = '';
};

// 选中选项后的回调
const handleSelect = (item) => {
  // 通过成员名更新项目成员信息
  const member = projectInfo.memberList?.find((m) => m.name === item.value);
  if (member) {
    Object.assign(member, {
      userId: item.userId,
      dept: item.deptName || '',
      telephone: item.phonenumber || '',
      email: item.email || '',
      organization: item.tenantName || '',
      isAcademic: item.isAcademic === 1 ? 1 : 0,
      isGcp: item.isGcp === 1 ? 1 : 0
    });
  }
};

//获取成员信息
let initialMemberData = []; // 用于存储初始渲染时的数据

const getMemberDataList = async () => {
  loading.value = true;
  try {
    const res = await getMemberData(routeParams.value.id);
    if (Array.isArray(res.data)) {
      // 存储初始渲染数据
      initialMemberData = res.data.map((member) => {
        return {
          id: member.id || '',
          projectId: member.projectId || routeParams.value.id,
          isInner: member.isInner == null ? '' : member.isInner,
          userId: member.userId || '',
          role: member.role == null ? '' : member.role,
          organization: member.organization || '',
          dept: member.dept || '',
          name: member.name || '',
          telephone: member.telephone || '',
          email: member.email || '',
          isGcp: member.isGcp == null ? '' : member.isGcp,
          isAcademic: member.isAcademic == null ? '' : member.isAcademic,
          assignment: member.assignment == null ? '' : member.assignment,
          status: member.status == null ? '' : member.status
        };
      });

      // 更新项目成员列表
      projectInfo.memberList = [...initialMemberData];
    }
  } catch (error) {
    console.error('Error fetching member data list:', error);
  }
  loading.value = false;
};
const handleInnerChange = (index) => {
  const member = projectInfo.memberList[index];
  if (member.isInner == YesOrNoEnum.No) {
    member.isAcademic = 0; // 如果不是院内人员，则学术委员设置为否
    member.isGcp = 0; // 如果不是院内人员，则GCP设置为否
  }
};
// 处理新增成员
const handleNewMembers = async (newMembers) => {
  return Promise.all(
    newMembers.map(async (member) => {
      try {
        console.log(member);

        const res = await addMemberData(member);
        if (res.code !== 200) {
          throw new Error(`成员 ${member.name} 新增失败`);
        }
      } catch (error) {
        throw error;
      }
    })
  );
};
// 处理更新成员
const handleUpdatedMembers = async (updatedMembers) => {
  return Promise.all(
    updatedMembers.map(async (member) => {
      try {
        const res = await updateMemberData(member);
        if (res.code !== 200) {
          throw new Error(`成员 ${member.name} 更新失败`);
        }
      } catch (error) {
        throw error;
      }
    })
  );
};
// 处理删除成员
const handleDeletedMembers = async (deletedMembers) => {
  return Promise.all(
    deletedMembers.map(async (member) => {
      try {
        const res = await delMemberData(routeParams.value.id, member.id); // 传递projectId和member.id进行删除
        getMemberDataList();
        if (res.code !== 200) {
          throw new Error(`成员 ${member.name} 删除失败`);
        } else {
        }
      } catch (error) {
        throw error;
      }
    })
  );
};
const editMember = () => {
  if (route?.query?.memberRole === '0') {
    isAllView.value = false;
  } else {
    proxy?.$modal.msgWarning('当前用户非项目负责人无操作权限');
  }
};
const updateForm = async () => {
  memberFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      const response = await getMemberData(routeParams.value.id);
      const existingMembers = Array.isArray(response.data) ? response.data : [];

      const existingMemberIds = existingMembers.map((member) => member.id);
      const currentMemberIds = projectInfo.memberList.map((member) => member.id);

      // 找出新增、删除和更新的成员
      const newMembers = projectInfo.memberList.filter((member) => !existingMemberIds.includes(member.id));
      const deletedMembers = existingMembers.filter((member) => !currentMemberIds.includes(member.id));
      const updatedMembers = projectInfo.memberList.filter((member) => existingMemberIds.includes(member.id));

      // 批量处理新增、删除和更新操作
      await Promise.all([handleNewMembers(newMembers), handleDeletedMembers(deletedMembers), handleUpdatedMembers(updatedMembers)]);

      getMemberDataList();
      proxy?.$modal.msgSuccess('操作成功');
    } else {
      proxy?.$modal.msgError('请检查表单信息！');
    }
  });
};

const reset = () => {
  projectInfo.memberList = [...initialMemberData]; // 仅保留初始渲染的数据
};

const cancel = () => {
  isAllView.value = true;
  reset(); // 取消时重置项目成员列表
};
//返回
const goBack = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.go(-1);
};
onMounted(() => {
  routeParams.value = proxy.$route.query;
  route.query.memberRole;
  getMemberDataList();
  fetchOptions();
});
</script>
