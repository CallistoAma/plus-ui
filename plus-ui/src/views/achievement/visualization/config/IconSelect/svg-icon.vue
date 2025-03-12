<template>
    <i :class="iconName" :color="color"></i>
  </template>
  
  <script setup lang="ts">
  import { propTypes } from '@/utils/propTypes';
  
  const props = defineProps({
    iconClass: propTypes.string.isRequired,
    className: propTypes.string.def(''),
    color: propTypes.string.def('')
  });
  const iconName = computed(() => {
    return `iconfont icon-${props.iconClass}`
  });
  </script>
  
  <style scope lang="scss">
  .sub-el-icon,
  .nav-icon {
    display: inline-block;
    font-size: 15px;
    margin-right: 12px;
    position: relative;
  }
  
  .svg-icon {
    width: 1em;
    height: 1em;
    position: relative;
    fill: currentColor;
    vertical-align: -2px;
  }
  </style>
  