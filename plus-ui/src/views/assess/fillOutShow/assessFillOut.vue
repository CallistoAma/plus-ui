<template>
  <div class="p-2">
    <div class="container">
      <div class="tab-nav">
        <button key="personInfo" :class="{ active: activeTab === 'personInfo' }" @click="activeTab = 'personInfo'">
          <el-icon><UserFilled /></el-icon>
          基本信息
        </button>
        <button :class="{ active: activeTab === 'achievement' }" @click="activeTab = 'achievement'">
          <el-icon><DataBoard /></el-icon>
          个人业绩
        </button>
        <button :class="{ active: activeTab === 'teaching' }" @click="activeTab = 'teaching'">
          <el-icon><Reading /></el-icon>
          教学工作
        </button>
        <button :class="{ active: activeTab === 'selfEvaluation' }" @click="activeTab = 'selfEvaluation'">
          <el-icon><Check /></el-icon>
          自我评价及承诺
        </button>
      </div>
    </div>
    <el-divider style="margin-top: 0px; margin-bottom: 0px"></el-divider>
    <div v-if="true" class="tab-content">
      <keep-alive>
        <component
          :is="getComponent(tab)"
          v-for="tab in Object.keys(componentRefs)"
          v-show="activeTab === tab"
          :key="tab"
          :ref="setRefs(tab)"
          :assess-data="dataMap[tab]"
        />
      </keep-alive>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <div class="submit">
          <el-button v-if="activeTab !== 'personInfo'" style="width: 100px" @click="goToPreviousStep">上一页</el-button>
          <el-button v-if="activeTab !== 'selfEvaluation'" type="primary" style="width: 100px" @click="goToNextStep">下一页</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue';
import personInfo from './resumeInfo.vue';
import achievement from './achievement.vue';
import teaching from './teaching.vue';
import selfEvaluation from './selfEvaluation.vue';
import { Reading } from '@element-plus/icons-vue';
import { AchievementVO, ResumeInfoVO, SelfEvaluationVO, TeachingVO, TenureAssessment, TenureAssessmentVO } from '@/api/assess/detail/types';
import { fillOutAssess, getDetail } from '@/api/assess/detail';
import { useRouter } from 'vue-router';
import { getUserProfile } from '@/api/system/user';

const router = useRouter();
const route = useRoute();
const { proxy } = getCurrentInstance() as ComponentInternalInstance;
// 定义当前激活的标签页
const activeTab = ref('personInfo');
const personInfoRef = ref();
const achievementRef = ref();
const teachingRef = ref();
const selfEvaluationRef = ref();

const personInfoData = ref<ResumeInfoVO>();
const achievementData = ref<AchievementVO>();
const teachingData = ref<TeachingVO>();
const selfEvaluationData = ref<SelfEvaluationVO>();

const detailId = ref<string | number>();
const detail = ref<TenureAssessment>();
const componentRefs = reactive<Record<string, any>>({
  'personInfo': personInfoRef,
  'achievement': achievementRef,
  'teaching': teachingRef,
  'selfEvaluation': selfEvaluationRef
});

const setRefs = (name: string) => (el: any) => {
  if (el) {
    componentRefs[name] = el;
  }
};

const dataMap = reactive({
  personInfo: personInfoData,
  achievement: achievementData,
  teaching: teachingData,
  selfEvaluation: selfEvaluationData
});
// 根据激活的标签页返回对应的组件
const getComponent = (tab) => {
  switch (tab) {
    case 'personInfo':
      return personInfo;
    case 'achievement':
      return achievement;
    case 'teaching':
      return teaching;
    case 'selfEvaluation':
      return selfEvaluation;
    default:
      return personInfo;
  }
};

const goToPreviousStep = () => {
  switch (activeTab.value) {
    case 'achievement':
      activeTab.value = 'personInfo';
      break;
    case 'teaching':
      activeTab.value = 'achievement';
      break;
    case 'selfEvaluation':
      activeTab.value = 'teaching';
      break;
    default:
      return personInfo;
  }
};

const goToNextStep = () => {
  switch (activeTab.value) {
    case 'personInfo':
      activeTab.value = 'achievement';
      break;
    case 'achievement':
      activeTab.value = 'teaching';
      break;
    case 'teaching':
      activeTab.value = 'selfEvaluation';
      break;
    default:
      return personInfo;
  }
};

const submitAssess = async () => {
  const data = {
    id: detailId.value,
    assessId: detail.value.assessId,
    userId: detail.value.userId,
    personInfoBo: toRaw(personInfoRef.value?.getData()),
    achievementBo: toRaw(achievementRef.value?.getData()),
    teachBo: toRaw(teachingRef.value?.getData()),
    assessSelfAppraiseBo: toRaw(selfEvaluationRef.value?.getData())
  };
  await fillOutAssess(data)
    .then(() => {
      // 只有成功时才跳转
      router.push('/assess/myAssessment');
      proxy?.$modal.msgSuccess('操作成功');
    })
    .catch((error) => {
      // 失败时提示错误或处理其他逻辑
      console.log(error);
      proxy?.$modal.msgError('操作失败，请稍后重试');
      console.error(error);
    });
};

const getInfo = async () => {
  const res = await getDetail(detailId.value);
  detail.value = res.data;
  personInfoData.value = detail.value.personInfo;
  achievementData.value = detail.value.achievement;
  teachingData.value = detail.value.teach;
  selfEvaluationData.value = detail.value.assessSelfAppraise;
};

onMounted(() => {
  detailId.value = route.query.detailId;
  getInfo();
  console.log(route.query.activeMenu);
  nextTick(() => {
    if (route.query.activeMenu) {
      route.meta.activeMenu = route.query.activeMenu;
    }
  });
});
</script>

<style scoped>
.container {
  display: flex; /* 让子元素水平排列 */
  align-items: flex-start; /* 顶部对齐 */
  flex-direction: column; /* 让按钮垂直排列 */
}

.tab-nav {
  display: flex;
  align-items: center; /* 让按钮居中 */
  justify-content: center; /* 让按钮整体居中 */
  column-gap: 20px;
  padding: 10px 60px 0px;
  margin-bottom: 0;
}

.tab-nav button {
  font-size: 1.1em;
  font-weight: 530;
  display: flex;
  place-items: flex-end; /* 让文字居中 */
  align-items: center;
  gap: 8px;
  height: 70px;
  flex-grow: 1.5;
  padding: 8px 12px;
  border: none;
  background-color: inherit;
  cursor: pointer;
  text-align: left;
}

.tab-nav button.active {
  color: rgb(20 100 240 / 70%);
  padding-bottom: 20px;
  border-bottom: 2px solid rgb(20 100 240 / 70%);
}

.tab-content {
  padding: 0px 60px 0px;
}
</style>
