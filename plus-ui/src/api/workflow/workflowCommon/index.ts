import { RouterJumpVo, RouterJumpVo2 } from '@/api/workflow/workflowCommon/types';

export default {
  routerJump(routerJumpVo: RouterJumpVo, proxy) {
    proxy.$tab.closePage(proxy.$route);
    proxy.$router.push({
      path: '/workflow/appointmentFlowEdit/index',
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
  }
};
