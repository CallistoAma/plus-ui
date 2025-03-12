<template>
  <div class="inherit" ref="chartContainer"></div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue';
import { EchartsMixin } from './mixins';

// 定义 props，包含 config 和 data
const props = defineProps({
  config: {
    type: Object,
    required: true,
  },
  data: {
    type: Object,
    required: false,
    default: () => {
      var arr = [
        [0, 0, 5],
        [0, 1, 1],
        [0, 2, 0],
        [0, 3, 0],
        [1, 0, 7],
        [1, 1, 0],
        [1, 2, 0],
        [1, 3, 0],
        [2, 0, 1],
        [2, 1, 1],
        [2, 2, 0],
        [2, 3, 0],
        [3, 0, 7],
        [3, 1, 3],
        [3, 2, 0],
        [3, 3, 1],
      ]
      const data = {
        arr,
        title: '气泡图',
        xAxis: {
          name: '时间',
          data: ['12a', '1a', '2a', '3a'],
        },
        yAxis: {
          name: '星期',
          data: ['Saturday', 'Friday', 'Thursday', 'Wednesday'],
        },
        contentDesc: '数量',
      }
      return data
    },
  }
});

// 响应式状态
const baseConfig = ref({
  title: {},
  legend: {},
  tooltip: {},
  grid: {},
  xAxis: {},
  yAxis: {},
  series: {},
  toolbox: {},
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
        nameGap: 10,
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

  const { title, arr, contentDesc, xAxis, yAxis } = props.data;
  const processedData = {
    title: {
      text: title,
    },
    xAxis,
    yAxis,
    series: {
      name: contentDesc,
      data: arr.map((item) => [item[0], item[1], item[2]]),
    },
  };

  initChart(processedData, {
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
