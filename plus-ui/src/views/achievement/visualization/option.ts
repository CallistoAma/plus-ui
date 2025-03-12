export const optionA =  {
    title: {
      text: "成果分类图",
      left: "center"
    },
    legend: {
      top: "center"
    },
    tooltip: {
      trigger: "axis",
      showContent: false
    },
    dataset: {
      source: []
    },
    xAxis: { type: "category" },
    yAxis: { gridIndex: 0 },
    grid: { top: "60%" },
    series: [
      {
        type: "line",
        smooth: true,
        seriesLayoutBy: "row",
        emphasis: { focus: "series" }
      },
      {
        type: "line",
        smooth: true,
        seriesLayoutBy: "row",
        emphasis: { focus: "series" }
      },
      {
        type: "line",
        smooth: true,
        seriesLayoutBy: "row",
        emphasis: { focus: "series" }
      },
      {
        type: "line",
        smooth: true,
        seriesLayoutBy: "row",
        emphasis: { focus: "series" }
      },
      {
        type: "line",
        smooth: true,
        seriesLayoutBy: "row",
        emphasis: { focus: "series" }
      },
      {
        type: "pie",
        id: "pie",
        radius: "30%",
        center: ["50%", "25%"],
        emphasis: {
          focus: "self"
        },
        label: {
          formatter: "{b}: {@2019} ({d}%)",
          fontSize: 13
        },
        encode: {
          itemName: "成果",
          value: "2019",
          tooltip: "2019"
        }
      }
    ]
}

export let optionB = {
  title: {
    text: '成果分析'
  },
  tooltip: {
    trigger: 'item'
  },
  legend: {
    orient: 'vertical',
    left: 'left',
    top:'center',
    data: []
  },
  grid: {
    position: 'center',
 },
  radar: [
    {
      indicator: (function () {
        var res = [];
        var curYear = new Date().getFullYear();
        for (var i = 6; i >= 0; i--) {
          res.push({ name: curYear-i + '年' });
        }
        return res;
      })(),
      center: ['60%', '55%'],
      radius: 70
    }
  ],

  series: [
    {
      type: 'radar',
      areaStyle: {},
      data: []
    }
  ]
};

export let optionC = {
  title: {
    text: '总成果数排名',
  },
  tooltip: {
    trigger: 'item'
  },
  dataset: [
    {
      dimensions: ['name', 'value'],
      source: []
    },
    {
      transform: {
        type: 'sort',
        config: { dimension: 'value', order: 'desc' }
      }
    }
  ],
  xAxis: {
    type: 'category',
    axisLabel: { interval: 0, rotate: 30 }
  },
  yAxis: {},
  series: {
    type: 'bar',
    encode: { x: 'name', y: 'score' },
    datasetIndex: 1
  }
};