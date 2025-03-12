<template>
    <div class="inherit" ref="chartContainer" :style="{ width: width, height: height }" />
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { EchartsMixin } from './mixins';

const props = defineProps({
  config: {
    type: Object,
    required: true,
  },
  data: {
    type: Object,
    required: false,
    default: () => ({
      title: '柱状图',
      xAxis: {
        type: 'category',
        name: '年份',
        data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
      },
      yAxis: {
        type: 'value',
        name: '发表量',
      },
      series: [
        {
          name: 'pageA',
          data: [30, 52, 200, 334, 390, 330, 220],
        },
        {
          name: 'pageB',
          data: [80, 52, 200, 334, 390, 330, 220],
        },
        {
          name: 'pageC',
          data: [30, 52, 200, 334, 390, 330, 220],
        },
      ],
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
})

const baseConfig = ref({
  title: {},
  tooltip: {},
  toolbox: {},
  grid: {},
  legend: {},
  xAxis: {},
  yAxis: {},
  series: {},
})

const media = ref([
  {
    query: {
      maxWidth: 500,
    },
    option: {
      xAxis: {
        axisLabel: {
          rotate: 45,
        },
        nameGap: 0,
      },
      series: {
        label: {
          show: false,
        },
        emphasis: {
          label: {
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