import { colorSchemes } from '../colorThemes/colorTheme'

//实现创建象限图
export function createQuadrantChart(res, topN, yearRange, yearDisplay) {
  var filteredKeywords = getQuadrantChartData(res)

  //为符合条件的关键词创建时间序列
  let keywordSeries = createTimeSeries(filteredKeywords, yearRange)
  console.log(keywordSeries)

  //检测每个关键词的爆发并获取前topN的节点
  if (topN === 'all') {
    topN = Object.keys(keywordSeries).length
  }
  let topNBursts = gettopNBursts(keywordSeries, topN, yearRange)
  console.log(topNBursts)

  //创建最后象限图所需要的全部的数据
  const quadrantData = getQuadranrData(topNBursts, parseInt(yearRange[0]), yearDisplay)
  console.log(quadrantData)

  return quadrantData
}

function gettopNBursts(keywordSeries, n, yearRange) {
  // 检测每个关键词的爆发
  //const currentYear = new Date().getFullYear();
  // 首先创建一个数组来收集所有关键词及其爆发信息
  let burstData = [];
  for (let keyword in keywordSeries) {
    const { t1, t2, burstStrength } = detectBursts(keywordSeries[keyword].timeSeries);

    keywordSeries[keyword].t1 = t1 + parseInt(yearRange[0])
    keywordSeries[keyword].t2 = t2 + parseInt(yearRange[0])
    keywordSeries[keyword].burstStrength = burstStrength
    //console.log(`Keyword '${keyword}': Burst from ${1999 + t1} to ${1999 + t2} with strength ${burstStrength}`);

    //收集所有关键词及其爆发信息
    burstData.push({
      keyword: keyword,
      counts: keywordSeries[keyword].counts,
      timeSeries: keywordSeries[keyword].timeSeries,
      totalFrequency: keywordSeries[keyword].totalFrequency,
      firstYear: keywordSeries[keyword].firstYear,
      t1: keywordSeries[keyword].t1,
      t2: keywordSeries[keyword].t2,
      burstStrength: burstStrength
    });
  }
  //console.log(keywordSeries)

  //考虑只需要前250爆发强度的节点
  // 按爆发强度降序排序
  burstData.sort((a, b) => b.burstStrength - a.burstStrength);

  // 选择爆发强度前250的关键词,这是个数组
  let top250Bursts = burstData.slice(0, n);
  console.log(top250Bursts);
  return top250Bursts
}

// 处理数据，统计每个关键词的首次出现年份和每年出现的频次
function getQuadrantChartData(res) {
  const keywordStats = {};

  res.forEach(data => {
    if (data.keyWord !== '') {
      const keyword = data.keyWord
      const year = parseInt(data.year);
      if (!keywordStats[keyword]) {
        keywordStats[keyword] = { firstYear: year, totalFrequency: 0, counts: {} };
      }
      keywordStats[keyword].firstYear = Math.min(keywordStats[keyword].firstYear, year);
      keywordStats[keyword].counts[year] = (keywordStats[keyword].counts[year] || 0) + 1;
      keywordStats[keyword].totalFrequency += 1;
    }
  });


  //首先进行一下筛选，不然数据量太大：选择将总出现频次>5的关键词创建时间序列
  //创建一个新的对象来存储符合条件的关键词及其统计数据
  const filteredKeywords = {};
  for (let keyword in keywordStats) {
    // if (keywordStats[keyword].totalFrequency > 3) {
      filteredKeywords[keyword] = keywordStats[keyword];
    // }
  }
  //console.log(filteredKeywords)
  return filteredKeywords
}

// 定义爆发检测函数
function detectBursts(series) {
  // 找到第一个非零元素的索引，前一年作为爆发的起始时间t1
  let t1 = series.findIndex(value => value > 0)
  let t2 = t1
  let maxDiff = series[t1];

  if (t1 === -1) {
    // 如果序列中没有非零元素，返回没有爆发
    return { t1: null, t2: null, burstStrength: null };
  }

  // 从第一次出现的位置开始寻找最大增幅
  for (let i = t1; i < series.length; i++) {
    let diff = series[i] - series[t1];
    if (diff > maxDiff) {
      maxDiff = diff;
      t2 = i;
    }
  }

  // 计算爆发强度
  let burstStrength = (maxDiff / ((t2 - t1) || 1)).toFixed(2);  // 防止除以零,并保留两位小数
  //  console.log(`Burst from ${1999 + t1} to ${1999 + t2} with strength ${burstStrength}`);
  return { t1, t2, burstStrength };
}

// 创建时间序列
function createTimeSeries(keywordStats, yearRange) {
  //const currentYear = new Date().getFullYear();
  let keywordSeries = {};
  for (let keyword in keywordStats) {
    let series = [];
    for (let year = parseInt(yearRange[0]); year <= parseInt(yearRange[1]); year++) {  //假设数据覆盖1999至2023年
      series.push(keywordStats[keyword].counts[year] || 0);
    }
    const data = keywordStats[keyword]
    keywordSeries[keyword] = { firstYear: data.firstYear, totalFrequency: data.totalFrequency, counts: data.counts, timeSeries: series };
  }
  return keywordSeries
}

function getSymbolSize(burstStrength) {
  if (burstStrength <= 1) return 5;    // 最小的梯度，符号大小为5
  else if (burstStrength <= 2) return 8;
  else if (burstStrength <= 3) return 11;
  else if (burstStrength <= 4) return 12;
  else return 13;                      // 最大的梯度，符号大小为17
}

function mapYearToXPositive(year, currentYear) {
  var end = currentYear
  var start = currentYear - 3
  const minX = 0;
  const maxX = 3.5;
  return ((year - start) / (end - start)) * (maxX - minX) + minX;
}

function mapYearToXNegative(year, startYear, currentYear) {
  var start = startYear
  var end = currentYear - 3
  const minX = -3.5;
  const maxX = 0;
  return ((year - start) / (end - start)) * (maxX - minX) + minX;
}



//创建象限图所需要的数据，data是个数组
function getQuadranrData(data, startYear, yearDisplay) {
  console.log(data)
  const currentYear = new Date().getFullYear();
  const categories = ["萌芽领域", "新兴领域", "经典领域", "沉没领域"];
  const chartData = [];

  // 计算爆发强度的中位数作为 y 轴的分界线
  const burstStrengths = data.map(d => parseFloat(d.burstStrength)).sort((a, b) => a - b);
  console.log(burstStrengths)

  // 计算适合的分界线，确保上面两个象限的节点占总节点数的 2/3
  const totalNodes = data.length;
  const upperQuadrantsCount = Math.ceil((9 / 10) * totalNodes);
  const burstStrengthThreshold = burstStrengths[totalNodes - upperQuadrantsCount];
  console.log(burstStrengthThreshold)

  // 设置 x 轴原点为当前年份往前 3 年
  const xAxisOriginYear = currentYear - 3;


  for (var i = 0; i < data.length; i++) {
    const tech = data[i]
    const yearsActive = currentYear - tech.firstYear;
    const recentStrength = tech.burstStrength;

    //0为萌芽（出现时间较晚且近期研究热度较低的技术）
    //1为新兴（出现时间较晚且近期研究热度高涨的技术）
    //2为经典（出现时间较早且近期研究热度高涨的技术）
    //3为沉没（出现时间较早且近期研究热度较低的技术）

    // 对爆发强度进行区间映射
    let mappedBurstStrength;
    if (recentStrength > burstStrengthThreshold) {
      if (recentStrength <= 100) {
        // 将大于阈值且小于等于100的爆发强度映射到 [0, 1]
        mappedBurstStrength = (recentStrength - burstStrengthThreshold) / (100 - burstStrengthThreshold);
      } else {
        // 将大于100的爆发强度映射到1附近的一个非常小的值
        mappedBurstStrength = 1 - Math.random() * 0.01; // 映射为1附近的一个非常小的值
      }
    } else {
      // 将小于等于阈值的爆发强度映射到 [-1, 0]
      const minBelowThreshold = burstStrengths[0];
      mappedBurstStrength = -1 + (recentStrength - minBelowThreshold) / (burstStrengthThreshold - minBelowThreshold);
    }

    //对x轴的年份进行预设，避免出现同一条竖线上节点重叠
    var flagYear;
    if (yearDisplay === 'random') {
      if (yearsActive >= 3) {
        //flagYear = (Math.random()*3-3).toFixed(2);   //[n,m]
        flagYear = (Math.random() * -1).toFixed(2);   // [-1, 0)
      } else {
        // flagYear = (Math.random() * 3 + Number.EPSILON).toFixed(2);    //(n,m]
        flagYear = (Math.random() * 1 + Number.EPSILON).toFixed(2);    // (0, 1]
      }
    } else {
      //标准化年份
      // flagYear = (tech.firstYear - xAxisOriginYear) / (currentYear - xAxisOriginYear);
      //flagYear = (tech.firstYear - xAxisOriginYear) / (currentYear - xAxisOriginYear) - 1;
      if (yearsActive >= 3) {
        // 当前年份减去3年之前的年份，映射到 [-2, 0) 区间
        flagYear = ((tech.firstYear - startYear) / (xAxisOriginYear - startYear) * 2 - 2).toFixed(2);
      } else {
        // 当前年份减去3年及之后的年份，映射到 (0, 1] 区间
        flagYear = ((tech.firstYear - xAxisOriginYear) / (currentYear - xAxisOriginYear)).toFixed(2);
      }
    }

    let categoryIndex;
    //0为萌芽（出现时间较晚且近期研究热度较低的技术）
    //1为新兴（出现时间较晚且近期研究热度高涨的技术）
    //2为经典（出现时间较早且近期研究热度高涨的技术）
    //3为沉没（出现时间较早且近期研究热度较低的技术）
    if (mappedBurstStrength > 0) {
      categoryIndex = flagYear > 0 ? 1 : 2;  // 新兴领域或经典领域
    } else {
      categoryIndex = flagYear > 0 ? 0 : 3;  // 萌芽领域或沉没领域
    }

    chartData.push({
      //value:[tech.firstYear, parseFloat(tech.burstStrength)],
      value: [flagYear, mappedBurstStrength],
      burstStrength: parseFloat(tech.burstStrength),
      firstYear: tech.firstYear,
      name: tech.keyword,
      symbolSize: getSymbolSize(recentStrength),  // 根据爆发强度梯度调整符号大小
      category: categories[categoryIndex]
    });
  }
  return chartData
}


//设置象限图的option
export function createQuadrantOption(rawData, colorTheme, fieldLabel) {
  var selectedColors = colorSchemes[colorTheme];

  // let data = []
  // data = rawData.map(item => item.value)

  rawData.forEach((item, index) => {
    item.isTop50 = index < 50; // 前50个标记为true
  });

  //0为萌芽（出现时间较晚且近期研究热度较低的技术）
  //1为新兴（出现时间较晚且近期研究热度高涨的技术）
  //2为经典（出现时间较早且近期研究热度高涨的技术）
  //3为沉没（出现时间较早且近期研究热度较低的技术）
  const categories = ['萌芽领域', '新兴领域', '经典领域', '沉没领域'];
  // 将原始数据按照类别分组
  const groupedData = categories.map(category => {
    return {
      name: category,
      type: 'scatter',
      data: rawData
        .filter(item => item.category === category)
        .map(item => ({
          name: item.name,
          burstStrength: item.burstStrength,
          firstYear: item.firstYear,
          value: [item.value[0], item.value[1]],
          symbolSize: item.symbolSize,
          category: item.category,
          label: {
            show: item.isTop50,
            position: ['50%', '50%'], // 从节点中心开始显示标签
            formatter: '{b}',
            color: `rgba(0, 0, 0, ${Math.min(1, Math.max(0.1, item.burstStrength / 30))})`,
            //color:item.category === '萌芽领域' || item.category === '沉没领域' ?`rgba(0, 0, 0, 1)` : `rgba(0, 0, 0, ${Math.min(1, Math.max(0.1, item.burstStrength / 50))})`,
            fontWeight: 'bold'
          }
        })),
      itemStyle: {
        shadowBlur: 10,
        shadowColor: 'rgba(0, 0, 0, 0.5)',
        color: selectedColors[categories.indexOf(category)]
      }
    };
  });
  console.log(groupedData)

  // 在 ECharts 配置中引用转换后的数据
  const option = {
    tooltip: {
      trigger: 'item',
      formatter: params => {
        return `${fieldLabel}：${params.data.name}<br/>年份: ${params.data.firstYear}<br/>爆发强度: ${params.data.burstStrength}`;
      },
      backgroundColor: 'rgba(255, 255, 255, 0.8)', // 设置背景色
      borderColor: '#CE5D5A', // 设置边框颜色
      borderWidth: 1, // 设置边框宽度
      // pddding:10,
      padding: [10, 15, 10, 15], // 设置内边距，上右下左
      textStyle: {
        color: '#696969', // 设置字体颜色
        fontSize: 16, // 设置字体大小
        fontFamily: 'Arial, sans-serif' // 设置字体
      },
      extraCssText: 'box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);' // 添加额外的CSS样式，如阴影
    },
    legend: {
      data: categories.map(category => ({ name: category, icon: 'circle' })),
      textStyle: {
        color: '#333'
      }
    },
    xAxis: {
      scale: true,  // 自动调整坐标轴的范围以适应数据
      axisLabel: {
        show: false // 不显示坐标轴刻度线
      },
      type: 'value',
      //name: '首次出现年份',
      min: -1,
      max: 1,
      onZero: false,  // 设置x轴不固定在y轴的0点
      splitLine: {
        show: false,
        lineStyle: {
          type: 'dashed'
        }
      }
    },
    yAxis: {
      scale: true,  // 自动调整坐标轴的范围以适应数据
      axisLabel: {
        show: false // 不显示坐标轴刻度线
      },
      type: 'value',
      //name: '爆发强度',
      min: -1,
      max: 1,
      onZero: false,  // 设置x轴不固定在y轴的0点
      splitLine: {
        show: false,
        lineStyle: {
          type: 'dashed'
        }
      }
    },
    // //实现鼠标对x和y轴放大缩小
    // dataZoom: [
    //   {
    //     type: 'inside', //这个dataZoom组件是inside型dataZoom组件
    //     xAxisIndex: 0,   //dataZoom-inslide组件控制第一个XAxis
    //     // start: 10,       //左边在10%的位置
    //     // end: 60         //右边在60%的位置
    //   },
    //   {
    //     type: 'inside',
    //     yAxisIndex: 0,   //dataZoom-inside组件控制第一个yAxis
    //     // start:30,
    //     // end:80
    //   }
    // ],
    series: groupedData,
    graphic: [
      {
        type: 'group',
        left: '10%',
        top: '10%',
        children: [
          {
            type: 'text',
            left: 'center',
            top: 'middle',
            style: {
              text: '经典领域',
              fill: selectedColors[2],
              font: 'bold 16px sans-serif'
            }
          }
        ]
      },
      {
        type: 'group',
        left: '10%',
        bottom: '10%',
        children: [
          {
            type: 'text',
            left: 'center',
            top: 'middle',
            style: {
              text: '沉没领域',
              fill: selectedColors[3],
              font: 'bold 16px sans-serif'
            }
          }
        ]
      },
      {
        type: 'group',
        right: '10%',
        top: '10%',
        children: [
          {
            type: 'text',
            left: 'center',
            top: 'middle',
            style: {
              text: '新型领域',
              fill: selectedColors[1],
              font: 'bold 16px sans-serif'
            }
          }
        ]
      },
      {
        type: 'group',
        right: '10%',
        bottom: '10%',
        children: [
          {
            type: 'text',
            left: 'center',
            top: 'middle',
            style: {
              text: '萌芽领域',
              fill: selectedColors[0],
              font: 'bold 16px sans-serif'
            }
          }
        ]
      }
    ]
  };
  return option
}








//获取时间序列爆发图
export function createTimeSeriesChart(res, topN, yearRange, yLabel, fieldLabel) {
  var filteredKeywords = getQuadrantChartData(res)
  //console.log(filteredKeywords)
  //为符合条件的关键词创建时间序列
  let keywordSeries = createTimeSeries(filteredKeywords, yearRange)
  console.log(keywordSeries)

  //检测每个关键词的爆发并获取前topN的节点
  let topNBursts = gettopNBursts(keywordSeries, topN, yearRange)
  console.log(topNBursts)

  //首先获取x和y轴分别的标签
  // 获取当前年份
  //const currentYear = new Date().getFullYear();
  // 创建一个数组来存储从当前年份往前数的burstYear年
  // 计算年份的范围
  console.log(yearRange)
  const numberOfYears = parseInt(yearRange[1]) - parseInt(yearRange[0]) + 1;

  // 创建一个数组包含从 startYear 到 endYear 的年份
  const years = Array.from({ length: numberOfYears }, (v, i) => parseInt(yearRange[0]) + i);
  //const years = Array.from({ length: burstYear }, (v, i) => currentYear - i).reverse();
  console.log(years)

  let keywords = []
  if (yLabel === 'totalNum') {
    keywords = topNBursts.map(item => item.keyword + '(' + item.totalFrequency + ')').reverse();  // 根据实际数据结构调整变量名和属性名
  } else {
    keywords = topNBursts.map(item => item.keyword + '(' + item.burstStrength + ')').reverse();  // 根据实际数据结构调整变量名和属性名
  }

  const chartData = [];
  topNBursts.forEach((item, keywordIndex) => {
    item.timeSeries.forEach((count, yearIndex) => {
      if (count > 0) {  // 只有当某年有出现次数时才添加到图表数据中
        chartData.push([yearIndex, topN - 1 - keywordIndex, count]);
      }
    });
  });
  console.log(chartData)

  var option = getTimeSeriesChartOption(years, keywords, chartData, yLabel, fieldLabel)
  console.log(option)

  return option
}

function getSymbolSizeByCounts(value) {
  if (value <= 10) return 5;
  if (value <= 50) return 8;
  if (value <= 100) return 11;
  if (value <= 250) return 14;
  return 17;  // 对于81次以上的使用更大的大小
}

function getTimeSeriesChartOption(years, keywords, chartData, yLabel, fieldLabel) {
  var option = {
    legend: {
      data: ['出现频次'],
      left: 'right'
    },
    tooltip: {
      position: 'top',
      formatter: function (params) {
        // 假设 keywords[params.value[1]] 的格式为 "COVID-19(441.00)"
        const keywordString = keywords[params.value[1]];
        const keywordMatch = keywordString.match(/(.+?)\((.+?)\)/);

        let keyword = "";
        let numberInParentheses = "";

        if (keywordMatch) {
          keyword = keywordMatch[1]; // 提取关键词
          numberInParentheses = keywordMatch[2]; // 提取括号中的数字
        }
        var flag = yLabel === 'BurstStrength' ? '爆发强度：' : '总数：'
        return (
          '年份: ' + years[params.value[0]] + '<br/>' +
          fieldLabel + ': ' + keyword + '<br/>' +
          '该年出现次数：' + params.value[2] + '<br/>' +
          flag + numberInParentheses
        );
      },
      backgroundColor: 'rgba(255, 255, 255, 0.8)', // 设置背景色
      borderColor: '#CE5D5A', // 设置边框颜色
      borderWidth: 1, // 设置边框宽度
      // pddding:10,
      padding: [10, 15, 10, 15], // 设置内边距，上右下左
      textStyle: {
        color: '#696969', // 设置字体颜色
        fontSize: 16, // 设置字体大小
        fontFamily: 'Arial, sans-serif' // 设置字体
      },
      extraCssText: 'box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);' // 添加额外的CSS样式，如阴影
    },
    grid: {
      left: 2,
      bottom: 10,
      right: 10,
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: years,
      boundaryGap: false,
      splitLine: {
        show: true,
        lineStyle: {
          type: 'dashed'
        }
      },
      axisLine: {
        show: false
      }
    },
    yAxis: {
      type: 'category',
      data: keywords,
      axisLine: {
        show: false
      }
    },
    series: [
      {
        name: '热词爆发图',
        type: 'scatter',
        symbolSize: function (val) {
          return getSymbolSizeByCounts(val[2]);
        },
        data: chartData,
        animationDelay: function (idx) {
          return idx * 5;
        }
      }
    ]
  };
  console.log(option)
  return option
}


function countPapersByYear(QuadrantChart) {
  // Initialize an object to count publications per year
  const paperCounts = {};

  // Iterate over the publications to count each year's publications
  QuadrantChart.forEach(paper => {
    const year = paper.publicationYear;
    if (paperCounts[year]) {
      paperCounts[year] += 1;
    } else {
      paperCounts[year] = 1;
    }
  });

  // Convert the counts object to an array in the desired format
  const result = Object.entries(paperCounts).map(([year, count]) => ({
    x: parseInt(year),
    y: count
  }));

  return result
}