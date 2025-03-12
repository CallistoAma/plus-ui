<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="search">
        <el-form ref="queryFormRef" :model="queryParams" :inline="true">
          <el-form-item label="用户" prop="userId">
            <el-select v-model="queryParams.userId" placeholder="请选择用户" clearable @change="handleQuery">
              <el-option
                v-for="user in userOptions"
                :key="user.userId"
                :label="user.nickName"
                :value="user.userId">
              </el-option>
            </el-select>
          </el-form-item>

          <el-form-item label="成果标题" prop="achTitle">
            <el-input v-model="queryParams.achTitle" placeholder="请输入成果标题" clearable @change="handleQuery"/>
          </el-form-item>
          <el-form-item label="部门" prop="deptId">
            <el-tree-select
              v-model="queryParams.deptId"
              :data="deptOptions"
              :props="{ value: 'id', label: 'label', children: 'children' }"
              value-key="id"
              placeholder="请选择部门"
              check-strictly
              clearable
              @change="handleQuery"
            />
          </el-form-item>
          <el-form-item label="成果类型" prop="achType">
            <el-select v-model="queryParams.achType" placeholder="请选择成果类型" clearable @change="handleQuery">
              <el-option label="论文" :value="0"></el-option>
              <el-option label="标准" :value="1"></el-option>
              <el-option label="专利" :value="2"></el-option>
              <el-option label="获奖" :value="3"></el-option>
              <el-option label="指南" :value="4"></el-option>
              <el-option label="专著" :value="5"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="匹配来源" prop="dataSource">
            <el-select v-model="queryParams.dataSource" placeholder="请选择匹配来源" clearable @change="handleQuery">
              <el-option label="系统处理" :value="0"></el-option>
              <el-option label="用户处理" :value="1"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
            <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
    </transition>

    <el-card shadow="hover">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" plain icon="Plus" @click="openNewUserDialog">新增用户关联</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="achUserList">
        <el-table-column type="selection" width="55" align="center" fixed/>
        <el-table-column label="数据标题" align="center" prop="achTitle" width="300"/>
        <el-table-column label="涉及作者" align="center" prop="allAuthors" width="400"/>
        <el-table-column label="匹配来源" align="center" prop="dataSource">
          <template #default="scope">
            {{ scope.row.dataSource === 1 ? '用户处理' : '系统处理' }}
          </template>
        </el-table-column>
        <el-table-column label="成果类型" align="center" prop="achType">
          <template #default="scope">
            {{ getAchTypeLabel(scope.row.achType) }}
          </template>
        </el-table-column>
        <el-table-column label="所属个人" align="center" prop="userIds" width="250">
          <template #default="scope">
            <div>
              <el-tag
                v-for="userId in scope.row.userIds"
                :key="userId"
                type="success"
                size="small"
                style="margin: 2px;"
              >
                {{ getUserName(userId) }}
              </el-tag>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="所属部门" align="center" prop="deptIds" width="250">
          <template #default="scope">
            <div>
              <el-tag
                v-for="deptId in scope.row.deptIds"
                :key="deptId"
                type="warning"
                size="small"
                style="margin: 2px;"
              >
                {{ getDeptName(deptId) }}
              </el-tag>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="操作" align="center" width="200" class-name="small-padding fixed-width" fixed="right">
          <template #default="scope">
            <el-button type="primary" icon="Edit" @click="handleUpdate(scope.row)" link size="small">修改关联信息
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize"
                  :total="total" @pagination="getList"/>
    </el-card>

    <!-- 修改对话框 -->
    <el-dialog v-model="formDialog.visible" :title="formDialog.title" width="800px" append-to-body>
      <el-form :model="achUserForm" label-width="120px">
        <el-form-item label="数据标题">
          <el-input v-model="achUserForm.achTitle" readonly></el-input>
        </el-form-item>
        <el-form-item label="涉及作者">
          <el-input v-model="achUserForm.allAuthors" readonly type="textarea" :rows=5></el-input>
        </el-form-item>
        <el-form-item label="所属个人">
          <el-select v-model="achUserForm.userIds" multiple clearable>
            <el-option
              v-for="user in userOptions"
              :key="user.userId"
              :label="user.nickName"
              :value="user.userId">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="所属部门">
          <el-tree-select
            v-model="achUserForm.deptIds"
            :data="deptOptions"
            :props="{ value: 'id', label: 'label', children: 'children' }"
            value-key="id"
            check-strictly
            multiple
            clearable
          />
        </el-form-item>
        <el-form-item label="成就类型">
          <el-select v-model="achUserForm.achType" placeholder="请选择果类型" disabled>
            <el-option label="论文" :value="0"></el-option>
            <el-option label="标准" :value="1"></el-option>
            <el-option label="专利" :value="2"></el-option>
            <el-option label="获奖" :value="3"></el-option>
            <el-option label="指南" :value="4"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="formDialog.visible=false">取消</el-button>
        <el-button type="primary" @click="submit">确认</el-button>
      </template>

    </el-dialog>

    <!-- 新增用户关联对话框 -->
    <el-dialog v-model="newUserDialog.visible" :title="newUserDialog.title" width="1400px" append-to-body>
      <el-form :model="newUserForm" label-width="120px">
        <el-form-item label="截止时间之后">
          <el-date-picker
            v-model="beginTime"
            placeholder="选择截止时间"
            type="datetime"
            value-format="YYYY-MM-DD HH:mm:ss"
            disabled
          />
          <!--          <el-button type="primary" @click="confirmBeginTime">确认截止时间</el-button>-->
        </el-form-item>

        <el-form-item label="新增用户">
          <el-select v-model="newUserForm.userId" placeholder="请选择用户" clearable style="width: 85%;" multiple>
            <el-option v-for="user in newUserOptions" :key="user.userId" :label="user.nickName"
                       :value="user.userId"></el-option>
          </el-select>
          <el-button style="margin-left: 15px" type="primary" @click="getMatch">分析</el-button>
        </el-form-item>
        <el-form-item label="成果匹配数据">
          <el-table :data="newUserForm.matchData" stripe empty-text="暂无匹配数据！">
            <el-table-column type="selection" width="55" align="center" fixed/>
            <el-table-column label="数据标题" align="center" prop="achTitle" width="200"/>
            <el-table-column label="涉及作者" align="center" prop="allAuthors" width="250"/>
            <el-table-column label="成果类型" align="center" prop="achType">
              <template #default="scope">
                {{ getAchTypeLabel(scope.row.achType) }}
              </template>
            </el-table-column>
            <el-table-column label="所属个人" align="center" prop="username">
              <template #default="scope">
                <div>
                  <el-tag
                    v-for="userId in scope.row.userIds"
                    :key="userId"
                    type="success"
                    size="small"
                    style="margin: 2px;"
                  >
                    {{ getUserName(userId) }}

                  </el-tag>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="所属部门" align="center" prop="deptName">
              <template #default="scope">
                <div>
                  <el-tag
                    v-for="deptId in scope.row.deptIds"
                    :key="deptId"
                    type="warning"
                    size="small"
                    style="margin: 2px;"
                  >
                    {{ getDeptName(deptId) }}
                  </el-tag>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" width="200" class-name="small-padding fixed-width"
                             fixed="right">
              <template #default="scope">
                <el-button type="primary" icon="Edit" @click="openEditMatchDialog(scope.row)" link size="small">修改匹配信息
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="newUserDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="confirmNewUserMatch">确认</el-button>
      </template>
    </el-dialog>

    <!-- 修改匹配信息对话框 -->
    <el-dialog v-model="editMatchDialog.visible" title="修改匹配信息" width="800px">
      <el-form :model="tempMatchData" label-width="120px">
        <el-form-item label="数据标题">
          <el-input v-model="tempMatchData.achTitle" readonly></el-input>
        </el-form-item>
        <el-form-item label="涉及作者">
          <el-input v-model="tempMatchData.allAuthors" readonly type="textarea" :rows="5"></el-input>
        </el-form-item>
        <el-form-item label="所属个人">
          <el-select v-model="tempMatchData.userIds" clearable multiple>
            <el-option
              v-for="user in userOptions"
              :key="user.userId"
              :label="user.nickName"
              :value="user.userId">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="所属部门">
          <el-tree-select
            v-model="tempMatchData.deptIds"
            :data="deptOptions"
            :props="{ value: 'id', label: 'label', children: 'children' }"
            value-key="id"
            check-strictly
            clearable
            multiple
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="editMatchDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="confirmEditMatch">确认</el-button>
      </template>
    </el-dialog>


  </div>
</template>

<script setup lang="ts">
import {ElDatePicker, ElForm, ElFormItem} from 'element-plus';
import {onMounted, reactive, ref} from 'vue';
import api from '@/api/system/user';

import {addAchUser, analyseAchUsers, getAchUserList,updateAchUser} from "@/api/achievement";
import dayjs from 'dayjs';
import {DeptVO} from "@/api/system/dept/types";
import {UserVO} from "@/api/system/user/types";
import {updateConfigByKey} from "@/api/system/config";

const {proxy} = getCurrentInstance() as ComponentInternalInstance;

const achUserList = ref([]);
const loading = ref(true);
const showSearch = ref(true);
const total = ref(0);
const deptOptions = ref<DeptVO[]>([]);
const userOptions = ref<UserVO[]>([]);

const queryFormRef = ref(ElForm);
const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  userId: "",
  achTitle: "",
  deptId: "",
  achType: null,
  dataSource: null
});

const formDialog = reactive({
  visible: false,
  title: '查看详情'
});

const newUserDialog = reactive({
  visible: false,
  title: '新增用户关联'
});
const newUserForm = reactive({
  userId: null,
  matchData: []
});
const newUserOptions = ref([]);

const editMatchDialog = reactive({
  visible: false,
  title: '修改匹配信息',
});

const tempMatchData = ref({
  achTitle: undefined,
  achType: undefined,
  username: undefined,
  deptName: undefined,
  allAuthors: undefined,
  userId: undefined,
  deptId: undefined,
  id: undefined,
  tempId: undefined,
  dataSource: undefined,
  userIds: undefined,
  deptIds: undefined,
});

const achUserForm = ref({
  achTitle: undefined,
  achType: undefined,
  userNames: undefined,
  deptNames: undefined,
  allAuthors: undefined,
  userIds: undefined,
  deptIds: undefined,
  id: undefined,
  tempId: undefined,
  dataSource: undefined,
  originDataId: undefined,
});
// 成就类型标签映射
const getAchTypeLabel = (achType: any) => {
  const labels = ["论文", "标准", "专利", "获奖", "指南"];
  return labels[achType] || "未知";
};

const getList = async () => {
  loading.value = true;
  const res = await getAchUserList(queryParams);
  achUserList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

/** 查询部门下拉树结构 */
const getTreeSelect = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
};
const getUserSelect = async () => {
  const res = await api.listUser();
  userOptions.value = res.rows;
};

const handleQuery = () => {
  queryParams.pageNum = 1;
  getList();
};

const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

const handleUpdate = async (row) => {
  formDialog.visible = true;
  formDialog.title = '修改关联信息';
  achUserForm.value = row;
};

const submit = async () => {
  formDialog.visible = false;
  if (achUserForm.value.id) {
    achUserForm.value.dataSource = 1 //修改的话需要设置为人工处理
    const res = await updateAchUser(achUserForm.value);
    if (res.code === 200) {
      await getList();
      ElMessage.success(res.msg);
    } else {
      ElMessage.error(res.msg);
    }
  }
};

const beginTime = ref('');
const endTime = dayjs().format('YYYY-MM-DD HH:mm:ss'); // 当前时间
const dateRange = ref([beginTime.value, endTime]);
const getBeginTime = () => {
  proxy?.getConfigKey('ach.relation.userTime').then((response) => {
    beginTime.value = response.data;
    dateRange.value = [response.data, endTime];
  });
};

const openNewUserDialog = async () => {
  newUserDialog.visible = true;
  // getBeginTime();
  //获取上次分析后的新增用户和匹配成果数据
  const res = await api.listUser(proxy?.addDateRange({}, dateRange.value));
  newUserOptions.value = res.rows;
  // 默认全选所有用户
  newUserForm.userId = newUserOptions.value.map(user => user.userId);
  newUserForm.matchData = [];
};
const getMatch = async () => {
  if (newUserOptions.value.length === 0) {
    newUserDialog.visible = false;
    ElMessage.error('当前截止时间所有用户已匹配完成，暂时未有新用户添加！');
    return;
  }
  // 筛选出选中的用户信息
  const selectedUsers = newUserOptions.value.filter(user =>
    newUserForm.userId.includes(user.userId)
  );
  const res = await analyseAchUsers(selectedUsers);
  if (res.data.length === 0) {
    await ElMessageBox.confirm(
      '当前没有匹配数据，是否关闭此对话框？',
      '提示',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }
    );
    newUserDialog.visible = false;
    return;
  }
  newUserForm.matchData = res.data;
};

const searchTree = (nodes, deptId) => {
  for (let node of nodes) {
    // 如果找到匹配的deptId，返回label
    if (node.id === deptId) return node.label;
    // 如果有children，递归搜索子节点
    if (node.children) {
      const result = searchTree(node.children, deptId);
      if (result) return result;
    }
  }
  return null;
};

const getDeptName = (deptId) => {
  // 递归搜索树节点
  const deptLabel = searchTree(deptOptions.value, deptId);
  return deptLabel || '未知';
};
const getUserName = (userId) => {
  const user = userOptions.value.find(user => user.userId === userId);
  return user ? user.nickName : '未知';
};

// 打开修改匹配信息对话框
const openEditMatchDialog = (row) => {
  editMatchDialog.visible = true;
  tempMatchData.value = row; // 临时存储当前行数据
};

// 确认修改并更新前端数据
const confirmEditMatch = async () => {
  // 通过 tempId 查找 matchData 中的对应条目并更新
  const index = newUserForm.matchData.findIndex(item => item.tempId === tempMatchData.value.tempId);
  if (index !== -1) {
    newUserForm.matchData[index] = tempMatchData.value; // 更新前端数据
  }
  await nextTick(); // 等待 DOM 更新
  editMatchDialog.visible = false; // 关闭对话框
};

// 确认并提交
const confirmNewUserMatch = async () => {
  if (newUserOptions.value.length === 0) {
    newUserDialog.visible = false;
    ElMessage.error('当前截止时间所有用户已匹配完成，暂时未有新用户添加！');
    return;
  }
  if (newUserForm.matchData.length === 0) {
    ElMessage.error('请先分析数据');
    return;
  }
  //需要将newUserForm.matchData的所有dataSource改为1也就是用户处理
  newUserForm.matchData.forEach(item => {
    item.dataSource = 1;
  });
  const res = await addAchUser(newUserForm.matchData);
  if (res.code === 200) {
    //同时修改时间配置为当前提交时间-1h 防止其他人员在提交同时添加新用户下次计算不上 其实减去10分钟左右都可以 但为了保险起见 还是减去1h
    let userTime = dayjs().subtract(1, 'hour').format('YYYY-MM-DD HH:mm:ss');
    const resTime = await updateConfigByKey('ach.relation.userTime', userTime);
    if (resTime.code === 200) {
      getBeginTime();
    }
    await getList();
    ElMessage.success(res.msg);
  } else {
    ElMessage.error(res.msg);
  }
  newUserDialog.visible = false;
};
onMounted(() => {
  getTreeSelect(); // 初始化部门数据
  getUserSelect();
  getList();
  getBeginTime();
});
</script>
