<template>
  <div class="p-2">
    <el-row :gutter="20">
      <el-col :lg="4" :xs="24" style="">
        <el-card shadow="hover">
          <el-input v-model="assessName" placeholder="请输入考核名称" prefix-icon="Search" clearable />

          <el-tree
            ref="assessTreeRef"
            node-key="id"
            :data="treeData"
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
        <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
          <div v-show="showSearch" class="mb-[10px]">
            <el-card shadow="hover">
              <el-form ref="queryFormRef" :model="userData.queryParams" :inline="true">
                <el-form-item label="受聘职称" prop="assessType">
                  <el-select v-model="userData.queryParams.teachingPosition" placeholder="请选择受聘职称" clearable>
                    <el-option label="教授" value="教授"></el-option>
                    <el-option label="助教" value="助教"></el-option>
                  </el-select>
                </el-form-item>
                <el-form-item>
                  <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
                  <el-button icon="Refresh" @click="resetQuery">重置</el-button>
                </el-form-item>
              </el-form>
            </el-card>
          </div>
        </transition>

        <el-card shadow="never">
          <el-table v-loading="loading" :data="assessDetailList" @selection-change="handleSelectionChange">
            <el-table-column v-if="true" label="单位" align="center" prop="organization" />
            <el-table-column label="教工编号" align="center" prop="staffId" />
            <el-table-column label="姓名" align="center" prop="name" />
            <el-table-column label="性别" align="center" prop="gender">
              <template #default="scope">
                <dict-tag :options="sys_user_sex" :value="scope.row.gender" />
              </template>
            </el-table-column>
            <el-table-column label="受聘职称" align="center" prop="teachingPosition" />
            <el-table-column label="考核状态" align="center" prop="assessStatus">
              <template #default="scope">
                <dict-tag :options="assess_detail_status" :value="scope.row.assessStatus" />
              </template>
              <!--          <template #default="scope">-->
              <!--            <el-tag :type="'info'">-->
              <!--              {{ scope.row.assessState }}-->
              <!--            </el-tag>-->
              <!--          </template>-->
            </el-table-column>
            <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
              <template #default="scope">
                <el-tooltip content="查看" placement="top">
                  <el-button
                    v-hasPermi="['assess:Assess:remove']"
                    link
                    type="primary"
                    icon="View"
                    @click="handleSyncAssessment(scope.row)"
                  ></el-button>
                </el-tooltip>
                <el-tooltip content="审核" placement="top">
                  <el-button v-hasPermi="['assess:Assess:remove']" link type="primary" icon="Document" @click="handleView(scope.row)"></el-button>
                </el-tooltip>
              </template>
            </el-table-column>
          </el-table>

          <pagination
            v-show="total > 0"
            v-model:page="userData.queryParams.pageNum"
            v-model:limit="userData.queryParams.pageSize"
            :total="total"
            @pagination="getList"
          />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup name="Assess" lang="ts">
import { listAssess, getAssess, delAssess, addAssess, updateAssess, assessTreeSelect } from '@/api/annualAssess/manage';
import { AssessVO, AssessQuery, AssessForm, assessDetailVO, TreeAssess } from '@/api/annualAssess/manage/types';
import { getAssessUser } from '@/api/annualAssess/detail';
import { useRoute } from 'vue-router';
import { AssessUserPageQuery, AssessUserVO } from '@/api/assess/detail/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { sys_user_sex } = toRefs<any>(proxy?.useDict('sys_user_sex'));
const { assess_detail_status } = toRefs<any>(proxy?.useDict('assess_detail_status'));

const assessDetailList = ref<AssessUserVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(false);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const router = useRoute();
const queryFormRef = ref<ElFormInstance>();
const AssessFormRef = ref<ElFormInstance>();
const assessName = ref('');
const assessId = ref('');
const assessOptions = ref<AssessVO[]>([]);
const assessTreeRef = ref<ElTreeInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const treeData = ref<TreeAssess[]>([]);

const issueDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: AssessForm = {
  id: undefined,
  assessType: undefined,
  startDate: undefined,
  endDate: undefined
};
const initUserData: AssessUserVO = {
  id: undefined,
  userId: undefined,
  detailId: undefined,
  staffId: undefined,
  gender: undefined,
  name: undefined,
  organization: undefined,
  assessStatus: undefined,
  teachingPosition: undefined
};
const userData = reactive<PageData<AssessUserVO, AssessUserPageQuery>>({
  form: { ...initUserData },
  queryParams: {
    teachingPosition: undefined,
    pageNum: 1,
    pageSize: 10,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '序号不能为空', trigger: 'blur' }]
  }
});

const data = reactive<PageData<AssessForm, AssessQuery>>({
  form: { ...initFormData },
  queryParams: {
    assessId: {},
    pageNum: 1,
    pageSize: 10,
    assessState: 1,
    assessType: undefined,
    startDate: undefined,
    endDate: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '序号不能为空', trigger: 'blur' }],
    assessType: [{ required: true, message: '考核类型不能为空', trigger: 'change' }],
    startDate: [{ required: true, message: '开始日期不能为空', trigger: 'blur' }],
    endDate: [{ required: true, message: '截止日期不能为空', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

//获取该考核下的所有用户信息
const getList = async () => {
  loading.value = true;
  const res = await getAssessUser(assessId.value, userData.queryParams);
  assessDetailList.value = res.rows;
  console.log(assessDetailList.value);
  total.value = res.total;
  loading.value = false;
};

const getSelectedList = async () => {
  const res = await listAssess(queryParams.value);
  assessOptions.value = res.rows;
  treeData.value = groupByStartDate(res.rows);
};

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
  issueDialog.visible = false;
};

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  AssessFormRef.value?.resetFields();
};

/** 搜索按钮操作 */
const handleQuery = () => {
  userData.queryParams.pageNum = 1;
  getList();
};

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

/** 多选框选中数据 */
const handleSelectionChange = (selection: AssessUserVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

const handleSyncAssessment = async (row: AssessVO) => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/annualAssess/fillOut/index`,
    query: {
      detailId: row.detailId,
      type: 'approval'
    }
  });
};

const groupByStartDate = (assess: AssessVO[]) => {
  // 定义根节点（固定写死）
  const rootNode: TreeAssess = {
    id: 0,
    label: '考核列表', // 根节点名称
    children: []
  };

  assess.forEach((oneAssess) => {
    // 添加叶子节点
    rootNode.children.push({
      id: oneAssess.id, // 叶子节点的 id
      label: oneAssess.assessName, // 叶子节点的名称
      assessId: oneAssess.id,
      children: []
    });
  });

  return [rootNode];

  // // 用于存储分组后的数据
  // const result: Record<string, TreeAssess> = {};
  //
  // assess.forEach((oneAssess) => {
  //   const assessName = oneAssess.assessName; // 根据考核名称进行分组
  //
  //   // 如果该分组节点不存在，则创建一个新的组节点
  //   if (!result[assessName]) {
  //     result[assessName] = {
  //       id: 1, // 组节点的 id
  //       label: assessName, // 组节点的名称
  //       children: [] // 组节点的子节点（叶子节点）
  //     };
  //   }
  //
  //   // 添加叶子节点
  //   result[assessName].children.push({
  //     id: oneAssess.id, // 叶子节点的 id
  //     label: oneAssess.assessDescription // 叶子节点的名称
  //   });
  // });
  //
  // // 将所有分组的节点添加到根节点
  // rootNode.children = Object.values(result);
  // return rootNode;
};

/** 查询部门下拉树结构 */
// const getTreeSelect = async () => {
//   const res = await assessTreeSelect();
//   assessOptions.value = res.data;
// };

/** 通过条件过滤节点  */
const filterNode = (value: string, data: any) => {
  if (!value) return true;
  return data.label.indexOf(value) !== -1;
};
/** 根据名称筛选部门树 */
watchEffect(
  () => {
    assessTreeRef.value?.filter(assessName.value);
  },
  {
    flush: 'post' // watchEffect会在DOM挂载或者更新之前就会触发，此属性控制在DOM元素更新后运行
  }
);

/** 节点单击事件 */
const handleNodeClick = (data) => {
  if (!data.children || data.children.length === 0) {
    assessId.value = data.id;
    getList();
  }
};

onMounted(() => {
  // getTreeSelect();
  getSelectedList();
  // getList();
});
</script>

<style>
/* 给el-card添加按钮样式 */
.card-as-button {
  cursor: pointer; /* 鼠标悬停时显示为可点击的手形图标 */
  border: 1px solid #dcdfe6; /* 边框 */
  border-radius: 5px; /* 圆角 */
  transition: all 0.3s ease; /* 添加过渡效果 */
}

.card-as-button:hover {
  background-color: #f5f7fa; /* 悬浮时改变背景色 */
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1); /* 添加阴影效果 */
}

.card-as-button:active {
  background-color: #e4e7ed; /* 按下时的背景颜色 */
}
</style>
