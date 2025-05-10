<template>
  <div class="graph-echarts" style="position: relative">
    <Spin size="large" fix v-if="isloading" />
    <div style="height: 650px; width: 100%; margin: 0 auto" :id="id"></div>
  </div>
</template>

<script setup>
import * as echarts from 'echarts';
import { Spin } from 'ant-design-vue';

// 定义默认 props
const props = defineProps({
  name: String,
  id: String,
  data: Object,
  display: String,
  showMsg: Boolean,
  fieldLabel: String,
  isloading: Boolean
})
const emit = defineEmits(['on-echarts-loaded']);

const chart = ref(null);
const seriesData = ref([]);
const dataAxis = ref([]);

const init = () => {
  const years = Object.keys(props.data);
  const values = Object.values(props.data);
  dataAxis.value = years;
  seriesData.value = values;

  drawEcharts();
};

const drawEcharts = () => {
  if (chart.value) {
    echarts.dispose(chart.value) // 确保销毁已有的实例
  }

  const flag = props.fieldLabel;
  chart.value = echarts.init(document.getElementById(props.id));
  let title = {
    text: ''
  };

  if (props.showMsg) {
    title = {
      text: '*由于存在筛选单位与其他单位合作发文的情况，统计单位时，包含其他合作单位',
      bottom: 10,
      right: 10,
      padding: [10, 0, 0, 0],
      textStyle: {
        fontWeight: 500
      }
    };
  }

  const option = {
    title,
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'none'
      },
      formatter: function (params) {
        let result = '';
        params.forEach(item => {
          result +=
            '年份：' + item.name +
            '<br />' +
            '<span style="display:inline-block;margin-right:5px;border-radius:10px;width:10px;height:10px;background-color:#EE6666;"></span>' +
            flag + '数量：' + item.value +
            '<br />';
        });
        return result;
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
    xAxis: {
      type: 'category',
      data: dataAxis.value,
      axisLabel: {
        rotate: 45,
          color: '#000',
          fontSize: 16
      }
    },
    yAxis: {
      type: 'value',
      axisLabel: {
          color: '#000',
          fontSize: 17
      }
    },
    series: [
      {
        name: '数量',
        type: 'line',
        data: seriesData.value,
        smooth: true,
        showSymbol: true,
        symbol: 'circle',
        symbolSize: 6,
        lineStyle: {
          color: '#EE6666',
          width: 2,
          type: 'solid'
        },
        itemStyle: {
          color: '#EE6666'
        }
      }
    ]
  };

  chart.value.setOption(option);
  window.addEventListener('resize', () => {
    chart.value.resize();
  });

  chart.value.on('rendered', () => {
    const picBase64 = chart.value.getDataURL({
      type: 'png',
      backgroundColor: '#fff'
    });
    emit('on-echarts-loaded', {
      url: picBase64,
      name: '历年发文数量折线图'
    });
  });
};

onMounted(() => {
  nextTick(() => {
    const element = document.getElementById(props.id);
    if (element) {
      init();
    } else {
      console.error("Chart container not found");
    }
  });
});

defineExpose({
  init
})
</script>

<style scoped>
.graph-echarts {
  width: 100%;
}
</style>
