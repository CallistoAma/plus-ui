import { RouterJumpVo, RouterJumpVo2 } from '@/api/workflow/workflowCommon/types';

export default {
  routerJump(routerJumpVo: RouterJumpVo, proxy) {
    proxy.$tab.closePage(proxy.$route);
    proxy.$router.push({
      path: '/workflow/appointmentFlow/appointmentFlowEdit',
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
  //教工卡申请流程跳转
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
  }
};
