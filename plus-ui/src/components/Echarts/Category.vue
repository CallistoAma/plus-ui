<template>
    <div :class="config.className"></div>
</template>

<script setup>
import { ref, computed, watch, onMounted } from 'vue'
import echartMixin from './mixins'

const props = defineProps({
  theme: {
    type: Object,
    default: () => ({
      color: '#83bff6',
      color2: '#188df0',
    }),
  },
  config: {
    type: Object,
    default: () => ({
      className: 'category',
      title: [
        {
          text: '中央三类研发活动经费规模',
          left: 'center',
          textStyle: {
            fontSize: 15,
            color: '#000',
          },
        },
      ],
      toolbox: {
        show: false,
        orient: 'horizontal',
      },
      legend: {
        show: true,
        type: 'plain',
        orient: 'horizontal',
        left: 'right',
        top: 'bottom',
      },
      xAxis: {
        type: 'category',
        position: 'bottom',
        name: '发表量',
        nameTextStyle: {
          fontSize: 14,
        },
        axisLabel: {
          show: true,
          rotate: 0,
          fontSize: 14,
        },
        axisTick: {
          alignWithLabel: true,
        },
        splitLine: {
          show: true,
        },
        axisPointer: {
          show: true,
        },
      },
      yAxis: {
        type: 'value',
        position: 'left',
        name: '年份',
        nameTextStyle: {
          fontSize: 14,
        },
        axisLabel: {
          show: true,
          rotate: 0,
          fontSize: 14,
        },
        splitLine: {
          show: true,
        },
      },
      series: {
        barWidth: '',
        stack: 'true',
        label: {
          show: true,
          color: '#fff',
          fontWeight: 500,
          fontSize: 14,
        },
      },
    }),
  },
  data: {
    type: Object,
    required: true,
  },
})

const chart = ref(null)
const xAxis = ref({})
const yAxis = ref({})
const options = ref([])
const timeline = ref([])
const media = [
  {
    query: { maxWidth: 500 },
    option: {
      grid: { bottom: 50, left: 20, right: 60, top: 70 },
      xAxis: {
        axisLabel: { rotate: 45 },
        nameGap: 0,
      },
      series: {
        label: { show: false },
        emphasis: {
          label: { show: false },
        },
      },
    },
  },
]

const itemColor = computed(() => (type = 1) => {
  const { color, color2 } = props.theme
  return new echartMixin.echarts.graphic.LinearGradient(0, 0, 0, 1, [
    { offset: 0, color: type === 1 ? color : color2 },
    { offset: 0.5, color: color2 },
    { offset: 1, color: type === 1 ? color2 : color },
  ])
})

const dataClean = () => {
  const { xAxis: xAxisConfig, yAxis: yAxisConfig, data: chartData } = props
  xAxis.value = xAxisConfig[0]
  yAxis.value = yAxisConfig[0]
  xAxisConfig[0].type === 'category' ? (xAxis.value.data = chartData.axis) : (yAxis.value.data = chartData.axis)

  const tempOptions = []
  const tempTimeline = []
  chartData.data.map((item, index) => {
    tempOptions.push({
      title: { text: item.title + '资源统计' },
      series: {
        data: item.data,
        itemStyle: { color: itemColor.value() },
        emphasis: { itemStyle: { color: itemColor.value(2) } },
      },
    })
    tempTimeline.push(item.title)
  })
  options.value = tempOptions
  timeline.value = tempTimeline
  initChart()
}

const initChart = () => {
  chart.value = echartMixin.echarts.init(document.querySelector('.chartContainer'))
  const { config } = props
  chart.value.setOption({
    baseOption: {
      timeline: {
        axisType: 'category',
        autoPlay: true,
        playInterval: 3000,
        data: timeline.value,
      },
      title: {
        left: 'center',
        top: '2%',
        textStyle: {
          fontSize: 18,
          color: '#000',
          fontWeight: 400,
        },
      },
      tooltip: {
        trigger: 'axis',
        backgroundColor: 'rgba(255,255,255,1)',
        borderColor: 'rgba(51, 51, 51, 1)',
        borderWidth: 1,
        textStyle: { color: '#666' },
        axisPointer: {
          type: 'shadow',
          label: {
            show: true,
            formatter: params => params.value.replace('\n', ''),
          },
        },
      },
      calculable: true,
      grid: { containLabel: true, bottom: 70, left: 70, right: 90 },
      xAxis: {
        ...xAxis.value,
        axisLabel: { interval: 0, rotate: 45 },
        axisTick: { alignWithLabel: true },
        splitLine: { show: false },
      },
      yAxis: yAxis.value,
      series: config.series,
    },
    options: options.value,
    media,
  })
}

watch(() => props.theme, initChart)

onMounted(() => {
  dataClean()
})
</script>
