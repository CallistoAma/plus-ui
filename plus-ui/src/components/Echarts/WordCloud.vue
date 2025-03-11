<template>
  <div class="inherit" ref="chartContainer"></div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import 'echarts-wordcloud'
import { EchartsMixin } from './mixins';

// Props
const props = defineProps({
  config: {
    type: Object,
    required: true,
  },
  data: {
    type: Object,
    required: false,
    default: () => ({
      title: '词云图',
      series: {
        data: [
          { name: '花鸟市场', value: 1446 },
          { name: '汽车', value: 928 },
          { name: '视频', value: 906 },
          { name: '电视', value: 825 },
          { name: 'Lover Boy', value: 514 },
          { name: '动漫', value: 486 },
          { name: '音乐', value: 53 },
          { name: '直播', value: 163 },
          { name: '广播电台', value: 86 },
          { name: '戏曲曲艺', value: 17 },
          { name: '演出票务', value: 6 },
          { name: '给陌生的你听', value: 1 },
          { name: '资讯', value: 1437 },
          { name: '商业财经', value: 422 },
          { name: '娱乐八卦', value: 353 },
          { name: '军事', value: 331 },
          { name: '科技资讯', value: 313 },
          { name: '社会时政', value: 307 },
          { name: '时尚', value: 43 },
          { name: '网络奇闻', value: 15 },
          { name: '旅游出行', value: 438 },
          { name: '景点类型', value: 957 },
          { name: '国内游', value: 927 },
          { name: '远途出行方式', value: 908 },
          { name: '酒店', value: 693 },
          { name: '关注景点', value: 611 },
          { name: '旅游网站偏好', value: 512 },
          { name: '出国游', value: 382 },
        ],
      },
    }),
  },
})

// Reactive data
const baseConfig = ref({
  backgroundColor: '#fff',
  title: {
    show: false,
    left: 'center',
    textStyle: {
      fontSize: '100%',
      color: '#000',
    },
  },
  tooltip: {},
  toolbox: {
    show: false,
    orient: 'horizontal',
    itemSize: 15,
    itemGap: 10,
    left: '80%',
    feature: {
      saveAsImage: {
        show: true,
        title: 'save as image',
        type: 'png',
      },
      restore: {
        show: true,
        title: 'restore',
      },
      dataView: {
        show: true,
        title: 'data view',
        readOnly: false,
      },
      dataZoom: {
        show: true,
        title: {
          zoom: 'data zoom',
          back: 'data zoom restore',
        },
      },
    },
  },
  series: {
    type: 'wordCloud',
    width: '100%',
    height: '100%',
    gridSize: 15,
    sizeRange: [0, 60],
    rotationRange: [0, 20],
    //全局文本样式
    textStyle: {
      fontFamily: 'PingFangSC-Semibold', // 字体
      fontWeight: 600, // 字重
      // 定义文字颜色的回调函数，随机选择颜色
      color: function () {
        let colors = [
          '#fe9a8bb3', '#fe9a8b03', '#9E87FFb3', '#73DDFF', '#58D5FF'
        ];
        return colors[parseInt(Math.random() * colors.length)];
      },
    }
  },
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
.inherit {
  width: 460px;
  height: 400px;
}
</style>
