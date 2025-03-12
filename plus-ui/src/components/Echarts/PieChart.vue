<template>
  <div class="inherit" ref="chartContainer" :style="{ width: width, height: height }" />
</template>


<script setup>
import { ref, onMounted } from 'vue';
import { EchartsMixin } from './mixins'
import { deepClone } from '@/utils'

// 定义 props，包含 config 和 data
const props = defineProps({
  config: {
    type: Object,
    required: false,
    default: () => ({}),
  },
  data: {
    type: Object,
    required: false,
    default: () => ({
      title: '饼图',
      series: {
        data: [
          { name: 'name1', value: 100 },
          { name: 'name2', value: 200 },
          { name: 'name3', value: 700 },
          { name: 'name4', value: 700 },
          { name: 'name5', value: 100 },
          { name: 'name6', value: 200 },
          { name: 'name7', value: 700 },
          { name: 'name8', value: 900 },
        ],
      },
    }),
  },
  width: {
    type: String, // 使用字符串，例如 "460px"
    required: false,
    default: "460px", // 默认宽度
  },
  height: {
    type: String, // 使用字符串，例如 "400px"
    required: false,
    default: "400px", // 默认高度
  }
});

// 定义 chartContainer，用于获取 DOM 容器的引用
const baseConfig = ref({
  title: {},
  tooltip: {},
  toolbox: {},
  grid: {},
  legend: {},
  series: {},
})

const media = ref([
  {
    query: {
      maxWidth: 500,
    },
    option: {
      toolbox: {
        itemSize: '12',
      },
      series: {
        label: {
          position: 'inner',
        },
        labelLine: {
          show: false,
        },
        emphasis: {
          labelLine: {
            show: false,
          },
        },
      },
    },
  },
])

// 使用封装的 Composable
const { container, chart, initChart, updateChart, destroyChart } = EchartsMixin({
  theme: props.config.theme,
});

// 监听容器和数据变化
const chartContainer = ref(null);

watch(
  () => props.data,
  () => {
    console.log(props.data)
    updateChart(props.data, {
      media: media.value,
      baseConfig: baseConfig.value,
      config: props.config,
    });
  },
  { immediate: true }
);

onMounted(() => {
  console.log(props.data)
  container.value = chartContainer.value;
  const { data } = props;

  // 确保 data.title 是一个对象，而不是直接赋值
  if (typeof data.title === 'string') {
    data.title = { text: data.title };
  }
  initChart(data, {
    media: media.value,
    baseConfig: baseConfig.value,
    config: props.config,
  });
});

onBeforeUnmount(() => {
  destroyChart();
});
</script>

