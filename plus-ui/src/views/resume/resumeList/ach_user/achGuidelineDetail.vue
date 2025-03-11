<!-- eslint-disable vue/no-mutating-props -->
<template>
  <div class="p-2">
    <!-- 查看/修改对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1200px" append-to-body>
      <el-form :model="guidelineForm" align-center label-width="180px" :disabled="true">
        <el-row>
          <el-col :span="12">
            <el-form-item label="指南名称" prop="name">
              <el-input v-model="guidelineForm.name" placeholder="指南名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="期刊" prop="periodical">
              <el-input v-model="guidelineForm.periodical" placeholder="期刊" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="发表年份" prop="year">
              <el-input v-model="guidelineForm.year" placeholder="发表年份" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="署名作者" prop="namedAuthor">
              <el-input v-model="guidelineForm.namedAuthor" placeholder="署名作者" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="一级学会" prop="primarySocietyr">
              <el-input v-model="guidelineForm.primarySocietyr" placeholder="一级学会" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="二级学会" prop="secondarySociety">
              <el-input v-model="guidelineForm.secondarySociety" placeholder="二级学会" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="学组" prop="researchGroup">
              <el-input v-model="guidelineForm.researchGroup" placeholder="学组" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作者" prop="author">
              <el-input v-model="guidelineForm.author" placeholder="作者" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="作者类型" prop="authorType">
              <el-input v-model="guidelineForm.authorType" placeholder="作者类型" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="机构" prop="organization">
              <el-input v-model="guidelineForm.organization" placeholder="机构" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="网址" prop="url">
              <el-input v-model="guidelineForm.url" placeholder="网址" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="被替代指南名称" prop="replacedName">
              <el-input v-model="guidelineForm.replacedName" placeholder="被替代指南名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="被替代年份" prop="replacedYear">
              <el-input v-model="guidelineForm.replacedYear" placeholder="被替代年份" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-dialog>
  </div>
</template>

<script setup name="achGuidelineDetail" lang="ts">
// eslint-disable-next-line vue/require-prop-types
defineProps(['guidelineForm', 'dialog']);
</script>
