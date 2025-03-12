<template>  
  <el-timeline style="max-width: 600px">  
    <el-timeline-item  
      v-for="(log, index) in logDataList"  
      :key="index"  
      :timestamp="`${log.createTime}`"  
      :color="getColor(log)"
      :icon="getIcon(log)"
      :hollow="getHollow(log)"
    >  
      <div>  
        <strong>{{ log.operate }}</strong>: {{ log.createUser }} ({{ log.role || '未知用户' }})  
      </div>  
    </el-timeline-item>  
  </el-timeline>  
</template>  

<script setup lang="ts">  
import { defineProps, computed } from 'vue';  

// 定义 props  
const props = defineProps({  
  logData: {  
    type: Object,  
    default: () => ({})  
  }  
});  

// 计算 logDataList  
const logDataList = computed(() => {  
  if (props.logData && Array.isArray(props.logData.data)) {  
    return props.logData.data;  
  }  
  return [];  
});  

// 根据 log 的 operate 字段返回颜色  
const getColor = (log) => {  
  switch (log.operate) {  
    case '发起申请':          
    case '发起复审':          
      return 'white';  
    case '提交申请':
    case '提交答辩信息': 
    case '审查完成': 
      return '#0bbd87';
    case '形式审查退回':  
    case '撤回申请':  
      return 'red';  
    case '审查申请中':  
    case '受理申请':  
      return 'orange';  
    default:  
      return '#0bbd87'; // 默认颜色  
  }  
}; 
const getIcon = (log) => {  
  switch (log.operate) {          
    case '审查完成':        
      return 'Check';   
  }  
}; 
const getHollow = (log) => {  
  switch (log.operate) {          
    case '发起申请':
    case '发起复审':          
      return 'true';   
  }  
}; 
</script>