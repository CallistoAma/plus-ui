// const Graph = require('graphology');
import Graph from 'graphology';
import louvain from 'graphology-communities-louvain';
import { colorSchemes } from '../colorThemes/colorTheme'

//创建graph
function createGraph(edges, nodes, currentNum, avarage) {
  console.log(edges,nodes,currentNum,avarage)
  //对节点的大小进行设置，使其不铺满整个界面
  // 计算最大值和最小值和平均值，平均值主要是为了实现超过平均值的节点的label会显示
  let maxValue = Math.max(...nodes.map(node => node.paperCount));
  let minValue = Math.min(...nodes.map(node => node.paperCount));
  // 计算分段区间和平均值
  let interval = (maxValue - minValue) / 5;
  // 求平均值
  let totalPaperCount = nodes.reduce((sum, node) => sum + node.paperCount, 0);
  avarage.value = totalPaperCount / nodes.length;

  // 创建图
  // const graph = new Graph();
  const graph = new Graph({ type: 'undirected' });

  // 向图中添加节点，只需要topN（作者、机构、国家、学科）
  nodes.sort((a, b) => b.paperCount - a.paperCount)
    .slice(0, currentNum)
    .forEach(node => {
      if (node.paperCount <= minValue + interval) {
        // node.symbolSize = 10; // 第一档
        node.level = 1
      } else if (node.paperCount <= minValue + 2 * interval) {
        // node.symbolSize = 20; // 第二档
        node.level = 2
      } else if (node.paperCount <= minValue + 3 * interval) {
        // node.symbolSize = 30; // 第三档
        node.level = 3
      } else if (node.paperCount <= minValue + 4 * interval) {
        // node.symbolSize = 40; // 第四档
        node.level = 4
      } else {
        // node.symbolSize =50; // 第五档
        node.level = 5
      }
      graph.addNode(node.nodeName, { value: node.paperCount,size:node.symbolSize,level:node.level });
    });

  // 计算边宽度
  var minEdgeValue = Math.min(...edges.map(edge => edge.weight));
  var maxEdgeValue = Math.max(...edges.map(edge => edge.weight));
  var edgeInterval = (maxEdgeValue - minEdgeValue) / 5;

  edges.forEach(edge => {
    if (edge.weight <= minEdgeValue + edgeInterval) {
      edge.lineWidth = 1
    } else if (edge.weight <= minEdgeValue + 2 * edgeInterval) {
      edge.lineWidth = 3
    } else if (edge.weight <= minEdgeValue + 3 * edgeInterval) {
      edge.lineWidth = 6
    } else if (edge.weight <= minEdgeValue + 4 * edgeInterval) {
      edge.lineWidth = 9
    } else {
      edge.lineWidth = 12
    }
  });

  // 创建边数据，并添加到图中
  edges.forEach(edge => {
    const key = `${edge.node1}-${edge.node2}`;
    if (graph.hasNode(edge.node1) && graph.hasNode(edge.node2)) {
      if (!graph.hasEdge(edge.node1, edge.node2)) {
        graph.addEdgeWithKey(key, edge.node1, edge.node2, { weight: edge.weight, lineWidth: edge.lineWidth });
      }
    }
  });

  return graph;
}

//为社区分配颜色
export function setColor(totalCommunities, colorTheme, option, init, fieldLabel) {
  //获取当前选择的配色方案，默认用户选择“现代”配色方案
  //选择相应的配色方案
  var selectedColors = colorSchemes[colorTheme];

  // 为每个社区生成不同的颜色
  const communityColors = {};
  totalCommunities.sortedCategories.forEach((category, index) => {
    communityColors[category] = selectedColors[index % selectedColors.length];
  });

  totalCommunities.communityColors = communityColors

  //如果不是初始化图表只是修改颜色，则只修改option，而不新建option
  if (init === false) {
    var newOption = option
    var originEchartNodes = option.series[0].data
    //修改option
    newOption.legend.data = totalCommunities.categories.map(id => `${fieldLabel}` + `群 ${id}`)
    newOption.series[0].data = originEchartNodes.map(node => ({
      ...node,
      itemStyle: {
        color: communityColors[totalCommunities.communities[node]]
      }
    }))
    newOption.series[0].categories = totalCommunities.categories.map((id, index) => ({
      name: `${fieldLabel}` + `群 ${id}`,
      itemStyle: {
        color: selectedColors[index % selectedColors.length]
      }
    }))
    return newOption
  }
  return selectedColors
}

export function changeLayoutUtil(layout, option) {
  console.log(layout)
  var newOption = option
  var originEchartNodes = option.series[0].data

  //修改option
  switch (layout) {
    case 0://力引导布局
      newOption.series[0].layout = 'force'
      break;
    case 1://这是随机布局
      newOption.series[0].layout = 'none'
      newOption.series[0].data = originEchartNodes.map(node => ({
        ...node,
        x: Math.random() * 800,
        y: Math.random() * 800
      }))
      break;
    case 2://这是grid算法
      const cols = 8;
      //将原始节点乱序，否则会出现越大节点越靠上的情况
      originEchartNodes.sort(function () { return Math.random() > 0.5 ? -1 : 1; });
      // 计算每个节点的坐标
      originEchartNodes.forEach((node, index) => {
        node.x = (index % cols) * 100; // 每列间隔100
        node.y = Math.floor(index / cols) * 100; // 每行间隔100
      });
      newOption.series[0].layout = 'none'
      newOption.series[0].data = originEchartNodes.map(node => ({
        ...node,
        x: node.x,
        y: node.y
      }))
      break;
    case 3://这是圈布局
      newOption.series[0].layout = 'circular'
      break;
    case 4://这是水平线布局
      //将原始节点乱序，否则会出现越大节点越靠上的情况
      newOption.series[0].layout = 'none'
      originEchartNodes.sort(function () { return Math.random() > 0.5 ? -1 : 1; });
      newOption.series[0].data = originEchartNodes.map(node => ({
        ...node,
        x: Math.random() * 1000,
        y: 300 + (Math.random() * 40 - 20) // y 在 280 到 320 之间浮动
      }))
      break;
  }
  return newOption
}

// 辅助函数：将十六进制颜色转换为RGB
function hexToRgb(hex) {
  var result = /^#?([a-f\d]{2})([a-f\d]{2})([a-f\d]{2})$/i.exec(hex);
  return result ? {
    r: parseInt(result[1], 16),
    g: parseInt(result[2], 16),
    b: parseInt(result[3], 16)
  } : null;
}

function createEchartsData(graph, totalCommunities, currentEdgeNum, excludeNodes) {
  // 准备 ECharts 数据
  const echartNodes = [];
  const echartLinks = [];
  const edgeMap = new Map();
  // 将 excludeNodes 转换为集合以便快速查找
  let excludeNodesSet = new Set(excludeNodes);

  // 准备 ECharts 边数据
  graph.forEachEdge((edge, attributes, source, target) => {
    if (attributes.weight >= currentEdgeNum) {
      // 检查边的两个节点是否在 excludeNodes 中(需要剔除的节点的边也不需要加入echartsEdges中)
      if (excludeNodesSet.has(source) || excludeNodesSet.has(target)) {
        return; // 跳过这些边
      }

      let sourceCommunity = totalCommunities.communities[source];
      let targetCommunity = totalCommunities.communities[target];

      if (sourceCommunity === targetCommunity) {
        // 同一社区内的边，使用源节点颜色
      const sourceColor = totalCommunities.communityColors[sourceCommunity];
        // 同一社区内的边直接添加
        echartLinks.push({
          source,
          target,
          value: attributes.weight,
          lineWidth: attributes.lineWidth,
          lineColor: sourceColor // 设置边的颜色为源节点的颜色
        });
      } else {
        // 不同社区的边先存储，稍后处理
        const key = [sourceCommunity, targetCommunity].sort().join('-');
        if (!edgeMap.has(key)) {
          edgeMap.set(key, []);
        }
        edgeMap.get(key).push({
          source,
          target,
          value: attributes.weight,
          lineWidth: attributes.lineWidth
        });
      }
    }
  });

  // 处理不同社区间的边，仅保留权重最高的前10条边
  edgeMap.forEach((edges) => {
    edges.sort((a, b) => b.value - a.value); // 按权重降序排序
    edges.slice(0, 10).forEach(edge => echartLinks.push(edge)); // 添加前10条边
  });

  let maxValue = 0;
  // 准备 ECharts 节点数据，并删除没有边的节点
  // let linkedNodes = new Set(echartLinks.flatMap(l => [l.source, l.target]));
  graph.forEachNode(node => {
    //这句如果不注释实现的功能即为将孤立节点删除
    // if (linkedNodes.has(node)) {
    if (!excludeNodesSet.has(node)) {
      const nodeValue = graph.getNodeAttribute(node, 'value');
      if (nodeValue > maxValue) {
        maxValue = nodeValue;
      }
      var color = totalCommunities.communityColors[totalCommunities.communities[node]];
      echartNodes.push({
        name: node,
        value: graph.getNodeAttribute(node, 'value'),
        category: totalCommunities.communities[node],
        symbolSize: nodeValue / maxValue * 100,
        level: graph.getNodeAttribute(node, 'level'),
        itemStyle: {
          color: `rgba(${hexToRgb(color).r}, ${hexToRgb(color).g}, ${hexToRgb(color).b}, 0.7)`,
          borderColor: 'rgba(0, 0, 0, 0)',
          borderWidth: 2,
          shadowBlur: 10,
          shadowColor: 'rgba(0, 0, 0, 0.5)'
        },
      });
    }
  });

  // 更新节点的symbolSize
  echartNodes.forEach(node => {
    node.symbolSize = node.value / maxValue * 100;
  });

  var echartsData = {
    echartNodes: echartNodes,
    echartLinks: echartLinks
  }

  return echartsData;
}

//获取对于社区的一些设置
function setCommunities(graph) {
  // 应用Louvain算法进行社区检测，获取社区
  const communities = louvain(graph);

  // 计算每个社区的节点数量,实现通过社区节点数目从多到少来分配颜色
  const communitySizes = {};
  Object.values(communities).forEach(community => {
    if (communitySizes[community]) {
      communitySizes[community]++;
    } else {
      communitySizes[community] = 1;
    }
  })

  // 获取按节点数量从多到少排序的社区ID列表,这个列表是为了给社区分配颜色
  const sortedCategories = Object.keys(communitySizes).sort((a, b) => communitySizes[b] - communitySizes[a]);
  // 加一并排序，这个列表是最终显示的图例
  const categories = sortedCategories.map(id => parseInt(id) + 1).sort((a, b) => a - b);
  var totalCommunities = {
    communities: communities,
    sortedCategories: sortedCategories,
    categories: categories
  }

  return totalCommunities
}

function createOption(totalCommunities, echartsData, selectedColors, fieldLabel, avarage, curRepulsion) {
  console.log(totalCommunities)
  // ECharts配置
  const option = {
    tooltip: {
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
      data: totalCommunities.categories.map(id => `${fieldLabel}` + `群 ${id}`),
      formatter: name => `${fieldLabel}` + `群 ${name.split(' ')[1]}`,
      textStyle: {
        color: '#000'
      },
      orient: 'vertical',
      left: 25,
      top: 15,
    },
    // grid: {
    //   top: 2, // 调整图表绘图区域的位置
    // },
    animation: false, // 全局关闭动画
    series: [{
      //draggable: true, //节点太多，每次拖拽会重新旋转渲染
      type: 'graph',
      symbol: 'circle',
      //layout: 'none', // 关闭ECharts的自动布局
      layout: 'force',
      animation: false,
      //data: echartNodes,
      data: echartsData.echartNodes.map(node => ({
        ...node,
        label: {
          show: true,
          position: 'inside',
          formatter: '{b}',
          color: `rgba(0, 0, 0, ${0.2 * node.level})`,
          fontSize: 12, // 调整字体大小
          fontWeight: 'bold', // 设置字体加粗
          fontFamily: 'Arial, sans-serif', // 设置字体
        }
      })),
      //links: echartLinks,
      links: echartsData.echartLinks.map(edge => ({
        ...edge,
        lineStyle: {
            width: edge.lineWidth, // 根据边的权重调整线的粗细
            color: '#B0B0B0', // 设置为统一的灰色
            curveness: 0.5, // 可以调整曲线的弯曲度，视觉效果更佳
            opacity: 0.2, // 设置线条透明度
        }
      })),
      categories: totalCommunities.categories.map((id, index) => ({
        name: `${fieldLabel}` + `群 ${id}`,
        itemStyle: {
          color: selectedColors[index % selectedColors.length]
        }
      })),
      roam: false,  //关闭鼠标放大缩小
      legendHoverLink: true,
      emphasis: {
        focus: 'adjacency',
        lineStyle: {
          width: 10,
          color: 'source', // 高亮颜色设置为红色，或者你可以选择其他颜色
          opacity: 1 // 确保线条完全不透明
        }
      },
      lineStyle: {
        color: 'source',
        curveness: 0.3,
        opacity: 0.2, // 设置线条透明度
      },
      force: {
        //边的两个节点之间的距离，这个距离也会受 repulsion。[10, 50] 。值越小则长度越长
        edgeLength: [150, 200],
        //edgeLength:[10,50],
        repulsion: curRepulsion,
        //repulsion: chart.fieldLabel === '机构' ? 5000 : 1000,
        //节点受到的向中心的引力因子。该值越大节点越往中心点靠拢
        gravity: 1,
        //注：//因为力引导布局会在多次迭代后才会稳定，这个参数决定是否显示布局的迭代动画，
        //在浏览器端节点数据较多（>100）的时候不建议关闭，布局过程会造成浏览器假死。
        layoutAnimation: false,
      },
    }]
  };
  return option
}

//创建图
export function createChart(chart) {
  //创建图
  var avarage = { value: 0 }
  const graph = createGraph(chart.originalData.collaborationTriples, chart.originalData.authorNodes, chart.currentOptionNum, avarage)

  //获取社区的相关信息
  const totalCommunities = setCommunities(graph)

  //为社区分配颜色
  var init = true
  var selectedColors = setColor(totalCommunities, chart.colorTheme, init, chart.fieldLabel)

  //创建echart中要的边和节点
  var echartsData = createEchartsData(graph, totalCommunities, chart.currentEdgeNum, chart.excludeNodes)

  chart.totalCommunities = totalCommunities
  //创建option
  return createOption(totalCommunities, echartsData, selectedColors, chart.fieldLabel, avarage, chart.curRepulsion)
}


