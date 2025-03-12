
  export interface ChartArgVo {
    resource: string;        // 资源ID
    chartType: string;       // 图表类型
    chartItem: string;       // 图表项目
    titleName: string;       // 标题名称
    itemName: string;        // 项目名称
    field1: string;          // 字段1
    field2: string;          // 字段2
    field3: string;          // 字段3
    field4: string;          // 字段4
    field5: string;          // 字段5
    spltBool: number;        // 是否分割 (使用 number 类型表示 boolean)
    spltSymbol: string;      // 分割符号
    limitNumber: number;     // 限制数量
    timesample: string;      // 时间样本
  }

  
  export interface SqlChartArgVo {
    resource: string;        // 资源ID
    chartType: string;       // 图表类型
    chartItem: string;       // 图表项目
    titleName: string;       // 标题名称
    type: number;            // 图表类型（饼图/折线图等）
    searchType: number;      // 获取数据的方式
    css: string;             
    config: string;
    info: string;            // 说明语句
    algorithmUrl: string;    // 算法API路径(若search=1则使用)
    executeSql: string;      // sql执行语句(若search=0则使用)
  }

