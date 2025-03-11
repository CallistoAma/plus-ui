<template>
    <el-tabs type="card" class="demo-tabs" v-model="activeDimen" @tab-click="handleClick">
        <el-tab-pane label="个人可视化" v-if="checkPermi(['achievement:visualization:self'])" :name=0>
            <LeftPanel v-if="activeDimen === 0" :tab="activeDimen"/>
        </el-tab-pane>
        <el-tab-pane label="科室可视化" v-if="checkPermi(['achievement:visualization:dept'])" :name=1>
             <LeftPanel v-if="activeDimen === 1" :tab="activeDimen"/>
        </el-tab-pane>
        <el-tab-pane label="医院可视化" v-if="checkPermi(['achievement:visualization:hospital'])" :name=2>
            <LeftPanel v-if="activeDimen === 2" :tab="activeDimen"/>
        </el-tab-pane>
    </el-tabs>
</template>

<script setup lang="ts">
// @ts-ignore
import LeftPanel from './leftPanel.vue'
import { checkPermi } from "@/utils/permission"; // 权限判断函数
const activeDimen = ref(0)

const handleClick = (pane: any) => {
    //这样才能获取每个el-tab-pane的name属性
    activeDimen.value = Number(pane.props.name)
}
</script>

<style lang="scss">
.demo-tabs {
    margin: 5px;
}

.demo-tabs>.el-tabs__content {
    padding: 0 0.1rem;
    color: #6b778c;
    font-size: 32px;
    font-weight: 600;
    margin: 0rem;
}
</style>

