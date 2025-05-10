<template>
  <el-row class="search" :gutter="32">
    <el-col :span="4">
      <div class="left box-s">
        <div class="left-header">
          <el-icon>
            <Promotion />
          </el-icon>
          <span style="margin-left:0.5rem;margin-right: 6rem;">资源类型</span>
          <el-button type="primary" class="r-btn" @click="addResourceVisible = true">新增资源类型</el-button>
        </div>
        <div class="left-content">
          <list-menu :resources="resourceList" v-model:resource="resource" @select="handleClickMenuItem"
            @edit="handleClickResourceEdit" @delete="handleClickResourceDelete" />
        </div>

        <el-dialog v-model="addResourceVisible" width="500" title="新增资源类型" append-to-body>
          <el-form :model="resourceReq" label-width="auto" style="max-width: 600px">
            <el-form-item label="资源名称：">
              <el-input v-model="resourceReq.name" />
            </el-form-item>
            <el-form-item label="资源名称缩写：">
              <el-input v-model="resourceReq.label" />
            </el-form-item>
            <el-form-item label="表名：">
              <el-input v-model="resourceReq.tableName" />
            </el-form-item>
          </el-form>
          <template v-slot:footer>
            <span class="dialog-footer">
              <el-button @click="addResourceVisible = false">取消</el-button>
              <el-button type="primary" @click="createResource">确认</el-button>
            </span>
          </template>
        </el-dialog>
        <el-dialog v-model="editResourceVisible" width="500" title="编辑资源类型" append-to-body>
          <el-form :model="resourceReq" label-width="auto" style="max-width: 600px">
            <el-form-item label="资源名称：">
              <el-input v-model="resourceReq.name" />
            </el-form-item>
            <el-form-item label="资源名称缩写：">
              <el-input v-model="resourceReq.label" />
            </el-form-item>
            <el-form-item label="表名：">
              <el-input v-model="resourceReq.tableName" />
            </el-form-item>
          </el-form>
          <template v-slot:footer>
            <span class="dialog-footer">
              <el-button @click="editResourceVisible = false">取消</el-button>
              <el-button type="primary" @click="editResource">确认</el-button>
            </span>
          </template>
        </el-dialog>
      </div>
    </el-col>
    <el-col :span="20">
      <div class="right box-s">
        <div class="right-header header">
          <span style="font-size: 30px;"> 定制化图表配置</span>
          <el-button type="primary" class="r-btn2" @click="editChartTypeDialog = true">编辑图表类型</el-button>
          <el-button type="primary" @click="openModal(null)" class="r-btn">新建图表配置</el-button>
        </div>
        <div class="right-table">
          <el-card class="page-card">
            <div class="page-content">
              <el-tabs v-model="activeTab1">
                <el-tab-pane label="普通图表配置" name="chartConfig1">
                  <div style="overflow-x: auto; width: 100%;">
                    <el-table :data="tableData" style="overflow-x: auto;" v-loading="loading" class="table fs-xl"
                      stripe>
                      <el-table-column type="index" label="序号" width="100" align="center" />
                      <el-table-column label="图表分类" prop="chartTypeLabel" />
                      <el-table-column label="图表类型" prop="chartItemLabel" />
                      <el-table-column label="自定义字段名称" prop="itemName" />
                      <el-table-column label="自定义图表标题" prop="titleName" />
                      <el-table-column label="字段" prop="fields">
                        <!-- 使用作用域插槽，row 是当前行的数据对象。 -->
                        <template v-slot="{ row }">
                          <el-tag v-for="(field, index) in row.fields" :title="field.label" style="margin-left: 3px"
                            :key="field.label + index">
                            {{ field.name }}
                          </el-tag>
                        </template>
                      </el-table-column>
                      <!-- <el-table-column label="是否需要分割" prop="splitBool" /> -->
                      <el-table-column label="分割符" prop="splitSymbol" />
                      <el-table-column label="默认数量" prop="limitNumber" />

                      <el-table-column label="维度" prop="dimensionsList">
                        <!-- 使用作用域插槽，row 是当前行的数据对象。 -->
                        <template v-slot="{ row }">
                          <el-tag v-for="(dimension, index) in row.dimensionsList" :title="dimension.label"
                            style="margin-left: 3px" :key="dimension.label + index">
                            {{ dimension.name }}
                          </el-tag>
                        </template>
                      </el-table-column>

                      <el-table-column fixed="right" label="操作">
                        <!-- scope 包含当前行的数据 -->
                        <template v-slot="scope">
                          <el-button type="primary" icon="el-icon-edit" circle
                            @click="handleClickTableBtn(scope.row, 'edit')" title="编辑" size="small"></el-button>
                          <el-button type="danger" icon="el-icon-delete" circle
                            @click="handleClickTableBtn(scope.row, 'delete')" title="删除" size="small"></el-button>
                        </template>
                      </el-table-column>
                    </el-table>
                  </div>
                </el-tab-pane>

                <el-tab-pane label="SQL图表配置" name="sqlConfig1">
                  <div style="overflow-x: auto; width: 100%;">
                    <el-table :data="sqlArgsData" style="overflow: auto;" v-loading="loading" class="table fs-xl"
                      stripe>
                      <el-table-column type="index" label="序号" width="100" align="center" />
                      <el-table-column label="类型" prop="typeLabel" />
                      <el-table-column label="图表分类" prop="chartTypeLabel" />
                      <el-table-column label="图表类型" prop="chartItemLabel" />
                      <el-table-column label="自定义图表标题" prop="titleName" />
                      <el-table-column label="维度" prop="dimensionsList">
                        <!-- 使用作用域插槽，row 是当前行的数据对象。 -->
                        <template v-slot="{ row }">
                          <el-tag v-for="(dimension, index) in row.dimensionsList" :title="dimension.label"
                            style="margin-left: 3px" :key="dimension.label + index">
                            {{ dimension.name }}
                          </el-tag>
                        </template>
                      </el-table-column>

                      <el-table-column label="算法执行API" prop="algorithmUrl" />
                      <el-table-column label="sql执行语句" prop="executeSql" />
                      <!-- <el-table-column label="是否需要分割" prop="splitBool" /> -->
                      <el-table-column fixed="right" label="操作">
                        <!-- scope 包含当前行的数据 -->
                        <template v-slot="scope">
                          <el-button type="primary" icon="el-icon-edit" circle
                            @click="handleClickTableBtn(scope.row, 'edit')" title="编辑" size="small"></el-button>
                          <el-button type="danger" icon="el-icon-delete" circle
                            @click="handleClickTableBtn(scope.row, 'delete')" title="删除" size="small"></el-button>
                        </template>
                      </el-table-column>
                    </el-table>
                  </div>

                </el-tab-pane>
              </el-tabs>
            </div>
          </el-card>

          <!-- 对话框组件，用于新建或编辑任务的表单。 -->
          <el-dialog v-model="modal.visible" width="55%">
            <template #header>
              <el-tabs v-model="activeTab2">
                <el-tab-pane :label="chartConfigLabel" name="chartConfig2">
                </el-tab-pane>
                <el-tab-pane :label="sqlConfigLabel" name="sqlConfig2">
                </el-tab-pane>
              </el-tabs>
            </template>
            <template v-if="activeTab2 === 'sqlConfig2'">
              <sqlPanel :loading="loading" :resource="resource" :operationName="operationName" @submit="handleSqlSubmit"
                :chart-args="chartTypeData" :sqlChartArgReq="sqlChartArgReq" @cancel="cancelDialog" />
            </template>
            <template v-else>
              <chart-config-form :resource="resource" :loading="loading" :operationName="operationName"
                :chart-args="chartTypeData" :chartArgReq="chartArgReq" @submit="handleChartSubmit"
                @cancel="cancelDialog" />
            </template>
          </el-dialog>

          <!-- 选择图表类型的对话框 -->
          <el-dialog v-model="editChartTypeDialog" width="32%" @close="closeDialog">
            <!-- 自定义标题 -->
            <template #header>
              <el-breadcrumb separator="/">
                <el-breadcrumb-item @click="resetDialog">图表分类配置</el-breadcrumb-item>
                <el-breadcrumb-item v-if="currentCategory">{{ currentCategoryLabel }}</el-breadcrumb-item>
              </el-breadcrumb>
            </template>



            <div v-if="!currentCategory">
              <!-- 在树形控件前面加一个按钮 -->
              <el-button type="primary" plain @click="newChartTypeVisible = true"
                style="margin-bottom: 5px;">新增图表分类</el-button>
              <el-table :data="chartTypeData" style="width:100%" class="table fs-xl" stripe>
                <el-table-column type="index" width="100" label="序号" align="center" />
                <el-table-column label="图表分类">
                  <template v-slot="scope">
                    <span>
                      {{ scope.row.label }}
                      <el-icon style="margin: 0 10px;">
                        <Switch />
                      </el-icon>
                      {{ scope.row.value }}
                    </span>
                  </template>
                </el-table-column>
                <el-table-column fixed="right" label="操作" width="200">
                  <template v-slot="scope">
                    <el-button :icon="Menu" circle @click="handleClickChartTypeTableBtn(scope.row, 'open')"
                      title="查看具体图表类型" size="small"></el-button>
                    <el-button type="primary" icon="el-icon-edit" circle
                      @click="handleClickChartTypeTableBtn(scope.row, 'edit')" title="编辑" size="small"></el-button>
                    <el-button type="danger" icon="el-icon-delete" circle
                      @click="handleClickChartTypeTableBtn(scope.row, 'delete')" title="删除" size="small"></el-button>
                  </template>
                </el-table-column>
              </el-table>
              <el-dialog v-model="newChartTypeVisible" width="500" title="新建图表分类" append-to-body>
                <el-form :model="chartTypeReq" label-width="auto" style="max-width: 600px">
                  <el-form-item label="名称：">
                    <el-input v-model="chartTypeReq.label" />
                  </el-form-item>
                  <el-form-item label="值：">
                    <el-input v-model="chartTypeReq.value" />
                  </el-form-item>
                </el-form>
                <template v-slot:footer>
                  <span class="dialog-footer">
                    <el-button @click="newChartTypeVisible = false">取消</el-button>
                    <el-button type="primary" @click="createChartType">确认</el-button>
                  </span>
                </template>
              </el-dialog>

              <el-dialog v-model="editChartTypeVisible" width="500" title="编辑图表分类" append-to-body>
                <el-form :model="chartTypeReq" label-width="auto" style="max-width: 600px">
                  <el-form-item label="名称：">
                    <el-input v-model="chartTypeReq.label" />
                  </el-form-item>
                  <el-form-item label="值：">
                    <el-input v-model="chartTypeReq.value" />
                  </el-form-item>
                </el-form>
                <template v-slot:footer>
                  <span class="dialog-footer">
                    <el-button @click="editChartTypeVisible = false">取消</el-button>
                    <el-button type="primary" @click="updateChartType">确认</el-button>
                  </span>
                </template>
              </el-dialog>
            </div>

            <div v-else>
              <el-button type="primary" plain @click="newChartItemVisible = true"
                style="margin-bottom: 5px;">新增图表类型</el-button>
              <!-- 图表类型数据 -->
              <el-table :data="chartItemData" style="width:100%" class="table fs-xl" stripe>
                <el-table-column type="index" width="100" label="序号" align="center" />
                <el-table-column label="图表类型">
                  <template v-slot="scope">
                    <span>
                      {{ scope.row.label }}
                      <el-icon style="margin: 0 10px;">
                        <Switch />
                      </el-icon>
                      {{ scope.row.value }}
                    </span>
                  </template>
                </el-table-column>
                <el-table-column label="图标" width="100">
                  <template v-slot="scope">
                    <svgIcon :icon-class="scope.row.iconClass" color="blue" />
                    <!-- {{ scope.row.iconClass }} -->
                  </template>
                </el-table-column>
                <el-table-column fixed="right" label="操作" width="200">
                  <template v-slot="scope">
                    <el-button type="primary" icon="el-icon-edit" circle
                      @click="handleClickCharItemTableBtn(scope.row, 'edit')" title="编辑" size="small"></el-button>
                    <el-button type="danger" icon="el-icon-delete" circle
                      @click="handleClickCharItemTableBtn(scope.row, 'delete')" title="删除" size="small"></el-button>
                  </template>
                </el-table-column>
              </el-table>
              <el-dialog v-model="newChartItemVisible" width="500" title="新建图表类型" append-to-body>
                <el-form :model="chartItemReq" label-width="auto" style="max-width: 600px">
                  <el-form-item label="名称：">
                    <el-input v-model="chartItemReq.label" />
                  </el-form-item>
                  <el-form-item label="值：">
                    <el-input v-model="chartItemReq.value" />
                  </el-form-item>
                  <el-form-item label="图标：">
                    <iconSelect v-model="chartItemReq.iconClass" />
                  </el-form-item>
                </el-form>
                <template v-slot:footer>
                  <span class="dialog-footer">
                    <el-button @click="newChartItemVisible = false">取消</el-button>
                    <el-button type="primary" @click="createChartItem">确认</el-button>
                  </span>
                </template>
              </el-dialog>

              <el-dialog v-model="editChartItemVisible" width="500" title="编辑图表类型" append-to-body>
                <el-form :model="chartItemReq" label-width="auto" style="max-width: 600px">
                  <el-form-item label="名称：">
                    <el-input v-model="chartItemReq.label" />
                  </el-form-item>
                  <el-form-item label="值：">
                    <el-input v-model="chartItemReq.value" />
                  </el-form-item>
                  <el-form-item label="图标：">
                    <iconSelect v-model="chartItemReq.iconClass" />
                  </el-form-item>
                </el-form>
                <template v-slot:footer>
                  <span class="dialog-footer">
                    <el-button @click="editChartItemVisible = false">取消</el-button>
                    <el-button type="primary" @click="updateChartItem">确认</el-button>
                  </span>
                </template>
              </el-dialog>
            </div>
          </el-dialog>
        </div>
      </div>
    </el-col>
  </el-row>
</template>

<script setup>
import { deepClone } from '@/utils/index'
import {
  createChartArg, chartArgsList, updateChartArg, removeChartArg, getTableColumns, sqlChartArgsList, createSqlChartArg, removeSqlChartArg, updateSqlChartArg, createNewResource,
  getChartTypeList, removeChartTypeById, updateChartTypeById, addChartType, getChartItemList, removeChartItemById, updateChartItemById, addChartItem, getChartResources, removeResourceById, updateResourceById
} from '@/api/achievement/visualization'
import { splits } from '../data.js'
import ListMenu from './ListMenu/index.vue';
import sqlPanel from './sqlPanel.vue';
import ChartConfigForm from './chartArg.vue';
import { matchSqlArgs, matchChartArgs } from '../util.js'
import iconSelect from './IconSelect/index.vue'
import svgIcon from './IconSelect/svg-icon.vue'
import {
  Menu
} from '@element-plus/icons-vue'

//对资源的新增
const defaultResourceReq = {
  id: undefined,
  tableName: '',
  name: '',
  label: ''
}
const resourceReq = reactive(deepClone(defaultResourceReq));
const addResourceVisible = ref(false)
const editResourceVisible = ref(false)
const createResource = async () => {
  try {
    await createNewResource(resourceReq)
    const message = {
      title: '提示',
      duration: 3000,
      type: 'success',
      message: `新建资源成功`,
    }
    ElNotification(message);
    addResourceVisible.value = false
    Object.assign(resourceReq, deepClone(defaultResourceReq));
    init()
  } catch (error) {
    // 捕获错误并处理
    console.error(error);
  }
}

const editResource = async () => {
  try {
    await updateResourceById(resourceReq.id, resourceReq)
    resource_notify("编辑")
    editResourceVisible.value = false
    init()
  } catch (error) {
    // 捕获错误并处理
    console.error("修改失败:", error);
  }
}
const handleClickResourceEdit = (item) => {
  console.log(item)
  Object.assign(resourceReq, deepClone(item));
  editResourceVisible.value = true
}


const handleClickResourceDelete = async (item) => {
  console.log(item)
  try {
    await removeResourceById(item.id)
    resource_notify("删除")
    init()
  } catch (error) {
    // 捕获错误并处理
    console.error("删除失败:", error);
  }
}
const resource_notify = (operation) => {
  const message = {
    title: '提示',
    duration: 3000,
    type: 'success',
    message: `${operation}图表资源成功`,
  }
  ElNotification(message);
}

// 控制图表类型编辑的显示
const editChartTypeDialog = ref(false);
const chartTypeData = ref([])
const chartItemData = ref([])
const newChartTypeVisible = ref(false)
const newChartItemVisible = ref(false)
const editChartTypeVisible = ref(false)
const editChartItemVisible = ref(false)
const currentCategory = ref('')
const currentCategoryLabel = ref('')
const defaultChartTypeReq = {
  id: undefined,
  value: `newChartType_${Date.now()}`,
  label: '新的图表分类',
}
const defaultChartItemReq = {
  id: undefined,
  value: `newChartItem_${Date.now()}`,
  label: '新的图表类型',
  iconClass: ''
}
const chartTypeReq = reactive(deepClone(defaultChartTypeReq));
const chartItemReq = reactive(deepClone(defaultChartItemReq));

// 使用 watch 监听
watch([editChartItemVisible, newChartItemVisible], ([newEdit, newAdd], [oldEdit, oldAdd]) => {
  // 当 editChartItemVisible 或 addChartItemVisible 由 true 变为 false 时触发操作
  if ((!newEdit && oldEdit) || (!newAdd && oldAdd)) {
    Object.assign(chartItemReq, deepClone(defaultChartItemReq));
  }
});
// 使用 watch 监听
watch([editChartTypeVisible, newChartTypeVisible], ([newEdit, newAdd], [oldEdit, oldAdd]) => {
  // 当 editChartItemVisible 或 addChartItemVisible 由 true 变为 false 时触发操作
  if ((!newEdit && oldEdit) || (!newAdd && oldAdd)) {
    Object.assign(chartTypeReq, deepClone(defaultChartTypeReq));
  }
});

// 关闭对话框
const closeDialog = () => {
  editChartTypeVisible.value = false;
};

const getChartType = async () => {
  try {
    const res = await getChartTypeList()
    // console.log(res)
    chartTypeData.value = res.data
  } catch (error) {
    chartTypeData.value = [];
  }
}

const getCharItem = async (id) => {
  try {
    const res = await getChartItemList(id)
    // console.log(res)
    chartItemData.value = res.data
  } catch (error) {
    chartItemData.value = [];
  }
}
const handleClickChartTypeTableBtn = (row, type) => {
  // console.log(row)
  switch (type) {
    case 'edit':
      Object.assign(chartTypeReq, deepClone(row));
      editChartTypeVisible.value = true;
      break;
    case 'delete':
      removeChartType(row);
      break;
    case 'open':
      handleCategoryClick(row);
    default:
      break;
  }
};
const removeChartType = async (row) => {
  try {
    await removeChartTypeById(row.id)
    notify("删除")
    getChartType()
  } catch (error) {
    // 捕获错误并处理
    console.error("删除失败:", error);
  }
}
const updateChartType = async () => {
  try {
    await updateChartTypeById(chartTypeReq.id, chartTypeReq)
    notify("编辑")
    editChartTypeVisible.value = false
    getChartType()
  } catch (error) {
    // 捕获错误并处理
    console.error("删除失败:", error);
  }
}
const createChartType = async () => {
  try {
    await addChartType(chartTypeReq)
    notify("新增")
    newChartTypeVisible.value = false
    getChartType()
    Object.assign(chartTypeReq, deepClone(defaultChartTypeReq));
  } catch (error) {
    // 捕获错误并处理
    console.error("新增失败:", error);
  }
}
const notify = (operation) => {
  const message = {
    title: '提示',
    duration: 3000,
    type: 'success',
    message: `${operation}图表分类成功`,
  }
  ElNotification(message);
}

// 点击某个分类，切换到图表类型视图
const handleCategoryClick = async (row) => {
  currentCategory.value = row.id;
  currentCategoryLabel.value = row.label
  try {
    const res = await getChartItemList(row.id)
    console.log(res)
    chartItemData.value = res.data
  } catch (error) {
    chartTypeData.value = [];
  }
}
// 重置对话框到图表分类视图
const resetDialog = () => {
  currentCategory.value = '';
  currentCategoryLabel.value = ''
  chartItemData.value = []
}

const handleClickCharItemTableBtn = (row, type) => {
  console.log(row)
  switch (type) {
    case 'edit':
      Object.assign(chartItemReq, deepClone(row));
      editChartItemVisible.value = true;
      break;
    case 'delete':
      removeChartItem(row);
      break;
    default:
      break;
  }
};
const removeChartItem = async (row) => {
  try {
    await removeChartItemById(row.id)
    notify1("删除")
    getCharItem(currentCategory.value)
  } catch (error) {
    // 捕获错误并处理
    console.error("删除失败:", error);
  }
}
const updateChartItem = async () => {
  try {
    await updateChartItemById(chartItemReq.id, chartItemReq)
    notify1("编辑")
    editChartItemVisible.value = false
    getCharItem(currentCategory.value)
  } catch (error) {
    // 捕获错误并处理
    console.error("修改失败:", error);
  }
}
const createChartItem = async () => {
  try {
    chartItemReq.parentId = currentCategory.value
    console.log(chartItemReq)
    await addChartItem(chartItemReq)
    notify1("新增")
    newChartItemVisible.value = false
    getCharItem(currentCategory.value)
  } catch (error) {
    // 捕获错误并处理
    console.error("新增失败:", error);
  }
}
const notify1 = (operation) => {
  const message = {
    title: '提示',
    duration: 3000,
    type: 'success',
    message: `${operation}图表类型成功`,
  }
  ElNotification(message);
}

const DEFAULT_ECHART_TYPE = 0

const defaultReq = {
  id: undefined,
  resource: '',
  chartType: '',
  chartItem: '',
  titleName: '',
  itemName: '',
  fields: [],
  splitBool: '0',
  splitSymbol: '1',
  limitNumber: 100,
  dimensions: []
}

const defaultSqlReq = {
  id: undefined,
  type: DEFAULT_ECHART_TYPE,
  searchType: 0,
  info: '说明文字',
  config: {},
  css: '',
  executeSql: '',
  resource: '',
  chartType: '',
  chartItem: '',
  titleName: '',
  algorithmUrl: '',
  dimensions: []
}


//所有的资源
// const resourceList = reactive([
//   { id: 'ach_paper_origin', name: '论文模块' },
//   { id: 'ach_award', name: '获奖模块' },
//   { id: 'ach_guideline', name: '指南模块' },
//   { id: 'ach_patent', name: '专利模块' },
//   { id: 'ach_standard', name: '标准模块' }])
const resourceList = ref([])
const resource = ref()
const activeTab2 = ref('chartConfig2')
const activeTab1 = ref('chartConfig1')
// 定义计算属性
const chartConfigLabel = computed(() => `${operationName.value}图表配置`);
const sqlConfigLabel = computed(() => `${operationName.value}SQL分析配置`);
// 图表配置
// const chartItemOptions = reactive([]);
// 分隔符的option
const splitOptions = reactive(splits);
// 当前模块可以选择的字段
const currentFields = ref([]);
// 当前所需新建/编辑的图表配置
const chartArgReq = reactive(deepClone(defaultReq));
const sqlChartArgReq = reactive(deepClone(defaultSqlReq));
const loading = ref(true);
//表格数据
const tableData = ref([]);
const sqlArgsData = ref([]);
//这是控制新建div是否出现的参数
const modal = reactive({
  visible: false,
  inputVisible: false,
  inputValue: '',
});

// 替代 Vue 2 中的 mounted 生命周期钩子
onMounted(() => {
  init();
});

// 计算属性替换
const operationName = computed(() => {
  return Boolean(chartArgReq.id !== undefined) ? '编辑' : '新建';
});

// 监视器替换
watch(
  () => modal.visible,
  (newVal) => {
    if (!newVal) {
      Object.assign(chartArgReq, deepClone(defaultReq));
      Object.assign(sqlChartArgReq, deepClone(defaultSqlReq));
      // formRef.value.resetFields()
      handleClickMenuItem(resource.value);
    }
  }
);

watch(activeTab1, (newVal) => {
  activeTab2.value = newVal === 'chartConfig1' ? 'chartConfig2' : 'sqlConfig2';
});

// 替代 methods 的函数
const init = async () => {
  const res = await getChartResources()
  resourceList.value = res.data
  resource.value = resourceList.value[0].tableName

  getChartType()
  handleClickMenuItem();
};

const handleClickMenuItem = async () => {
  console.log(resource.value)
  chartArgReq.resource = resource.value

  try {
    const res = await getTableColumns(resource.value)
    console.log(res)
    const fields = res.data.map(item => ({
      name: item,
      label: item
    }));
    currentFields.value = fields
  } catch (error) {
    console.error('Failed to fetch resource fields:', error)
  }

  getChartArgsList()
};

/**
* 异步获取图表配置列表
*/
const getChartArgsList = async () => {
  loading.value = true;

  try {
    const [res, res2] = await Promise.all([
      chartArgsList(resource.value),
      sqlChartArgsList(resource.value)
    ]);

    tableData.value = await matchChartArgs(res.data, chartTypeData.value) || [];
    console.log(tableData.value)

    sqlArgsData.value = await matchSqlArgs(res2.rows, chartTypeData.value) || [];
    console.log(sqlArgsData.value)
  } catch (error) {
    tableData.value = [];
  } finally {
    loading.value = false;
  }
};

//打开“新建”的界面
const openModal = (data = null) => {
  console.log(data)
  if (data) {
    Object.assign(sqlChartArgReq, deepClone(data))
    Object.assign(chartArgReq, deepClone(data));
  } else {
    Object.assign(sqlChartArgReq, deepClone(defaultSqlReq));
    sqlChartArgReq.resource = resource.value
    Object.assign(chartArgReq, deepClone(defaultReq));
    chartArgReq.resource = resource.value
  }
  modal.visible = true;
}


/**
* 提交表单
 */
const handleChartSubmit = async (chartArgReq, notify) => {
  loading.value = true;
  chartArgReq.field1 =
    chartArgReq.field2 =
    chartArgReq.field3 =
    chartArgReq.field4 =
    chartArgReq.field5 =
    null;

  if (chartArgReq.fields.length) {
    chartArgReq.fields.forEach((item, index) => {
      chartArgReq[`field${index + 1}`] =
        typeof item === 'object' && item !== null
          ? item.name || JSON.stringify(item)
          : item;
    });
  }

  const splitSymbol =
    chartArgReq.splitBool === '0'
      ? null
      : splitOptions.find(
        (option) => option.value === chartArgReq.splitSymbol
      )?.label || 'Label not found';
  chartArgReq.splitBool = Number(chartArgReq.splitBool)
  chartArgReq.splitSymbol = splitSymbol;

  chartArgReq.timesample = new Date().toLocaleDateString('zh-CN', { year: 'numeric', month: '2-digit', day: '2-digit' }).replace(/\//g, '/');

  delete chartArgReq.fields

  chartArgReq.dimensions = JSON.stringify(chartArgReq.dimensions);

  try {
    console.log(operationName.value)

    if (operationName.value === '编辑') {
      console.log(JSON.stringify(chartArgReq))
      await updateChartArg(chartArgReq.id, chartArgReq);
    } else {
      await createChartArg(chartArgReq);
    }

    modal.visible = false;
    getChartArgsList();
    ElNotification(notify);
  } catch (error) {
    loading.value = false;
  }

  loading.value = false;

};

const handleSqlSubmit = async (sqlChartArgReq, notify) => {
  console.log(sqlChartArgReq)
  sqlChartArgReq.dimensions = JSON.stringify(sqlChartArgReq.dimensions);
  // console.log(notify)
  loading.value = true;

  try {
    console.log(operationName.value)

    if (operationName.value === '编辑') {
      await updateSqlChartArg(sqlChartArgReq);
    } else {
      await createSqlChartArg(sqlChartArgReq);
    }

    modal.visible = false;
    getChartArgsList();
    ElNotification(notify);
  } catch (error) {
    loading.value = false;
    return;
  }
  loading.value = false;
};

//编辑图表配置
const handleClickTableBtn = async (row, type) => {
  // console.log(row)
  switch (type) {
    case 'edit':
      openModal(row);
      break;
    case 'delete':
      handleRemove(row);
      break;
    default:
      break;
  }
};

// 删除
const handleRemove = async (row) => {
  try {
    if (activeTab2.value === 'sqlConfig2') {
      await removeSqlChartArg(row.id)
    } else {
      await removeChartArg(row.id);
    }
    getChartArgsList();
  } catch (error) {
    // 捕获错误并处理
    console.error("删除失败:", error);
  }
};

const cancelDialog = () => {
  modal.visible = false
}
</script>

<style scoped lang="scss">
@import '@/assets/styles/header.scss';

.search {
  .left {
    border: 1px solid #ebeef5;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
    margin-bottom: 30px;
    border-radius: 5px;
    height: calc(var(--content-m-h));
    overflow: auto;
    padding: 15px;

    &-header {
      margin-bottom: 1em;
      font-size: 1.2em;
      color: var(--font-b);
      letter-spacing: 1px;
    }
  }

  .right {
    overflow: auto;
    border: 1px solid #ebeef5;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
    height: calc(var(--content-m-h));
    background: #fff;
    border-radius: 5px;
    padding: 10px 15px;

    &-table {
      margin: 15px 0;
    }

    &-header {
      position: relative;
    }
  }
}
</style>

<style lang="scss">
.ivu-checkbox-wrapper {
  font-size: 12px;
}

.el-form-item .el-select {
  width: 100%;
  /* 使select和input宽度100% */
}

.el-alert {
  width: 20%;
}

.right-header {
  display: flex;
  justify-content: center;
  /* 水平居中 */
  align-items: center;
  /* 垂直居中 */
  width: 100%;
  /* 确保父容器占满可用空间 */

  .r-btn {
    font-size: 15px;
    position: fixed;
    right: 50px;
  }

  .r-btn2 {
    font-size: 15px;
    position: fixed;
    right: 200px;
  }
}

.el-breadcrumb {
  cursor: pointer;
  /* 鼠标悬停时显示手形 */
  color: #409eff;
  /* 可选：更改字体颜色以强调是可点击的 */
}

.el-breadcrumb:hover {
  text-decoration: underline;
  /* 可选：鼠标悬停时添加下划线效果 */
}
</style>
