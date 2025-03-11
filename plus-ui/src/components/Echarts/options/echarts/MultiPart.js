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
    type: 'scroll',
    orient: 'horizontal',
    right: '8%',
    top: 'bottom',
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
    trigger: 'axis',
    axisPointer: {
      type: 'shadow',
    },
  },
  toolbox: {
    show: true,
    orient: 'horizontal',
    itemSize: '14',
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
  xAxis: {
    show: true,
    scale: false,
    nameLocation: 'end',
    nameGap: 15,
    position: 'bottom',
    nameTextStyle: {
      fontSize: '100%',
    },
    axisLabel: {
      rotate: 0,
      fontSize: '100%',
    },
    axisTick: {
      alignWithLabel: true,
    },
    splitLine: {
      show: true,
    },
    axisPointer: {
      show: true,
    },
  },
  yAxis: {
    position: 'left',
    nameTextStyle: {
      fontSize: '100%',
    },
    axisLabel: {
      show: true,
      rotate: 0,
      fontSize: '100%',
    },
    axisLine: {},
    splitLine: {
      show: true,
    },
    axisPointer: {
      show: false,
    },
  },
}
