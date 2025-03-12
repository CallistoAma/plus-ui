import * as echarts from 'echarts';
import { ref, watch, onMounted, onBeforeUnmount } from 'vue';
import { debounce } from '@/utils'; // 假设这是您项目中的防抖工具

export function EchartsMixin({  theme = null }) {
  const chart = ref(null); // ECharts 实例
  const container = ref(null); // 图表挂载的 DOM 容器
  const __resizeHandler = debounce(() => {
    if (chart.value) {
      chart.value.resize();
    }
  }, 100);

  // 初始化图表
  const initChart = (data, { media, baseConfig, config }) => {
    if (!container.value) {
      console.error('ECharts container is not available.');
      return;
    }

    // 初始化 ECharts 实例
    chart.value = echarts.init(container.value, theme, {
      renderer: 'canvas',
    });

    // 处理图表基础配置
    const baseOption = baseOptionHandler({ baseConfig, config, data });

    // 设置图表选项
    chart.value.setOption({
      baseOption,
      media: media.map((item) => ({
        ...item,
        option: setMediaHandler(data, item),
      })),
    });

    // 自适应窗口大小
    window.addEventListener('resize', __resizeHandler);
  };

  // 销毁图表
  const destroyChart = () => {
    if (chart.value) {
      chart.value.dispose();
      chart.value = null;
    }
    window.removeEventListener('resize', __resizeHandler);
  };

  // 数据更新处理
  const updateChart = (data, { media, baseConfig, config }) => {
    if (chart.value) {
      const baseOption = baseOptionHandler({ baseConfig, config, data });
      chart.value.setOption({
        baseOption,
        media: media.map((item) => ({
          ...item,
          option: setMediaHandler(data, item),
        })),
      });
    }
  };

  // 基础配置处理
  const baseOptionHandler = ({ baseConfig, config, data }) => {
    const baseOption = { ...baseConfig };

    Object.keys(baseConfig).forEach((key) => {
      let flag = false;
      let temp = {};

      if (data[key] && data[key].length) {
        const arr = data[key].map((item) => {
          let obj = { ...baseConfig[key], ...item };
          if (config[key]) {
            obj = { ...obj, ...config[key] };
          }
          return obj;
        });
        baseOption[key] = arr;
        flag = true;
      }

      if (!flag) {
        temp = {
          ...(config[key] || {}),
          ...(data[key] || {}),
        };

        if (Object.keys(temp).length > 0) {
          baseOption[key] = {
            ...baseOption[key],
            ...temp,
          };
        }
      }
    });

    return baseOption;
  };

  // 媒体配置处理
  const setMediaHandler = (data, media) => {
    const base = {};
    Object.keys(media.option).forEach((key) => {
      if (data[key] && data[key].length) {
        base[key] = data[key].map(() => media.option[key]);
      } else {
        base[key] = media.option[key];
      }
    });
    return base;
  };

  onMounted(() => {
    // 组件挂载后
  });

  onBeforeUnmount(() => {
    destroyChart(); // 清理图表实例和监听器
  });

  return {
    container, // 容器绑定
    chart, // ECharts 实例
    initChart, // 初始化图表
    updateChart, // 更新图表
    destroyChart, // 销毁图表
  };
}
