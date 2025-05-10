<template>
  <div class="graph-echarts" style="position: relative">
    <Spin size="large" fix v-if="isloading" />
    <div style="height: 650px; width: 100%; margin: 0 auto" :id="id"></div>
  </div>
</template>

<script>
import echarts from 'echarts'

export default {
  name: 'LogisticChart',
  props: {
    name: String,
    id: String,
    data: Object,
    display: String,
    showMsg: Boolean,
    fieldLabel: String,
    yearFlag: Number, // 用于区分历史和预测年份的标志
    isloading:Boolean
  },
  data() {
    return {
      seriesDataHistory: [],
      seriesDataPrediction: [],
      dataAxis: [],
      chart: null,
    }
  },
  mounted() {
    this.init()
  },
methods: {
  init() {
    const frequencyMap = this.data.frequencyMap;
    const years = Object.keys(frequencyMap);
    const values = Object.values(frequencyMap);

    this.dataAxis = years;

    // 处理历史数据和预测数据
    this.seriesDataHistory = [];
    this.seriesDataPrediction = [];

    values.forEach((val, index) => {
      const year = this.dataAxis[index];
      const isHistory = year <= this.yearFlag;

      if (isHistory) {
        this.seriesDataHistory.push({
          year: year,
          value: val,
          isHistory: true
        });
        // 添加 null 到预测数据，以确保预测线从 yearFlag 开始
        if (year == this.yearFlag) {
          this.seriesDataPrediction.push({
            year: year,
            value: val,
            isHistory: false,
            itemStyle: {
              color: '#EE6666' // 在 yearFlag 处设置红色
            }
          });
        } else {
          this.seriesDataPrediction.push(null);
        }
      } else {
        this.seriesDataPrediction.push({
          year: year,
          value: val,
          isHistory: false
        });
      }
    });

    this.drawEcharts();
  },
  drawEcharts() {
    const flag = this.fieldLabel;
    const yearFlag = this.yearFlag;
    this.chart = echarts.init(document.getElementById(this.id));
    let title = {
      text: ''
    };
    if (this.showMsg) {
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

    const seriesHistory = this.seriesDataHistory.map(item => ({
      value: item.value,
      itemStyle: {
        color: '#EE6666'
      }
    }));

    const seriesPrediction = this.seriesDataPrediction.map(item => item ? ({
      value: item.value,
      itemStyle: item.itemStyle || {
        color: '#5470C6'
      }
    }) : null);

    const option = {
      title,
      tooltip: {
        trigger: 'axis',
        axisPointer: {
            type: 'none' // 去掉 focus 时的竖线
          },
        formatter: function (params) {
          let result = '';
          let yearSet = new Set();
          params.forEach(item => {
            if (item.name <= yearFlag) {
              if (!yearSet.has(item.name)) {
                result +=
                  '年份：' + item.name +
                  '<br />' +
                  '<span style="display:inline-block;margin-right:5px;border-radius:10px;width:10px;height:10px;background-color:#EE6666;"></span>' +
                  '历史' + flag + '数量：' + item.value +
                  '<br />';
                yearSet.add(item.name);
              }
            } else {
              result +=
                '年份：' + item.name +
                '<br />' +
                '<span style="display:inline-block;margin-right:5px;border-radius:10px;width:10px;height:10px;background-color:#5470C6;"></span>' +
                '预测' + flag + '数量：' + item.value +
                '<br />';
            }
          });
          return result;
        },
        axisPointer: {
          type: 'line'
        },
        backgroundColor: 'rgba(255, 255, 255, 1)', // 设置背景色
        borderColor: '#CE5D5A', // 设置边框颜色
        borderWidth: 1, // 设置边框宽度
        padding: [10, 15, 10, 15], // 设置内边距，上右下左
        textStyle: {
          color: '#696969', // 设置字体颜色
          fontSize: 16, // 设置字体大小
          fontFamily: 'Arial, sans-serif' // 设置字体
        },
        extraCssText: 'box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);' // 添加额外的CSS样式，如阴影
      },
      legend: {
        data: [
          { name: '历史', icon: 'circle', itemStyle: { color: '#EE6666' } },
          { name: '预测', icon: 'circle', itemStyle: { color: '#5470C6' } }
        ],
        top: 10,
      },
      xAxis: {
        type: 'category',
        data: this.dataAxis,
        axisLabel: {
          rotate: 45,
          textStyle: {
            color: '#000',
            fontSize: 16,
          },
          formatter: function (value) {
            const zhPattern = new RegExp('[\u4E00-\u9FA5]+');
            let str = value;
            let length = 0;
            for (let i = 0; i < str.length; i++) {
              if (zhPattern.test(str.charAt(i))) {
                length += 2;
              } else {
                length += 1;
              }
            }
            if (length > 15) {
              str = str.substring(0, 15) + '..';
            }
            return str;
          }
        },
      },
      yAxis: {
        type: 'value',
        axisLabel: {
          textStyle: {
            color: '#000',
            fontSize: 17,
          }
        },
      },
      series: [
        {
          name: '历史',
          type: 'line',
          data: seriesHistory,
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
        },
        {
          name: '预测',
          type: 'line',
          data: seriesPrediction,
          smooth: true,
          showSymbol: true,
          symbol: 'circle',
          symbolSize: 6,
          lineStyle: {
            color: '#5470C6',
            width: 2,
            type: 'dotted'
          },
          itemStyle: {
            color: '#5470C6'
          }
        }
      ]
    };
    this.chart.setOption(option);
    window.addEventListener('resize', () => {
      this.chart.resize();
    });

    this.chart.on('rendered', () => {
      const picBase64 = this.chart.getDataURL({
        type: 'png',
        backgroundColor: '#fff'
      });
      this.$emit('on-echarts-loaded', {
        url: picBase64,
        name: '预测历史折线图'
      });
    });
  }
}

}
</script>

<style scoped>
.graph-echarts {
  width: 100%;
}
</style>
