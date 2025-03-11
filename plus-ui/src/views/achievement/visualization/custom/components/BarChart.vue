<template>
  <div class="bar-echarts" style="position: relative">
    <Spin size="large" fix v-if="isloading" />
    <div :style="{ height: chartHeight, width: '100%', margin: '0 auto' }" :id="id" ref="barChart"></div>

    <!-- vue-markdown 渲染 -->
    <!-- <vue-markdown v-if="message" class="chart-description" :source="message" /> -->
  </div>
</template>

<script setup>
import { Spin } from 'ant-design-vue';
// import VueMarkdown from 'vue-markdown'
import * as echarts from 'echarts'
import elementResizeDetectorMaker from 'element-resize-detector'

// props 接收
const props = defineProps({
  name: String,
  id: String,
  data: Array,
  display: String,
  showMsg: Boolean,
  isloading: Boolean,
  message: String,
})

// 定义响应式数据
const seriesData = ref([])
const dataAxis = ref([])
const chartHeight = ref('500px')
const isLabelShow = ref(true)
const chart = ref(null)

const emit = defineEmits(['on-echarts-loaded']);

watch(
  () => props.data,
  (newData, oldData) => {
    if (newData.length !== oldData.length) {
      init(); // 重新初始化图表
    }
  },
  { deep: true } // 深度监听
);

// 计算标签旋转后的宽度和高度
const calculateRotatedLabelWidth = () => {
  const maxLength = getMaxAllowedLabelLength() + 2
  const fontSize = 16
  const angle = 75 * (Math.PI / 180)
  const rotatedWidth = Math.cos(angle) * maxLength * fontSize
  return `${Math.ceil(rotatedWidth)}`
}

const calculateBottomPercentage = () => {
  const rotatedHeight = calculateRotatedLabelHeight()
  const bottomPercentage = (rotatedHeight / 800) * 100
  return `${bottomPercentage}%`
}

const calculateRotatedLabelHeight = () => {
  const maxLength = getMaxAllowedLabelLength() + 2
  const fontSize = 16
  const angle = 30 * (Math.PI / 180)
  const rotatedHeight = Math.sin(angle) * maxLength * fontSize
  return Math.ceil(rotatedHeight)
}

// 计算允许显示的最大标签长度
const getMaxAllowedLabelLength = () => {
  const lengths = dataAxis.value.map((label) => {
    const zhPattern = new RegExp('[\u4E00-\u9FA5]+')
    let length = 0
    for (let i = 0; i < label.length; i++) {
      if (zhPattern.test(label.charAt(i))) {
        length += 2
      } else {
        length += 1
      }
    }
    return length
  })

  lengths.sort((a, b) => a - b)

  const index = Math.floor(lengths.length * 0.9) - 1
  return lengths[index]
}

// 定义图表的配置
const displayInfo = {
  horizontal: {
    xAxis: {
      type: 'value',
      axisTick: { show: true },
      axisLine: { show: true },
      axisLabel: { show: true, fontSize: 15 },
      z: 10,
    },
    yAxis: {
      type: 'category',
      splitLine: { show: false },
      axisLine: { show: true },
      axisTick: { show: true },
      axisLabel: {
        show: true,
        color: '#000',
        fontSize: 16,
        interval: 0,
      },
    },
    grid: {
      top: 30,
      left: '25%',
      right: 50,
      bottom: 60,
    },
  },
  vertical: {
    grid: {
      top: 30,
      left: calculateRotatedLabelWidth,
      right: 40,
      bottom: calculateBottomPercentage,
    },
    xAxis: {
      type: 'category',
      axisLabel: {
        inside: false,
        color: '#000',
        fontSize: 16,
        interval: 0,
        rotate: 30,
        formatter: (value) => {
          const zhPattern = new RegExp('[\u4E00-\u9FA5]+')
          let str = value
          let length = 0
          const maxAllowedLength = getMaxAllowedLabelLength()

          for (let i = 0; i < str.length; i++) {
            if (zhPattern.test(str.charAt(i))) length += 2
            else length += 1
          }

          if (length > maxAllowedLength) {
            str = str.substring(0, maxAllowedLength) + '..'
          }
          return str
        },
      },
      axisTick: { show: true },
      axisLine: { show: true },
      z: 10,
    },
    yAxis: {
      type: 'value',
      axisLine: { show: false },
      axisTick: { show: false },
      axisLabel: {
        show: true,
        fontSize: 17,
        color: '#000'
      },
    },
  },
}

// 初始化函数
const init = () => {
  seriesData.value = []
  dataAxis.value = []
  let sortedData = []

  if (props.display === 'horizontal') {
    sortedData = props.data.sort((a, b) => a.value - b.value)
  } else {
    sortedData = props.data.sort((a, b) => b.value - a.value)
  }

  sortedData.forEach((item) => {
    dataAxis.value.push(item.name)
    seriesData.value.push(item.value)
  })

  if (props.display === 'vertical') {
    chartHeight.value = '500px'
    displayInfo.vertical.grid.bottom = calculateBottomPercentage()
    displayInfo.vertical.grid.left = calculateRotatedLabelWidth()
  } else {
    chartHeight.value = Math.max(dataAxis.value.length * 30, 500) + 'px'
  }

  isLabelShow.value = dataAxis.value.length <= 40
  drawEcharts()
}

// 绘制图表
const drawEcharts = () => {
  if (chart.value) {
    echarts.dispose(chart.value) // 确保销毁已有的实例
  }

  let obj = displayInfo[props.display]
  let keys = Object.keys(obj)
  keys.forEach((item) => {
    console.log(obj[item])
    if (item !== 'grid' && obj[item].type === 'category') {
      displayInfo[props.display][item].data = dataAxis.value
    }
  })
  let orient = props.display === 'vertical' ? 'horizontal' : 'vertical'

  chart.value = echarts.init(document.getElementById(props.id))

  let title = { text: '' }
  if (props.showMsg) {
    title = {
      text: '*由于存在筛选单位与其他单位合作发文的情况，统计单位时，包含其他合作单位',
      bottom: 10,
      right: 10,
      padding: [10, 0, 0, 0],
      fontWeight: 500,
    }
  }

  let option = {
    title,
    tooltip: {
      show: true,
      formatter: function (params) {
        let r = ''
        params.forEach(function (item) {
          r +=
            item.name +
            '<br />' +
            '<span style="display:inline-block;margin-right:5px;border-radius:10px;width:10px;height:10px;background-color:#2E97F1;"></span>' +
            item.value +
            '篇' +
            '<br />'
        })
        return r
      },
      trigger: 'axis',
      axisPointer: { type: 'shadow' },
      backgroundColor: 'rgba(255, 255, 255, 1)',
      borderColor: '#CE5D5A',
      borderWidth: 1,
      padding: [10, 15, 10, 15],
      textStyle: {
        color: '#696969',
        fontSize: 16,
        fontFamily: 'Arial, sans-serif',
      },
      extraCssText: 'box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);',
    },
    grid: displayInfo[props.display].grid,
    xAxis: displayInfo[props.display].xAxis,
    yAxis: displayInfo[props.display].yAxis,
    dataZoom: [{ type: 'inside', orient }],
    series: [
      {
        type: 'bar',
        barWidth: '70%',
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: '#83bff6' },
            { offset: 0.5, color: '#188df0' },
            { offset: 1, color: '#188df0' },
          ]),
        },
        emphasis: {
          itemStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: '#2378f7' },
              { offset: 0.7, color: '#2378f7' },
              { offset: 1, color: '#83bff6' },
            ]),
          },
        },
        label: {
          show: isLabelShow.value,
          color: '#000',
          fontSize: 16,
          position: props.display === 'vertical' ? 'outside' : 'right',
        },
        data: seriesData.value,
        triggerEvent: true,
      },
    ],
  }

  chart.value.setOption(option, true)

  // 监听窗口调整
  window.addEventListener('resize', () => {
    chart.value.resize()
  })

  chart.value.on('rendered', () => {
    let picBase64 = chart.value.getDataURL({
      type: 'png',
      backgroundColor: '#fff',
    })
    emit('on-echarts-loaded', {
      url: picBase64,
      name: '柱状图',
    })
  })
}

// 生命周期钩子
onMounted(() => {
  init()

  // // 监听外层div大小变化
  // const erd = elementResizeDetectorMaker()
  // erd.listenTo(document.getElementById(props.id), () => {
  //   console.log("2222222222222222")
  //   nextTick(() => {
  //     console.log("11111111111111111111")
  //     chart.value.resize()
  //   })
  // })
})

defineExpose({
  init
});
</script>

<style scoped>
.chart-description {
  margin: 20px auto;
  width: 90%;
  text-align: left;
  color: #666;
  font-size: 14px;
}
</style>
