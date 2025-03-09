<!-- eslint-disable vue/no-mutating-props -->
<template>
  <el-dialog v-model="dialog.visible" :title="dialog.title" width="1200px" append-to-body>
    <el-form :model="handleForm" align-center label-width="180px" :disabled="true">
      <el-row>
        <el-col :span="12">
          <el-form-item label="作者单位" prop="unit">
            <el-input v-model="handleForm.unit" placeholder="单位" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="系部中心" prop="departmentCenter">
            <el-input v-model="handleForm.departmentCenter" placeholder="系部中心" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="论文名称" prop="paperTitle">
            <el-input v-model="handleForm.paperTitle" placeholder="论文名称" type="textarea" :rows="5" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="所有作者" prop="allAuthors">
            <el-input v-model="handleForm.allAuthors" placeholder="所有作者" type="textarea" :rows="5" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="期刊类型" prop="journalType">
            <el-input v-model="handleForm.journalType" placeholder="期刊类型" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="文献类型" prop="documentType">
            <el-input v-model="handleForm.documentType" placeholder="文献类型" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="JCR大类" prop="jcrCategory">
            <el-input v-model="handleForm.jcrCategory" placeholder="JCR大类" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="是否顶刊" prop="isTopJournal">
            <el-input :value="handleForm.isTopJournal ? '是' : '否'" style="width: 100%"></el-input>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row>
        <el-col :span="12">
          <el-form-item label="我校唯一通讯单位" prop="isXmuOnlyCorrespondingUnit">
            <el-input :value="handleForm.isXmuOnlyCorrespondingUnit ? '是' : '否'" style="width: 100%"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="境外合作" prop="isInternationalCollaboration">
            <el-input :value="handleForm.isInternationalCollaboration ? '是' : '否'" style="width: 100%"></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="第一作者" prop="firstAuthors">
            <el-input v-model="handleForm.firstAuthors" placeholder="第一作者" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="第一作者单位" prop="firstAuthorsUnits">
            <el-input v-model="handleForm.firstAuthorsUnits" placeholder="第一作者单位" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="通讯作者" prop="correspondingAuthors">
            <el-input v-model="handleForm.correspondingAuthors" placeholder="通讯作者" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="通讯作者第一单位" prop="correspondingAuthorsUnits">
            <el-input v-model="handleForm.correspondingAuthorsUnits" placeholder="通讯作者单位" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="影响因子" prop="impactFactor">
            <el-input v-model="handleForm.impactFactor" placeholder="影响因子" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="刊物名称" prop="journalName">
            <el-input v-model="handleForm.journalName" placeholder="刊物名称" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="年度" prop="publicationYear">
            <el-input v-model="handleForm.publicationYear" placeholder="年度" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="月份" prop="publicationMonth">
            <el-input v-model="handleForm.publicationMonth" placeholder="月份" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="卷" prop="volume">
            <el-input v-model="handleForm.volume" placeholder="卷" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="期" prop="issue">
            <el-input v-model="handleForm.issue" placeholder="期" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="开始页码" prop="startPage">
            <el-input v-model="handleForm.startPage" placeholder="开始页码" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="结束页码" prop="endPage">
            <el-input v-model="handleForm.endPage" placeholder="结束页码" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="WOS" prop="wos">
            <el-input v-model="handleForm.wos" placeholder="WOS" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="ISSN" prop="issn">
            <el-input v-model="handleForm.issn" placeholder="ISSN" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="DOI" prop="doi">
            <el-input v-model="handleForm.doi" placeholder="DOI" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="备注" prop="remarks">
            <el-input v-model="handleForm.remarks" placeholder="备注" style="width: 100%" />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
  </el-dialog>
</template>
<script setup lang="ts">
import { defineProps } from 'vue';
import { ElForm } from 'element-plus';
import { PaperOriginDataVO } from '@/api/achievement/paper/type';
// 接收来自父组件的表单模型
const props = defineProps({
  handleForm: {
    type: Object as () => PaperOriginDataVO,
    required: true
  },
  dialog: { type: Object }
});
</script>
