export default {
  title: {
    left: 'center',
    top: 0,
    textStyle: {
      fontSize: "20px"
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
    formatter: '{b}: {c}({d}%)',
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
    type: 'pie',
    label: {
      show: true,
      fontSize: '100%',
      formatter: '{b}: {c}({d}%)',
      position: 'outer',
      alignTo: 'labelLine',
    },
    radius: ['0%', '65%'],
    center: ['50%', '50%'],
  },
}
