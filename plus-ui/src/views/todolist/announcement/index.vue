<template>
  <div class="p-2">
    <el-row :gutter="25" style="width: 100%; margin: 0 auto;">
      <el-col :span="8">
        <el-card shadow="hover" body-style="background-color: RGB(247,247,249);">
          <el-row>
            <el-col :span="18" @click="toRecruitList()">
              <div style="font-size: 14px;">临床教师聘任</div>
              <div style="font-size: 30px; margin-top: 20px; color: #b9b8b8;">{{ taskCountVo.recruitCount }}</div>
            </el-col>
            <el-col :span="6">
              <img :src="recruit" alt="PNG Image" style="max-width: 40px; height: auto;" />
            </el-col>
          </el-row>
        </el-card>
      </el-col>

      <!-- 第二个卡片 -->
      <el-col :span="8">
        <el-card shadow="hover" body-style="background-color: RGB(247,247,249); " >
          <el-row>
            <el-col :span="18" @click="toRate()">
              <div style="font-size: 14px;">临床教师聘期考核</div>
              <div style="font-size: 30px; margin-top: 20px; color: #b9b8b8;">{{ taskCountVo.rateCount }}</div>
            </el-col>
            <el-col :span="6">
              <img :src="rate" alt="PNG Image" style="max-width: 40px; height: auto;" />
            </el-col>
          </el-row>
        </el-card>
      </el-col>

      <!-- 第三个卡片 -->
      <el-col :span="8">
        <el-card shadow="hover" body-style="background-color: RGB(247,247,249);">
          <el-row>
            <el-col :span="18" @click="toFinalRate()">
              <div style="font-size: 14px;">年度考核</div>
              <div style="font-size: 30px; margin-top: 20px; color: #b9b8b8;">{{ taskCountVo.finalRateCount }}</div>
            </el-col>
            <el-col :span="6">
              <img :src="finalRate" alt="PNG Image" style="max-width: 40px; height: auto;" />
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>
    <el-card shadow="never">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <div>通知公告</div>
          </el-col>
          <!--
          <el-col :span="1.5">
            <el-text type="primary" size="large">通知公告</el-text>
          </el-col>
          <el-col :span="1.5">
            <el-tag type="primary">通知公告</el-tag>
          </el-col>
          <el-col :span="1.5">
            <el-link type="primary">通知公告</el-link>
          </el-col>
          -->
        </el-row>
      </template>

<!--      <el-table v-loading="loading" :data="announcementList" @selection-change="handleSelectionChange">-->
<!--        &lt;!&ndash;el-table-column type="selection" width="55" align="center" /&ndash;&gt;-->
<!--        <el-table-column label="公告标题" align="center" prop="title" />-->
<!--        <el-table-column label="公告类型" align="center" prop="type" />-->
<!--        <el-table-column label="创建时间" align="center" prop="createTime" width="180">-->
<!--          <template #default="scope">-->
<!--            <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>-->
<!--          </template>-->
<!--        </el-table-column>-->
<!--      </el-table>-->

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改公告对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="announcementFormRef" :model="form" :rules="rules" label-width="80px">
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Announcement" lang="ts">
import { listAnnouncement, getAnnouncement, delAnnouncement, addAnnouncement, updateAnnouncement } from '@/api/todolist/announcement';
import { AnnouncementVO, AnnouncementQuery, AnnouncementForm } from '@/api/todolist/announcement/types';
import recruit from "@/assets/images/recruit_info.png";
import rate from "@/assets/images/rate_info.png";
import finalRate from "@/assets/images/finalRate_info.png";

import { TaskCountVo } from '@/api/workflow/task/types';


const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const announcementList = ref<AnnouncementVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const announcementFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const taskCountVo = ref<TaskCountVo>({
  recruitCount: 0,
  rateCount: 0,
  finalRateCount:0,
});

const initFormData: AnnouncementForm = {
  id: undefined,
  title: undefined,
  type: undefined,
}
const data = reactive<PageData<AnnouncementForm, AnnouncementQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键不能为空", trigger: "blur" }
    ],
    title: [
      { required: true, message: "公告标题不能为空", trigger: "blur" }
    ],
    type: [
      { required: true, message: "公告类型不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询公告列表 */
const getList = async () => {
  loading.value = true;
  const res = await listAnnouncement(queryParams.value);
  announcementList.value = res.rows;
  total.value = res.total;
  loading.value = false;
}

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
}

/** 表单重置 */
const reset = () => {
  form.value = {...initFormData};
  announcementFormRef.value?.resetFields();
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
}


/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加公告";
}


/** 提交按钮 */
const submitForm = () => {
  announcementFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateAnnouncement(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addAnnouncement(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

// /** 删除按钮操作 */
// const handleDelete = async (row?: AnnouncementVO) => {
//   const _ids = row?.id || ids.value;
//   await proxy?.$modal.confirm('是否确认删除公告编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
//   await delAnnouncement(_ids);
//   proxy?.$modal.msgSuccess("删除成功");
//   await getList();
// }

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('todolist/announcement/export', {
    ...queryParams.value
  }, `announcement_${new Date().getTime()}.xlsx`)
}

// 临床教师聘任，跳转至RecruitList
const toRecruitList = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: `/todolist/recruitType`,
  });
};

// 临床教师聘期考核
const toRate = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: ``,
  });
};

// 年度考核
const toFinalRate = () => {
  proxy.$tab.closePage(proxy.$route);
  proxy.$router.push({
    path: ``,
  });
};

onMounted(() => {
  getList();
});
</script>
