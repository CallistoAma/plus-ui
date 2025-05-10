<template>
    <el-row style="height:100%; border-bottom: 1px solid #ccc ;">
        <el-col :span="8">
            <div class="grid-content fixPanel" v-loading="loading">
                <div class="personal profile">
                    <div class="photo">
                        <img style="width:100%;height:100%" src="@/assets/icons/svg/personal.png"
                            v-if="tab === 0" />
                        <img style="width:100%;height:100%;border-radius: 50%;" src="@/assets/icons/svg/department.png"
                            v-if="tab === 1" />
                        <img style="width:100%;height:100%;border-radius: 50%;" src="@/assets/icons/svg/hospital.jpg"
                            v-if="tab === 2" />
                    </div>

                    <div class="info">
                        <h6 v-if="tab !== 0">{{userInfo.hospitalName}}</h6>
                        <h6 v-if="tab === 0">{{ userInfo.userName }}</h6>
                        <p v-if="tab === 0" class="department"> {{ userInfo.deptName }}</p>
                        <div class="discribe">
                            <div class="achievement" v-for="(item, index) in describes.values" :key="index">
                                <p style="font-size: 0.4em;color:gray;margin-top:0">{{ item.label }}</p>
                                <div style="font-size: 0.55em;">{{ item.value }}</div>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="personal analysis">
                    <div class="percentage">
                        <el-progress type="dashboard" v-for="(item, index) in analysis.achievements"
                            :percentage="Math.round(item.rate)" :width="80" :key="index">
                            <template #default="{ percentage }">
                                <span class="percentage-label">{{ item.label }}</span>
                                <span class="percentage-value">{{ percentage }}%</span>
                            </template>
                        </el-progress>
                    </div>
                    <div class="totallabel">
                        <p style="font-size: 0.4em;color:gray;">总计</p>
                        <div style="font-size: 0.7em;">{{ analysis.total }}</div>
                    </div>
                </div>

                <div class="chart" ref="chartADom" v-if="tab === 0"></div>
                <div class="chart2" ref="chartBDom" v-if="tab !== 0"></div>
                <div class="chart2" ref="chartCDom" v-if="tab !== 0"></div>
            </div>
        </el-col>
        <el-col :span="16" >
            <div class="grid-content customPanel">
                <custom :tab="tab"></custom>
            </div>
        </el-col>
    </el-row>
</template>

<script setup lang="ts">
import * as echarts from "echarts" //echarts5的引入方式
import { optionA, optionB, optionC } from './option'
import { useUserStore } from "@/store/modules/user"
import { getAchievements, getAchievementsByYears, getChartResources } from '@/api/achievement/visualization/index'
// @ts-ignore
import custom from './custom/index.vue'
import {getUser} from '@/api/system/user/index';
// @ts-ignore
const props = defineProps({
    tab: {
        type: Number,
        default: "",    //如果没有东西传过来时候的默认值
    },
})

const user = useUserStore()
const userId = ref(user.userId)
const loading = ref(false)
const resources = ref([])
const userInfo = ref({
    userName:'',
    deptName:'',
    hospitalName:''
})

const newOptionA = ref(optionA)
let newOptionB = ref(optionB)
let newOptionC = ref(optionC)

let analysis = reactive({
    total: 0,
    achievements: []
})

let describes = reactive({
    values: [
        {
            label: '成果数',
            value: 0,
        },
        {
            label: 'SCIE收录论文',
            value: 0,
        },
        {
            label: '其他成果',
            value: 0,
        }
    ]
})

onMounted(async () => {  // vue3的生命周期函数，在页面加载完成后，再画图，其实就是解决第1个问题
    const res = await getChartResources();
    resources.value = res.data
    init();
    setTimeout(() => {  // 这里为啥要用定时器在0.2s后再画图呢，其实我也不能确定是不是这个问题，但是这么写后，确实解决了问题,
        drawChart()     // 续上：页面加载完成后，dom不一定渲染完成了，所以这里的定时器是为了让dom渲染后再绘图
    }, 1000)
})

//获取左边固定图表的数据等
const init = async () => {
    console.log(props.tab)
    loading.value = true
    //获取包括：论文、标准、获奖、专利、指南、总数及各占比
    try {
        const res = await getAchievements(props.tab)
        console.log(res)
        analysis = res.data

        // Step 2: 添加 label 属性并处理 rate 取整
        analysis.achievements.forEach((item: any) => {
            console.log(item)
            // 添加 label 属性
            const resourceObj = resources.value.find((ct: any) => ct.tableName === item.name)
            item.label = resourceObj.label

            // // 处理 rate 的取整
            item.rate = Math.round(item.rate * 100) / 100;  // 取小数点后两位
            item.rate = item.rate * 100
        });

        describes.values[0].value = res.data.total
        const resourceObj1 = resources.value.find((ct: any) => ct.id === 1)
        // 获取论文的数量
        describes.values[1].value = res.data.achievements.find((item: any) => item.name === resourceObj1.tableName).num;
        describes.values[2].value = res.data.total - describes.values[1].value


        //获取近7年的成果的数据
        const res2 = await getAchievementsByYears(props.tab)
        console.log(res2)

        //为optionA设置为动态数据
        optionA.dataset.source = transformDataToDatasetFormat(res2.data)

        optionB.series[0] = transformToRadarFormat(res2.data)
        optionB.legend.data = resources.value.map(item => item.name);

        // 构建 dataset 的 source 数组，并根据 name 进行中文名称映射
        const datasetSource = res.data.achievements
            .map((item:any) => {
                // 使用 nameToLabelMap 进行名称映射，如果找不到映射则使用原始 label
                const resourceObj = resources.value.find((ct:any) => ct.tableName === item.name)

                // 返回 [映射后的中文名称, num] 的数组格式
                return [resourceObj.name, item.num];
            })
            // 按照 num 值进行降序排序
            .sort((a:any, b:any) => b[1] - a[1]);
        optionC.dataset[0].source = datasetSource
    } catch (error) {
        analysis.achievements = [];
    }
    loading.value = false;

    //继续获取用户所在科室的名称
    const res = await getUser(user.userId);
    const userobj = res.data.user
    userInfo.value.hospitalName = userobj.tenantName
    userInfo.value.userName  = userobj.nickName
    userInfo.value.deptName = userobj.deptName
}

const transformDataToDatasetFormat = (data: any) => {
    // 提取年份信息，并按照从小到大排序，并将年份转换为字符串类型
    const years = data[0].data.map(yearData => yearData.year.toString()).sort((a, b) => parseInt(a) - parseInt(b));

    // 按照排序后的年份顺序提取每年的数据数量
    const achievements = data.map(item => {
        // 创建一个对象，按照年份排序后的顺序来获取每个年份的数量
        const sortedData = years.map(year => {
            const yearItem = item.data.find(yearData => yearData.year.toString() === year);
            return yearItem ? yearItem.num : 0; // 找不到该年份数据时默认返回0
        });

        const resourceObj = resources.value.find(ct => ct.tableName === item.name)
        return {
            name: resourceObj.name,  // 使用映射关系转换成中文名称
            data: sortedData
        };
    });

    // 创建 dataset 的 source 格式
    const dataset = {
        source: [
            ["成果", ...years],  // 第一行是年份信息
            ...achievements.map(ach => [ach.name, ...ach.data])  // 每个成就类型的数量
        ]
    };
    console.log(dataset)
    return dataset.source;
}

// 输入数据格式转换为雷达图所需格式的函数
const transformToRadarFormat = (inputData: any) => {
    // 遍历输入数据，提取每个成就类型的年度数据，并按年份排序
    const radarSeriesData = inputData.map(item => {
        // 提取并按照年份升序排序
        const sortedData = item.data.sort((a, b) => a.year - b.year);

        // 提取排序后的数量（num）数组
        const valueArray = sortedData.map(yearData => yearData.num);
        const resourceObj = resources.value.find(ct => ct.tableName === item.name)

        // 返回 { name, value } 格式的数据对象
        return {
            name: resourceObj.name,  // 转换成中文名称（如果有映射）
            value: valueArray
        };
    });

    console.log(radarSeriesData)

    // 返回雷达图所需的 series 格式
    return {
        type: 'radar',
        areaStyle: {},
        data: radarSeriesData
    };
};

const chartADom = ref(null)
const chartBDom = ref(null)
const chartCDom = ref(null)
const drawChart = () => {  // 画图函数，为啥要写成函数，因为需要在页面加载完成后调用，要放在生命周期函数中
    if (props.tab === 0) {
        const chart = echarts.init(chartADom.value)  // 初始化echarts图，注意，这里的topLeft是响应式的dom，必须要加value，这里我经常忘记
        chart.setOption(newOptionA.value)  // 设置option

        chart.on("updateAxisPointer", function (event: any) {
            const xAxisInfo = event.axesInfo[0]
            if (xAxisInfo) {
                const dimension = xAxisInfo.value + 1
                chart.setOption({
                    series: {
                        id: "pie",
                        label: {
                            formatter: "{b}: {@[" + dimension + "]} ({d}%)"
                        },
                        encode: {
                            value: dimension,
                            tooltip: dimension
                        }
                    }
                })
            }
        })

        chart.resize()  // 这里也比较关键，在option后，最好是重绘一下图，可以解决百分比宽高的问题，也就是解决第2个问题
        window.addEventListener('resize', () => {  // 窗口大小变化后，重绘图
            chart.resize()
        })
    } else {
        const chartB = echarts.init(chartBDom.value)  // 初始化echarts图，注意，这里的topLeft是响应式的dom，必须要加value，这里我经常忘记
        chartB.setOption(newOptionB.value)  // 设置option

        chartB.resize()  // 这里也比较关键，在option后，最好是重绘一下图，可以解决百分比宽高的问题，也就是解决第2个问题
        window.addEventListener('resize', () => {  // 窗口大小变化后，重绘图
            chartB.resize()
        })

        const chartC = echarts.init(chartCDom.value)  // 初始化echarts图，注意，这里的topLeft是响应式的dom，必须要加value，这里我经常忘记
        chartC.setOption(newOptionC.value)  // 设置option
        chartB.resize()  // 这里也比较关键，在option后，最好是重绘一下图，可以解决百分比宽高的问题，也就是解决第2个问题
        window.addEventListener('resize', () => {  // 窗口大小变化后，重绘图
            chartC.resize()
        })
    }
}

</script>

<style scoped lang="scss">
.el-row:last-child {
    margin-bottom: 0;
}

.el-col {
    border-radius: 4px;
}

.grid-content {
    border-radius: 4px;
}

.fixPanel {
    border: 1px solid #ccc;
    min-height: 88vh;
    display: flex;
    flex-direction: column;
    overflow-y: auto;
}

.customPanel {
    border: 1px solid #ccc;
    overflow-y: auto;
}

.profile {
    display: flex;
    align-items: center;
    justify-content: center;
    padding: 2rem;
    margin-bottom: 0.5rem;
    // flex: 1;
    height:250px;

    .photo {
        margin: 1rem;
        width: 80px;
        height: 80px;
        border-radius: 50%;
    }

    .info {
        padding: 1rem 0rem;

        h6 {
            font-weight: 600;
            font-size: 1.5rem;
            margin: 0rem;
            padding-bottom: 0.8rem;
        }

        .department {
            font-size: 0.5em;
            margin: 0rem;
            padding-bottom: 0.5rem;
        }
    }

    .discribe {
        display: flex;

        .achievement {
            font-size: 2rem;
            margin-right: 1rem;
            text-align: center;
            border-left: 1px solid #DCDCDC;
            padding: 0 0.5rem;
        }
    }
}

.analysis {
    display: flex;
    border-top: 1px solid #ccc;
    border-bottom: 1px solid #ccc;
    align-items: center;
    justify-content: center;
    padding: 2rem;
    height:250px;

    .percentage .el-progress--dashboard {
        margin: 0.5rem;

        .percentage-value {
            display: block;
            margin-top: 0.1rem;
            font-size: 1rem;
        }

        .percentage-label {
            display: block;
            margin-top: 0.1rem;
            font-size: 0.8rem;
        }
    }

    .totallabel {
        text-align: center;
        margin-right: 1rem;
        width: 5rem;
        padding-bottom: 1.5rem;
    }
}

.chart2 {
    padding-top: 2rem;
    padding-left: 2rem;
    height:250px;
}

.chart {
    padding-top: 2rem;
    padding-left: 2rem;
    height:500px;
}
</style>
