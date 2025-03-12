<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="search">
        <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="68px">
          <!-- 成果类型 -->
          <el-form-item label="成果类型" prop="tableName" style="width: 260px">
            <el-select v-model="queryParams.tableName" placeholder="请选择成果类型" clearable @change="handleQuery">
              <!-- 使用表名和成果类型映射 -->
              <el-option v-for="(achType, tableName) in TableNameToAchievementType"
                         :key="tableName"
                         :label="getAchievementTypeChineseByTableName(tableName)"
                         :value="tableName"/>
            </el-select>
          </el-form-item>

          <!-- 修改内容 -->
          <el-form-item label="修改内容" prop="changedData" style="width: 260px">
            <el-input v-model="queryParams.changedData" placeholder="请输入修改内容" clearable @change="handleQuery"/>
          </el-form-item>

          <!-- 修改操作 -->
          <el-form-item label="操作类型" prop="operation" style="width: 260px">
            <el-select v-model="queryParams.operation" placeholder="请选择修改操作" clearable @change="handleQuery">
              <el-option label="新增" value="add"/>
              <el-option label="修改" value="update"/>
              <el-option label="删除" value="delete"/>
            </el-select>
          </el-form-item>

          <!-- 操作按钮 -->
          <el-form-item>
            <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
            <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
    </transition>

    <!-- 编辑历史记录数据表格 -->
    <el-card shadow="never">
      <el-table v-loading="loading" :data="editHistoryList">
        <el-table-column label="成果类型" align="center">
          <template #default="scope">
            <el-tag type="primary">{{
                getAchievementTypeChineseByTableName(scope.row.tableName) || '未知类型'
              }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="编辑人" align="center" prop="editorName"/>
        <el-table-column label="操作类型" align="center">
          <template #default="scope">
            <el-tag type="success">{{ mapOperationToChinese(scope.row.operation) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="修改时间" align="center" prop="editTime"/>
        <el-table-column label="耗时(ms)" align="center" prop="costMs"/>
        <el-table-column label="记录状态" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.recordStatus ? 'success' : 'danger'">{{
                scope.row.recordStatus ? '有效' : '无效'
              }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="150">
          <template #default="scope">
            <el-button icon="View" @click="handleView(scope.row)" size="small" link type="primary">查看详情</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize"
                  :total="total" @pagination="getEditHistoryList"/>

      <!-- 详情对话框 -->
      <el-dialog v-model="dialog.visible" title="修改详情" width="50%">
        <el-form label-width="150px">
          <!-- 遍历修改前后的字段对比 -->
          <el-form-item v-for="(field, index) in currentChangedData" :key="index" :label="field.field">
            <el-input v-model="field.before" readonly placeholder="修改前"  width="70%" label="修改前"/>

            <el-input v-model="field.after" readonly placeholder="修改后" width="70%" label="修改后"/>
          </el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="dialog.visible = false">关闭</el-button>
        </template>
      </el-dialog>


    </el-card>
  </div>
</template>

<script setup lang="ts">
import {reactive, ref, onMounted} from 'vue';
import {getAchHistoryList} from "@/api/achievement";  // 获取成就编辑历史记录API
import {getAchievementTypeChineseByTableName, TableNameToAchievementType} from "@/api/achievement/type";
import {getPaperHandleDataById} from "@/api/achievement/paper";
import {getAwardDetail} from "@/api/achievement/award";
import {getPatentDetail} from "@/api/achievement/patent";
import {getGuidelineDetail} from "@/api/achievement/guideline";
import {getStandardDetail} from "@/api/achievement/standard";
import { getBookDetail } from '@/api/achievement/book';  // 成果类型映射

// 数据状态
const loading = ref(false);
const total = ref(0);
const editHistoryList = ref([]);
const showSearch = ref(true);
const queryFormRef = ref<ElFormInstance>();
const {proxy} = getCurrentInstance() as ComponentInternalInstance;
// 弹出对话框状态
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});
const currentChangedData = ref([]);

// 查询参数
const queryParams = reactive({
  tableName: '',
  editorName: '',
  operation: undefined,
  pageNum: 1,
  pageSize: 10,
  changedData: '',
});

// 获取编辑历史记录列表
const getEditHistoryList = async () => {
  loading.value = true;
  const res = await getAchHistoryList(queryParams);
  editHistoryList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};


// 操作类型映射函数
const mapOperationToChinese = (operation: string) => {
  const operationMap: Record<string, string> = {
    'add': '新增',
    'update': '修改',
    'delete': '删除',
  };
  return operationMap[operation] || '未知操作';
};

// 查看详情
// const handleView = (row: any) => {
//   dialog.visible = true;
//   currentChangedData.value = row.changedData || '无修改数据';
// };

// 查看详情
const handleView = async (row: any) => {
  dialog.visible = true;
  currentChangedData.value = [];  // 重置对话框中的数据，防止显示旧数据
  try {
    // 解析 `changedData` 字段中的 JSON 字符串
    const parsedData = JSON.parse(row.changedData);
    const id = parsedData.ID;  // 获取 `ID`

    // 解析修改前后的字段
    const changedFields = Object.keys(parsedData).reduce((acc: any[], key: string) => {
      const value = parsedData[key];
      if (typeof value === 'string' && value.includes('->')) {
        const [before, after] = value.split('->');
        acc.push({field: key, before, after});
      }
      return acc;
    }, []);

    // 存储对比数据到状态
    currentChangedData.value = changedFields;

    // 根据 tableName 获取详情数据
    let res;
    switch (row.tableName) {
      case 'ach_paper_handle':
        res = await getPaperHandleDataById(id);
        break;
      case 'ach_award':
        res = await getAwardDetail(id);
        break;
      case 'ach_patent':
        res = await getPatentDetail(id);
        break;
      case 'ach_guideline':
        res = await getGuidelineDetail(id);
        break;
      case 'ach_standard':
        res = await getStandardDetail(id);
        break;
      case 'ach_book_info':
        res = await getBookDetail(id);
        break;
      default:
        currentChangedData.value = '未知成果类型，无法获取详情';
        return;
    }

  } catch (error) {
    currentChangedData.value = [{field: '错误', before: '无', after: '获取详情失败，请稍后重试'}];
    console.error(error);
  }
};


// 查询和重置操作
const handleQuery = () => {
  queryParams.pageNum = 1;
  getEditHistoryList();
};
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

// 初始化
onMounted(() => {
  getEditHistoryList();
});
</script>

<style scoped>
.search {
  margin-bottom: 10px;
}
</style>
