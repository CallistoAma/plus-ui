<template>
  <div class="p-2">
    <el-card shadow="never">
      <div class="tab-box">
        <el-badge v-for="item in academicTitle" :key="item.code" :value="item.count" class="item">
          <el-button
            size="small"
            :type="academicTitleActive == item.code ? 'primary' : 'default'"
            @click.stop="handleAcademicTitleClick(item.code)"
            >{{ item.title }}</el-button
          >
        </el-badge>
      </div>
      <br />
      <template v-for="(item, index) in currentAchCount" :key="index">
        <el-row>
          <el-col :span="2"
            ><span>{{ item.name }}</span></el-col
          >
          <el-col :span="22"><el-progress :percentage="item.percent" :stroke-width="20"></el-progress></el-col> </el-row
        ><br />
      </template>
    </el-card>
  </div>
</template>

<script setup name="AchTitleGap" lang="ts">
// 定义一个接口，限制每个AcademicTitleVo对象的格式
interface AcademicTitleVo {
  code: string;
  title: string;
  count: number;
}
// 定义一个AcademicTitleVo数组类型
type AcademicTitleVos = Array<AcademicTitleVo>;
// 当前选中职称的code
const academicTitleActive = ref('sd');

// 与职称的差距（职称选择栏）
const academicTitle = reactive(<AcademicTitleVos>[
  { code: 'sd', title: '助教', count: 0 },
  { code: 'bd', title: '助理教授', count: 0 },
  { code: 'fjs', title: '副教授', count: 0 },
  { code: 'js', title: '教授', count: 0 }
]);

// 当前成果差距（选中职称对应的成果列表）
const currentAchCount = reactive([
  { code: 'stanadard', name: '标准数据', percent: 0, diff: 0 },
  { code: 'paper', name: '论文数据', percent: 0, diff: 0 },
  { code: 'patent', name: '专利数据', percent: 0, diff: 0 },
  { code: 'award', name: '获奖数据', percent: 0, diff: 0 },
  { code: 'guideline', name: '指南数据', percent: 0, diff: 0 }
]);

// 当前用户成果数量
const currentActCountMap = {
  'stanadard': 1,
  'paper': 2,
  'patent': 1,
  'award': 1,
  'guideline': 3
};

// 系统要求的各种职称的成果数
const requireAchCount = {
  'sd': {
    'stanadard': 5,
    'paper': 5,
    'patent': 5,
    'award': 5,
    'guideline': 5
  },
  'bd': {
    'stanadard': 10,
    'paper': 10,
    'patent': 10,
    'award': 10,
    'guideline': 10
  },
  'fjs': {
    'stanadard': 15,
    'paper': 15,
    'patent': 15,
    'award': 15,
    'guideline': 15
  },
  'js': {
    'stanadard': 20,
    'paper': 20,
    'patent': 20,
    'award': 20,
    'guideline': 20
  }
};

const initAcademicTitleTotal = ref(0);
const initAcademicTitleCount = () => {
  // 当前用户总的成果数
  let currentActCountMapKeys = Object.keys(currentActCountMap);
  currentActCountMapKeys.forEach((key) => {
    initAcademicTitleTotal.value += currentActCountMap[key];
  });

  let currentKeys = [];
  let total = 0;
  // 设置每个职称的差值（计算职称选项右上角的统计数--差值）
  academicTitle.forEach((po) => {
    currentKeys = Object.keys(requireAchCount[po.code]);
    total = 0;
    currentKeys.forEach((k) => {
      total += requireAchCount[po.code][k];
    });
    // 当前用户的成果总数大于选中职称要求的成果数，说明没有差距则显示0
    po.count = initAcademicTitleTotal.value > total ? 0 : total - initAcademicTitleTotal.value;
  });

  getAchDataByAcademicCode(academicTitleActive.value);
};

// 选中职称切换底下的成果列表数据
const getAchDataByAcademicCode = (code) => {
  academicTitleActive.value = code;
  let currentPo = academicTitle.find((po) => po.code == code);
  // 当前要求成果数据
  let currentRequireAchCountMap = requireAchCount[currentPo.code];

  // 显示当前职称各成果的差值
  currentAchCount.forEach((po) => {
    po.diff =
      currentActCountMap[po.code] > currentRequireAchCountMap[po.code] ? 100 : currentRequireAchCountMap[po.code] - currentActCountMap[po.code];
    po.percent =
      currentActCountMap[po.code] > currentRequireAchCountMap[po.code]
        ? 100
        : Math.round(100 * (currentActCountMap[po.code] / currentRequireAchCountMap[po.code]));
  });
  console.log('currentAchCount->', currentAchCount);
};

const handleAcademicTitleClick = (code) => {
  getAchDataByAcademicCode(code);
};

onMounted(() => {
  initAcademicTitleCount();
});
</script>
<style scoped>
.tab-box {
  margin-bottom: 20px;
}
.item {
  margin-top: 10px;
  margin-right: 40px;
}
</style>
