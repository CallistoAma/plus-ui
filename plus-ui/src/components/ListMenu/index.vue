<template>
    <!-- 列表项 -->
    <el-menu
      class="el-menu-vertical-demo list-menu"
      :default-active="currentResource"
      @select="handleClickMenuItem"
    >
      <!-- 使用 v-for 遍历 props.resources 数据，创建菜单项 -->
    <el-menu-item
      v-for="item in resources"
      :key="item.id"
      :index="item.id"
      :class="{ active: item.id === currentResource }"
    >
      <el-icon class="menu-icon">
        <Document />
      </el-icon>
      <span>{{ item.name }}</span>
    </el-menu-item>
    </el-menu>
  </template>
  
  <script setup>
  import { ref, watch, defineProps, defineEmits } from 'vue';
  import { ElIcon } from 'element-plus';
  import { Document } from '@element-plus/icons-vue'; // 引入图标
  
  // 接收父组件传递的 props
  const props = defineProps({
    resources: {
      type: Array,
      required: true,
    },
    resource: {
      type: String,
      required: true,
    },
  });

  // 定义组件的 emit 事件，用于将选中菜单项传递给父组件
  const emit = defineEmits(['update:resource']);
  
  // 当前选中的菜单项
  const currentResource = ref(props.resource);
  
  // 监听 `resource` 变化，更新当前选中的菜单项
  watch(
    () => props.resource,
    (newVal) => {
      currentResource.value = newVal;
    }
  );
  
  // 处理菜单项点击事件
  const handleClickMenuItem = (key) => {
    currentResource.value = key;
    // 触发父组件传递的 `update:resource` 事件，更新父组件中的当前选中项
    emit('update:resource', key);
  };
  </script>
  
  <style scoped>
  .list-menu {
    width: 300px; /* 设置列表宽度 */
    border: 1px solid #ebeef5; /* 列表外边框 */
    border-radius: 8px; /* 圆角 */
    padding: 0;
    height:80vh;
  }
  
  .el-menu-item {
    display: flex;
    align-items: center;
    padding: 12px 20px;
    margin: 0;
    font-size: 16px;
    color: #333;
    transition: background-color 0.3s, color 0.3s;
    border-bottom: 1px solid #ebeef5; /* 每个菜单项底部的边框 */
  }
  
  .el-menu-item:hover {
    background-color: #f5f7fa; /* 悬停背景颜色 */
    color: var(--el-color-primary); /* 悬停文字颜色 */
  }
  
  .el-menu-item.active {
    background-color: var(--el-color-primary); /* 选中背景颜色 */
    color: #fff; /* 选中文字颜色 */
  }
  
  .el-menu-item.active .el-icon {
    color: #fff; /* 选中时图标颜色 */
  }
  
  .el-menu-item .el-icon {
    font-size: 20px;
    margin-right: 12px;
    transition: color 0.3s;
  }
  
  .el-menu-item .menu-icon {
    width: 20px;
    height: 20px;
  }
  
  /* 移除最后一个菜单项底部的边框 */
  .el-menu-item:last-child {
    border-bottom: none;
  }
  </style>
  