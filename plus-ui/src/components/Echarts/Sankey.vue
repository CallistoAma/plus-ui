<template>
    <div class="inherit" ref="chartContainer"/>
</template>

<script setup>
import { ref, reactive, watch, onMounted, defineProps } from 'vue'
import {EchartsMixin} from './mixins';

const props = defineProps({
  config: {
    type: Object,
    required: false,
    default: () => ({}),
  },
  data: {
    type: Object,
    required: false,
    default: () => ({
      title: '桑基图',
      series: {
        data: [
          { name: 'a' },
          { name: 'b' },
          { name: 'a1' },
          { name: 'a2' },
          { name: 'b1' },
          { name: 'c' },
        ],
        links: [
          { source: 'a', target: 'a1', value: 5 },
          { source: 'a', target: 'a2', value: 3 },
          { source: 'b', target: 'b1', value: 8 },
          { source: 'a', target: 'b1', value: 3 },
          { source: 'b1', target: 'a1', value: 1 },
          { source: 'b1', target: 'c', value: 2 },
        ],
      },
    }),
  },
})

// Base configuration for the chart
const baseConfig = reactive({
  title: {
    left: 'center',
    top: 0,
    textStyle: {
      fontSize: '120%',
      color: '#000',
    },
  },
  toolbox: {
    show: true,
    orient: 'horizontal',
    itemSize: '15',
    itemGap: 10,
    top: 20,
    feature: {
      saveAsImage: { show: true, title: 'save as image', type: 'png' },
      restore: { show: true, title: 'restore' },
      dataView: { show: true, title: 'data view', readOnly: false },
      dataZoom: {
        show: true,
        title: {
          zoom: 'data zoom',
          back: 'data zoom restore',
        },
      },
    },
  },
  tooltip: {
    trigger: 'item',
    triggerOn: 'mousemove|click',
    textStyle: {
      fontSize: '100%',
    },
  },
  series: {
    type: 'sankey',
    layout: 'none',
    focusNodeAdjacency: 'allEdges',
    left: 'center',
    width: '80%',
  },
})

// Media query configuration
const media = ref([
  {
    query: { maxWidth: 500 },
    option: {
      toolbox: { itemSize: '12' },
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
      baseConfig: baseConfig,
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
    baseConfig: baseConfig,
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
