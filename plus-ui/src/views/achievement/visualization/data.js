export const splits = [
  {
    label: ';',
    value: '1',
  },
  {
    label: ',',
    value: '2',
  },
  {
    label: '/',
    value: '3',
  },
  {
    label: '、',
    value: '4',
  },
  {
    label: '\\',
    value: '5',
  },
  {
    label: '|',
    value: '6',
  },
]

export const dimensions = [
  {
    label:'个人',
    name:'self',
    value:0,
  },
  {
    label:'科室',
    name:'dept',
    value:1,
  },
  {
    label:'医院',
    name:'hosp',
    value:2,
  }
]

export const ECHART_CONFIG = [
  {
      type: 0,
      label: '折线图',
      key: 'lineConfig',
      component: 'LineChart',
  },
  {
      type: 1,
      label: '柱状图',
      key: 'lineConfig',
      component: 'BarChart',
  },
  {
      type: 2,
      label: '饼图',
      key: 'pieConfig',
      component: 'PieChart',
  },
  {
      type: 3,
      label: '关系图',
      key: 'graphConfig',
      component: 'GraphChart',
  },
  {
      type: 4,
      label: '气泡图',
      key: 'bubbleConfig',
      component: 'BubbleChart',
  },
  {
      type: 5,
      label: '桑基图',
      key: 'lineConfig',
      component: 'LineChart',
  },
  {
      type: 6,
      label: '雷达图',
      key: 'radarConfig',
      component: 'RadarChart',
  },
  {
      type: 7,
      label: '表格',
      key: 'tableConfig',
      component: 'TableItem',
  },
  {
      type: 8,
      label: '词云图',
      key: 'wordCloudConfig',
      component: 'WordCloud',
  },
  {
      type: 9,
      label: '多成分图',
      key: 'multiPartConfig',
      component: 'MultiPart',
  },
]

export const CONFIG_OBJECT = {
  lineConfig: {
      basic: {
          xName: '重要性',
          yName: '统计',
          componentName: '这是图的名称',
          lineName: '这一条折线是新闻折线',
      },
      executeSql: `select
   manager as xAxis,count(manager) as yAxis
from
   test_p
group by
  manager
order by
   manager
limit 10;`,
  },
  pieConfig: {
      basic: {
          componentName: '这是图的名称',
      },
      executeSql: `select
   s_t as name,count(s_t) as value
from
   test_p
group by
   s_t
   order by
   s_t
   limit 10;`,
  },
  bubbleConfig: {
      basic: {
          content: '气泡的意义',
          componentName: '这是图的名称',
          xName: '重要性',
          yName: '统计',
      },
      executeSql: `select
   manager as xAxis, s_t as yAxis,count(id) as value
from
   test_p
group by
   s_t,manager
order by
   s_t
   limit 10;`,
  },
  radarConfig: {
      basic: {
          dimensionName: '重要性',
          componentName: '这是图的名称',
      },
      executeSql: `select
   s_t as dimension,count(id) as value
from
   test_p
group by
   s_t
order by
   s_t
   limit 10;`,
  },
  tableConfig: {
      basic: {
          header: '对应着select子句中的header字段',
          headerName: '表头的解释',
          dataDesc: '描述信息',
          componentName: '这是图的名称',
      },
      executeSql: `select
   s_t,count(s_t) as value
from
   test_p
group by
   s_t
order by
   s_t;`,
  },
  graphConfig: {
      basic: {
          componentName: '这是图的名称',
          graphLinkValue: '关系值名（缺省意为采用共现值）',
          graphNodeValue: '主体值名（以;作为分隔符，缺省意为共现值）',
          isDirected: '是否是有向图（缺省意为无向图）',
          category: '分类依据（缺省意为不采用分类）',
          nodeValueThreshold: '主体值阈值（显示的值下限）',
          linkValueThreshold: '关系值阈值（显示的值下限）',
      },
      executeSql: `select *
from test
limit 50;`,
  },
  wordCloudConfig: {
      basic: {
          componentName: '这是图的名称',
      },
      executeSql: ``,
  },
  multiPartConfig: {
      basic: {
          xName: '提取数据中作为x轴的成分',
          yName: '提取数据中作为y轴的成分',
          componentName: '这是图的名称',
          dataDesc: '这一条折线是新闻折线',
          stackGroup: '任意非空白字符视为采用全堆叠（暂时）',
          isLine: '空白代表折线图，否则任意字符视为柱状图',
      },
      executeSql: `select
   manager as xAxis,count(manager) as yAxis
from
   test_p
group by
  manager
order by
   manager
limit 10;`,
  },
}