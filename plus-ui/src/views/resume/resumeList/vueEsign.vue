<template>
  <div class="p-2">
    <el-card shadow="hover" align="center">
      <div style="margin-bottom: 20px">
        <span>画笔粗细：</span>
        <el-select style="width: 100px" v-model="lineWidth" placeholder="请选择">
          <el-option :label="1" :value="1"></el-option>
          <el-option :label="3" :value="3"></el-option>
          <el-option :label="6" :value="6"></el-option>
        </el-select>

        <span style="margin-left: 15px">画笔颜色：</span>
        <input v-model="lineColor" type="color" />

        <span style="margin-left: 15px">画布背景：</span>
        <input v-model="bgColor" type="color" />

        <span style="margin-left: 15px">是否裁剪：</span>
        <input v-model="isCrop" type="checkbox" />
      </div>

<!--      <vue-esign-->
<!--        style="border: 1px solid #ddd"-->
<!--        ref="esign"-->
<!--        :width="canWidth"-->
<!--        :height="canHeight"-->
<!--        :isCrop="isCrop"-->
<!--        :lineWidth="lineWidth"-->
<!--        :lineColor="lineColor"-->
<!--        v-model:bgColor="bgColor"-->
<!--        :isClearBgColor="isClearBgColor"-->
<!--        @draw="handleDraw"-->
<!--      />-->

      <el-button @click="handleReset">清空</el-button>
      <el-button @click="handleGenerate">保存签名</el-button>
      <el-button v-if="props.basicInfo.signatureOssId" @click="handleClose">关闭</el-button>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
// import VueEsign from 'vue-esign';
import { globalHeaders } from '@/utils/request';
import { updateResume } from '@/api/resume/resumeList/index';
import { ResumeVO } from '@/api/resume/resumeList/types';
import { getLightColor } from '@/utils/theme';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
// 接收父组件传递
const props = defineProps({
  basicInfo: {
    type: Object as PropType<ResumeVO>,
    required: true
  },
  isView: {
    type: Boolean
  }
});
// 定义事件，用于向父组件传递数据
const emit = defineEmits(['updateBasicInfo', 'updateIsView']);
// 监听 localBasicInfo 的变化并向父组件同步更新
watch(
  () => props.isView,  // 用 getter 包裹确保 watch 正常工作
  (newVal) => {
    emit('updateIsView', newVal);  // 确保事件名一致
  }
);

// 画布相关设置
const canWidth = 800;
const canHeight = 300;

// 画笔设置
const lineWidth = ref(3);
const lineColor = ref('#000000');
const bgColor = ref('#ffffff');
const isCrop = ref(false);
const isClearBgColor = ref(true);

// 结果图像
const resultImg = ref('');
const history = ref<Array<string>>([]); // 存储绘制历史

// 引用元素
// const esign = ref<InstanceType<typeof VueEsign> | null>(null);

// 绘制事件处理
const handleDraw = (canvasData: string) => {
  history.value.push(canvasData); // 记录当前的画布状态
};

// 清空画布
const handleReset = () => {
  // if (esign.value) {
  //   esign.value.reset();
  //
  //   lineWidth.value = 3;
  //   lineColor.value = '#000000';
  //   bgColor.value = '#ffffff';
  //   isCrop.value = false;
  //   resultImg.value = '';
  //   history.value = []; // 清空历史
  // }
};

// 生成签名图片并上传
const handleGenerate = () => {
  // if (!esign.value) {
  //   proxy?.$modal.msgError('请先完成签名！');
  //   return;
  // }
  //
  // esign.value
  //   .generate()
  //   .then((res) => {
  //     // 将 Base64 转换为文件
  //     const file = base64ToFile(res, '电子签名.png');
  //
  //     // 调用上传文件的函数
  //     uploadFile(file);
  //   })
  //   .catch((err) => {
  //     console.log('生成签名失败', err);
  //     proxy?.$modal.msgError('请先完成签名！');
  //   });
};

// 将 Base64 字符串转换为文件
const base64ToFile = (base64String, filename) => {
  const [header, base64] = base64String.split(',');
  const mime = header.match(/:(.*?);/)[1]; // 获取 mime 类型
  const binary = atob(base64); // Base64 解码
  const len = binary.length;
  const u8arr = new Uint8Array(len);

  for (let i = 0; i < len; i++) {
    u8arr[i] = binary.charCodeAt(i);
  }

  return new File([u8arr], filename, { type: mime });
};

const baseUrl = import.meta.env.VITE_APP_BASE_API; // 从环境变量获取基本 URL
const uploadFileUrl = ref(`${baseUrl}/resource/oss/upload`); // 动态拼接上传文件地址
const headers = ref(globalHeaders());

// 上传文件到服务器
const uploadFile = (file) => {
  const formData = new FormData();
  formData.append('file', file);

  fetch(uploadFileUrl.value, {
    method: 'POST',
    body: formData,
    headers: {
      'Authorization': headers.value.Authorization,
      'clientid': headers.value.clientid,
      'Accept': 'application/json'
    }
  })
    .then((response) => {
      if (!response.ok) {
        throw new Error('网络响应错误');
      }
      return response.json(); // 直接将返回内容解析为 JSON
    })
    .then((res) => {
      // 检查原来的 signatureOssId 是否为空
      if (!props.basicInfo.signatureOssId) {
        // 如果为空，将上传后的 signatureOssId 直接传递给父组件
        emit('updateBasicInfo', { ...props.basicInfo, signatureOssId: res.data.ossId,Url:res.data.url});
      } else {
        // 否则更新 basicInfo 并调用 updateResume
        const updatedBasicInfo = { ...props.basicInfo, signatureOssId: res.data.ossId,Url:res.data.url }; // 复制 basicInfo 并更新 ossId
        emit('updateBasicInfo', updatedBasicInfo); // 通过 emit 传递更新后的数据

        // 上传成功后调用 updateResume
        updateResume(updatedBasicInfo).then((res) => {
          if (res.code === 200) {
            proxy?.$modal.msgSuccess('修改信息成功！');
            emit('updateIsView', true); // 通知父组件视图状态变化
          } else {
            proxy?.$modal.msgError('修改信息失败！请联系管理员解决！');
          }
        });
      }
    })
    .catch((error) => {
      console.error('上传失败:', error);
    });
};
//关闭签名框
const handleClose = () => {
  emit('updateIsView', true);
};
</script>
