<template>
  <div class="graph-echarts" style="position: relative">
    <Spin size="large" fix v-if="isloading" />
    <div style="height: 650px; width: 100%; margin: 0 auto" :id="id"></div>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import { Spin } from 'ant-design-vue';
import * as echarts from 'echarts'

// 定义 props
const props = defineProps({
  name: String,
  id: String,
  data: Object,
  display: String,
  showMsg: Boolean,
  isloading: Boolean
})

const chart = ref(null)

const emit = defineEmits(['on-echarts-loaded']);

// 初始化和监听尺寸变化
onMounted(() => {
  init()
})

const init = () => {
  drawChart()
}

const drawChart = () => {
  if (chart.value) {
    echarts.dispose(chart.value) // 确保销毁已有的实例
  }

  chart.value = echarts.init(document.getElementById(props.id))
  chart.value.setOption(props.data)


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
      name: '象限图',
    })
  })
}

defineExpose({
  init
});
</script>

<style scoped></style>
