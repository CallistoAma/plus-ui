<template>
  <div class="graph-echarts" style="position: relative">
    <Spin size="large" fix v-if="isloading" />
    <div style="height: 650px; width: 100%; margin: 0 auto" :id="id"></div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch, nextTick } from 'vue'
import { Spin } from 'ant-design-vue';
import * as echarts from 'echarts' // Vue 3 中建议使用 `* as echarts`

// 接收props
const props = defineProps({
  name: String,
  id: String,
  data: Array,
  display: String,
  showMsg: Boolean,
  fieldLabel: String,
  isloading: Boolean,
  yearRange: Array,
})

// 定义状态
const seriesData = ref([])
const dataAxis = ref([])
const chart = ref(null)
const emit = defineEmits(['on-echarts-loaded'])

// 初始化图表
const init = () => {
  if (props.yearRange && props.yearRange.length === 2) {
    const startYear = parseInt(props.yearRange[0])
    const endYear = parseInt(props.yearRange[1])
    dataAxis.value = Array.from(
      { length: endYear - startYear + 1 },
      (v, k) => startYear + k
    )
  }
  console.log(dataAxis.value)

  seriesData.value = props.data.map((obj) => {
    console.log(obj)
    return {
      name: obj.name,
      type: 'line',
      data: dataAxis.value.map((year) => {
        const yearData = obj.rankItems.find((item) => parseInt(item.rankYear) === year)
        return yearData ? yearData.value : 0
      }),
      smooth: true,
      showSymbol: true,
      symbol: 'circle',
      symbolSize: 6,
      lineStyle: {
        width: 2,
        type: 'solid',
      },
      itemStyle: {
        borderWidth: 2,
      },
    }
  })

  nextTick(() => drawEcharts())
}

// 绘制图表
const drawEcharts = () => {
  if (chart.value) {
    echarts.dispose(chart.value) // 确保销毁已有的实例
  }

  const flag = props.fieldLabel
  chart.value = echarts.init(document.getElementById(props.id))

  let title = { text: '' }
  if (props.showMsg) {
    title = {
      text: '*由于存在筛选单位与其他单位合作发文的情况，统计单位时，包含其他合作单位',
      bottom: 10,
      right: 10,
      padding: [10, 0, 0, 0],
      textStyle: {
        fontWeight: 500,
      },
    }
  }

  const option = {
    title,
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'line' },
      formatter: function (params) {
        let result = '年份：' + params[0].axisValueLabel + '<br/>'
        params.forEach((item) => {
          result +=
            '<span style="display:inline-block;margin-right:5px;border-radius:10px;width:10px;height:10px;background-color:' +
            item.color +
            ';"></span>' +
            item.seriesName +
            ' ：' +
            item.value +
            '<br/>'
        })
        return result
      },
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
    legend: {
      data: props.data.map((obj) => obj.name),
      top: 20,
      textStyle: { fontSize: 14, color: '#000' },
    },
    xAxis: {
      type: 'category',
      data: dataAxis.value,
      axisLabel: {
        rotate: 45,
        color: '#000',
        fontSize: 16,
      },
    },
    yAxis: {
      type: 'value',
      axisLabel: { color: '#000', fontSize: 17 },
    },
    series: seriesData.value,
  }

  chart.value.setOption(option, { notMerge: true })
  window.addEventListener('resize', () => {
    chart.value.resize()
  })

  chart.value.on('rendered', () => {
    const picBase64 = chart.value.getDataURL({
      type: 'png',
      backgroundColor: '#fff',
    })
    
    emit('on-echarts-loaded', {
      url: picBase64,
      name: '历年排名折线图',
    })
  })
}

// 当props变化时重新初始化
watch(() => props.data, init)
onMounted(init)

defineExpose({
  init
})
</script>

<style scoped>
.graph-echarts {
  width: 100%;
}
</style>
