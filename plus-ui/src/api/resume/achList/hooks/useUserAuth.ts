import { getUserInfoStatus } from '@/api/resume/apply/index';
import { checkPermi } from '@/utils/permission';
export default function () {
  const userInfoAuthStatusMap = reactive({});
  const initUserInfoAuthStatusMap = async (userId) => {
    // let checkPermiFunc = checkPermi(['user:info:auth']);
    const res = await getUserInfoStatus(userId);
    if (res.data) {
      const keys = Object.keys(res.data);
      keys.forEach((item) => {
        res.data[item].disable = res.data[item].status == '1' || res.data[item].status == '2';
      });

      const itemIds = Object.keys(res.data);
      itemIds.forEach((key) => {
        if (!userInfoAuthStatusMap[key]) {
          userInfoAuthStatusMap[key] = reactive({}); // 动态属性定义为响应式变量
        }
      });

      for (const key in res.data) {
        Object.assign(userInfoAuthStatusMap[key], res.data[key]);
      }
    }

    console.log('userInfoAuthStatusMap->', userInfoAuthStatusMap);
  };
  return { initUserInfoAuthStatusMap, userInfoAuthStatusMap };
}
