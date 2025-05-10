<template>
  <div class="analysis-detail">
    <template v-if="!isError">
      <div class="chart-box">
        <div class="chart-box-content">
          <template v-for="(item, index) in chartList">
            <div class="row line-chart" :key="item.id" v-if="!item.disabled">
              <!--这部分是每个图表上面的头部-->
              <div class="chart-box-header">
                <div class="chart-box-header-select">
                  <!-- 这个select主要针对合作分析图 -->
                  <el-select class="analysis-select analysis-select-display" v-model="item.currentOptionNum" v-if="
                    item.chartType === 'analyzeCollaboration' ||
                    item.chartType === 'hotAnalysis'
                  " @change="handleOptionChange(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon type="logo-buffer" size="16" class="v-a-m" /> -->
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          {{ item.fieldLabel }}数（topN）
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item in corChartnumOptions" :value="item.value"
                      :key="item.value + 'corChartnumOptions'" :label="item.label">
                    </el-option>
                  </el-select>

                  <el-select class="analysis-select analysis-select-display" v-model="item.colorTheme" v-if="
                    item.chartType === 'analyzeCollaboration' ||
                    item.chartType === 'hotAnalysis'
                  " @change="changeColorTheme(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon type="logo-buffer" size="16" class="v-a-m" /> -->
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">配色方案
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item in colorThemeOptions" :value="item.value" :key="item.value"
                      :label="item.label">
                      <img :src="item.path" width="100px" height="20px" alt="" />
                    </el-option>
                  </el-select>

                  <!-- 针对于合作分析图的布局算法 -->
                  <el-select class="analysis-select analysis-select-display" v-model="item.currentLayout" v-if="
                    item.chartType === 'analyzeCollaboration' ||
                    item.chartItem === 'keyword_co_occurrence'
                  " @change="changeLayout(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon type="logo-buffer" size="16" class="v-a-m" /> -->
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          布局
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item in layoutOptions" :value="item.value" :key="item.value" :label="item.label">
                    </el-option>
                  </el-select>

                  <!-- 针对于合作分析图的斥力选择框 -->
                  <div v-if="
                    (item.chartType === 'analyzeCollaboration' ||
                      item.chartType === 'hotAnalysis') &&
                    item.currentLayout === 0
                  " class="block">
                    <div style="font-size: 16px; padding-top: 5px; width: 90px">
                      斥力数值：
                    </div>
                    <el-input-number v-model="item.curRepulsion" :step="500" @change="changeRepulsion(index)"
                      label="斥力数值" :max="5000" :min="1000" size="small"></el-input-number>
                  </div>

                  <!-- 这个select主要针对象限图-->
                  <el-select class="analysis-select analysis-select-display" v-model="item.currentOptionNum"
                    v-if="item.chartItem === 'quadrant'" @change="changeBurstStrength(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon type="logo-buffer" size="16" class="v-a-m" /> -->
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          爆发强度（topN）
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item in burstStrengthOptions" :value="item.value"
                      :key="item.value + 'burstStrengthOptions'" :label="item.label"></el-option>
                  </el-select>
                  <el-select class="analysis-select analysis-select-display" v-model="item.colorTheme"
                    v-if="item.chartItem === 'quadrant'" @change="changeColorTheme1(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          配色方案
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item in colorThemeOptions" :value="item.value" :key="item.value"
                      :label="item.label">
                      <img :src="item.path" width="100px" height="20px" alt="" />
                    </el-option>
                  </el-select>
                  <el-select class="analysis-select analysis-select-display" v-model="item.yearDisplay"
                    v-if="item.chartItem === 'quadrant'" @change="changeYearDisplay(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon type="logo-buffer" size="16" class="v-a-m" /> -->
                        <el-icon>
                          <Filter />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          节点显示
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item in yearDisplayOptions" :value="item.value" :key="item.value"
                      :label="item.label">
                    </el-option>
                  </el-select>

                  <!-- 这个select针对于爆发时间序列图 -->
                  <el-select class="analysis-select analysis-select-display" v-model="item.currentOptionNum"
                    v-if="item.chartItem === 'hot_keyword_boom'" @change="changeBurstStrength2(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon type="logo-buffer" size="16" class="v-a-m" /> -->
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          爆发强度（topN）
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item in burstStrengthOptions2" :value="item.value"
                      :key="item.value + 'burstStrengthOptions2'" :label="item.label"></el-option>
                  </el-select>
                  <el-select class="analysis-select analysis-select-display" v-model="item.yLabel"
                    v-if="item.chartItem === 'hot_keyword_boom'" @change="changeyLabel(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon type="logo-buffer" size="16" class="v-a-m" /> -->
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          y轴维度
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item in yLabelOptions" :value="item.value" :key="item.value" :label="item.label">
                    </el-option>
                  </el-select>

                  <!-- 下面的select需要进行修改，表示的是根据检索的结果对于柱状图进行条数的限制 -->
                  <el-select v-if="item.currentNum !== undefined" v-model="item.currentNum"
                    class="analysis-select analysis-select-display" @change="handleCurrentNumChange(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon type="logo-buffer" size="16" class="v-a-m" /> -->
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          显示结果数
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item2 in item.numOptions" :value="item2.value" :key="item2.value + 'numOptions'"
                      :label="item.label"></el-option>
                  </el-select>

                  <!-- 主要针对于排名分析和历年分析的垂直和水平显示 -->
                  <el-select v-if="item.currentDisplay !== undefined" v-model="item.currentDisplay"
                    class="analysis-select analysis-select-display2" @change="handleCurrentDisplayChange(item.id)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon size="16" class="v-a-m"  /> -->
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          显示
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item in displayOptions" :value="item.value" :key="item.value + 'displayOptions'"
                      :label="item.label">
                    </el-option>
                  </el-select>

                  <!-- 对于国家的排名分析选择 -->
                  <el-select v-if="item.chartItem === 'area_ranking'" v-model="item.name"
                    class="analysis-select analysis-select-display2" @change="changeMapOrBar(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon type="logo-buffer" size="16" class="v-a-m" /> -->
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          图表类型
                        </span>
                      </span>
                    </template>
                    <el-option v-for="item in mapOrBarOptions" :value="item.value" :key="item.value + 'displayOptions'"
                      :label="item.label">
                    </el-option>
                  </el-select>

                  <!-- 年份范围选择器 -->
                  <div v-if="item.flag === undefined" class="block">
                    <div style="font-size: 16px; padding-top: 5px; width: 90px;">
                      年份选择：
                    </div>
                    <el-date-picker v-model="item.yearRange" type="yearrange" unlink-panels range-separator="至"
                      start-placeholder="开始年份" end-placeholder="结束年份" :shortcuts="shortcuts"
                      @change="changeYearRange(index, item.yearRange)" />
                  </div>

                  <div v-if="
                    item.chartType === 'analyzeCollaboration' ||
                    item.chartType === 'hotAnalysis'
                  " class="block">
                    <div style="font-size: 16px; padding-top: 5px; width: 90px;"
                      v-if="item.chartItem !== 'keyword_co_occurrence'">
                      合作次数：
                    </div>
                    <div style="font-size: 16px; padding-top: 5px; width: 90px;" v-else>
                      共现次数：
                    </div>
                    <el-slider v-model="item.currentEdgeNum" show-input :min="item.minEdgeNum" :max="item.maxEdgeNum"
                      :format-tooltip="formatTooltip" @change="changeEgde(index)">
                    </el-slider>
                  </div>

                  <!-- 对于合作分析图中剔除多选框 -->
                  <el-select v-if="
                    item.chartType === 'analyzeCollaboration' ||
                    item.chartType === 'hotAnalysis'" v-model="item.excludeNodes" multiple collapse-tags
                    style="margin-left: 20px" class="analysis-select analysis-select-display3"
                    :placeholder="`请选择要剔除的${item.fieldLabel}`" @change="deleteNodes(index)">
                    <template v-slot:prefix>
                      <span size="small">
                        <!-- <Icon type="logo-buffer" size="16" class="v-a-m" /> -->
                        <el-icon>
                          <Operation />
                        </el-icon>
                        <span class="v-a-m prefix-text">
                          剔除{{ item.fieldLabel }}
                        </span>
                      </span>
                    </template>
                    <el-option v-for="(item2, index) in item.nodes" :key="item2.value + index" :label="item2.value"
                      :value="item2.value">
                    </el-option>
                  </el-select>
                  <div class="order-title" v-if="item.flag === 'sql'">{{ item.cnName }}</div>
                </div>

                <div class="chart-box-header-btn">
                  <!-- <el-input class="prompt" placeholder="输入想要分析的主题" size="small" v-model="item.prompt">
                    <template v-slot:append>
                      <el-button size="small" @click="analysisByLLM(index)" type="primary">AI分析</el-button>
                    </template>
                  </el-input> -->
                  <el-button type="primary" class="analysis-btn download-btn" title="下载为图片" color="#427dcc">
                    <el-icon>
                      <Download />
                    </el-icon>
                    <span style="padding-left: 2rem"></span>
                    <a :download="item.name" :href="item.currentImgUrl">下载</a>
                  </el-button>
                  <el-button v-if="!item.resetDisable" type="primary" class="analysis-btn"
                    @click="handleResetBtn(item.id)" title="还原图表" color="#427dcc">
                    <el-icon>
                      <RefreshLeft />
                    </el-icon>
                  </el-button>
                </div>


              </div>

              <!--下面的就是每个图表具体的显示-->
              <div class="chart-wrap">
                <div style="display: flex">
                  <div class="order-title" v-if="item.flag === undefined">{{ item.cnName }}</div>
                  <el-tooltip effect="light" placement="right" v-if="
                    item.chartType === 'logisticGlm' ||
                    item.chartType === 'logistic'
                  ">

                    <template v-slot:content>
                      <div v-if="item.chartType === 'logistic'" class="tooltip-content">
                        {{ SklearnPreventDeicribe }}
                      </div>
                      <div v-if="item.chartType === 'logisticGlm'" class="tooltip-content">
                        {{ GlmPreventDeicribe }}
                      </div>
                    </template>
                    <el-icon class="custom-icon">
                      <InfoFilled />
                    </el-icon>
                  </el-tooltip>
                </div>
                <component v-if="item.flag === undefined" :is="getComponent(item.name)" :id="item.id" theme="shine"
                  :name="item.name" :ref="setChildRef(item.id)" :data="item.data" :message="item.message !== undefined ? item.message : undefined
                    " class="chart" :fieldLabel="item.fieldLabel !== undefined ? item.fieldLabel : undefined
                      " :display="item.currentDisplay !== undefined
                        ? item.currentDisplay
                        : undefined
                        " v-loading="item.isloading" :layout="item.currentLayout !== undefined
                          ? item.currentLayout
                          : undefined
                          " :yearFlag="item.chartType === 'logistic' ||
                            item.chartType === 'logisticGlm'
                            ? item.yearRange[1]
                            : undefined
                            " :yearRange="item.chartType === 'annualRank' ? item.yearRange : undefined
                              " @on-echarts-loaded="(info) => {
                                getImgUrl(info, index)
                              }
                                " :style="item.style" @on-click="handleChartClick" />

                <component v-else :is="chartComponents[echartWidgetTypes.getLabelByValue(item.type)]"
                  :data="item.data.data" class="chart" width="95%" height="500px" :config="item.css" />
              </div>
            </div>
          </template>
        </div>
      </div>
    </template>
  </div>
</template>

<script setup>
import { deepClone } from '@/utils'
import sysEnum from '@/enums/sysEnum';
import {
  createQuadrantChart,
  createQuadrantOption,
  createTimeSeriesChart,
} from './utils/newAreaUtil.js'

import { getAnnualChartData, getRankChartData, getCorChartData, getAnnualAndRankingStatisticsCount, getNewAreaChartData } from '@/api/achievement/visualization/index'

import { setColor, createChart, changeLayoutUtil } from './utils/colchartUtil.js'
import {
  corChartnumOptions,
  burstStrengthOptions,
  burstStrengthOptions2,
  orderOptions,
  displayOptions,
  layoutOptions,
  yLabelOptions,
  yearDisplayOptions,
  mapOrBarOptions,
  shortcuts
} from './options.js'

import chartComponents from '@/components/Echarts/index.js'; // 导入图表组件映射
import OPTIONS from '@/components/Echarts/options';
const { echartWidgetTypes } = sysEnum;

// @ts-ignore
import BarChart from './components/BarChart.vue'
// @ts-ignore
import AnnualChart from './components/AnnualChart.vue'
// @ts-ignore
import AnunalRankChart from './components/AnnualRankChart.vue'
// @ts-ignore
import WordCloudChart from './components/WordCloudEcharts.vue'
// @ts-ignore
import CorChart from './components/CorEcharts.vue'
// import MapChart from './components/MapEcharts.vue'
// @ts-ignore
import QuadrantChart from './components/QuadrantChart.vue'
// @ts-ignore
import TimeSeriesChart from './components/TimeSeriesChart.vue'
// import LogisticChart from './components/LogisticChart.vue'
import ascSvg from '@/assets/images/svg/asc.svg'
import descSvg from '@/assets/images/svg/desc.svg'
import { colorThemeOptions } from './colorThemes/colorTheme.js'

// 图表组件映射表
const componentMap = {
  AnnualChart,
  BarChart,
  AnunalRankChart,
  CorChart,
  QuadrantChart,
  TimeSeriesChart,
  WordCloudChart
  // 可以继续添加其他组件
};

const chartList = ref([])
const numOptions = ref([])
const isError = ref(false)
// 动态存储子组件的 ref
const childRefs = ref({})

//测试的对于成熟度预测的说明
const SklearnPreventDeicribe = ref('使用曲线拟合算法根据历史数据预测出的成熟度曲线，根据预测出的曲线给出未来数十年的预测值')
const GlmPreventDeicribe = ref('大模型预测指历史数据经由智谱清言提供的GLM4大模型预测，得到未来发展的预测数据。')

const { proxy } = getCurrentInstance();

// 动态设置 ref 的方法
const setChildRef = (id) => (el) => {
  if (el) {
    childRefs.value[id] = el
  }
}

const cleanCharts = () => {
  chartList.value = []
}

const setCharts = () => {
  chartList.value = deepClone(chartList.value); // 深拷贝数据
  nextTick(() => {
    console.log(chartList.value); // 在 DOM 更新之后再次输出
  });
}

const formatTooltip = (value) => {
  return `合作/共现次数 ≥ ${value} 的边会显示` // 自定义格式化字符串
}

const getComponent = (name) => {
  return componentMap[name] || null;
}

//--------------------------------------------------具体图表的代码-----------------------------------------------------------------
//添加sql的图
const addSqlChart = (chart) => {
  console.log(chart)
  chartList.value.push(chart)
}




//添加排名分析的图
const addBarChart = (chart) => {
  console.log(chart)
  initRankChart(chart)
  chartList.value.push(chart)
  console.log(chartList.value);
}

//对于国家排名分析，可以换成条形图
const changeMapOrBar = (index) => {
  console.log(index)
  const selectedChart = chartList.value[index]
  console.log(selectedChart.name)
  //this.charts[index].name = selectedChart
  if (selectedChart.name === 'BarChart') {
    chartList.value[index].currentDisplay = 'horizontal'
  } else {
    chartList.value[index].currentDisplay = undefined
  }
  nextTick(() => {
    proxy.$refs[selectedChart.id][0].init();
  })
}

const initRankChart = (chart) => {
  //初始化一个空数组 Arr，用于存储机构值大于零的项，t是对于orgsData处理过的数组
  const valueArr = []
  let t = chart.data.map((item) => {
    if (parseInt(item.value) > 0) {
      valueArr.push(item)
    }
    return {
      key: item.key,
      value: parseInt(item.value),
      rate: item.rate,
      id: item.id ? item.id : undefined,
    }
  })

  chart.originalData = t.map((item) => {
    return {
      name: item.key,
      value: item.value,
      id: item.id ? item.id : undefined,
    }
  })

  chart.numOptions = initNumOption(t)
  //默认选择数据为option中的第一条数据
  const [currentNum] = chart.numOptions
  if (chart.currentNum === '') {
    chart.data =
      chart.currentNum !== undefined
        ? chart.originalData.slice(0, currentNum.value)
        : chart.originalData
    chart.currentNum =
      chart.currentNum !== undefined ? currentNum.value : undefined
  } else {
    chart.data =
      chart.currentNum !== undefined
        ? chart.originalData.slice(0, chart.currentNum)
        : chart.originalData
  }
}

//年度分析的图表
const addAnnualChart = (chart) => {
  console.log(chart)
  chartList.value.push(chart)
  console.log(chartList.value)
}

//这是添加历年排名的图表
const addAnnualRankChart = (chart) => {
  const t = []
  for (var i = 1; i <= 10; i++) {
    t.push({
      value: i,
      label: i,
    })
  }
  chart.originalData = chart.data

  //chart.numOptions = this.initNumOption(chart.data)
  chart.numOptions = t
  //默认选择数据为option中的第5条数据
  // const [currentNum] = chart.numOptions
  const [currentNum] = [chart.numOptions[4]];
  if (chart.currentNum === '') {
    chart.data =
      chart.currentNum !== undefined
        ? chart.originalData.slice(0, currentNum.value)
        : chart.originalData
    chart.currentNum =
      chart.currentNum !== undefined ? currentNum.value : undefined
  } else {
    chart.data =
      chart.currentNum !== undefined
        ? chart.originalData.slice(0, chart.currentNum)
        : chart.originalData
  }

  chartList.value.push(chart)
  console.log(chartList.value)
}

//这是柱状图选择显示的数据条数
const handleCurrentNumChange = (index) => {
  console.log(chartList.value[index].originalData)
  const { id, currentNum: num, originalData: data } = chartList.value[index]
  chartList.value[index].data = data.slice(0, num)

  //调用子组件的方法，重新渲染图表
  nextTick(() => {
    childRefs.value[id].init()
  })
}

//获取图表的下载地址和名称
const getImgUrl = ({ url, name }, index) => {
  chartList.value[index].currentImgUrl = url
  chartList.value[index].currentImgName = name + '.png'
}

//初始化结果数下拉框数据
const initNumOption = (data) => {
  let min = Math.floor(data.length / 10)
  let max = Math.ceil(data.length / 10)
  let t = []
  if (data.length > 10) {
    min = max === min ? min - 1 : min
    for (let i = 1; i <= min; i++) {
      t.push({
        value: i * 10,
        label: i * 10,
      })
    }
  }
  t.push({
    value: data.length,
    label: '全部',
  })
  return t
}

//还原图表位置
const handleResetBtn = (id) => {
  nextTick(() => {
    proxy.$refs[id][0].drawEcharts()
  })
}

//柱状图选择水平/垂直显示
const handleCurrentDisplayChange = (id) => {
  nextTick(() => {
    childRefs.value[id].init()
    // proxy.$refs[id][0].init();
  });
};

const emit = defineEmits(['on-search-organziation']);
const handleChartClick = (data) => {
  emit('on-search-organziation', data);
};

//初始化合作次数的select：
const initEdgeOption = (data) => {
  if (data.length === 0) {
    return {
      defaultEdgeNum: 0,
      maxEdgeNum: 0,
      minEdgeNum: 0,
    }
  } else {
    var corChartedgeOptions = []
    //this.corChartedgeOptions.length = 0
    const count = 10
    const minValue = Math.min(...data)
    const maxValue = Math.max(...data)
    //生成10个数字供选择框使用
    const step = (maxValue - minValue) / count
    for (let i = 1; i < count; i++) {
      const value = parseInt(minValue + i * step)
      corChartedgeOptions.push({
        value: value,
        //label: i === 0 ? `全部` : `前${count-i}/${count}(≥${value})`
        label: `前${count - i}/${count}(≥${value})`,
      })
    }

    //为了解决合作次数相差较大，将最小梯度中的边再进行一次划分
    var minInterval = parseInt(minValue + step)
    var step2 = 0
    var count2 = 5
    if (minInterval >= 5) {
      step2 = minInterval / count2
    } else {
      step2 = 1
      count2 = minInterval
    }

    for (let i = 0; i < count2; i++) {
      const value = parseInt(i * step2)
      corChartedgeOptions.unshift({
        value: i === 0 ? 1 : value,
        label: i === 0 ? `全部` : `≥${value}`,
      })
    }

    //逆转前五个元素
    let reverseNum = corChartedgeOptions.slice(0, count2)
    reverseNum.reverse()
    for (let i = 0; i < reverseNum.length; i++) {
      corChartedgeOptions[i] = reverseNum[i]
    }

    if (corChartedgeOptions[1].value === 1) {
      corChartedgeOptions.splice(1, 1)
    }

    const result = {
      defaultEdgeNum: corChartedgeOptions[1].value,
      maxEdgeNum: maxValue,
      minEdgeNum: minValue,
    }
    return result
  }
}

//添加合作图表
const addCorChart = (chart) => {
  chart.currentOptionNum = 20
  chart.colorTheme = 'classic'
  chart.currentEdgeNum = 1
  chart.currentLayout = 0
  chart.curRepulsion = 2000
  chart.data = createChart(chart)
  console.log(chart)
  chart.excludeNodes = []
  const result = initEdgeOption(
    chart.data.series[0].links.map((link) => link.value)
  )
  //再次渲染图，以实现默认选择第二个合作次数
  chart.currentEdgeNum = result.defaultEdgeNum
  chart.minEdgeNum = result.minEdgeNum
  chart.maxEdgeNum = result.maxEdgeNum
  chart.data = createChart(chart)
  chart.nodes = chart.originalData.authorNodes.map((item) => {
    return {
      value: item.nodeName,
      label: item.nodeName,
    }
  })
  chartList.value.push(chart)
  console.log(chartList.value)
}

//改变合作分析图的数据条数选择：合作数量前topN的作者
const handleOptionChange = (index) => {
  var currentChart = chartList.value[index]
  chartList.value[index].currentLayout = 0
  chartList.value[index].curRepulsion = 2000
  console.log('当前选择的条数为：', currentChart.currentOptionNum)
  chartList.value[index].data = createChart(currentChart)
  //调用子组件的方法，重新渲染图表
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
}

const changeColorTheme = (index) => {
  var currentChart = chartList.value[index]
  chartList.value[index].isloading = true
  console.log('当前选择的颜色主题为：', currentChart.colorTheme)
  chartList.value[index].data = setColor(
    currentChart.totalCommunities,
    currentChart.colorTheme,
    currentChart.data,
    false,
    currentChart.fieldLabel
  )
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
  chartList.value[index].isloading = false
}

const changeEgde = (index) => {
  var currentChart = chartList.value[index]
  chartList.value[index].currentLayout = 0
  chartList.value[index].curRepulsion = 2000
  console.log('当前选择的合作次数为：', currentChart.currentEdgeNum)
  chartList.value[index].data = createChart(currentChart)
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
}

const changeLayout = (index) => {
  var currentChart = chartList.value[index]
  console.log('当前选择的布局算法为：', currentChart.currentLayout)
  chartList.value[index].data = changeLayoutUtil(
    currentChart.currentLayout,
    currentChart.data
  )
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
}

const changeRepulsion = (index) => {
  var currentChart = chartList.value[index]
  console.log('当前选择的布局算法为：', currentChart.currentLayout)
  chartList.value[index].data = createChart(currentChart)
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
}

const deleteNodes = (index) => {
  var currentChart = chartList.value[index]
  chartList.value[index].data = createChart(currentChart)
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
}

//添加象限图
const addQuadrantChart = (chart) => {
  chart.currentOptionNum = 180
  chart.colorTheme = 'classic'
  chart.yearDisplay = 'random'
  chart.data = createQuadrantOption(
    chart.originalData,
    chart.colorTheme,
    chart.fieldLabel
  )
  chartList.value.push(chart)
  console.log(chartList.value)
}
//改变爆发强度前topN的关键词显示
const changeBurstStrength = (index) => {
  var currentChart = chartList.value[index]
  var curData = createQuadrantChart(
    currentChart.res,
    currentChart.currentOptionNum,
    currentChart.yearRange,
    currentChart.yearDisplay
  )
  console.log(curData)
  chartList.value[index].data = createQuadrantOption(
    curData,
    currentChart.colorTheme,
    currentChart.fieldLabel
  )
  //调用子组件的方法，重新渲染图表
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
}
// 修改象限图的主题颜色
const changeColorTheme1 = (index) => {
  var currentChart = chartList.value[index]
  console.log('当前选择的颜色主题为：', currentChart.colorTheme)
  chartList.value[index].data = createQuadrantOption(
    currentChart.originalData,
    currentChart.colorTheme,
    currentChart.fieldLabel
  )
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
}
//实现节点随机分布/按年份
const changeYearDisplay = (index) => {
  var currentChart = chartList.value[index]
  var curData = createQuadrantChart(
    currentChart.res,
    currentChart.currentOptionNum,
    currentChart.yearRange,
    currentChart.yearDisplay
  )
  console.log(curData)
  chartList.value[index].data = createQuadrantOption(
    curData,
    currentChart.colorTheme,
    currentChart.fieldLabel
  )
  //调用子组件的方法，重新渲染图表
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
}

//创建热词爆发图
const addTimeSeriesChart = (chart) => {
  chart.currentOptionNum = 25
  chart.yLabel = 'BurstStrength'
  chartList.value.push(chart)
  console.log(chartList.value)
}

const changeBurstStrength2 = (index) => {
  //console.log(index)
  var currentChart = chartList.value[index]
  console.log('当前选择的条数为：', currentChart.currentOptionNum)
  chartList.value[index].data = createTimeSeriesChart(
    currentChart.res,
    currentChart.currentOptionNum,
    currentChart.yearRange,
    currentChart.yLabel,
    currentChart.fieldLabel
  )
  //调用子组件的方法，重新渲染图表
  //调用子组件的方法，重新渲染图表
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
}

const changeyLabel = (index) => {
  //console.log(index)
  var currentChart = chartList.value[index]
  console.log(currentChart.yLabel)
  chartList.value[index].data = createTimeSeriesChart(
    currentChart.res,
    currentChart.currentOptionNum,
    currentChart.yearRange,
    currentChart.yLabel,
    currentChart.fieldLabel
  )
  //调用子组件的方法，重新渲染图表
  nextTick(() => {
    childRefs.value[currentChart.id].init()
    // proxy.$refs[currentChart.id][0].init()
  })
}

const changeYearRange = async (index, yearRange) => {
  const numberYearRange = yearRange.map(year => String(year.getFullYear()))

  chartList.value[index].yearRange = numberYearRange
  //chartList.value[index].data =  createTimeSeriesChart(currentChart.currentOptionNum,this.yearRange,currentChart.yLabel);
  //需要根据图表类型调用不同的函数
  var chart = chartList.value[index]
  console.log(chart)

  // this.changeLoading = true
  chartList.value[index].isloading = true
  isError.value = false

  const resourceSearchDto = { id: chart.chartArgId, from: parseInt(chart.yearRange[0]), to: parseInt(chart.yearRange[1]) }

  try {
    if (chart.chartType === 'rank') {
      const res = await getRankChartData(
        resourceSearchDto
      )
      console.log(res)
      chart.data = res.data
      chartList.value[index].data = chart.data
      initRankChart(chart)
    } else if (chart.chartType === 'annualStatistic') {
      const res = await getAnnualChartData(
        resourceSearchDto
      )
      chartList.value[index].data = res.data
    } else if (chart.chartType === 'annualRank') {
      const res = await getAnnualAndRankingStatisticsCount(
        resourceSearchDto
      )
      chartList.value[index].originalData = res.data

      chart.originalData = chartList.value[index].originalData
      //默认选择数据为option中的第一条数据
      const [currentNum] = chart.numOptions
      if (chart.currentNum === '') {
        chartList.value[index].data =
          chart.currentNum !== undefined
            ? chart.originalData.slice(0, currentNum.value)
            : chart.originalData
        chart.currentNum =
          chart.currentNum !== undefined ? currentNum.value : undefined
      } else {
        chartList.value[index].data =
          chart.currentNum !== undefined
            ? chart.originalData.slice(0, chart.currentNum)
            : chart.originalData
      }
    } else if (
      chart.chartType === 'analyzeCollaboration' ||
      chart.chartType === 'hotAnalysis'
    ) {
      const res = await getCorChartData(
        resourceSearchDto
      )
      chart.originalData = res.data
      chartList.value[index].originalData = chart.originalData
      chartList.value[index].data = createChart(chart)
    } else if (chart.chartType === 'newIdentity') {
      console.log("1111111111111")
      chart.res = await getNewAreaChartData(
        resourceSearchDto
      )
      chartList.value[index].res = chart.res
      if (chart.chartItem === 'quadrant') {
        chart.originalData = createQuadrantChart(
          chart.res,
          180,
          chart.yearRange,
          chart.yearDisplay
        )
        chartList.value[index].originalData = chart.originalData
        chartList.value[index].data = createQuadrantOption(
          chart.originalData,
          chart.colorTheme,
          chart.fieldLabel
        )
      } else {
        chartList.value[index].data = createTimeSeriesChart(
          chart.res,
          25,
          chart.yearRange,
          chart.yLabel,
          chart.fieldLabel
        )
      }
    } else {
      chartList.value[index].data = await getLogisticChartData(
        resourceSearchDto
      )
    }
  } catch (error) {
    console.log(error)
    isError.value = true
  }

  //chartList.value[index].data = this.getDataByYear(currentChart)
  chartList.value[index].isloading = false
  //调用子组件的方法，重新渲染图表\
  nextTick(() => {
    childRefs.value[chart.id].init()
  })
}

//添加logistic预测图
const addLogisticChart = (chart) => {
  chartList.value.push(chart)
  console.log(chartList.value)
}

//使用正则表达式修改message
const extractMarkdownContent = (message) => {
  // 定义正则表达式，匹配 '''markdown 开始到 ''' 结束之间的内容
  const regex = /```markdown([\s\S]*?)```/g

  // 使用正则表达式提取内容
  const result = message.match(regex)

  if (result) {
    // 去掉 ```markdown 和 ```，只保留中间的内容
    return result.map((item) => item.replace(/```markdown|```/g, '').trim()).join('\n')
  } else {
    return message // 如果没有匹配到，返回 message
  }
}

//llm分析按钮
const analysisByLLM = async (index) => {
  let chart = chartList.value[index]
  chartList.value[index].isloading = true
  const res = await analysisByLLM(chart)
  console.log(res)

  chartList.value[index].message = extractMarkdownContent(res)
  chartList.value[index].isloading = false
  //调用子组件的方法，重新渲染图表\
  nextTick(() => {
    childRefs.value[chart.id].init()
    // proxy.$refs[chart.id][0].init()
  })
  chartList.value[index].prompt = ''
}


//暴露给父组件中需要的函数
// 将方法暴露给父组件
defineExpose({
  addAnnualChart,
  addBarChart,
  addAnnualRankChart,
  addCorChart,
  addQuadrantChart,
  addTimeSeriesChart,
  chartList,
  addSqlChart
});
</script>

<style scoped lang="scss">
.analysis-detail {
  margin-left: 10px;

  .chart-wrap {
    .title {
      font-size: 16px;
      text-align: center;
      color: #000;
    }
  }

  .error-item {
    :deep(.error-box) {
      width: 100%;
      border-radius: 0;
    }
  }

  .row {
    background: #fff;
    box-shadow: 0 1px 1px 1px rgb(210 210 210 / 90%);
    border-radius: 5px;
    margin: 5px 0 25px 0;
  }

  .chart-box-header {
    padding: 8px 6px;
    border-bottom: 1px solid #e8eaec;
    margin-bottom: 5px;
  }

  .chart-box {
    &-content {
      .row {
        .chart-box-header {
          &-select {
            &-display {}
          }

          &-btn {
            .analysis-btn {}

            .download-btn {}
          }
        }

        &.tree-map {}

        &.line-chart {}

        .chart {
          // height: 480px;
          // border: 1px solid #e8eaec;
          // background: #f5f6f7;
        }
      }

      .bubble-chart {
        padding: 10px;
      }
    }
  }

  .result-box {
    &-header {
      &-left {}

      &-right {}
    }

    &-content {
      padding-bottom: 10px;
    }
  }
}
</style>

<style scoped>
.chart-box-content {}

.analysis-detail {
  position: relative;
}

.analysis-detail :deep(.ivu-select-dropdown) {
  text-align: right;
}

.loading-box {
  position: relative;
  min-height: 480px;
  width: 100%;
}

.result-box {
  margin-top: 20px;
}

.chart-box-header :deep(.ivu-select-prefix),
.analysis-select :deep(.ivu-icon),
.chart-box-header :deep(.ivu-select-placeholder),
.chart-box-header :deep(.ivu-select-selected-value) {
  font-weight: 400;
  line-height: 30px;
}

.chart-box-header :deep(.ivu-select-selected-value) {}

.svg {
  height: 16px;
  vertical-align: middle;
}

.chart-box-header :deep(.ivu-select-prefix) {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.chart-box-header :deep(.ivu-select-selection) {
  border: 1px solid #000;
}

.chart-box-header :deep(.ivu-select-visible .ivu-select-selection) {
  box-shadow: 0 0 0 rgba(0, 0, 0, 0) !important;
}

/* 图表模块-头部 */
.chart-box-header {
  display: flex;
  /* flex-wrap: wrap; */
  /* 允许子元素换行 */
  /* justify-content: space-between; */
}

.chart-box-header-select {
  width: 85%;
  display: flex;
  flex-wrap: wrap;
}

.chart-box-header-btn {
  width: 15%;
  display: flex;
  flex-wrap: wrap;
  /* justify-content: space-between; */
}

/* 下拉框、按钮 */
.analysis-select {
  margin-right: 5px;
  margin-bottom: 5px;
  width: 15%;
  min-width: 180px;
}

.analysis-select-display {
  width: 20%;
  margin-right: 1%;
  min-width: 200px;
}

.analysis-select-display2 {
  width: 20%;
  min-width: 120px;
}

.analysis-select-display3 {
  width: 40%;
  min-width: 120px;
  margin: 2px;
}


.analysis-btn {
  position: relative;
  margin-left: 5px;
  margin-bottom: 5px;
}

.download-btn {
  margin-left: 0;
}

.download-btn a {
  color: #fff !important;
  position: absolute;
  right: -0.2rem;
  width: 100%;
}

.result-box-header :deep(.ivu-radio-group-vertical .ivu-radio-wrapper) {
  height: 20px;
  line-height: 20px;
  font-weight: 500;
}

.result-box-footer {
  text-align: right;
  padding: 0 40px;
  margin-top: 15px;
}

.analysis-detail :deep(.ivu-btn-primary) {
  background-color: var(--theme);
  border-color: var(--theme);
}

.analysis-detail :deep(.ivu-radio-checked .ivu-radio-inner) {
  border-color: var(--theme);
}

.analysis-detail :deep(.ivu-radio-inner:after) {
  background-color: var(--theme);
}

.demo-spin-icon-load {
  animation: ani-demo-spin 1s linear infinite;
}

.order-btn {
  width: auto;
}

.result-box-header-right {
  float: right;
  height: 35px;
}

.result-box-header-right-content {
  display: inline-block;
  margin-left: 14px;
}

.order-title {
  font-size: 1.5rem;
  font-weight: bolder;
  padding: 10px 0px 0px 20px;
}

/* 增加和减少按钮的样式修改 */
:deep(.el-input-number__increase),
:deep(.el-input-number__decrease) {
  color: #333;
  /* 按钮文字颜色 */
  background-color: #f9f9f9;
  /* 按钮背景色 */
}

/* 鼠标悬浮时按钮的背景色 */
:deep(.el-input-number__increase:hover),
:deep(.el-input-number__decrease:hover) {
  background-color: #d3dce6;
  border-color: #333;
}

/* 输入框的样式修改 */
:deep(.el-input-number .el-input__inner) {
  border-color: #333;
  /* 边框颜色 */
  color: #333;
  /* 文本颜色 */
  display: flex;
  align-items: center;
  /* 垂直居中对齐 */
  text-align: center;
  /* 文本居中显示 */
}

.block {
  display: flex;
  margin-right: 1%;
}

:deep(.el-slider) {
  width: 250px;
}

:deep(.el-tooltip) {
  margin-left: 15px;
}

.tooltip-content {
  background-color: white;
  color: black;
  width: 300px;
  padding: 2px;
}

.custom-icon {
  color: #a296d3;
  /* 自定义图标颜色 */
  font-size: 20px;
  /* 可根据需要调整图标大小 */
  padding-top: 12px;
}

:deep(.el-select .el-input__inner) {
  border-color: #333;
  /* 边框颜色 */
  height: 0.7rem;
}

.prompt {
  width: 320px;
  height: 33px;
}

:deep(.el-input-group__append) {
  background-color: #427dcc;
  color: white;
}

.el-button.el-button--default.el-button--small {
  padding: 1.5px 10px;
}

:deep(.el-input-number) {
  height: 32px;
}
</style>
