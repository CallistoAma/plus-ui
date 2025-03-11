<template>
  <div class="container">
    <p v-if="data">{{ data.title }}</p>
    <div class="table-item" :style="{ width }">
      <el-table :data="table.data" :border="true" :style="{ width: width }" class="table-items">
        <el-table-column v-for="column in table.columns" :key="column.key" :prop="column.key" :label="column.title"
          align="center" :width="column.width" :fixed="column.fixed === 'left' ? 'left' : false" />
      </el-table>
    </div>
  </div>
</template>

<script setup>
import { reactive, onMounted, defineProps } from 'vue';

// Define props
const props = defineProps({
  width: {
    type: String,
    default: '100%',
  },
  height: {
    type: String,
    default: '500px',
  },
  config: {
    type: Object,
    required: false,
    default: () => ({
      columns: {
        key: 'year',
      },
    }),
  },
  data: {
    type: Object,
    required: false,
    default: () => ({
      title: '表格',
      columns: [
        { title: '年份', key: 'name' },
        { title: '2010', key: '2010' },
        { title: '2011', key: '2011' },
        { title: '2012', key: '2012' },
        { title: '2013', key: '2013' },
        { title: '2014', key: '2014' },
        { title: '2015', key: '2015' },
      ],
      data: [
        {
          2010: 1457.86,
          2011: 1447.86,
          2012: 1447.86,
          2013: 1557.86,
          2014: 1557.86,
          2015: 15547.86,
          name: '发表数量',
        },
        {
          2010: 1457.86,
          2011: 1447.86,
          2012: 1447.86,
          2013: 1557.86,
          2014: 1557.86,
          2015: 15547.86,
          name: '发文量',
        },
      ],
    }),
  },
});

// Base configuration for columns
const baseConfig = ref({
  align: 'center',
  width: 100,
})

// Reactive table data
const table = reactive({
  columns: [],
  data: [],
});

// Data cleaning method
function dataClean() {
  const columns = props.data.columns.map((item, index) => ({
    ...item,
    key: String(item.key),
    title: String(item.title),
    ...baseConfig,
    fixed: index === 0 ? 'left' : '',
  }));
  table.columns = columns;
  table.data = props.data.data;
}

// Call data cleaning method on component mount
onMounted(() => {
  dataClean();
});
</script>

<style scoped>
.container p {
  text-align: center;
  font-size: 20px;
  padding-bottom: 10px;
}

.table-item {
  overflow-x: auto;
  display: flex;
  justify-content: center;
  padding-bottom: 20px;
}

.table-items {
  max-width: 900px;
  margin: 0 auto;
}
</style>
