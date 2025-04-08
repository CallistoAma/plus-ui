<template>
  <div class="p-2">
    <div class="container">
      <div class="tab-nav">
        <button :class="{ active: activeTab === 'personInfo' }" @click="activeTab = 'personInfo'">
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
        <component :is="getComponent(activeTab)" />
      </keep-alive>
      <div style="display: flex; justify-content: flex-end; gap: 10px">
        <div class="submit">
          <el-button v-if="activeTab !== 'personInfo'" style="width: 100px" @click="goToPreviousStep">上一步</el-button>
          <el-button v-if="activeTab !== 'selfEvaluation'" type="primary" style="width: 100px" @click="goToNextStep">下一步</el-button>
          <el-button v-if="activeTab === 'selfEvaluation'" type="primary" style="width: 100px" @click="submitForm">提交</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import personInfo from './resumeInfo.vue';
import achievement from './achievement.vue';
import teaching from './teaching.vue';
import selfEvaluation from './selfEvaluation.vue';
import { Reading } from '@element-plus/icons-vue';

// 定义当前激活的标签页
const activeTab = ref('personInfo');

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
