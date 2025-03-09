<template>
  <div class="map-echarts" style="position: relative">
    <Spin size="large" fix v-if="isloading" />
    <div :id="id" class='map'></div>
    <div class="circle-container">
      <div v-for="item in circleData" :key="item.key" class="circle" :style="{ backgroundColor: getColor(item.value) }">
        <div>{{ item.name }}</div>
        <div>{{ item.value }}</div>
      </div>
    </div>
      <!-- vue-markdown 渲染 -->
      <vue-markdown v-if="message" class="chart-description" :source="message" />
  </div>
</template>

<script>
import echarts from 'echarts'
import VueMarkdown from 'vue-markdown';
import world from '@/assets/js/echarts/word.json'

export default {
  name: 'MapChart',
  components: {
    VueMarkdown
  },
  data () {
    return {
      countries: world,
      namemap: null,
      chart: null,
      circleData: [],  // 新增的用于存放专利局数据的数组
      minValue: 0,
      maxValue: 0
    }
  },
  props: {
    id: String,
    name: String,
    data: Array,
    display: String,
    showMsg: Boolean,
    isloading: Boolean,
    message:String,
  },
  mounted () {
    this.init()
  },
  methods: {
    init () {
      console.log(this.data)
      this.namemap = this.countries.namemap
      // 处理数据,如USA与United States对应等
      const presetData = this.data.map(item => {
        if (item.name === 'USA') {
          return { ...item, name: 'United States' };
        } else if (item.name === 'England') {
          return { ...item, name: 'United Kingdom' };
        } else if(item.name === '世界知识产权组织'){
          return {...item,name:'WIPO'};
        }else if(item.name === '欧洲专利局'){
          return {...item,name:'EPO'};
        }else{
          return item;
        }
      });
      
      console.log(presetData)

      // 筛选出既不在namemap键中也不在namemap值中的数据,也就是针对WIPO和EPO进行处理
      const notInNameMap = presetData.filter(item => {
        const englishname = Object.keys(this.namemap).find(name => this.namemap[name] === item.name);
        return !this.namemap[item.name] && !englishname;
      });
      console.log(notInNameMap)

      // 转换后的数据格式(地图中所需的数据格式)
      const formattedData = presetData.map(item => ({
        name: this.namemap[item.name] || item.name,
        value: item.value
      }));
      console.log(formattedData)


      // 筛选出专利局的数据
      this.circleData = presetData.filter(item => item.name === 'WIPO' || item.name === 'EPO');
      console.log(this.circleData);

      // 获取数据中的最大值和最小值
      this.maxValue = Math.max(...formattedData.map(item => item.value));
      this.minValue = Math.min(...formattedData.map(item => item.value));
      
      this.drawChart(this.namemap, formattedData);
    },
    drawChart (name, data) {
      this.chart = echarts.init(document.getElementById(this.id));
      window.addEventListener('resize', () => {
        this.chart.resize();
      });

      const maxValue = Math.max(...data.map(item => item.value));

      this.chart.setOption({
        grid: {
          width: '100%',
          height: '100%',
          left: '0%',
          right: '0%',
          bottom: '0%',
          containLabel: true
        },
        tooltip: {
          trigger: 'item',
          formatter: function (val) {
            if (val.data == null) return;
            return val.data.name + ': ' + val.data.value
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
        visualMap: {
          max: maxValue,
          min: 0,
          type: 'continuous',
          show: true,
          textStyle: {
            fontSize: 14,
            color: 'black'
          },
          realtime: false,
          calculable: true,
          inRange: {
            color: ['#c9e9fb', '#89ccf7', '#589ecf', '#366da5', '#0a3d70']
          }
        },
        series: [
          {
            type: 'map',
            name: '世界地图',
            mapType: 'world',
            roam: true,
            label: {
              show: false
            },
            zoom: 1.2,
            itemStyle: {
              borderWidth: 0.5,
              borderColor: '#fff',
              borderType: 'solid'
            },
            emphasis: {
              label: {
                show: true,
                color: '#000'
              },
              itemStyle: {
                areaColor: '#FF6347'
              }
            },
            nameMap: name,
            data: data
          }
        ]
      });

      this.chart.on('mouseover', params => {
        if (params.componentType === 'visualMap') {
          const selected = data.find(item => item.value === params.value);
          if (selected) {
            this.chart.dispatchAction({
              type: 'highlight',
              name: selected.name
            });
          }
        }
      });

      this.chart.on('mouseout', params => {
        if (params.componentType === 'visualMap') {
          const selected = data.find(item => item.value === params.value);
          if (selected) {
            this.chart.dispatchAction({
              type: 'downplay',
              name: selected.name
            });
          }
        }
      });
    },
    getColor (value) {
      const minColor = [201, 233, 251]; // '#c9e9fb'
      const maxColor = [10, 61, 112]; // '#0a3d70'

      const interpolateColor = (start, end, factor) => {
        const result = start.slice();
        for (let i = 0; i < 3; i++) {
          result[i] = Math.round(result[i] + factor * (end[i] - start[i]));
        }
        return `rgb(${result[0]}, ${result[1]}, ${result[2]})`;
      };

      const factor = (value - this.minValue) / (this.maxValue - this.minValue);
      return interpolateColor(minColor, maxColor, factor);
    },
  }
}
</script>

<style scoped>
.map-echarts {
  width: 100%;
}
.map-echarts .map {
  width: 100%;
  margin: 0 auto;
  height: 600px;
  background-color: white;
  background-size: 100% 100%;
}
.circle-container {
  position: absolute;
  bottom: 20px;
  left: 50%;
  transform: translateX(-50%);
  display: flex;
  justify-content: center;
  gap: 20px;
}
.circle {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  font-size: 16px;
  color: #000;
  text-align: center;
}
.chart-description {
  margin: 20px auto; /* 调整文字与图表的间距 */
  width:90%;
  text-align: left;     /* 保证文本内容左对齐 */
  color: #666; /* 设置文字颜色 */
  font-size: 14px; /* 设置文字大小 */
}

</style>
