<template>
    <div>
        <el-form ref="formRef" :model="chartArgReq" label-width="130px" size="large" :rules="rules">
            <el-form-item label="资源表名：">
                <el-input v-model="chartArgReq.resource" disabled></el-input>
            </el-form-item>
            <el-form-item :label="`图表分类:`" prop="chartType">
                <el-select v-model="chartArgReq.chartType" placeholder="请选择图表分类" :disabled="loading"
                    @change="updateChartItems">
                    <el-option v-for="item in chartArgs" :key="item.value" :label="item.label" :value="item.value">
                    </el-option>
                </el-select>
            </el-form-item>

            <el-form-item :label="`图表类型:`" prop="chartItem">
                <el-select v-model="chartArgReq.chartItem" placeholder="请选择图表类型" :disabled="loading"
                    @change="updateTitle">
                    <el-option v-for="item in chartItemOptions" :key="item.value" :label="item.label"
                        :value="item.value">
                    </el-option>
                </el-select>
            </el-form-item>

            <el-form-item :label="`自定义图表标题:`" prop="itemName">
                <el-input v-model="chartArgReq.titleName" clearable :disabled="loading"
                    :placeholder="`请自定义图表显示的标题`"></el-input>
            </el-form-item>

            <div>
                <div style="margin-bottom: 5px;display: flex;">
                    <label class="el-form-item__label" style="width: 130px">字段：</label>
                    <el-button icon="el-icon-plus" type="success" size="small" circle style="margin-top: 5px"
                        @click="handleAddFields"></el-button>
                    <el-alert title="最多只能有5个字段" type="warning" show-icon v-if="beyondFields === 1" :closable="false">
                    </el-alert>
                </div>
                <div :style="{
                    background:
                        chartArgReq.fields && chartArgReq.fields.length
                            ? '#f5f5f5'
                            : '#fff',
                    padding: '10px 5px',
                    'margin-bottom': '10px',
                    'margin-left': '130px',
                }">
                    <el-row :gutter="8" v-for="(field, index) in chartArgReq.fields" :key="'field' + index">
                        <el-col :span="23">
                            <el-form-item size="small" :label="'field' + (index + 1)"
                                :prop="'fields.' + index + '.name'" :rules="{
                                    required: true,
                                    message: '请选择字段',
                                    trigger: 'blur',
                                }" label-width="55px">
                                <el-select v-model="field.name" :placeholder="getPlaceholder(index)"
                                    :disabled="loading">
                                    <el-option v-for="item in currentFields" :key="item.name" :label="item.label"
                                        :value="item.name">
                                    </el-option>
                                </el-select>
                            </el-form-item>
                        </el-col>
                        <el-col :span="1">
                            <el-button type="danger" circle @click="handleDelField(index)" size="small"><el-icon>
                                    <CloseBold />
                                </el-icon></el-button>
                        </el-col>
                    </el-row>
                </div>
            </div>

            <el-form-item :label="`自定义字段名称:`" prop="itemName">
                <el-input v-model="chartArgReq.itemName" clearable :disabled="loading"
                    :placeholder="`请自定义字段显示的名称`"></el-input>
            </el-form-item>

            <el-form-item :label="`是否需要分割:`" prop="splitBool">
                <el-radio-group v-model="chartArgReq.splitBool">
                    <el-radio value="1">是</el-radio>
                    <el-radio value="0">否</el-radio>
                </el-radio-group>
            </el-form-item>

            <el-form-item :label="`分隔符：`" prop="splitSymbol" v-if="chartArgReq.splitBool === '1'">
                <el-select v-model="chartArgReq.splitSymbol" placeholder="请选择使用的分隔符" :disabled="loading">
                    <el-option v-for="item in splitOptions" :key="item.value" :label="item.label" :value="item.value">
                    </el-option>
                </el-select>
            </el-form-item>

            <el-form-item :label="`数据量：`" prop="limitNumber">
                <el-input-number v-model="chartArgReq.limitNumber" :min="10" :max="100" :step="10"></el-input-number>
            </el-form-item>
            <el-form-item :label="`维度：`" prop="dimensions">
                <el-select v-model="chartArgReq.dimensions" multiple placeholder="请选择该图表按钮应用的维度" >
                    <el-option v-for="item in dimensions" :key="item.value" :label="item.label" :value="item.value" />
                </el-select>
            </el-form-item>
        </el-form>
        <!-- 底部按钮 -->
        <span class="dialog-footer">
            <el-button @click="cancel" :disabled="loading">取消</el-button>
            <el-button type="primary" @click="handleSubmit" :disabled="loading">确定</el-button>
        </span>
    </div>

</template>

<script setup>
import { reactive, defineProps, defineEmits } from 'vue';
import { getTableColumns, getChartItemList } from '@/api/achievement/visualization';
import { splits,dimensions} from '../data';

const props = defineProps({
    resource: String,
    loading: Boolean,
    operationName: String,
    chartArgReq: Object,
    chartArgs: Array
});
const emits = defineEmits(['submit', 'cancel']);

const rules = reactive({
    chartType: [{ required: true, message: '请选择图表分类' }],
    chartItem: [{ required: true, message: '请选择图表类型' }],
});


// 图表配置
const chartItemOptions = reactive([]);
// 分隔符的option
const splitOptions = reactive(splits);
// 当前模块可以选择的字段
const currentFields = ref([]);
const beyondFields = ref(0);
const formRef = ref(null);

// 替代 Vue 2 中的 mounted 生命周期钩子
onMounted(() => {
    init();
});

// 初始化数据加载
const init = async () => {
    try {
        const res = await getTableColumns(props.resource)
        console.log(res)
        const fields = res.data.map(item => ({
            name: item,
            label: item
        }));
        currentFields.value = fields
        // getChartArgsList();
    } catch (error) {
        console.error('Failed to load fields:', error);
    }
};

const updateChartItems = async () => {
    if (!props.chartArgReq.chartType) {
        Object.assign(chartItemOptions, []);
        return;
    }
    const chartTypeId = props.chartArgs.find((item) => item.value === props.chartArgReq.chartType);
    // console.log(chartTypeId.id)
    const res = await getChartItemList(chartTypeId.id)
    // console.log(res)
    Object.assign(chartItemOptions, res.data);
};


const updateTitle = (value) => {
    const selectedOption = chartItemOptions.find((item) => item.value === value);
    if (selectedOption) {
        props.chartArgReq.titleName = selectedOption.label;
    }
};

const getPlaceholder = (index) => {
    if (index === 0) {
        return 'field1一般为所需要显示在图表中的字段';
    } else if (index === 1) {
        return 'field2一般为年份字段';
    } else {
        return '请选择字段';
    }
};

//对于新建/删除字段的操作
const handleAddFields = () => {
    if (props.chartArgReq.fields.length <= 4) {
        props.chartArgReq.fields.push({ name: '' });
    } else {
        beyondFields.value = 1;
    }
};

const handleDelField = (index) => {
    props.chartArgReq.fields.splice(index, 1);
    beyondFields.value = 0;
};

const handleSubmit = () => {
    formRef.value.validate(async (valid) => {
        const notify = {
            title: '提示',
            duration: 3000,
            type: 'success',
            message: `${props.operationName}图表配置成功`,
        }
        if (valid) {
            console.log(props.operationNamechartArgReq)
            emits('submit', props.chartArgReq, notify);
        } else {
            notify.type = 'warning';
            notify.message = '请完整填写';
            ElNotification(notify);
        }
    });
}

const cancel = () => {
    emits('cancel')
}
</script>

<style scoped>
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