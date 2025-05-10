import { ECHART_CONFIG, dimensions } from './data.js'
import { getChartItemList } from '@/api/achievement/visualization';
export const matchChartArgs = async (res, chartArgs) => {
  const promises = res.map(async (data) => {
    // console.log(data)
    const chartTypeObj = chartArgs.find((item) => item.value === data.chartType);
    let chartItemLabel = '';

    if (chartTypeObj) {
      const res = await getChartItemList(chartTypeObj.id)
      const chartItemObj = res.data.find((ci) => ci.value === data.chartItem);
      chartItemLabel = chartItemObj ? chartItemObj.label : '';
    }

    data.splitBool = '' + data.splitBool;

    if (data.splitBool === '0') {
      data.splitSymbol = '无分割';
    }
    if (data.splitSymbol === '\\|') {
      data.splitSymbol = '|';
    }

    const fieldKeys = ['field1', 'field2', 'field3', 'field4', 'field5'];
    const fields = fieldKeys
      .map((fieldKey) => {
        const value = data[fieldKey];
        if (value) {
          return { name: value, label: value };
        }
        return null;
      })
      .filter((field) => field !== null);

    // 将字符串解析为数组
    const dimensionsStr = JSON.parse(data.dimensions);

    // 根据字典映射为目标数组
    const dimensionList = dimensionsStr.map(value => {
      // 在字典中找到对应的维度信息
      const dimension = dimensions.find(item => item.value === value);
      if (dimension) {
        return {
          name: dimension.label,
          label: dimension.label,
        };
      }
      return null; // 未找到匹配项时返回 null
    }).filter(item => item !== null); // 过滤掉 null 值

    return {
      ...data,
      chartTypeLabel: chartTypeObj ? chartTypeObj.label : '',
      chartItemLabel: chartItemLabel,
      fields: fields,
      dimensionsList: dimensionList,
      dimensions:JSON.parse(data.dimensions)
    };
  });
  return Promise.all(promises);
};

export const matchSqlArgs = (res, chartArgs) => {
  const promises = res.map(async (data) => {
    // console.log(data)
    const chartTypeObj = chartArgs.find((item) => item.value === data.chartType);
    let chartItemLabel1 = '';

    if (chartTypeObj) {
      const res = await getChartItemList(chartTypeObj.id)
      const chartItemObj = res.data.find((ci) => ci.value === data.chartItem);
      chartItemLabel1 = chartItemObj ? chartItemObj.label : '';
    }

    const config = ECHART_CONFIG.find(item => item.type === data.type);

    const csstemp = data.css
    const configtemp = data.config

    data.css = JSON.parse(csstemp)
    data.config = JSON.parse(configtemp)

    // 将字符串解析为数组
    const dimensionsStr = JSON.parse(data.dimensions);

    // 根据字典映射为目标数组
    const dimensionList = dimensionsStr.map(value => {
      // 在字典中找到对应的维度信息
      const dimension = dimensions.find(item => item.value === value);
      if (dimension) {
        return {
          name: dimension.label,
          label: dimension.label,
        };
      }
      return null; // 未找到匹配项时返回 null
    }).filter(item => item !== null); // 过滤掉 null 值

    return {
      ...data,
      chartTypeLabel: chartTypeObj ? chartTypeObj.label : '',
      chartItemLabel: chartItemLabel1,
      typeLabel: config.label,
      dimensionsList:dimensionList,
      dimensions:JSON.parse(data.dimensions)
    };
  })
  return Promise.all(promises);
}