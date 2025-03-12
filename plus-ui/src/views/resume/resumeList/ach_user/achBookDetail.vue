<!-- eslint-disable vue/no-mutating-props -->
<template>
  <div class="p-2">
    <!-- 查看/修改对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1200px" append-to-body>
      <el-form ref="bookFormRef" :model="bookForm" align-center label-width="180px" :disabled="true">
        <el-row>
          <el-col :span="12">
            <el-form-item label="著作名称" prop="bookName">
              <el-input v-model="bookForm.bookName" placeholder="著作名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-input v-model="bookForm.unit" placeholder="单位" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="作者署名单位" prop="authorAffiliation">
              <el-input v-model="bookForm.authorAffiliation" placeholder="作者署名单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作者" prop="author">
              <el-input v-model="bookForm.author" placeholder="作者" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="类别" prop="category">
              <el-input v-model="bookForm.category" placeholder="类别" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="著作总字数（千字）" prop="totalWords">
              <el-input v-model="bookForm.totalWords" placeholder="著作总字数（千字）" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="本人撰写字数（千字）" prop="personalWords">
              <el-input v-model="bookForm.personalWords" placeholder="本人撰写字数（千字）" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="著作类别" prop="bookType">
              <el-input v-model="bookForm.bookType" placeholder="著作类别"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="出版社" prop="publisher">
              <el-input v-model="bookForm.publisher" placeholder="出版社" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出版地" prop="publishLocation">
              <el-input v-model="bookForm.publishLocation" placeholder="出版地" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="书号" prop="isbn">
              <el-input v-model="bookForm.isbn" placeholder="书号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="出版日期" prop="publishDate">
              <el-date-picker v-model="bookForm.publishDate" type="date" value-format="YYYY-MM-DD" laceholder="出版日期" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="备注" prop="remarks">
              <el-input v-model="bookForm.remarks" placeholder="备注" type="textarea" :rows="5" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="附件" prop="file">
              <fileUpload v-model="bookForm.file" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-dialog>
  </div>
</template>

<script setup name="Notice" lang="ts">
// eslint-disable-next-line vue/require-prop-types
defineProps(['bookForm', 'dialog']);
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
