<template>
    <div class="resource-header">
        <el-menu :ellipsis="false" class="el-menu-popper-demo" mode="horizontal" :popper-offset="16"
            style="max-width: 600px" default-active="ach_paper_origin" @select="handleSelect">
            <el-menu-item v-for="(item, index) in menuItems" :key="index" :index="item.tableName">
                {{ item.name }}
            </el-menu-item>
        </el-menu>

        <el-button type="success" class="pdfButton" @click="handleDownloadPdf" :title="isLoading ? '图表加载中' : '下载PDF'"
            :disabled="isLoading" color="#19be6b">
            <el-icon>
                <Download />
            </el-icon>
            <span>下载PDF</span>
        </el-button>
    </div>

    <div class="panel" @click="isShow = false" id='analysis'>
        <div class="analysis-content">
            <customDetail ref="customDetailRef" v-loading="isLoading" />
        </div>
        <div class="addchart" @click.stop="isShow = true">
            <el-icon>
                <Plus />
            </el-icon>
        </div>

        <div class="slide-right-box" v-if="isShow" @click.stop="isShow = true">
            <div class="bg"></div>
            <div id="slide-right-bar" v-loading="bannerLoading">
                <div v-for="(chartArg, index) in chartArgs.data" :key="chartArg.chartType + index">
                    <h4>{{ chartArg.chartTypeCn }}</h4>
                    <ul>
                        <li v-for="(item, itemIndex) in chartArg.chartItems" :key="item.label + itemIndex"
                            @click="getChartMethod(item)">
                            <i :class="item.iconClass"></i>
                            <div>{{ item.label }}</div>
                        </li>
                    </ul>
                </div>
            </div>
        </div>
    </div>
</template>

<script lang="ts" setup>
import { processChartData } from '../chartArgsProcessor.js'
import { chartArgsListByTab, getAnnualChartData, getRankChartData, getCorChartData, getAnnualAndRankingStatisticsCount, getNewAreaChartData, getSqlAnalysisData, getChartTypeList, getChartResources,sqlChartArgsListByDimen } from '@/api/achievement/visualization/index'
import {
    createQuadrantChart,
    createTimeSeriesChart,
} from './utils/newAreaUtil.js'
// @ts-ignore
import customDetail from './customDetail.vue';
import { imgToPdf } from '@/utils/exportDoc.js'
import chartComponents from '@/components/Echarts/index.js'; // 导入图表组件映射
import sysEnum from '@/enums/sysEnum';
const { echartWidgetTypes } = sysEnum;
const bannerLoading = ref(true)

const chartTypes = ref([])

const isShow = ref(true)
let chartArgs = reactive({
    data: []
})
let sqlChartArgs = ref([])
const menuItems = ref([])
const resource = ref('')
const isLoading = ref(false)

//在挂载之前为年份选择器设置初始值
const defaultYearRange = ref([String(new Date().getFullYear() - 10), String(new Date().getFullYear())])
const customDetailRef = ref(null);

const props = defineProps({
    tab: {
        type: Number,
        default: "",    //如果没有东西传过来时候的默认值
    },
})

// 生命周期钩子替换 mounted
onMounted(() => {
    init()
})

// 初始化
const init = async () => {
    const res = await getChartResources()
    console.log(res)
    menuItems.value = res.data
    resource.value = menuItems.value[0].tableName
    initChartArgument()
}

// 定义方法
const initChartArgument = async () => {
    bannerLoading.value = true
    try {
        const [res, res2, res3] = await Promise.all([
            chartArgsListByTab(resource.value,props.tab),
            sqlChartArgsListByDimen(resource.value,props.tab+''),
            getChartTypeList()
        ]);

        console.log(res)
        sqlChartArgs.value = res2.rows
        res.data.push(...res2.rows);

        chartTypes.value = res3.data

        chartArgs.data = await processChartData(res.data);
        console.log(chartArgs.data)
    } finally {
        // 确保最后设置 bannerLoading 为 false
        bannerLoading.value = false;
    }
}

// 定义获取不同 chart 方法的逻辑
const getChartMethod = async (item: any) => {
    console.log(item)
    // 判断 item.id 是否在 sqlChartArgs 中
    const isInSqlChartArgs = sqlChartArgs.value.some(arg => arg.id === item.id);

    if (isInSqlChartArgs) {
        // 如果 item.id 在 sqlChartArgs 中，调用另一个 API
        const res = await getSqlAnalysisData(item.id)
        console.log(res)

        var randomCode = ''
        for (var i = 0; i < 6; i++) {
            randomCode += (Math.floor(Math.random() * 10)).toString();
        }

        const chartTypeObj = chartTypes.value.find(ct => ct.value === item.chartType);
        const resourceObj = menuItems.value.find(ct => ct.tableName === resource.value)

        var obj = {
            id: randomCode,
            name: chartComponents[echartWidgetTypes.getLabelByValue(item.type)],
            chartArgId: item.id,
            chartType: item.chartType,
            data: res.data,
            css: JSON.parse(res.data.config),
            type: item.type,
            cnName: chartTypeObj.label + ' - ' + item.label + ' (' + resourceObj.name + ')',
            isLoading: false,
            flag: "sql",
            currentImgUrl: ''
        }

        if (customDetailRef.value) {
            customDetailRef.value.addSqlChart(obj);
        }

        return;
    }

    const resourceSearchDto = { id: item.id, from: parseInt(defaultYearRange.value[0]), to: parseInt(defaultYearRange.value[1]) }
    switch (item.chartType) {
        case 'annualStatistic':
            createAnnualChart(item, resourceSearchDto); break;
        case 'rank':
            createRankChart(item, resourceSearchDto); break;
        case 'annualRank':
            createAnnualRankChart(item, resourceSearchDto); break;
        case 'analyzeCollaboration':
            createCorChart(item, resourceSearchDto); break;
        case 'hotAnalysis':
            createCorChart(item, resourceSearchDto); break;
        case 'newIdentity':
            getQuadrantChart(item, resourceSearchDto); break;
        // case 'logistic':
        //   return () => getLogisticChart(id);
        // case 'logisticGlm':
        //   return () => getLogisticGlmChart(id);
        default:
            return () => { };
    }
};


const handleSelect = (value) => {
    // 这里的 value 就是当前点击菜单项的 value 属性值
    console.log("Selected value:", value);
    resource.value = value
    initChartArgument()
}

//-------------------------------------------下面是具体的图表的函数------------------------------------
//创建历年分析图表
const createAnnualChart = async (item, resourceSearchDto) => {
    isLoading.value = true // 更新 ref 状态

    try {
        const res = await getAnnualChartData(props.tab,resourceSearchDto)
        console.log(res)

        let randomCode = ''
        for (let i = 0; i < 6; i++) {
            randomCode += (Math.floor(Math.random() * 10)).toString();
        }
        const chartTypeObj = chartTypes.value.find(ct => ct.value === item.chartType);
        const resourceObj = menuItems.value.find(ct => ct.tableName === resource.value)

        // 根据不同的模块来实现不同的折线图
        const obj = {
            id: randomCode,
            chartArgId: resourceSearchDto.id,
            chartType: item.chartType,
            name: 'AnnualChart',
            data: res.data,
            cnName: chartTypeObj.label + ' - ' + item.label + ' (' + resourceObj.name + ')',
            currentImgUrl: '',
            currentImgName: '',
            style: {
                padding: '8px',
            },
            disabled: false,
            chartItem: item.value,
            fieldLabel: item.fieldLabel,
            yearRange: defaultYearRange.value,
            isLoading: false,
        }

        if (customDetailRef.value) {
            customDetailRef.value.addAnnualChart(obj);
        }

        isLoading.value = false
    } catch (error) {
        isLoading.value = false
    }
}

//创建排名分析图
const createRankChart = async (item, resourceSearchDto) => {
    isLoading.value = true
    console.log(props.tab)

    try {
        const res = await getRankChartData(props.tab, resourceSearchDto)
        console.log(res)
        isLoading.value = false
        if (res.data.length === 0) {
            ElMessage({
                message: '该图表没有数据.',
                type: 'warning',
            })
            return
        }
        isLoading.value = false

        var randomCode = ''
        for (var i = 0; i < 6; i++) {
            randomCode += (Math.floor(Math.random() * 10)).toString();
        }
        var flagName = ''
        if (item.value === 'keyword_ranking') {
            flagName = 'WordCloudChart'
        } else if (item.value === 'area_ranking') {
            flagName = 'MapChart'
        } else {
            flagName = 'BarChart'
        }

        const chartTypeObj = chartTypes.value.find(ct => ct.value === item.chartType);
        const resourceObj = menuItems.value.find(ct => ct.tableName === resource.value)

        var obj = {
            id: randomCode,
            chartArgId: resourceSearchDto.id,
            chartType: item.chartType,
            name: flagName,
            // data: res.rankStatisticsCountAndRateDTOList,
            // message:'',
            data: res.data,
            // message:
            //   flagName !== 'BarChart' ? undefined :
            // "该图表显示了不同政府部门发布政策的数量分布，其中“国家药品监督管理局”部门的发文量显著高于其他部门，达到446篇，远超其他类别，突显了其活跃性和在政策制定中的重要性。其他部门如“国家中医健康委员会”和“国家市场监管管理局”的发文量相对较少，但仍具有一定的活跃度。相较之下，“国家中医药管理局”和“国家气象管理局”的发文量最低，反映了这些部门在选取时期的政策发布活动较少。这些信息有助于揭示不同部门在政策传达中的活跃程度和可能的重点关注领域。",
            cnName: chartTypeObj.label + ' - ' + item.label + ' (' + resourceObj.name + ')',
            currentDisplay:
                item.value === 'keyword_ranking' || item.value === 'area_ranking'
                    ? undefined
                    : 'horizontal',
            currentNum: '',
            currentImgUrl: '',
            currentImgName: '',
            style: {
                padding: '8px',
            },
            disabled: false,
            chartItem: item.value,
            yearRange: defaultYearRange.value,
            isLoading: false,
            fieldLabel:
                item.value === 'keyword_ranking' ? item.fieldLabel : undefined,
            prompt: ''
        }

        if (customDetailRef.value) {
            customDetailRef.value.addBarChart(obj);
        }
    } catch (error) {
        isLoading.value = false
    }
}

//创建历年排名分析图表
const createAnnualRankChart = async (item, resourceSearchDto) => {
    isLoading.value = true

    try {
        const res = await getAnnualAndRankingStatisticsCount(props.tab,
            resourceSearchDto
        )
        // const res = this.mockData
        console.log(res)

        var randomCode = ''
        for (var i = 0; i < 6; i++) {
            randomCode += (Math.floor(Math.random() * 10)).toString();
        }
        // console.log(item.fieldLabel)

        const chartTypeObj = chartTypes.value.find(ct => ct.value === item.chartType);
        const resourceObj = menuItems.value.find(ct => ct.tableName === resource.value)
        //根据不同的模块来实现不同的折线图
        var obj = {
            id: randomCode,
            chartArgId: resourceSearchDto.id,
            chartType: item.chartType,
            name: 'AnunalRankChart',
            data: res.data,
            cnName: chartTypeObj.label + ' - ' + item.label + ' (' + resourceObj.name + ')',
            currentNum: '',
            currentImgUrl: '',
            currentImgName: '',
            style: {
                padding: '8px',
            },
            disabled: false,
            chartItem: item.value,
            fieldLabel: item.fieldLabel,
            yearRange: defaultYearRange.value,
            isLoading: false,
        }
        if (customDetailRef.value) {
            customDetailRef.value.addAnnualRankChart(obj);
        }
        isLoading.value = false
    } catch (error) {
        console.log(error)
        isLoading.value = false
    }
}

//创建合作网络图
const createCorChart = async (item, resourceSearchDto) => {
    console.log("添加。。。。。。")
    isLoading.value = true
    try {
        const res = await getCorChartData(
            props.tab,resourceSearchDto
        )
        console.log(res)
        isLoading.value = false

        var randomCode = ''
        for (var i = 0; i < 6; i++) {
            randomCode += (Math.floor(Math.random() * 10)).toString();
        }

        const chartTypeObj = chartTypes.value.find(ct => ct.value === item.chartType);
        const resourceObj = menuItems.value.find(ct => ct.tableName === resource.value)
        var obj = {
            id: randomCode,
            chartArgId: resourceSearchDto.id,
            chartType: item.chartType,
            name: 'CorChart',
            cnName: chartTypeObj.label + ' - ' + item.label + ' (' + resourceObj.name + ')',
            originalData: res.data,
            chartItem: item.value,
            currentImgUrl: '',
            currentImgName: '',
            style: {},
            disabled: false,
            fieldLabel: item.fieldLabel,
            yearRange: defaultYearRange.value,
        }
        if (customDetailRef.value) {
            customDetailRef.value.addCorChart(obj);
        }

    } catch (error) {
        console.log(error)
        isLoading.value = false
    }
}

//创建象限图和热词爆发图
const getQuadrantChart = async (item, resourceSearchDto) => {
    isLoading.value = true

    try {
        var chartData = {}
        const res = await getNewAreaChartData(props.tab,resourceSearchDto
        )
        console.log(res)
        isLoading.value = false

        if (item.value === 'quadrant') {
            var defaultYearDisplay = 'random'
            chartData = createQuadrantChart(
                res,
                180,
                defaultYearRange.value,
                defaultYearDisplay
            )
        } else {
            chartData = createTimeSeriesChart(
                res,
                25,
                defaultYearRange.value,
                'BurstStrength',
                item.fieldLabel
            )
        }

        var randomCode = ''
        for (var i = 0; i < 6; i++) {
            randomCode += (Math.floor(Math.random() * 10)).toString();
        }
        const chartTypeObj = chartTypes.value.find(ct => ct.value === item.chartType);
        const resourceObj = menuItems.value.find(ct => ct.tableName === resource.value)

        var obj = {
            id: randomCode,
            chartArgId: resourceSearchDto.id,
            chartType: item.chartType,
            name: item.value === 'quadrant' ? 'QuadrantChart' : 'TimeSeriesChart',
            cnName: chartTypeObj.label + ' - ' + item.label + ' (' + resourceObj.name + ')',
            data: item.value === 'quadrant' ? null : chartData,
            originalData: item.value === 'quadrant' ? chartData : null,
            currentImgUrl: '',
            currentImgName: '',
            style: {},
            disabled: false,
            chartItem: item.value,
            res: res,
            yearRange: defaultYearRange.value,
            fieldLabel: item.fieldLabel,
        }
        if (item.value === 'quadrant') {
            customDetailRef.value.addQuadrantChart(obj);
        } else {
            customDetailRef.value.addTimeSeriesChart(obj);
        }
    } catch (error) {
        console.log(error)
        isLoading.value = false
    }
}

// handleDownloadPdf 方法
const handleDownloadPdf = async () => {
    try {
        await ElMessageBox.confirm(
            '是否下载当前报告?',
            '提示',
            {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning',
                lockScroll: true,
            }
        );

        const { chartList } = customDetailRef.value;
        console.log(chartList)
        const textArr = chartList.map(item => item.cnName);

        console.log(textArr);

        nextTick(() => {
            imgToPdf('analysis', '定制化分析报告', textArr)
        });

    } catch (error) {
        // 如果用户取消下载，或发生其他错误
        console.log('取消下载', error);
    }
};
</script>

<style lang="scss">
.panel {
    height:83.5vh;
    margin: 0;
    position: relative;
    overflow-y: auto;
}

.slide-right-box {
    position: fixed;
    width: 13vw;
    transition: all 0.5s;
    height: 83%;
    box-shadow: 0 6px 16px 0 rgba(28, 47, 80, 0.16);
    top: 205px;
    right: 0;
    z-index: 3;

    .bg {
        position: absolute;
        width: 100%;
        height: 100%;
        -webkit-backdrop-filter: blur(12px);
        backdrop-filter: blur(12px);
        background-color: hsla(0, 0%, 100%, 0.7);
        z-index: 1;
    }

    #slide-right-bar {
        height: 100%;
        overflow-y: auto;
        padding: 30px;
        position: relative;
        z-index: 2;

        h4 {
            font-size: 18px;
            font-family: PingFangSC-Medium, PingFang SC;
            font-weight: 500;
            color: #081322;
            line-height: 22px;
        }

        ul {
            display: flex;
            flex-wrap: wrap;
            margin-bottom: 32px;
            padding: 0px;

            li {
                display: flex;
                width: 50%;
                cursor: pointer;
                margin-bottom: 4px;
                padding: 15px 13px;
                flex-direction: column;
                align-items: center;
                text-align: center;
                font-size: 15px;
                font-family: PingFangSC-Regular, PingFang SC;
                font-weight: 400;
                color: rgba(8, 19, 34, 0.72);
                position: relative;

                i {
                    font-size: 45px;
                    color: #0174f5;
                }
            }
        }
    }
}

.addchart {
    height: 40vh;
    width: 99.5%;
    position: relative;
    display: flex;
    justify-content: center;
    align-items: center;
    font-size: 100px;
    color: #e3ecfd;
    margin: 0 auto;
    border: 1px solid #ccc;
    border-radius: 10px;
    margin-left: 10px;
}

.resource-header {
    display: flex;

}

.pdfButton {
    position: fixed;
    right: 50px;
    margin-top: 15px;
    border-radius: 20px;

    span {
        color: white;
    }
}
</style>
