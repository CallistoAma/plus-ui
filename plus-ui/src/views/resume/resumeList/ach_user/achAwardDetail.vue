<!-- eslint-disable vue/no-mutating-props -->
<template>
  <div class="p-2">
    <!-- 查看/修改对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1200px" append-to-body>
      <el-form ref="awardFormRef" :model="awardForm" align-center label-width="180px" :disabled="true">
        <el-row>
          <el-col :span="12">
            <el-form-item label="年份" prop="year">
              <el-input v-model="awardForm.year" placeholder="年份" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="奖项等级" prop="level">
              <el-input v-model="awardForm.level" placeholder="奖项等级" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="奖项类型" prop="type">
              <el-input v-model="awardForm.type" placeholder="奖项类型" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目编号" prop="projectCode">
              <el-input v-model="awardForm.projectCode" placeholder="项目编号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="项目名称" prop="projectName">
              <el-input v-model="awardForm.projectName" placeholder="项目名称" type="textarea" :rows="2" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="主要完成人" prop="primaryContributors">
              <el-input v-model="awardForm.primaryContributors" placeholder="主要完成人" style="width: 100%" type="textarea" :rows="4" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="推荐单位" prop="recommendOrganization">
              <el-input v-model="awardForm.recommendOrganization" placeholder="推荐单位" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-dialog>
  </div>
</template>

<script setup name="AchAwardDetail" lang="ts">
// eslint-disable-next-line vue/require-prop-types
defineProps(['awardForm', 'dialog']);
</script>
<style scoped>
.tab-box {
  margin-bottom: 20px;
}
.item {
  margin-top: 10px;
  margin-right: 40px;
}
</style>
