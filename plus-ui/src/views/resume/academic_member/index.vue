<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form :model="queryParams" ref="queryFormRef" :inline="true" label-width="100px">
            <el-form-item label="单位" prop="organization">
              <el-input v-model="queryParams.organization" placeholder="请输入单位" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="科室" prop="dept">
              <el-tree-select
                v-model="queryParams.dept"
                :data="treeData"
                placeholder="请选择科室"
                filterable
                clearable
                @keyup.enter="handleQuery"
              />
            </el-form-item>
            <el-form-item label="姓名" prop="name">
              <el-input v-model="queryParams.name" placeholder="请输入姓名" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
              <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </div>
    </transition>

    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <span style="margin-right: 15px">已选:{{ ids.length }}</span>
          </el-col>
          <el-col :span="1.5">
            <el-button type="primary" plain icon="Plus" @click="handleAdd()">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="dictMultiple" @click="handleDelete()">删除</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>
      <el-table ref="memberRef" v-loading="loading" :data="memberList" @selection-change="handleAwardSelectionChange" :default-sort="defaultSort" @sort-change="handleSortChange">
        <el-table-column type="selection" width="55" align="center" fixed />
        <el-table-column label="单位" align="center" prop="organization" sortable="custom" :sort-orders="['descending', 'ascending']" />
        <el-table-column label="科室" align="center" prop="dept" sortable="custom" :sort-orders="['descending', 'ascending']" />
        <el-table-column label="姓名" align="center" width="200" prop="name" sortable="custom" :sort-orders="['descending', 'ascending']" />
        <el-table-column label="电话" align="center" width="150" prop="telephone" />
        <el-table-column label="邮箱" align="center" prop="email" />

        <el-table-column label="操作" align="center" width="200" class-name="small-padding fixed-width" fixed="right">
          <template #default="scope">
            <el-button @click="handleUpdate(scope.row)" link type="primary" size="small">修改</el-button>
            <el-button @click="handleDelete(scope.row)" link type="primary" size="small">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" v-model:page="pageParams.pageNum" v-model:limit="pageParams.pageSize" :total="total" @pagination="getList" />
    </el-card>

    <!--    添加或修改对话框-->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="1200px" append-to-body>
      <el-form ref="modifyFormRef" :model="modifyForm" :rules="rules" align-center label-width="180px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="姓名" prop="name">
              <el-autocomplete v-model="modifyForm.name" :fetch-suggestions="querySearchAsync" placeholder="请填写姓名" @select="handleSelect" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="电话" prop="telephone">
              <el-input v-model="modifyForm.telephone" placeholder="电话" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="单位" prop="organization">
              <el-input disabled v-model="modifyForm.organization" placeholder="单位" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="科室" prop="dept">
              <el-input disabled v-model="modifyForm.dept" placeholder="科室" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="modifyForm.email" placeholder="邮箱" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确认</el-button>
          <el-button @click="cancel">取消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
import { MemberVO,memberQuery } from '@/api/resume/academic_member/types';
import {getInfo, getInfoByRole, getRoleIds} from '@/api/project/projectList/index';
import { listDept, getDept } from '@/api/system/dept';
import { listMember, addMemberData, updateMemberData, delMemberData } from '@/api/resume/academic_member/index';
const router = useRouter();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const loading = ref(false);
const buttonLoading = ref(false);
const showSearch = ref(true);
const ids = ref<Array<number>>([]);
const dictSingle = ref(true);
const dictMultiple = ref(true);
const total = ref(0);
const options = ref([]); // 存储接口返回的选项数据
const memberRef = ref<ElFormInstance>();
const queryFormRef = ref<ElFormInstance>();
const modifyFormRef = ref<ElFormInstance>();
const detailFormRef = ref<ElFormInstance>();
const memberList = ref<MemberVO[]>([]);
const defaultSort = ref<any>({ prop: 'organization', order: 'descending' });
const pageParams = ref({
  pageSize: 10,
  pageNum: 1,
  orderByColumn: defaultSort.value.prop,
  isAsc: defaultSort.value.order
});
const queryParams = ref<memberQuery>({
  organization: '',
  dept: '',
  name: ''
});
const modifyForm = ref({
  id: '',
  userId: '',
  organization: '',
  dept: '',
  name: '',
  telephone: '',
  email: ''
});
const rules = ref({
  name: { required: { value: true, message: '姓名必填', trigger: 'blur' } },
  organization: { required: { value: true, message: '单位必填', trigger: 'blur' } },
  dept: { required: { value: true, message: '科室必填', trigger: 'blur' } },
  email: { type: 'email', message: '请输入有效的邮箱地址', trigger: ['blur', 'change'] },
  telephone: { pattern: /^[0-9]{10,11}$/, message: '请输入有效的电话', trigger: ['blur', 'change'] }
});
const dialog = reactive({
  visible: false,
  title: ''
});
const detailDialog = reactive<DialogOption>({
  visible: false,
  title: '数据详情'
});

const getList = async () => {
  loading.value = true;
  const res = await listMember(queryParams.value, pageParams.value);
  memberList.value = res.data.records;
  total.value = res.data.total;
  loading.value = false;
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
//搜索按钮操作
const handleQuery = () => {
  pageParams.value.pageNum = 1;
  getList();
};
//重置按钮操作
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
  pageParams.value.pageNum = 1;
  memberList.value?.sort(defaultSort.value.prop, defaultSort.value.order);
};
//新增数据
const handleAdd = () => {
  dialog.visible = true;
  dialog.title = '添加学术委员';
  nextTick(() => {
    reset();
  });
};
// 修改数据
const handleUpdate = (row?: any) => {
  dialog.visible = true;
  dialog.title = '修改学术委员';
  nextTick(async () => {
    reset();
    // 对 row 进行深拷贝，避免引用问题
    modifyForm.value = JSON.parse(JSON.stringify(row));
    console.log(modifyForm.value);
  });
};
// 异步查询函数，用于搜索并返回 nickName 列表
const querySearchAsync = async (queryString, callback) => {
  const suggestions = ref([]);
  if (!queryString) {
    callback([]); // 如果没有输入内容，返回空数组
    return;
  }

  try {
    // const res = await getInfo(queryParams.value, queryString);
    const stringArray = "学术委员";
    // 使用 split 方法将字符串分割成数组，逗号作为分隔符
    const roleIds=await getRoleIds(stringArray);
    const res = await getInfoByRole(queryParams.value, queryString,roleIds.data);
    const users = res?.rows || [];
    // 构建建议列表
    suggestions.value = users
      .filter((user) => user?.nickName) // 过滤掉没有昵称的用户
      .map((user) => ({
        value: user.nickName, // 显示的用户名称
        label: user.nickName, // 自动完成显示的标签
        ...user // 扩展用户的其他属性
      }));
    callback(suggestions.value);
  } catch (error) {
    console.error('Error fetching user info:', error);
    callback([]); // 如果查询出错，也返回空数组
  }
};

// 选中选项后的回调
const handleSelect = (item) => {
  // 如果 modifyForm 存在且是对象
  if (modifyForm.value && typeof modifyForm.value === 'object') {
    // 直接更新 modifyForm 的属性
    Object.assign(modifyForm.value, {
      userId: item.userId,
      dept: item.deptName || '',
      telephone: item.phonenumber || '',
      email: item.email || '',
      organization: item.tenantName || '',
      name: item.value // 根据选中的 item 更新名称
    });
  } else {
    console.error('modifyForm 不是一个有效的对象');
  }
};

const submitForm = () => {
  modifyFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      console.log(modifyForm.value.id);
      if (modifyForm.value.id) {
        await updateMemberData(modifyForm.value).finally(() => (buttonLoading.value = false));
      } else {
        await addMemberData(modifyForm.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};
//删除数据
const handleDelete = async (row?: MemberVO) => {
  const _ids = row?.id !== undefined ? [row.id] : Array.isArray(ids.value) ? ids.value : [];
  console.log(_ids);
  await proxy?.$modal.confirm('是否确认删除记录编号为"' + _ids + '"的数据项？');
  await delMemberData(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};
//多选框选中数据
const handleAwardSelectionChange = (selection: MemberVO[]) => {
  ids.value = selection.map((item) => item.id);
  dictSingle.value = selection.length != 1;
  dictMultiple.value = !selection.length;
};
/** 排序触发事件 */
const handleSortChange = (column: any) => {
  pageParams.value.orderByColumn = column.prop;
  pageParams.value.isAsc = column.order;
  getList();
};
const reset = () => {
  modifyFormRef.value?.resetFields();
};
const cancel = () => {
  reset();
  dialog.visible = false;
};
onMounted(() => {
  getList();
  fetchOptions();
});
</script>
