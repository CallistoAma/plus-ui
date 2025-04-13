<script setup>
import { ref, computed, watch } from 'vue';
import { pcaTextArr } from 'element-china-area-data';

const props = defineProps({
  modelValue: {
    type: [String, Array],
    default: () => []
  },
  separator: {
    type: String,
    default: '/'
  },
  label: {
    type: String,
    default: ''
  },
  size: {
    type: String,
    default: 'default',
    validator: (value) => ['large', 'default', 'small'].includes(value)
  },
  placeholder: {
    type: String,
    default: '请选择省市区'
  },
  disabled: {
    type: Boolean,
    default: false
  },
  required: {
    type: Boolean,
    default: false
  }
});

const emit = defineEmits(['update:modelValue', 'change']);

// 核心转换逻辑
const selectedOptions = computed({
  get: () => {
    if (typeof props.modelValue === 'string') {
      return props.modelValue ? props.modelValue.split(props.separator) : [];
    }
    return props.modelValue || [];
  },
  set: (newVal) => {
    const outputValue = Array.isArray(newVal) ? newVal.join(props.separator) : newVal;
    emit('update:modelValue', outputValue);
    emit('change', outputValue);
  }
});

// 防御性监听
watch(
  () => props.modelValue,
  (newVal) => {
    const currentArray = typeof newVal === 'string' ? newVal.split(props.separator) : newVal;
    if (JSON.stringify(selectedOptions.value) !== JSON.stringify(currentArray)) {
      selectedOptions.value = newVal;
    }
  },
  { deep: true }
);
</script>

<template>
  <div class="region-picker">
    <label v-if="label" class="label">
      {{ label }}
      <span v-if="required" class="required-asterisk">*</span>
    </label>

    <el-cascader
      v-model="selectedOptions"
      :options="pcaTextArr"
      :size="size"
      :placeholder="placeholder"
      :disabled="disabled"
      clearable
      filterable
      class="region-picker-input"
      v-bind="$attrs"
    />
  </div>
</template>

<style scoped>
/* 保持原有CSS不变 */
.region-picker {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.label {
  font-size: 14px;
  font-weight: bold;
  color: #606266;
}

.required-asterisk {
  color: #f56c6c;
  margin-left: 4px;
}

.region-picker-input {
  width: 100%;
}
</style>
