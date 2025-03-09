<template>
  <div class="p-2">
    <el-card shadow="hover">
      <!-- 展示应聘人员信息 -->
      <div v-if="professorDetail">
        <el-form label-width="120px">
          <el-form-item label="姓名">
            <el-input v-model="professorDetail.name" readonly />
          </el-form-item>
          <el-form-item label="性别">
            <el-input v-model="professorDetail.sex" readonly />
          </el-form-item>
          <el-form-item label="国籍/地区">
            <el-input v-model="professorDetail.region" readonly />
          </el-form-item>
          <el-form-item label="出生日期">
            <el-input v-model="professorDetail.birthDay" readonly />
          </el-form-item>
          <el-form-item label="民族">
            <el-input v-model="professorDetail.nationality" readonly />
          </el-form-item>
          <el-form-item label="籍贯">
            <el-input v-model="professorDetail.nativePlace" readonly />
          </el-form-item>
          <el-form-item label="联系电话">
            <el-input v-model="professorDetail.phone" readonly />
          </el-form-item>
          <el-form-item label="电子邮箱">
            <el-input v-model="professorDetail.email" readonly />
          </el-form-item>
          <el-form-item label="通讯地址">
            <el-input v-model="professorDetail.contactAddress" readonly />
          </el-form-item>
          <el-form-item label="是否内部人员">
            <el-input v-model="professorDetail.insider" readonly />
          </el-form-item>
          <el-form-item label="应聘学科">
            <el-input v-model="professorDetail.subject" readonly />
          </el-form-item>
          <el-form-item label="应聘岗位">
            <el-input v-model="professorDetail.position" readonly />
          </el-form-item>
          <el-form-item label="申请方式">
            <el-input v-model="professorDetail.applyMethod" readonly />
          </el-form-item>
          <el-form-item label="研究方向或专业方向">
            <el-input v-model="professorDetail.researchDirection" readonly />
          </el-form-item>
          <el-form-item label="最高学历">
            <el-input v-model="professorDetail.highestEducation" readonly />
          </el-form-item>
          <el-form-item label="主动对接国家或地方战略需求，承担科技攻关科研情况">
            <el-input v-model="professorDetail.researchPerformance1" readonly />
          </el-form-item>
          <el-form-item label="阐述科研业绩中代表性成果的创新点和意义">
            <el-input v-model="professorDetail.researchPerformance2" readonly />
          </el-form-item>
          <el-form-item label="校内担任社会工作及服务工作情况">
            <el-input v-model="professorDetail.socialPerformance1" readonly />
          </el-form-item>
          <el-form-item label="校外担任社会工作及服务工作情况">
            <el-input v-model="professorDetail.socialPerformance2" readonly />
          </el-form-item>
          <el-form-item label="从事科技开发、成果推广、科技扶贫等情况及证明材料">
            <el-input v-model="professorDetail.socialPerformance3" readonly />
          </el-form-item>
          <el-form-item label="重要学术组织任职及重要学术报告">
            <el-input v-model="professorDetail.socialPerformance4" readonly />
          </el-form-item>
          <el-form-item label="外语掌握情况">
            <el-input v-model="professorDetail.selfIntroduction1" readonly />
          </el-form-item>
          <el-form-item label="个人思想政治表现、立德树人情况">
            <el-input v-model="professorDetail.selfIntroduction2" readonly />
          </el-form-item>
          <el-form-item label="教学科研、社会服务和继续教育等情况">
            <el-input v-model="professorDetail.selfIntroduction3" readonly />
          </el-form-item>
          <el-form-item label="教学科研">
            <el-input v-model="professorDetail.selfIntroduction4" readonly />
          </el-form-item>
          <el-form-item label="申报承诺">
            <el-input v-model="professorDetail.selfIntroduction5" readonly />
          </el-form-item>
          <el-form-item label="教育背景">
            <el-input v-model="professorDetail.educationBackgroundWorkExperience1" readonly />
          </el-form-item>
          <el-form-item label="工作简历">
            <el-input v-model="professorDetail.educationBackgroundWorkExperience2" readonly />
          </el-form-item>
          <el-form-item label="教学情况">
            <el-input v-model="professorDetail.teachingSituation1" readonly />
          </el-form-item>
          <el-form-item label="教学项目">
            <el-input v-model="professorDetail.teachingSituation2" readonly />
          </el-form-item>
          <el-form-item label="教学奖项">
            <el-input v-model="professorDetail.teachingSituation3" readonly />
          </el-form-item>
          <el-form-item label="科研项目">
            <el-input v-model="professorDetail.researchSituation1" readonly />
          </el-form-item>
          <el-form-item label="论文情况">
            <el-input v-model="professorDetail.researchSituation2" readonly />
          </el-form-item>
          <el-form-item label="著作情况">
            <el-input v-model="professorDetail.researchSituation3" readonly />
          </el-form-item>
          <el-form-item label="科研奖项">
            <el-input v-model="professorDetail.researchSituation4" readonly />
          </el-form-item>
          <el-form-item label="科研项目到校经费">
            <el-input v-model="professorDetail.researchSituation5" readonly />
          </el-form-item>
          <el-form-item label="咨询报告及采纳类成果">
            <el-input v-model="professorDetail.researchSituation6" readonly />
          </el-form-item>
          <el-form-item label="各类专利及软件著作权">
            <el-input v-model="professorDetail.researchSituation7" readonly />
          </el-form-item>
          <el-form-item label="其他业绩">
            <el-input v-model="professorDetail.other1" readonly />
          </el-form-item>
          <el-form-item label="班主任和辅导员任职经历">
            <el-input v-model="professorDetail.other2" readonly />
          </el-form-item>
          <el-form-item label="配偶信息">
            <el-input v-model="professorDetail.other3" readonly />
          </el-form-item>
        </el-form>
      </div>
      <div v-else>
        <el-empty description="暂无数据" />
      </div>
    </el-card>
  </div>
</template>

<script setup name="ProfessorDetail" lang="ts">
import { ref, onMounted } from 'vue';
import { getProfessorDetail } from '@/api/todolist/professorDetail';
import { ProfessorDetailVO } from '@/api/todolist/professorDetail/types';

const professorDetail = ref<ProfessorDetailVO | null>(null);
const loading = ref(true);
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

onMounted(() => {
  fetchData();
});
</script>

<style scoped>
.el-form-item {
  margin-bottom: 18px;
}
</style>
