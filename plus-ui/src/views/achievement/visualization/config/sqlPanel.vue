<template>
    <div class="visualization-panel">
        <div class="visualization-panel-content" v-loading="loading">
            <el-form class="visualization-panel-content-item box-s" ref="chartForm" :model="sqlChartArgReq">
                <splitpanes>
                    <pane size="60">
                        <el-form-item label="图表类型" required prop="type">
                            <ChartsCarousel @on-change="handleChangeChartType" :current="sqlChartArgReq.type" />
                        </el-form-item>

                        <el-tabs type="card" class="visualization-panel-content-item-left tab p-t-10"
                            v-model="currentTab.review">
                            <el-tab-pane label="分析语句" name="1" class="tab-item">
                                <el-form-item required label="数据来源" class="info" label-width="78px">
                                    <el-select v-model="sqlChartArgReq.searchType">
                                        <el-option v-for="option in searchTypes" :key="option.value"
                                            :value="option.value" :label="option.label" />
                                    </el-select>
                                </el-form-item>

                                <el-form-item required label="算法API" v-if="sqlChartArgReq.searchType === 1" class="info"
                                    label-width="78px">
                                    <el-input v-model="sqlChartArgReq.algorithmUrl" placeholder="请输入算法API" />
                                </el-form-item>
                                <el-form-item required label="分析语句" v-else class="info" label-width="78px">
                                    <div class="editor-container">
                                        <sql-editor :data="sqlChartArgReq.executeSql"
                                            @update-content="(value) => (sqlChartArgReq.executeSql = value)" />
                                        <el-button type="primary" size="small" class="reset-button"
                                            @click="handleClickResetBtn(index, 'executeSql')">
                                            重置
                                        </el-button>
                                    </div>
                                </el-form-item>
                            </el-tab-pane>
                            <el-tab-pane label="基本配置" name="2" class="tab-item">
                                <el-form-item required label="说明文字" prop="info">
                                    <el-input v-model="sqlChartArgReq.info" type="textarea" />
                                </el-form-item>
                                <div class="extra">
                                    <el-form-item required v-for="(key, keyIndex) in Object.keys(sqlChartArgReq.config)"
                                        class="info" :key="keyIndex + '_echartsConfigTypes'"
                                        :label="echartsConfigTypes.getLabelByValue(key)" :prop="`config.${key}`"
                                        label-width="78px">
                                        <el-input v-model="sqlChartArgReq.config[key]" placeholder="请输入图表标题" />
                                    </el-form-item>
                                </div>
                            </el-tab-pane>
                            <el-tab-pane label="配置项" name="3" class="tab-item">
                                <el-form-item required label="配置项">
                                    <div class="editor-container">
                                        <json-editor ref="editor" :json="sqlChartArgReq.css"
                                            @on-input="(value) => (sqlChartArgReq.css = value)" v-if="!editorLoading" />
                                        <el-button type="primary" size="small" class="reset-button"
                                            @click="handleClickResetBtn(type, 'css')">
                                            重置
                                        </el-button>
                                    </div>
                                </el-form-item>
                            </el-tab-pane>
                            <el-tab-pane label="按钮配置" name="4" class="tab-item">
                                <el-form-item label="资源表名:" class="info2" label-width="120px">
                                    <el-input v-model="sqlChartArgReq.resource" disabled></el-input>
                                </el-form-item>
                                <el-form-item label="图表分类:" prop="chartType" class="info2" label-width="120px">
                                    <el-select v-model="sqlChartArgReq.chartType" placeholder="请选择图表分类"
                                        :disabled="loading" @change="updateChartItems">
                                        <el-option v-for="item in chartArgs" :key="item.value" :label="item.label"
                                            :value="item.value">
                                        </el-option>
                                    </el-select>
                                </el-form-item>

                                <el-form-item label="图表类型:" prop="chartItem" class="info2" label-width="120px">
                                    <el-select v-model="sqlChartArgReq.chartItem" placeholder="请选择图表类型"
                                        :disabled="loading" @change="updateTitle">
                                        <el-option v-for="item in chartItemOptions" :key="item.value"
                                            :label="item.label" :value="item.value">
                                        </el-option>
                                    </el-select>
                                </el-form-item>

                                <el-form-item label="自定义图表标题:" prop="itemName" class="info2" label-width="120px">
                                    <el-input v-model="sqlChartArgReq.titleName" clearable :disabled="loading"
                                        :placeholder="`请自定义图表显示的标题`"></el-input>
                                </el-form-item>

                                <el-form-item :label="`维度:`" prop="dimensions" class="info2" label-width="120px">
                                    <el-select v-model="sqlChartArgReq.dimensions" multiple placeholder="请选择该图表按钮应用的维度">
                                        <el-option v-for="item in dimensions" :key="item.value" :label="item.label"
                                            :value="item.value" />
                                    </el-select>
                                </el-form-item>
                            </el-tab-pane>
                        </el-tabs>
                    </pane>

                    <pane size="40">
                        <div class="visualization-panel-content-item-right-header">图表示例</div>
                        <div class="visualization-panel-content-item-right-content">
                            <div v-if="sqlChartArgReq.type === ''">暂无相关预览</div>
                            <component ref="echarts" v-else
                                :is="chartComponents[echartWidgetTypes.getLabelByValue(sqlChartArgReq.type)]"
                                width="460px" :config="sqlChartArgReq.css" />
                        </div>
                    </pane>
                </splitpanes>
            </el-form>
            <!-- 底部按钮 -->
            <span class="dialog-footer">
                <el-button @click="cancel" :disabled="loading">取消</el-button>
                <el-button type="primary" @click="handleSubmit" :disabled="loading">确定</el-button>
            </span>
        </div>
    </div>
</template>

<script setup>
import sysEnum from '@/enums/sysEnum';
import OPTIONS from '@/components/Echarts/options';
import JsonEditor from '@/components/JsonEditor';
import SqlEditor from '@/components/SqlEditor'
import ChartsCarousel from './ChartsCarousel';
import chartComponents from '@/components/Echarts/index.js'; // 导入图表组件映射
import { deepClone } from '@/utils/index'
import 'splitpanes/dist/splitpanes.css';
import { ECHART_CONFIG, CONFIG_OBJECT,dimensions } from '../data'
import { getChartItemList } from '@/api/achievement/visualization';

const { echartWidgetTypes, searchTypes, echartsConfigTypes } = sysEnum;

const emits = defineEmits(['submit', 'cancel']);

const defaultReq = reactive({
    type: DEFAULT_ECHART_TYPE,
    searchType: 0,
    info: '说明文字',
    config: {},
    css: '',
    executeSql: '',
    resource: '',
    chartType: '',
    chartItem: '',
    titleName: '',
    algorithmUrl: '',
    dimensions:[]
});

const currentTab = reactive(
    { review: '1' },
)
const editorLoading = ref(false);

// 图表配置
const chartItemOptions = reactive([]);

// Props 和其他实例上下文
const props = defineProps({
    loading: {
        type: Boolean,
    },
    resource: {
        type: String,
        required: true,
        default: 'ach_paper_origin'
    },
    sqlChartArgReq: {
        type: Object,
    },
    operationName: {
        type: String,
        required: true, // 必须传入 "新建" 或 "编辑"
    },
    chartArgs: Array
});
const { proxy } = getCurrentInstance(); // 用于替换this中的调用

const sqlChartArgReq = reactive({}); // 定义动态数据对象

const DEFAULT_ECHART_TYPE = 0

const setAnalysisConfig = (type) => {
    const echartConfig = ECHART_CONFIG.find(item => item.type === type);
    if (!echartConfig) return {};
    const { key: configKey } = echartConfig;
    const { basic: config, executeSql } = CONFIG_OBJECT[configKey];
    const css = OPTIONS[echartWidgetTypes.getLabelByValue(type)];
    return { css, config: deepClone(config), executeSql };
};


// 监听 props 参数变化
watch(
    () => [props.sqlChartArgReq, props.operationName], // 监听需要变化的 props
    ([newSqlChartArgReq, newOperationName]) => {
        console.log('props变化:', newSqlChartArgReq, newOperationName);

        if (newOperationName === '新建') {
            // 新建时初始化为默认值
            Object.assign(sqlChartArgReq, defaultReq);
            // 根据 type 配置初始化分析配置
            const config = setAnalysisConfig(sqlChartArgReq.type);
            Object.assign(sqlChartArgReq, config);
            sqlChartArgReq.resource = props.resource
        } else if (newOperationName === '编辑') {
            // 编辑时使用传递过来的 sqlChartArgReq
            Object.assign(sqlChartArgReq, newSqlChartArgReq);
        }
        console.log('sqlChartArgReq:', sqlChartArgReq);
    },
    { immediate: true } // 设置 immediate 为 true，确保在组件挂载时立即执行一次
);

onBeforeMount(() => {
    console.log(props.sqlChartArgReq)
    // 根据 operationName 的值初始化 sqlChartArgReq
    if (props.operationName === '新建') {
        Object.assign(sqlChartArgReq, defaultReq);
        const config = setAnalysisConfig(sqlChartArgReq.type);
        Object.assign(sqlChartArgReq, config);
        // 新建时初始化默认配置
    } else if (props.operationName === '编辑') {
        // 编辑时使用传入的 sqlChartArgReq
        Object.assign(sqlChartArgReq, props.sqlChartArgReq);
    }
    console.log(sqlChartArgReq)
});

onMounted(() => {
    sqlChartArgReq.resource = props.resource
})

const updateChartItems = async () => {
    if (!sqlChartArgReq.chartType) {
        Object.assign(chartItemOptions, []);
        return;
    }
    const chartTypeId = props.chartArgs.find((item) => item.value === props.chartArgReq.chartType);
    console.log(chartTypeId.id)
    const res = await getChartItemList(chartTypeId.id)
    console.log(res)
    Object.assign(chartItemOptions, res.data);
};

const updateTitle = (value) => {
    const selectedOption = chartItemOptions.find((item) => item.value === value);
    if (selectedOption) {
        sqlChartArgReq.titleName = selectedOption.label;
    }
};

const axisLabel = computed(() => {
    return (str) => {
        const nStr = str.replace('Axis', '');
        return nStr + '轴';
    };
});

const handleChangeChartType = (type) => {
    sqlChartArgReq.type = type;
    const config = setAnalysisConfig(type);
    Object.assign(sqlChartArgReq, config);
};


// // 添加面板项
// const addPanelItem = () => {
//     const { id: menuId } = props.current;
//     const type = DEFAULT_ECHART_TYPE;
//     const config = setAnalysisConfig(type);
//     req.value.push({
//         id: undefined,
//         menuId,
//         type,
//         searchType: 0,
//         info: '说明文字',
//         algorithmUrl: '',
//         ...config,
//     });
// };

// 执行 SQL
const runSql = (executeSql) => {
    if (!executeSql) return false;
    // 执行 SQL 逻辑...
    return true;
};

// 校验数据
const validate = () => {
    const errors = [false, false, false];  //分别为：SQL语句校验；表单校验；JSON校验
    const { css, config, searchType, info, executeSql, type } = sqlChartArgReq;
    const echartConfig = ECHART_CONFIG.find((item) => item.type === type);
    const { key: configKey } = echartConfig;

    if (searchType === 0 && !runSql(executeSql)) errors[0] = true;

    // 校验表单项
    const chartForm = proxy.$refs.chartForm;
    if (chartForm) {
        chartForm.validate((valid) => {
            if (!valid) errors[1] = true;
        });
    }

    // 校验 JSON 格式
    const editor = proxy.$refs.editor;
    if (editor && !editor.hasJsonFlag) errors[2] = true;

    return {
        ...sqlChartArgReq,
        css: JSON.stringify(css),
        config: { [configKey]: config },
    };


    if (errors.some(Boolean)) {
        const [sqlError, configError, cssError] = errors;
        let errorMsg = '';
        if (sqlError) errorMsg += 'Sql语句 ';
        if (configError) errorMsg += '图表信息 ';
        if (cssError) errorMsg += '配置项 ';
        ElNotification.warning({
            title: '提示',
            message: `请正确填写 ${errorMsg}`,
        });
        return false;
    }
    return tempReq;
};

const handleSubmit = () => {
    const validData = validate();
    if (validData) {
        const notify = {
            title: '提示',
            duration: 3000,
            type: 'success',
            message: `${props.operationName}SQL图表配置成功`,
        }
        emits('submit', sqlChartArgReq, notify);
    } else {
        notify.type = 'warning';
        notify.message = '请完整填写';
        ElNotification(notify);
    }
}

// 重置配置
const handleClickResetBtn = (type, resetKey) => {
    // const { type } = req.value[index];
    const config = setAnalysisConfig(type);
    sqlChartArgReq[resetKey] = config[resetKey]

    // req.value[index][resetKey] = config[resetKey];
    editorLoading.value = true;
    setTimeout(() => {
        editorLoading.value = false;
    }, 5);
};

const cancel = () => {
    emits('cancel')
}
</script>


<style scoped lang="scss">
@import '@/assets/styles/header.scss';

.visualization {
    &-panel {
        &-header {
            padding: 7px 10px;
            background: #fff;
            justify-content: space-between;
            margin-bottom: 0;
        }

        &-content {

            // height: calc(var(--content-m-h) - 110px);
            // overflow: auto;
            &-item {
                height: calc(var(--content-m-h) - 58px);
                background: #fff;
                margin-bottom: 15px;
                padding: 10px;
                position: relative;
                padding-top: 40px;

                .close-btn {
                    position: absolute;
                    top: 5px;
                    right: 5px;
                }

                .tab {
                    padding-right: 20px;

                    :deep(.ivu-tabs-tab-disabled) {
                        border: none;
                        background: #fff;
                        font-weight: 600;
                        color: var(--blue);
                    }

                    &-item {
                        &-collapse {
                            margin: 0 20px;
                        }
                    }
                }

                &-right {
                    height: 100%;
                    // background: #000;
                    padding: 0 10px 0 20px;

                    &-header {}

                    &-content {
                        display: flex;
                        justify-content: space-between;
                        align-items: center;
                        height: 100%;

                        div {
                            margin: auto;
                        }
                    }

                    .tab {
                        :deep(.ivu-tabs-bar) {
                            margin-bottom: 10px;
                        }

                        .ivu-tabs-tabpane {
                            height: calc(var(--content-m-h) - 220px);
                            overflow-y: auto;
                        }
                    }
                }
            }
        }
    }

    &-split {

        :deep(.ivu-split-trigger-con),
        :deep(.ivu-split-pane) {
            transition: initial !important;
        }
    }
}

/* 确保标签右对齐 */
.info__label {
    text-align: right;
}

.info2__label {
    text-align: right;
}

/* 将编辑器容器设置为相对定位 */
.editor-container {
    position: relative;
    border-radius: 4px;
    padding: 10px;
    background-color: #ffffff;
    width: 100%;
    box-sizing: border-box;
}

/* 将按钮定位到右下角 */
.reset-button {
    position: absolute;
    bottom: -20px;
    right: 15px;
    /* 距离容器右侧 10px */
}

.dialog-footer {
    margin-top: auto;
    /* 将按钮推到底部 */
    display: flex;
    justify-content: flex-end;
    /* 水平右对齐 */
    padding: 10px;
    /* 一些内边距 */
}
</style>