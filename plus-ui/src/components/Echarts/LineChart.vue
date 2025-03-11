<template>
  <div class="inherit" ref="chartContainer" :style="{ width: width, height: height }" />
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { EchartsMixin } from './mixins';

// 定义 props
const props = defineProps({
  config: {
    type: Object,
    required: true,
  },
  data: {
    type: Object,
    required: false,
    default: () => ({
      title: '折线图',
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
          name: '美国',
          data: ['237.08', '248.73', '261.71', '281.65', '306.93', '337.2', '378.88'],
        },
        {
          name: '法国',
          data: ['47.71', '49.87', '51.85', '53.19', '62.4', '68.2', '72.3'],
        },
        {
          name: '中国',
          data: ['16.8', '20.3', '20.57', '23.44', '28.37', '37.91', '48.79'],
        },
        {
          name: '日本',
          data: ['122.48', '125.32', '135.22', '137.7', '143.71', '150.16', '150.15'],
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
});

// 响应式数据
const baseConfig = ref({
  title: {},
  legend: {},
  tooltip: {},
  grid: {},
  xAxis: {},
  yAxis: {},
  toolbox: {},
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

const symbol = ref(['circle', 'pin', 'diamond', 'arrow', 'triangle', 'rect'])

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

