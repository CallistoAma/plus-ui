<template>
  <div class="inherit" ref="chartContainer"></div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { EchartsMixin } from './mixins';

// 定义 props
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
      title: '关系图',
      series: {
        data: [
          { name: 'Annelli Sandbæk(10)', value: 10, symbolSize: 9.49 },
          { name: 'Torsten Lauritzen(15)', value: 15, symbolSize: 11.62 },
          { name: '杨跃进(24)', value: 24, symbolSize: 14.7 },
          { name: '吴永健(23)', value: 23, symbolSize: 14.39 },
          { name: '徐波(11)', value: 11, symbolSize: 9.95 },
        ],
        links: [
          { source: 'Annelli Sandbæk(10)', target: 'Torsten Lauritzen(15)', value: '10' },
          { source: '杨跃进(24)', target: '徐波(11)', value: '10' },
          { source: '吴永健(23)', target: '陈纪林(12)', value: '10' },
          { source: '杨慧霞(54)', target: '孙伟杰(10)', value: '10' },
          { source: 'Fereidoun Azizi(14)', target: 'Farzad Hadaegh(11)', value: '10' },
        ],
      },
    }),
  }
});

// 响应式状态
const baseConfig = ref({
  title: {
    left: 'center',
    top: 0,
    textStyle: {
      fontSize: '100%',
      color: '#000',
    },
  },
  tooltip: {
    show: true,
    trigger: 'item',
    triggerOn: 'mousemove|click',
    formatter: function (params) {
      const { dataType, data } = params;
      if (dataType === 'node') {
        return `${params.marker} ${data.name} : ${data.value}`;
      } else if (dataType === 'edge') {
        return `${data.source} - ${data.value} - ${data.target}`;
      }
    },
  },
  series: {
    type: 'graph',
    layout: 'force',
    focusNodeAdjacency: true,
    roam: true,
    left: 'center',
    draggable: true,
    lineStyle: {
      width: 1,
      color: '#dedede',
      opacity: 0.9,
      curveness: 0.3,
    },
    zoom: 1,
    legendHoverLink: true,
    hoverAnimation: true,
    label: {
      show: true,
      position: 'top',
    },
    edgeSymbolSize: 12,
    edgeLabel: {
      textStyle: {
        fontSize: '100%',
      },
    },
    emphasis: {
      lineStyle: {
        color: '#000',
      },
    },
    force: {
      repulsion: 200,
      gravity: 0.1,
      edgeLength: 150,
    },
    itemStyle: {
      borderColor: '#fff',
      borderWidth: 1,
      color: function () {
        const colors = [
          '#fda67e', '#81cacc', '#cca8ba', '#88cc81', '#82a0c5',
          '#fddb7e', '#735ba1', '#bda29a', '#6e7074', '#546570'
        ];
        return colors[Math.floor(Math.random() * colors.length)];
      },
    },
  },
})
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
.border {
  border: 1px solid #e8eaec;
}

.noBorder {
  border: 0 !important;
}

.notice {
  text-align: left;
  line-height: 22px;
  font-size: 14px;
  margin-left: 2.2%;
}

.inherit {
  /* 根据需求添加样式 */
  width: 460px;
  height: 400px;
}
</style>
