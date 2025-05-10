import { getChartItemList, getChartTypeList } from '@/api/achievement/visualization';

//添加一个新的映射来定义哪些 chartItem 需要放在每个 chartType 的第一个位置
const primaryChartItems = {
  'annualStatistic': 'evolve_num_total',
  'logistic': 'total_logistic',
  'logisticGlm': 'total_logistic'
};

export async function processChartData(data) {

  const res = await getChartTypeList()
  const chartTypes = res.data
  // console.log(chartTypes)
  const processedData = {};

  for (const item of data) { // 使用 for...of 循环支持异步操作
    const chartTypeObj = chartTypes.find(ct => ct.value === item.chartType); // 查找匹配的对象
    if (!processedData[item.chartType]) {
      processedData[item.chartType] = {
        chartType: item.chartType,
        chartTypeCn: chartTypeObj ? chartTypeObj.label : item.chartType,
        chartItems: []
      };
    }

    const res1 = await getChartItemList(chartTypeObj.id)
    // console.log(res1)
    const chartItems = res1.data
    const chartItemObj = chartItems.find(ct => ct.value === item.chartItem);

    processedData[item.chartType].chartItems.push({
      id: item.id,
      label: item.titleName,
      value: item.chartItem,
      fieldLabel: item.itemName === undefined ? undefined : item.itemName,
      chartType: item.chartType,
      iconClass: `iconfont icon-${chartItemObj.iconClass || 'default-icon'}`,
      type: item.type === undefined ? undefined : item.type,
    });
  }

  // 对每个 chartType 的 chartItems 进行排序
  Object.keys(processedData).forEach(chartType => {
    const items = processedData[chartType].chartItems;
    const primaryItemIndex = items.findIndex(item => item.value === primaryChartItems[chartType]);
    if (primaryItemIndex > -1) {
      const [primaryItem] = items.splice(primaryItemIndex, 1);
      items.unshift(primaryItem);
    }
  });

  const result = chartTypes
    .map(chartTypeObj => processedData[chartTypeObj.value] || null) // 查找 processedData 中的对应值，找不到返回 null
    .filter(Boolean);
  return result
}