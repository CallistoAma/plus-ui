<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
                :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="search">
        <el-form ref="queryFormRef" :model="queryParams" :inline="true" label-width="68px">
          <!-- 认领状态 -->
          <el-form-item label="认领状态" prop="claimState" style="width: 260px">
            <el-select v-model="queryParams.claimState" placeholder="请选择认领状态" clearable @change="handleQuery">
              <el-option v-for="status in wfBusinessStatus" :key="status.dictCode" :label="status.dictLabel"
                         :value="status.dictValue"/>
            </el-select>
          </el-form-item>

          <!-- 认领类型 -->
          <el-form-item label="认领类型" prop="claimType" style="width: 260px">
            <el-select v-model="queryParams.claimType" placeholder="请选择认领类型" clearable @change="handleQuery">
              <el-option label="个人认领" :value="1"/>
              <el-option label="单位认领" :value="2"/>
            </el-select>
          </el-form-item>

          <!-- 成果类型 -->
          <el-form-item label="成果类型" prop="achType" style="width: 260px">
            <el-select v-model="queryParams.achType" placeholder="请选择成果类型" clearable @change="handleQuery">
              <el-option v-for="(label, value) in AchievementTypeChinese" :key="value" :label="label" :value="value"/>
            </el-select>
          </el-form-item>

           <!-- 成果标题 -->
          <el-form-item label="成果标题" prop="achTitle">
            <el-input v-model="queryParams.achTitle" placeholder="请输入成果标题" @change="handleQuery"/>
          </el-form-item>

          <!-- 操作按钮 -->
          <el-form-item>
            <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
            <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
    </transition>

    <!-- 认领数据表格 -->
    <el-card shadow="never">
      <el-table v-loading="loading" :data="claimDataList">
        <el-table-column type="selection" width="55" align="center"/>
        <el-table-column label="成果标题" align="center" width="450" prop="achTitle"/>
        <el-table-column label="成果类型" align="center">
          <template #default="scope">
            <el-tag type="primary">{{ getAchievementTypeChineseByCode(scope.row.achType) || '未知类型' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="认领类型" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.claimType === 1 ? 'success' : 'info'">{{
                formatClaimType(scope.row.claimType)
              }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="认领状态" align="center">
          <template #default="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ getStatusLabel(scope.row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="提交时间" align="center" prop="submittedAt"/>
        <el-table-column label="审批时间" align="center" prop="approvedAt"/>
        <el-table-column label="操作" align="center" width="250" fixed="right">
          <template #default="scope">
            <el-button icon="View" @click="handleView(scope.row)" size="small" link type="primary">查看</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize"
                  :total="total" @pagination="getClaimList"/>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import {reactive, ref, onMounted} from 'vue';
import {getPaperClaimDataList} from "@/api/achievement";
import {getDicts} from "@/api/system/dict/data";
import {
  AchievementTypeChinese,
  getAchievementTypeChineseByCode,
  getAchievementTypeEnglishByCode
} from "@/api/achievement/type"; // 引入成果类型枚举类

// 数据状态
const loading = ref(false);
const total = ref(0);
const claimDataList = ref([]);
const showSearch = ref(true);
const queryFormRef = ref<ElFormInstance>();
const {proxy} = getCurrentInstance() as ComponentInternalInstance;
// 查询参数
const queryParams = reactive({
  claimState: undefined,
  claimType: undefined,
  pageNum: 1,
  pageSize: 10,
  achType: undefined,
  achTitle: '',
});

// 字典数据
const wfBusinessStatus = ref([]);

// 工具方法
const getStatusLabel = (statusValue: any) => wfBusinessStatus.value.find(item => item.dictValue === statusValue)?.dictLabel || '未知状态';
const getStatusType = (statusValue: any) => wfBusinessStatus.value.find(item => item.dictValue === statusValue)?.listClass || 'primary';
const formatClaimType = (claimType: number) => claimType === 1 ? '个人认领' : '单位认领';

// 获取认领数据列表
const getClaimList = async () => {
  loading.value = true;
  const res = await getPaperClaimDataList(queryParams);
  claimDataList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

// 查看详情
const handleView = (row: any) => {
  const routerName = getAchievementTypeEnglishByCode(row.achType); // 使用枚举类来获取成果类型英文名称
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/workflow/achievement/` + routerName + `/claim`,
    query: {id: row.originDataId, type: 'view'},
  });
};

// 查询和重置操作
const handleQuery = () => {
  queryParams.pageNum = 1;
  getClaimList();
};
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

// 获取状态字典
const getWfBusinessStatus = async () => {
  const res = await getDicts('wf_business_status');
  wfBusinessStatus.value = res.data;
};

// 初始化
onMounted(() => {
  getWfBusinessStatus();
  getClaimList();
});
</script>

<style scoped>
.search {
  margin-bottom: 10px;
}
</style>
