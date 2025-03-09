<template>
    <div class="inherit" ref="chartContainer" />
</template>

<script setup>
import { ref, watch, onMounted, defineProps } from 'vue'
import { EchartsMixin } from './mixins';

// Define props
const props = defineProps({
  config: {
    type: Object,
    required: true,
  },
  data: {
    type: Object,
    default: () => ({
      tooltip: {
        trigger: 'axis',
        axisPointer: { type: 'cross', crossStyle: { color: '#999' } },
      },
      toolbox: {
        feature: {
          dataView: { show: true, readOnly: false },
          magicType: { show: true, type: ['line', 'bar'] },
          restore: { show: true },
          saveAsImage: { show: true },
        },
      },
      legend: { top: 'bottom',data: ['Evaporation', 'Precipitation', 'Temperature'] },

      
      xAxis: [
        {
          type: 'category',
          data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
          axisPointer: { type: 'shadow' },
        },
      ],
      yAxis: [
        {
          type: 'value',
          name: 'Precipitation',
          min: 0,
          max: 250,
          interval: 50,
          axisLabel: { formatter: '{value} ml' },
        },
        {
          type: 'value',
          name: 'Temperature',
          min: 0,
          max: 25,
          interval: 5,
          axisLabel: { formatter: '{value} °C' },
        },
      ],
      series: [
        {
          name: 'Evaporation',
          type: 'bar',
          tooltip: { valueFormatter: value => `${value} ml` },
          data: [2.0, 4.9, 7.0, 23.2, 25.6, 76.7, 135.6, 162.2, 32.6, 20.0, 6.4, 3.3],
        },
        {
          name: 'Precipitation',
          type: 'bar',
          tooltip: { valueFormatter: value => `${value} ml` },
          data: [2.6, 5.9, 9.0, 26.4, 28.7, 70.7, 175.6, 182.2, 48.7, 18.8, 6.0, 2.3],
        },
        {
          name: 'Temperature',
          type: 'line',
          yAxisIndex: 1,
          tooltip: { valueFormatter: value => `${value} °C` },
          data: [2.0, 2.2, 3.3, 4.5, 6.3, 10.2, 20.3, 23.4, 23.0, 16.5, 12.0, 6.2],
        },
      ],
    }),
  },
})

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
  let processedData = props.data
  const text = processedData.title
  processedData.title = {
    text
  }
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


