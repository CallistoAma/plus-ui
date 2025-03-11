<template>
  <div class="wordcloud-echarts" style="position: relative">
    <Spin size="large" fix v-if="isloading" />
    <div :id="id" style="height: 480px; width: 100%; margin: 0 auto"></div>
    <!-- vue-markdown 渲染 -->
    <!-- <vue-markdown v-if="message" class="chart-description" :source="message" /> -->
  </div>
</template>

<script setup>
// 引入词云和相关依赖
import { ref, onMounted, watch } from 'vue';
import * as echarts from 'echarts';
import 'echarts-wordcloud';
import merge from 'lodash/merge';
import { Spin } from 'ant-design-vue';

// 定义组件属性 props
const props = defineProps({
  id: String,
  name: String,
  data: Array,
  display: String,
  showMsg: Boolean,
  isloading: Boolean,
  fieldLabel: String,
  message: String
});

const wordData = ref([]);
const chart = ref(null);
const emit = defineEmits(['on-echarts-loaded']);

// 初始化和绘制词云图的方法
const init = () => {
  wordData.value = props.data.map(item => ({
    name: item.name,
    value: item.value
  }));
  drawEcharts();
};

const drawEcharts = () => {
  // 初始化 echarts 图表实例
  chart.value = echarts.init(document.getElementById(props.id));

  const colorList = ['#f89b6299', '#afcf7cde', '#fece5b'];
  const defaultSeries = {
    type: 'wordCloud',
    shape: 'circle',
    keepAspect: false,
    left: 'center',
    top: 'center',
    width: '100%',
    height: '100%',
    sizeRange: [12, 60],
    rotationRange: [-90, 90],
    rotationStep: 45,
    gridSize: 8,
    drawOutOfBound: false,
    layoutAnimation: true,
    textStyle: {
      color() {
        const index = Math.floor(Math.random() * colorList.length);
        return colorList[index];
      }
    },
    emphasis: {
      focus: 'self',
      textStyle: {
        textShadowBlur: 10,
        textShadowColor: '#999'
      }
    },
    data: wordData.value
  };

  const series = merge({}, defaultSeries);

  const fieldLabel = props.fieldLabel;

  chart.value.setOption({
    tooltip: {
      show: true,
      trigger: 'item',
      formatter(params) {
        return params && params.data
          ? `${fieldLabel}：${params.data.name}<br/>出现次数: ${params.data.value}`
          : '';
      },
      backgroundColor: 'rgba(255, 255, 255, 1)',
      borderColor: '#CE5D5A',
      borderWidth: 1,
      padding: [10, 15, 10, 15],
      textStyle: {
        color: '#696969',
        fontSize: 16,
        fontFamily: 'Arial, sans-serif'
      },
      extraCssText: 'box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);'
    },
    series: [series]
  });

  window.addEventListener('resize', () => {
    chart.value.resize();
  });

  chart.value.on('rendered', () => {
    const picBase64 = chart.value.getDataURL({
      type: 'png',
      backgroundColor: '#fff'
    });
    emit('on-echarts-loaded', { url: picBase64, name: '词云图' });
  });
};

// 组件挂载后初始化图表
onMounted(init);

// 监听 data 的变化重新初始化
watch(() => props.data, init);

defineExpose({
  init
});

</script>

<style scoped lang="scss">
.chart-description {
  margin: 20px auto;
  width: 90%;
  text-align: left;
  color: #666;
  font-size: 14px;
}
</style>
