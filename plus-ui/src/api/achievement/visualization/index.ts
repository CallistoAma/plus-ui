import request from '@/utils/request';
import { ChartArgVo, SqlChartArgVo } from './types';
import sysEnum from '@/enums/sysEnum';
const dimensions = sysEnum.dimensions;
const BASE_URL = "/ach/visual";

// -----------------------------普通图标配置的增删改查操作------------------------------------
// 新增图表配置
export function createChartArg(chartArgReq: ChartArgVo) {
    return request({
        url: `${BASE_URL}/charts`,
        method: 'post',
        data: chartArgReq
    })
}

//根据模块名称获取该模块全部的图表配置
export function chartArgsListByTab(resource: String,currentDimension:Number) {
    return request({
        url: `${BASE_URL}/charts/title/${resource}/${currentDimension}`,
        method: 'get'
    })
}

export function chartArgsList(resource: String) {
    return request({
        url: `${BASE_URL}/charts/title/${resource}`,
        method: 'get'
    })
}

//根据id修改图表配置
export function updateChartArg(id: String, chartArgReq: ChartArgVo) {
    return request({
        url: `${BASE_URL}/charts/${id}`,
        method: 'put',
        data: chartArgReq
    })
}

//根据id删除图表配置
export function removeChartArg(id: String) {
    return request({
        url: `${BASE_URL}/charts/${id}`,
        method: 'delete',
    })
}



// ---------------------------可视化界面左边的数据------------------------------
//获取包括：论文、标准、获奖、专利、指南、总数及各占比
export function getAchievements(tab: Number) {
    let AchVisualDto = {
        fromYear: '2000',
        toYear: '2024'
    }
    // 将 data 参数转换为 URL 查询参数格式
    const queryParams = new URLSearchParams(AchVisualDto).toString();
    // 获取 tab 对应的 name
    const tabName = dimensions.getValueByIndex(tab)
    console.log(tabName)
    var temp_url = `${BASE_URL}/${tabName}/list?${queryParams}`
    if (tab === 2) {   //如果是医院维度
        temp_url = `${BASE_URL}/list?${queryParams}`
    }
    return request({
        url: temp_url,
        method: 'get',
    })
}

//获取近7年的成果的数据
export function getAchievementsByYears(tab: Number) {
    let AchVisualDto = {
        fromYear: new Date().getFullYear() - 6 + '',
        toYear: new Date().getFullYear() + ''
    }
    // 将 data 参数转换为 URL 查询参数格式
    const queryParams = new URLSearchParams(AchVisualDto).toString();
    // 获取 tab 对应的 name
    const tabName = dimensions.getValueByIndex(tab)
    var temp_url = `${BASE_URL}/${tabName}/year/list?${queryParams}`
    if (tab === 2) {
        temp_url = `${BASE_URL}/year/list?${queryParams}`
    }
    return request({
        url: temp_url,
        method: 'get',
    })
}

//根据表名获取该表全部的字段
export function getTableColumns(tableName: String) {
    return request({
        url: `${BASE_URL}/getTableColumns?tableName=${tableName}`,
        method: 'get',
    })
}



// -------------------------------------具体图表类型的函数-------------------------------------------
//年度分析
export function getAnnualChartData( obj) {
    // 获取 tab 对应的 name
    // const tabName = dimensions.getValueByIndex(tab)
    // var temp_url = `${BASE_URL}/${tabName}/annual/`
    // if (tab === 2) {
    //     temp_url = `${BASE_URL}/annual/`
    // }
    return request({
        url: `${BASE_URL}/annual`,
        method: 'post',
        data: obj
    })
}

//排名分析
export function getRankChartData(tab, obj) {
    // 获取 tab 对应的 name
    const tabName = dimensions.getValueByIndex(tab)
    console.log(tabName)
    var temp_url = `${BASE_URL}/${tabName}/rankingAnalysis/`
    if (tab === 2) {
        temp_url = `${BASE_URL}/rankingAnalysis/`
    }
    return request({
        url: temp_url,
        method: 'post',
        data: obj
    })
}

//历年排名分析
export function getAnnualAndRankingStatisticsCount(tab, obj) {
    // 获取 tab 对应的 name
    const tabName = dimensions.getValueByIndex(tab)
    console.log(tabName)
    var temp_url = `${BASE_URL}/${tabName}/rankingYearsAnalysis/`
    if (tab === 2) {
        temp_url = `${BASE_URL}/rankingYearsAnalysis/`
    }
    return request({
        url: temp_url,
        method: 'post',
        data: obj
    })
}

//合作分析
export function getCorChartData(tab,obj) {
     // 获取 tab 对应的 name
     const tabName = dimensions.getValueByIndex(tab)
     console.log(tabName)
     var temp_url = `${BASE_URL}/${tabName}/rankingYearsAnalysis/`
     if (tab === 2) {
         temp_url = `${BASE_URL}/rankingYearsAnalysis/`
     }
    return request({
        url: temp_url,
        method: 'post',
        data: obj
    })
}

//新型领域分析
export function getNewAreaChartData(tab,obj) {
     // 获取 tab 对应的 name
     const tabName = dimensions.getValueByIndex(tab)
     console.log(tabName)
     var temp_url = `${BASE_URL}/${tabName}/rankingYearsAnalysis/`
     if (tab === 2) {
         temp_url = `${BASE_URL}/rankingYearsAnalysis/`
     }
    return request({
        url: temp_url,
        method: 'post',
        data: obj
    })
}


// -------------------------------关于sql图表配置的增删改查操作------------------------------------
const BASE_URL2 = "/ach/visualSqlArguments";

// 新增图表配置
export function createSqlChartArg(sqlChartArgReq: SqlChartArgVo) {
    console.log(sqlChartArgReq)
    const serializedReq = {
        ...sqlChartArgReq,
        css: JSON.stringify(sqlChartArgReq.css), // 将 css 对象序列化为字符串
        config: JSON.stringify(sqlChartArgReq.config), // 将 config 对象序列化为字符串
    };
    return request({
        url: `${BASE_URL2}/add`,
        method: 'post',
        data: serializedReq
    })
}

//根据模块名称获取该模块全部的图表配置
export function sqlChartArgsList(resource: string) {
    return request({
        url: `${BASE_URL2}/list`,
        method: 'get',
        params: { resource }
    })
}

//根据模块名称和维度获取该模块全部的图表配置
export function sqlChartArgsListByDimen(resource: string,dimensions:String) {
    return request({
        url: `${BASE_URL2}/list`,
        method: 'get',
        params: { resource,dimensions }
    })
} 

// 根据id修改图表配置
export function updateSqlChartArg(sqlChartArgReq: any) {
    console.log(sqlChartArgReq)
    // sqlChartArgReq.id =  BigInt(sqlChartArgReq.id)
    sqlChartArgReq.css = JSON.stringify(sqlChartArgReq.css)
    sqlChartArgReq.config = JSON.stringify(sqlChartArgReq.config)
    return request({
        url: `${BASE_URL2}/update`,
        method: 'put',
        data: sqlChartArgReq
    })
}

//根据id删除图表配置
export function removeSqlChartArg(id: string) {
    const ids = [BigInt(id)];
    console.log(ids)
    return request({
        url: `${BASE_URL2}/delete/${ids}`,
        method: 'delete',
    })
}

//获取具体数据
export function getSqlAnalysisData(id: string) {
    const id1 = BigInt(id)
    return request({
        url: `${BASE_URL2}/analysis/${id1}`,
        method: 'post',
    })
}

// -------------------------------关于资源的增删改查配置------------------------------------
const BASE_URL3 = "/chart/resource";

// 新增资源
export function createNewResource(ResourceDto) {
    return request({
        url: `${BASE_URL3}/add`,
        method: 'post',
        data: ResourceDto
    })
}

//获取全部的资源
export function getChartResources() {
    return request({
        url: `${BASE_URL3}/list`,
        method: 'get'
    })
}

export function removeResourceById(id: number) {
    return request({
        url: `${BASE_URL3}/delete/${id}`,
        method: 'delete'
    })
}

export function updateResourceById(id: number, ResourceVo: any) {
    return request({
        url: `${BASE_URL3}/update/${id}`,
        method: 'put',
        data: ResourceVo
    })
}

// -------------------------------------关于图表分类的配置------------------------------------
const BASE_URL4 = "/chart/chartType";

export function getChartTypeList() {
    return request({
        url: `${BASE_URL4}/list`,
        method: 'get'
    })
}

export function removeChartTypeById(id: number) {
    return request({
        url: `${BASE_URL4}/delete/${id}`,
        method: 'delete'
    })
}

export function updateChartTypeById(id: number, ChartTypeVo: any) {
    return request({
        url: `${BASE_URL4}/update/${id}`,
        method: 'put',
        data: ChartTypeVo
    })
}

export function addChartType(ChartTypeVo: any) {
    return request({
        url: `${BASE_URL4}/add`,
        method: 'post',
        data: ChartTypeVo
    })
}

//根据图表分类获取其下的图表类型
export function getChartItemList(id: any) {
    return request({
        url: `${BASE_URL4}/chartItem/list/${id}`,
        method: 'get'
    })
}

export function removeChartItemById(id: number) {
    return request({
        url: `${BASE_URL4}/chartItem/delete/${id}`,
        method: 'delete'
    })
}

export function updateChartItemById(id: number, ChartItemVo: any) {
    return request({
        url: `${BASE_URL4}/chartItem/update/${id}`,
        method: 'put',
        data: ChartItemVo
    })
}

export function addChartItem(ChartItemVo: any) {
    return request({
        url: `${BASE_URL4}/chartItem/add`,
        method: 'post',
        data: ChartItemVo
    })
}




