import { listByIds } from '@/api/system/oss';

export default function () {
  interface DialogOptionExp extends DialogOption {
    infoItemName: string;
    index: number | string;
  }
  const uploadDialog = reactive<DialogOptionExp>({
    visible: false,
    title: '上传证明材料',
    infoItemName: '',
    index: ''
  });
  const infoItemForm = reactive({});
  const uploadEvidenceRef = ref();
  // 打开文件上传框
  const handleOpenUpload = async (listName: string, list: [], index: number | string) => {
    // uploadEvidenceRef.value?.reset();
    // await nextTick();
    uploadDialog.visible = true;
    console.log('handleOpenUpload->', listName, index);
    uploadDialog.infoItemName = listName;
    uploadDialog.index = index;
    Object.assign(infoItemForm, list[index]);
    console.log('handleOpenUpload->', infoItemForm);
  };

  const resetDialog = () => {
    uploadDialog.infoItemName = '';
    uploadDialog.index = '';
    Object.assign(infoItemForm, {});
  };

  const filePreviewDialog = reactive<DialogOptionExp>({
    visible: false,
    title: '文件预览',
    infoItemName: '',
    index: ''
  });

  const iframeSrc = ref('');
  // 处理文件预览
  const handleFilePreview = async (ossId) => {
    const res = await listByIds(ossId);
    filePreviewDialog.visible = true;
    await nextTick();
    const fileUrl = import.meta.env.VITE_APP_FILE_ONLINE;
    const fileUrls = res.data.map((item) => item.url);
    // 解决浏览器的历史记录中保留iframe访问的地址的问题
    iframeSrc.value = 'about:blank';
    setTimeout(() => {
      iframeSrc.value = fileUrl + btoa(fileUrls.join('|'));
    }, 300);
  };
  return { uploadDialog, infoItemForm, handleOpenUpload, resetDialog, handleFilePreview, iframeSrc, filePreviewDialog };
}
