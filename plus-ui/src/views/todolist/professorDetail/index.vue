<template>
  <div class="p-2">
    <el-row>
      <el-col :span="24">
        <el-card shadow="hover">
          <!-- 展示应聘人员信息 -->
          <div v-if="professorDetail">
            <el-collapse v-model="activeCollapse">
              <!-- 个人基本信息 -->
              <el-collapse-item name="basicInfo">
                <template #title>
                  <b style="font-size: 18px">个人基本信息</b>
                </template>
                <el-card class="box-card">
                  <el-row :gutter="20" class="collapse-item">
                    <el-col :span="8">
                      <el-form-item label="姓名">
                        <el-input v-model="professorDetail.name" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="性别">
                        <el-input v-model="professorDetail.sex" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="国籍/地区">
                        <el-input v-model="professorDetail.region" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="出生日期">
                        <el-input v-model="professorDetail.birthDay" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="民族">
                        <el-input v-model="professorDetail.nationality" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="籍贯">
                        <el-input v-model="professorDetail.nativePlace" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="联系电话">
                        <el-input v-model="professorDetail.phone" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="电子邮箱">
                        <el-input v-model="professorDetail.email" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="证件类型">
                        <el-input v-model="professorDetail.licenseType" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="婚姻状况">
                        <el-input v-model="professorDetail.maritalStatus" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="通讯地址">
                        <el-input v-model="professorDetail.contactAddress" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="内部人员">
                        <el-input v-model="professorDetail.insider" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-card>
              </el-collapse-item>

              <!-- 岗位信息 -->
              <el-collapse-item name="positionInfo">
                <template #title>
                  <b style="font-size: 18px">岗位信息</b>
                </template>
                <el-card class="box-card">
                  <el-row :gutter="20" class="collapse-item">
                    <el-col :span="8">
                      <el-form-item label="应聘学科">
                        <el-input v-model="professorDetail.subject" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="应聘岗位">
                        <el-input v-model="professorDetail.position" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="申请方式">
                        <el-input v-model="professorDetail.applyMethod" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="8">
                      <el-form-item label="研究方向或专业方向">
                        <el-input v-model="professorDetail.researchDirection" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-card>
              </el-collapse-item>

              <!-- 教育背景及工作情况 -->
              <el-collapse-item name="educationInfo">
                <template #title>
                  <b style="font-size: 18px">教育背景及工作情况</b>
                </template>
                <el-card class="box-card">
                  <el-row :gutter="20" class="collapse-item">
                    <el-col :span="24">
                      <el-form-item label="教育背景（从本科/专科填起）：">
                        <el-input v-model="professorDetail.educationBackgroundWorkExperience1" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="工作简历：">
                        <el-input v-model="professorDetail.educationBackgroundWorkExperience2" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-card>
              </el-collapse-item>

              <!-- 科研业绩 -->
              <el-collapse-item name="researchPerformance">
                <template #title>
                  <b style="font-size: 18px">科研业绩</b>
                </template>
                <el-card class="box-card">
                  <el-row :gutter="20" class="collapse-item">
                    <el-col :span="24">
                      <el-form-item label="主动对接国家或地方战略需求，承担科技攻关科研情况：">
                        <el-input v-model="professorDetail.researchPerformance1" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="阐述科研业绩中代表性成果的创新点和意义（不超过3项）：">
                        <el-input v-model="professorDetail.researchPerformance2" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-card>
              </el-collapse-item>

              <!-- 社会服务情况 -->
              <el-collapse-item name="socialPerformance">
                <template #title>
                  <b style="font-size: 18px">社会服务情况</b>
                </template>
                <el-card class="box-card">
                  <el-row :gutter="20" class="collapse-item">
                    <el-col :span="24">
                      <el-form-item label="校内担任社会工作及服务工作情况：">
                        <el-input v-model="professorDetail.socialPerformance1" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="校外担任社会工作及服务工作情况：">
                        <el-input v-model="professorDetail.socialPerformance2" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="从事科技开发、成果推广、科技扶贫等情况及证明材料：">
                        <el-input v-model="professorDetail.socialPerformance3" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="重要学术组织任职及重要学术报告：">
                        <el-input v-model="professorDetail.socialPerformance4" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-card>
              </el-collapse-item>

              <!-- 自我评价 -->
              <el-collapse-item name="selfIntroduction">
                <template #title>
                  <b style="font-size: 18px">自我评价</b>
                </template>
                <el-card class="box-card">
                  <el-row :gutter="20" class="collapse-item">
                    <el-col :span="24">
                      <el-form-item label="外语掌握情况：">
                        <el-input v-model="professorDetail.selfIntroduction1" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="个人思想政治表现、立德树人情况：">
                        <el-input v-model="professorDetail.selfIntroduction2" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="教学科研、社会服务和继续教育等情况：">
                        <el-input v-model="professorDetail.selfIntroduction3" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="教学科研（专任教师）/技术支撑（实验技术人员）等工作计划：">
                        <el-input v-model="professorDetail.selfIntroduction4" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="申报承诺：">
                        <el-input v-model="professorDetail.selfIntroduction5" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-card>
              </el-collapse-item>

              <!-- 教学有关情况 -->
              <el-collapse-item name="teachingSituation">
                <template #title>
                  <b style="font-size: 18px">教学有关情况</b>
                </template>
                <el-card class="box-card">
                  <el-row :gutter="20" class="collapse-item">
                    <el-col :span="24">
                      <el-form-item label="教学情况：">
                        <el-input v-model="professorDetail.teachingSituation1" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="教学项目：">
                        <el-input v-model="professorDetail.teachingSituation2" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="教学奖项：">
                        <el-input v-model="professorDetail.teachingSituation3" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-card>
              </el-collapse-item>

              <!-- 科研有关情况 -->
              <el-collapse-item name="researchSituation">
                <template #title>
                  <b style="font-size: 18px">科研有关情况</b>
                </template>
                <el-card class="box-card">
                  <el-row :gutter="20" class="collapse-item">
                    <el-col :span="24">
                      <el-form-item label="科研项目：">
                        <el-input v-model="professorDetail.researchSituation1" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="论文情况：">
                        <el-input v-model="professorDetail.researchSituation2" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="著作情况：">
                        <el-input v-model="professorDetail.researchSituation3" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="科研奖项：">
                        <el-input v-model="professorDetail.researchSituation4" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="科研项目到校经费：">
                        <el-input v-model="professorDetail.researchSituation5" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="咨询报告及采纳类成果：">
                        <el-input v-model="professorDetail.researchSituation6" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="24">
                      <el-form-item label="各类专利及软件著作权：">
                        <el-input v-model="professorDetail.researchSituation7" :readonly="!isEditMode" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                </el-card>
              </el-collapse-item>
            </el-collapse>
            <div class="dialog-footer" style="display: flex; justify-content: center; margin-top: 20px">
              <el-button :loading="buttonLoading" type="primary" @click="handleEditOrSave">
                {{ isEditMode ? '保存' : '修改' }}
              </el-button>
              <el-button @click="cancel">取 消</el-button>
            </div>
          </div>
          <div v-else>
            <el-empty description="暂无数据" />
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup name="ProfessorDetail" lang="ts">
import { ref, onMounted } from 'vue';
import { getProfessorDetail, updateProfessorDetail } from '@/api/todolist/professorDetail';
import { ProfessorDetailVO } from '@/api/todolist/professorDetail/types';
import { ElMessage } from 'element-plus';
import { useRoute } from 'vue-router';

const buttonLoading = ref(false);
const professorDetail = ref<ProfessorDetailVO | null>(null);
const loading = ref(true);
const isEditMode = ref(false); // 控制编辑模式的状态
const route = useRoute();

// 从路由参数中获取 id
const id = route.query.id as string;

// 根据 id 获取详情数据
const fetchData = async () => {
  try {
    const res = await getProfessorDetail(id);
    professorDetail.value = res.data;
  } catch (error) {
    console.error('获取数据失败', error);
  } finally {
    loading.value = false;
  }
};

// 处理编辑或保存操作
const handleEditOrSave = async () => {
  if (isEditMode.value) {
    // 保存操作
    buttonLoading.value = true;
    try {
      await updateProfessorDetail(professorDetail.value);
      ElMessage.success('保存成功');
      isEditMode.value = false; // 退出编辑模式
    } catch (error) {
      console.error('保存失败', error);
      ElMessage.error('保存失败');
    } finally {
      buttonLoading.value = false;
    }
  } else {
    // 进入编辑模式
    isEditMode.value = true;
  }
};

// 取消操作
const cancel = () => {
  if (isEditMode.value) {
    // 如果是编辑模式，取消编辑并重新获取数据
    isEditMode.value = false;
    fetchData();
  } else {
    // 如果不是编辑模式，执行其他取消操作
    // 例如关闭对话框或返回上一页
  }
};

onMounted(() => {
  fetchData();
});
</script>

<style scoped>
.el-form-item {
  margin-bottom: 18px;
}

.collapse-item {
  padding: 20px;
  border-bottom: 1px solid #ebeef5;
}

.collapse-item:last-child {
  border-bottom: none;
}

.box-card {
  margin-bottom: 50px;
  margin-top: 20px;
}
</style>
