<template>
  <div class="p-2">
    <div class="container">
      <div class="tab-nav">
        <button :class="{ active: activeTab === 'teach' }" @click="activeTab = 'teach'">
          <el-icon><Notebook /></el-icon>
          教学工作量
        </button>
        <button :class="{ active: activeTab === 'teachingAch' }" @click="activeTab = 'teachingAch'">
          <el-icon><Medal /></el-icon>
          教学成果
        </button>
        <button :class="{ active: activeTab === 'research' }" @click="activeTab = 'research'">
          <el-icon><DocumentChecked /></el-icon>
          科研成果
        </button>
        <button :class="{ active: activeTab === 'platformAndProgram' }" @click="activeTab = 'platformAndProgram'">
          <el-icon><Connection /></el-icon>
          平台建设及人才计划
        </button>
        <button :class="{ active: activeTab === 'publicService' }" @click="activeTab = 'publicService'">
          <el-icon><UserFilled /></el-icon>
          公共服务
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
          <el-button v-if="activeTab !== 'teach'" style="width: 100px" @click="goToPreviousStep">上一步</el-button>
          <el-button v-if="activeTab !== 'publicService'" type="primary" style="width: 100px" @click="goToNextStep">下一步</el-button>
          <el-button v-if="activeTab === 'publicService'" type="primary" style="width: 100px" @click="submitForm">提交</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import teach from './teach.vue';
import teachingAch from './teachingAch.vue';
import research from './research.vue';
import platformAndProgram from './platformAndProgram.vue';
import publicService from './publicService.vue';
import { Connection, DocumentChecked, Reading } from '@element-plus/icons-vue';

// 定义当前激活的标签页
const activeTab = ref('teach');

// 根据激活的标签页返回对应的组件
const getComponent = (tab) => {
  switch (tab) {
    case 'teach':
      return teach;
    case 'teachingAch':
      return teachingAch;
    case 'research':
      return research;
    case 'platformAndProgram':
      return platformAndProgram;
    case 'publicService':
      return publicService;
    default:
      return teach;
  }
};

const goToPreviousStep = () => {
  switch (activeTab.value) {
    case 'teachingAch':
      activeTab.value = 'teach';
      break;
    case 'research':
      activeTab.value = 'teachingAch';
      break;
    case 'platformAndProgram':
      activeTab.value = 'research';
      break;
    case 'publicService':
      activeTab.value = 'platformAndProgram';
      break;
    default:
      return teach;
  }
};

const goToNextStep = () => {
  switch (activeTab.value) {
    case 'teach':
      activeTab.value = 'teachingAch';
      break;
    case 'teachingAch':
      activeTab.value = 'research';
      break;
    case 'research':
      activeTab.value = 'platformAndProgram';
      break;
    case 'platformAndProgram':
      activeTab.value = 'publicService';
      break;
    default:
      return teach;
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
  padding: 0px 10px 0px;
}
</style>
