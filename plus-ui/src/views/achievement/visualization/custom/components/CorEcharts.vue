<template>
  <div class="graph-echarts" style="position: relative">
    <Spin size="large" fix v-if="isloading" />
    <div :id="id" :style="containerStyle" ref="corChart"></div>
  </div>
</template>

<script setup>
import { ref, onMounted, onBeforeUnmount, nextTick, watch } from 'vue'
import { Spin } from 'ant-design-vue';
import * as echarts from 'echarts'
import elementResizeDetectorMaker from "element-resize-detector";

// 定义 props
const props = defineProps({
  name: String,
  id: String,
  data: Object,
  display: String,
  showMsg: Boolean,
  layout: Number,
  isloading: Boolean,
})

// 定义 ref
const corChart = ref(null)
const chart = ref(null)
const containerStyle = ref({
  width: '100%',
  height: '650px',
  margin: '0 auto',
})

const emit = defineEmits(['on-echarts-loaded'])

watch(
  () => props.data,
  (newData, oldData) => {
    if (newData.length !== oldData.length) {
      init(); // 重新初始化图表
    }
  },
  { deep: true } // 深度监听
);

// 初始化图表
const drawEcharts = () => {
  if (chart.value) {
    echarts.dispose(chart.value) // 确保销毁已有的实例
  }
  
  chart.value = echarts.init(document.getElementById(props.id))
  chart.value.setOption(props.data)

  chart.value.on('rendered', () => {
    const picBase64 = chart.value.getDataURL({
      type: 'png',
      backgroundColor: '#fff',
    })
    emit('on-echarts-loaded', {
      url: picBase64,
      name: '合作网络图',
    })
  })

  if (props.layout === 4) {
    containerStyle.value.height = '500px'
  } else {
    const nodes = chart.value.getModel().getSeriesByIndex(0).getData()._itemLayouts
    let minY = Infinity, maxY = -Infinity

    nodes.forEach(node => {
      if (node[1] < minY) minY = node[1]
      if (node[1] > maxY) maxY = node[1]
    })

    const padding = 40
    const height = parseInt(maxY - minY + 2 * padding)
    containerStyle.value.height = `${height}px`
  }
}

// 图表自适应大小
const resizeChart = () => {
  if (chart.value) {
    chart.value.resize()
  }
}

// 初始化和监听尺寸变化
onMounted(() => {
  init()

  window.addEventListener('resize', resizeChart)

  const erd = elementResizeDetectorMaker()
  erd.listenTo(corChart.value, () => {
    nextTick(() => {
      if (chart.value) {
        chart.value.resize()
      }
    })
  })
})

const init=()=>{
  drawEcharts()
}

// 卸载事件
onBeforeUnmount(() => {
  window.removeEventListener('resize', resizeChart)
  if (chart.value) {
    chart.value.dispose()
  }
  const erd = elementResizeDetectorMaker()
  if (corChart.value) {
    erd.removeAllListeners(corChart.value)
  }
})

// 暴露 init 方法给父组件
defineExpose({
  init,
})
</script>

<style scoped>
.chartContainer {
  width: 100%;
  height: 100%;
  min-height: 650px;
  margin: auto;
}
</style>
