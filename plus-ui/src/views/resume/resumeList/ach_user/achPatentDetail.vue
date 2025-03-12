<!-- eslint-disable vue/require-prop-types -->
<!-- eslint-disable vue/no-mutating-props -->
<template>
  <div class="p-2">
    <!-- 查看/修改对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="1200px" append-to-body>
      <el-form ref="patentFormRef" :model="patentForm" align-center label-width="180px" :disabled="true">
        <el-row>
          <el-col :span="12">
            <el-form-item label="专利号" prop="publishId">
              <el-input v-model="patentForm.publishId" placeholder="专利号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="专利标题" prop="title">
              <el-input v-model="patentForm.title" placeholder="专利标题" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="申请日期" prop="applicationDate">
              <el-input v-model="patentForm.applicationDate" placeholder="申请日期" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="公布日期" prop="pubDate">
              <el-input v-model="patentForm.pubDate" placeholder="公布日期" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="当前申请人" prop="tcurrentProposer">
              <el-input v-model="patentForm.tcurrentProposer" placeholder="当前申请人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="原申请人（组织）" prop="origProposer">
              <el-input v-model="patentForm.origProposer" placeholder="原申请人（组织）" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="首次公开日期 " prop="firstPubDate">
              <el-input v-model="patentForm.firstPubDate" placeholder="首次公开日期 " />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="申请号" prop="applicationId">
              <el-input v-model="patentForm.applicationId" placeholder="申请号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="专利摘要" prop="summary">
              <el-input v-model="patentForm.summary" placeholder="专利摘要" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="专利码" prop="code">
              <el-input v-model="patentForm.code" placeholder="专利码" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="专利类型" prop="type">
              <el-input v-model="patentForm.type" placeholder="专利类型" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发明人" prop="authorFullNames">
              <el-input v-model="patentForm.authorFullNames" placeholder="发明人" type="textarea" :rows="5" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="当前第一申请人" prop="curFirstProposer">
              <el-input v-model="patentForm.curFirstProposer" placeholder="当前第一申请人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="当前第一申请人地址" prop="curFirstProposerAddress">
              <el-input v-model="patentForm.curFirstProposerAddress" placeholder="当前第一申请人地址" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="IPC" prop="ipc">
              <el-input v-model="patentForm.ipc" placeholder="IPC" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="非专利引用文献" prop="nonPatentReference">
              <el-input v-model="patentForm.nonPatentReference" placeholder="非专利引用文献" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="非专利引用文献数量" prop="nnonPatentReference">
              <el-input v-model="patentForm.nnonPatentReference" placeholder="非专利引用文献数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="被引用的专利列表" prop="patentCited">
              <el-input v-model="patentForm.patentCited" placeholder="被引用的专利列表" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="被引用的专利数量" prop="npatentCited">
              <el-input v-model="patentForm.npatentCited" placeholder="被引用的专利数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="引用专利" prop="patentCite">
              <el-input v-model="patentForm.patentCite" placeholder="引用专利" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="引用的专利数量" prop="npatentCite">
              <el-input v-model="patentForm.npatentCite" placeholder="引用的专利数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="3年内被引用数量" prop="ncited3year">
              <el-input v-model="patentForm.ncited3year" placeholder="3年内被引用数量" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="5年内被引用数量" prop="ncited5year">
              <el-input v-model="patentForm.ncited5year" placeholder="5年内被引用数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="专利的法律状态" prop="legalStatus">
              <el-input v-model="patentForm.legalStatus" placeholder="专利的法律状态" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="专利价值估算" prop="worth">
              <el-input v-model="patentForm.worth" placeholder="专利价值估算" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="原申请人的文本描述" prop="torigProposer">
              <el-input v-model="patentForm.torigProposer" placeholder="原申请人的文本描述" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="原申请人所属国家" prop="origProposerNation">
              <el-input v-model="patentForm.origProposerNation" placeholder="原申请人所属国家" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="当前申请人所属国家" prop="currentProposerNation">
              <el-input v-model="patentForm.currentProposerNation" placeholder="当前申请人所属国家" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="专利申请的受理机构" prop="office">
              <el-input v-model="patentForm.office" placeholder="专利申请的受理机构" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-form-item label="专利说明书" prop="tutorial" style="width: 1500px">
            <el-input v-model="patentForm.tutorial" placeholder="专利说明书" type="textarea" :rows="25" />
          </el-form-item>
        </el-row>
      </el-form>
    </el-dialog>
  </div>
</template>

<script setup name="AchPatentDetail" lang="ts">
defineProps(['patentForm', 'dialog']);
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
