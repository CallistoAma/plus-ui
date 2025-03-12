export default {
  title: {
    left: 'center',
    top: 0,
    textStyle: {
      fontSize: '100%',
    },
  },
  legend: {
    show: true,
    top: 'bottom',
    right: '8%',
    type: 'scroll',
    orient: 'horizontal',
    textStyle: {
      fontSize: '100%',
    },
  },
  tooltip: {
    show: true,
    trigger: 'item',
    triggerOn: 'mousemove|click',
    axisPointer: {
      type: 'line',
    },
    textStyle: {
      fontSize: '100%',
    },
    borderWidth: 0,
    formatter: (params) => {
      return `${params.marker}
          ${params.seriesName} :
          ${params.value[2]}`
    },
  },
  grid: {
    containLabel: 'true',
    right: '10%',
    left: '10%',
    top: '15%',
  },
  xAxis: {
    type: 'category',
    boundaryGap: false,
    nameGap: 15,
    nameTextStyle: {
      fontSize: '100%',
    },
    nameLocation: 'end',
    splitLine: {
      show: true,
    },
    axisLine: {
      show: true,
    },
    axisLabel: {
      show: true,
      position: 'right',
      margin: 8,
      fontSize: '100%',
    },
  },
  yAxis: {
    show: true,
    scale: false,
    nameLocation: 'end',
    nameGap: 15,
    nameTextStyle: {
      show: true,
      fontSize: '100%',
    },
    type: 'category',
    splitLine: {
      show: true,
    },
    axisLine: {
      show: true,
    },
    axisLabel: {
      fontSize: '120%',
      fontWeight: 500,
      interval: 0,
      margin: 15,
      formatter: function (value) {
        var res = value
        if (res.length >= 10) {
          res = res.substring(0, 9) + '...'
        }
        return res
      },
    },
  },
  series: {
    type: 'scatter',
    symbolSize: (val) => {
      return val[2] * 15
    },
    animationDelay: function (idx) {
      return idx * 5
    },
  },
  toolbox: {
    show: true,
    orient: 'horizontal',
    itemSize: '15',
    itemGap: 10,
    top: 0,
    feature: {
      saveAsImage: {
        show: true,
        title: '保存为图片',
        type: 'png',
      },
      restore: {
        show: true,
        title: '重置大小',
      },
      dataView: {
        show: true,
        title: '查看图表数据',
        readOnly: false,
      },
      dataZoom: {
        show: true,
        title: {
          zoom: '缩放图表',
          back: '重置大小',
        },
      },
    },
  },
}
