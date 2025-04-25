import { RouterJumpVo, RouterJumpVo2,RouterJumpVo3 } from '@/api/workflow/workflowCommon/types';

export default {
  routerJump(routerJumpVo: RouterJumpVo, proxy) {
    proxy.$tab.closePage(proxy.$route);
    proxy.$router.push({
      path: '/workflow/leaveEdit/index',
      query: {
        id: routerJumpVo.businessId,
        type: routerJumpVo.type,
        taskId: routerJumpVo.taskId
      }
    });
  },
  routerJump2(routerJumpVo: RouterJumpVo2, proxy) {
    proxy.$tab.closePage(proxy.$route);
    proxy.$router.push({
      path: '/system/appointment/applyInfoDisplay/appointmentRequest/index',
      query: {
        id: routerJumpVo.businessId,
        type: routerJumpVo.type,
        taskId: routerJumpVo.taskId,
        appointmentId: routerJumpVo.appointmentId
      }
    });
  },
  //教工卡申请流程跳转--查看
  routerJump3(routerJumpVo: RouterJumpVo3, proxy) {
    proxy.$tab.closePage(proxy.$route);
    proxy.$router.push({
      path: '/staff/review/index',
      query: {
        id: routerJumpVo.businessId,
        type: routerJumpVo.type,
        taskId: routerJumpVo.taskId
      }
    });
  },
  //教工卡申请流程跳转--编辑
  routerJump4(routerJumpVo: RouterJumpVo3, proxy) {
    proxy.$tab.closePage(proxy.$route);
    proxy.$router.push({
      path: '/staff/staffProfile',
      query: {
        id: routerJumpVo.businessId,
        type: routerJumpVo.type,
        taskId: routerJumpVo.taskId
      }
    });
  }
};
