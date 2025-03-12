<template>
  <div class="inherit" ref="chartContainer"></div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import {EchartsMixin} from './mixins'

// 定义 props，包含 config 和 data
const props = defineProps({
  config: {
    type: Object,
    required: true,
  },
  data: {
    type: Object,
    required: false,
    default: () => ({
      title: '雷达图',
      indicator: [
        { name: 'Sales', max: 10000 },
        { name: 'Administration', max: 20000 },
        { name: 'Information Techology', max: 20000 },
        { name: 'Customer Support', max: 20000 },
        { name: 'Development', max: 20000 },
        { name: 'Marketing', max: 20000 },
      ],
      data: [
        { value: [5000, 7000, 12000, 11000, 15000, 14000], name: 'Allocated Budget' },
        { value: [4000, 9000, 15000, 15000, 13000, 11000], name: 'Expected Spending' },
        { value: [5500, 11000, 12000, 15000, 12000, 12000], name: 'Actual Spending' },
      ],
    }),
  }
});

// 响应式状态
const baseConfig = ref({
  title: {},
  legend: {},
  tooltip: {},
  grid: {},
  series: {},
  toolbox: {},
  radar: {},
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
      series: {},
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
    updateChart(props.data, {
      media: media.value,
      baseConfig: baseConfig.value,
      config: props.config,
    });
  },
  { immediate: true }
);

onMounted(() => {
  container.value = chartContainer.value;
  const { title: text, indicator, data: series } = props.data;

  // 确定雷达图的最大值
  let max = 0;
  series.map((item) => {
    const current = item.value.sort((a, b) => {
      return b - a
    })[0]
    max = max >= current ? max : current
  })
  const data = {
    title: {
      text,
    },
    radar: {
      indicator: indicator.map((item) => ({
        ...item,
        max,
      })),
    },
    series: [
      {
        data: series,
      },
    ],
  };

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

<style scoped>
.inherit {
  /* 根据需求添加样式 */
  width:460px;
  height:400px;
}
</style>
