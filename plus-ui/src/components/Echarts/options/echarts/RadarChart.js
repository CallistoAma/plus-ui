export default {
  title: {
    left: 'center',
    top: 0,
    textStyle: {
      fontSize: '100%',
    },
  },
  tooltip: {
    trigger: 'item',
    triggerOn: 'mousemove|click',
    axisPointer: {
      type: 'shadow',
    },
    textStyle: {
      fontSize: '100%',
    },
    borderWidth: 0,
  },
  radar: {
    radius: '65%',
    center: ['50%', '50%'],
    splitNumber: 8,
    splitArea: {
      areaStyle: {
        color: 'rgba(127,95,132,.3)',
        opacity: 1,
        shadowBlur: 45,
        shadowColor: 'rgba(0,0,0,.5)',
        shadowOffsetX: 0,
        shadowOffsetY: 15,
      },
    },
    indicator: [
      {
        name: 'Sales',
        max: 10000,
      },
      {
        name: 'Administration',
        max: 20000,
      },
      {
        name: 'Information Techology',
        max: 20000,
      },
      {
        name: 'Customer Support',
        max: 20000,
      },
      {
        name: 'Development',
        max: 20000,
      },
      {
        name: 'Marketing',
        max: 20000,
      },
    ],
  },
  legend: {
    show: true,
    top: 'bottom',
    left: 'center',
    type: 'scroll',
    orient: 'horizontal',
    textStyle: {
      fontSize: '100%',
    },
  },
  series: {
    type: 'radar',
    symbolSize: 0,
    areaStyle: {
      normal: {
        shadowBlur: 13,
        shadowColor: 'rgba(0,0,0,.2)',
        shadowOffsetX: 0,
        shadowOffsetY: 10,
        opacity: 1,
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
}
