export default {
  title: {
    left: 'center',
    top: 0,
    textStyle: {
      fontSize: "20px"
    },
  },
  legend: {
    show: true,
    top: 'bottom',
    left: "center",
    type: 'scroll',
    orient: 'horizontal',
    textStyle: {
      fontSize: '100%',
    },
  },
  grid: {
    containLabel: 'true',
    right: '6%',
    left: '8%',
    top: '15%',
  },
  tooltip: {
    show: true,
    trigger: 'item',
    triggerOn: 'mousemove|click',
    axisPointer: {
      type: 'line',
    },
    textStyle: {
      fontSize: '15px',
    },
    borderWidth: 0,
  },
  xAxis: {
    show: true,
    scale: false,
    nameLocation: 'end',
    nameGap: 15,
    nameTextStyle: {
      fontSize: '100%',
    },
    axisTick: {
      alignWithLabel: true,
    },
    axisLabel: {
      show: true,
      position: 'right',
      margin: 8,
      fontSize: '100%',
      rotate: 45,
      interval: 0
    },
    inverse: false,
    offset: 0,
    splitNumber: 5,
    minInterval: 0,
    splitLine: {
      show: false,
      lineStyle: {
        width: 1,
        opacity: 1,
        curveness: 0,
        type: 'solid',
      },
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
    axisLabel: {
      show: true,
      position: 'top',
      margin: 8,
      fontSize: '100%',
      fontFamily: 'Times New Roman ',
    },
    axisLine: {
      show: true,
    },
    axisTick: {
      show: true,
    },
    inverse: false,
    offset: 0,
    splitNumber: 5,
    minInterval: 0,
    splitLine: {
      show: true,
      lineStyle: {
        width: 1,
        opacity: 1,
        curveness: 0,
        type: 'solid',
      },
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
  series: {
    type: 'line',
    connectNulls: false,
    symbol: 'emptyCircle',
    symbolSize: 10,
    showSymbol: true,
    smooth: false,
    step: false,
    emphasis:{
      scale:true
    },
    label: {
      show: true,
      position: 'top',
      margin: 8,
    },
    lineStyle: {
      width: 3,
      opacity: 1,
      curveness: 0,
      type: 'solid',
    },
  },
}
