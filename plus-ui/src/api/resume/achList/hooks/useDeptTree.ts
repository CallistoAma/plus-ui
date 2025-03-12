import { DeptVO } from '@/api/system/dept/types';
import { deptTreeSelect } from '@/api/system/user';
export default function () {
  const deptTreeRef = ref<ElTreeInstance>();
  const deptName = ref('');
  const deptOptions = ref<DeptVO[]>([]);
  /** 通过条件过滤节点  */
  const filterNode = (value: string, data: any) => {
    if (!value) return true;
    return data.label.indexOf(value) !== -1;
  };
  /** 根据名称筛选部门树 */
  watchEffect(
    () => {
      deptTreeRef.value?.filter(deptName.value);
    },
    {
      flush: 'post' // watchEffect会在DOM挂载或者更新之前就会触发，此属性控制在DOM元素更新后运行
    }
  );

  /** 查询部门下拉树结构 */
  const getTreeSelect = async () => {
    const res = await deptTreeSelect();
    deptOptions.value = res.data;
  };

  const resetChecked = () => {
    deptTreeRef.value!.setCheckedKeys([], false);
  };

  onMounted(() => {
    getTreeSelect(); // 初始化部门数据
  });
  return { deptTreeRef, filterNode, deptName, deptOptions, resetChecked, getTreeSelect };
}
