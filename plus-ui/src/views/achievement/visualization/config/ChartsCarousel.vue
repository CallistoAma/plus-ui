<template>
  <div class="charts-carousel">
    <div
      :class="['charts-carousel-item', { active: item.type === current }]"
      v-for="(item, index) in chartList"
      @click="$emit('on-change', item.type)"
      :title="echartLabelTypes.getLabelByValue(item.type)"
      :key="index + item.url"
    >
      <div class="img" :style="{ 'background-image': `url(${item.url})` }" />
      <div class="mask">
        <div class="mask-text">
          {{ echartLabelTypes.getLabelByValue(item.type) }}
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import sysEnum from '@/enums/sysEnum';

// 使用 sysEnum 中的 echartLabelTypes
const echartLabelTypes = sysEnum.echartLabelTypes;

// 定义图表数据列表
const chartList = [
  { type: 0, url: 'https://s1.ax1x.com/2023/04/05/pp5qYIP.png' },
  { type: 1, url: 'https://s1.ax1x.com/2023/04/05/pp5qNPf.png' },
  { type: 2, url: 'https://s1.ax1x.com/2023/04/05/pp5qGVI.png' },
  // { type: 3, url: 'https://s1.ax1x.com/2023/04/05/pp5qUG8.png' },
  // { type: 4, url: 'https://cdn.jsdelivr.net/gh/apache/echarts-website@asf-site/examples/data/thumb/scatter-punchCard.webp?_v_=1627897138964' },
  // { type: 5, url: 'https://cdn.jsdelivr.net/gh/apache/echarts-website@asf-site/examples/data/thumb/sankey-simple.webp?_v_=1627897138964' },
  // { type: 6, url: 'https://cdn.jsdelivr.net/gh/apache/echarts-website@asf-site/examples/data/thumb/radar.webp?_v_=1627897138964' },
  { type: 7, url: 'https://z3.ax1x.com/2021/08/16/fRoMmq.png' },
  // { type: 8, url: 'https://ucc.alicdn.com/kr2khmdyqx2ka_20240617_7e55395bfc7748999d618c3384ccbe13.png' },
  // { type: 9, url: 'https://s1.ax1x.com/2023/04/05/pp5qJat.png' },
];

// 获取传入的 `current` prop
const props = defineProps({
  current: Number
});

</script>

<style scoped lang="scss">
.charts {
  &-carousel {
    display: flex;
    height: 120px;
    width: 600px;
    overflow: auto;
    padding: 5px;
    &-item {
      position: relative;
      flex-shrink: 0;
      width: 120px;
      margin-right: 10px;
      background: #fff;
      border: 1px solid #f2f2f2;
      cursor: pointer;
      .img {
        width: 100%;
        height: 100%;
        overflow: hidden;
        background-repeat: no-repeat;
        background-size: cover;
      }
      &.active,
      &:hover {
        .mask {
          opacity: 1;
        }
      }
      .mask {
        transition: 0.6s;
        opacity: 0;
        position: absolute;
        top: 0;
        left: 0;
        right: 0;
        bottom: 0;
        background-color: rgba(24, 144, 255, 0.25);
        border: 2px solid #1890ff;
        &-text {
          position: absolute;
          top: 50%;
          left: 50%;
          transform: translate(-50%, -50%);
          font-size: 16px;
          font-weight: 600;
          color: var(--font-b);
        }
      }
    }
  }
}
</style>
