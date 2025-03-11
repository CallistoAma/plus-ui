<!-- eslint-disable vue/no-mutating-props -->
<template>
  <div class="p-2">
    <!-- 查看/修改对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1200px" append-to-body>
      <el-form ref="standardFormRef" :model="standardForm" align-center label-width="180px" :disabled="true">
        <el-row>
          <el-col :span="12">
            <el-form-item label="标准号" prop="code">
              <el-input v-model="standardForm.code" placeholder="标准号" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="标准名" prop="name">
              <el-input v-model="standardForm.name" placeholder="标准名" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="发布日期" prop="publishDate">
              <el-input v-model="standardForm.publishDate" placeholder="发布日期" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="实施日期" prop="implementationDate">
              <el-input v-model="standardForm.implementationDate" placeholder="实施日期" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="起草单位" prop="organization">
              <el-input v-model="standardForm.organization" placeholder="起草单位" style="width: 100%" type="textarea" :rows="2" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="起草人" prop="draftsman">
              <el-input v-model="standardForm.draftsman" placeholder="起草人" style="width: 100%" type="textarea" :rows="2" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="类型" prop="type">
              <el-input v-model="standardForm.type" placeholder="类型" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="参考链接" prop="url">
              <el-input v-model="standardForm.url" placeholder="参考链接" style="width: 100%" type="textarea" :rows="3" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-dialog>
  </div>
</template>

<script setup name="Notice" lang="ts">
// eslint-disable-next-line vue/require-prop-types
defineProps(['standardForm', 'dialog']);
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
