import { createWebHistory, createRouter, RouteRecordRaw } from 'vue-router';
/* Layout */
import Layout from '@/layout/index.vue';

/**
 * Note: 路由配置项
 *
 * hidden: true                     // 当设置 true 的时候该路由不会再侧边栏出现 如401，login等页面，或者如一些编辑页面/edit/1
 * alwaysShow: true                 // 当你一个路由下面的 children 声明的路由大于1个时，自动会变成嵌套的模式--如组件页面
 *                                  // 只有一个时，会将那个子路由当做根路由显示在侧边栏--如引导页面
 *                                  // 若你想不管路由下面的 children 声明的个数都显示你的根路由
 *                                  // 你可以设置 alwaysShow: true，这样它就会忽略之前定义的规则，一直显示根路由
 * redirect: noRedirect             // 当设置 noRedirect 的时候该路由在面包屑导航中不可被点击
 * name:'router-name'               // 设定路由的名字，一定要填写不然使用<keep-alive>时会出现各种问题
 * query: '{"id": 1, "name": "ry"}' // 访问路由的默认传递参数
 * roles: ['admin', 'common']       // 访问路由的角色权限
 * permissions: ['a:a:a', 'b:b:b']  // 访问路由的菜单权限
 * meta : {
    noCache: true                   // 如果设置为true，则不会被 <keep-alive> 缓存(默认 false)
    title: 'title'                  // 设置该路由在侧边栏和面包屑中展示的名字
    icon: 'svg-name'                // 设置该路由的图标，对应路径src/assets/icons/svg
    breadcrumb: false               // 如果设置为false，则不会在breadcrumb面包屑中显示
    activeMenu: '/system/user'      // 当路由设置了该属性，则会高亮相对应的侧边栏。
  }
 */

// 公共路由
export const constantRoutes: RouteRecordRaw[] = [
  {
    path: '/redirect',
    component: Layout,
    hidden: true,
    children: [
      {
        path: '/redirect/:path(.*)',
        component: () => import('@/views/redirect/index.vue')
      }
    ]
  },
  {
    path: '/social-callback',
    hidden: true,
    component: () => import('@/layout/components/SocialCallback/index.vue')
  },
  {
    path: '/login',
    component: () => import('@/views/login.vue'),
    hidden: true
  },
  {
    path: '/register',
    component: () => import('@/views/register.vue'),
    hidden: true
  },
  {
    path: '/:pathMatch(.*)*',
    component: () => import('@/views/error/404.vue'),
    hidden: true
  },
  {
    path: '/401',
    component: () => import('@/views/error/401.vue'),
    hidden: true
  },
  {
    path: '',
    component: Layout,
    redirect: '/index',
    children: [
      {
        path: '/index',
        component: () => import('@/views/todolist/announcement/index.vue'),
        name: 'Index',
        meta: { title: '首页', icon: 'dashboard', affix: true }
      }
    ]
  },
  {
    path: '/user',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'profile',
        component: () => import('@/views/system/user/profile/index.vue'),
        name: 'Profile',
        meta: { title: '个人中心', icon: 'user' }
      }
    ]
  }
];

// 动态路由，基于用户权限动态去加载
export const dynamicRoutes: RouteRecordRaw[] = [
  {
    path: '/system/user-auth',
    component: Layout,
    hidden: true,
    permissions: ['system:user:edit'],
    children: [
      {
        path: 'role/:userId(\\d+)',
        component: () => import('@/views/system/user/authRole.vue'),
        name: 'AuthRole',
        meta: { title: '分配角色', activeMenu: '/system/user', icon: '' }
      }
    ]
  },
  {
    path: '/system/role-auth',
    component: Layout,
    hidden: true,
    permissions: ['system:role:edit'],
    children: [
      {
        path: 'user/:roleId(\\d+)',
        component: () => import('@/views/system/role/authUser.vue'),
        name: 'AuthUser',
        meta: { title: '分配用户', activeMenu: '/system/role', icon: '' }
      }
    ]
  },
  {
    path: '/system/dict-data',
    component: Layout,
    hidden: true,
    permissions: ['system:dict:list'],
    children: [
      {
        path: 'index/:dictId(\\d+)',
        component: () => import('@/views/system/dict/data.vue'),
        name: 'Data',
        meta: { title: '字典数据', activeMenu: '/system/dict', icon: '' }
      }
    ]
  },
  {
    path: '/system/appointment/positionInfo',
    component: Layout,
    hidden: true,
    permissions: ['system:tenant:list'],
    children: [
      {
        path: 'index/:positionId(\\d+)',
        component: () => import('@/views/system/appointment/positionInfo.vue'),
        name: 'positionRequest',
        meta: { title: '岗位数据', activeMenu: '', icon: '' }
      }
    ]
  },
  {
    path: '/system/appointmentRequest/positionInfoDisplay',
    component: Layout,
    hidden: true,
    permissions: ['system:tenant:list'],
    children: [
      {
        path: 'index/:positionId(\\d+)',
        component: () => import('@/views/system/appointmentRequest/positionInfoDisplay.vue'),
        name: 'positionInfoDisplay',
        meta: { title: '岗位详情', activeMenu: '', icon: '' }
      }
    ]
  },
  {
    path: '/system/appointmentRequest/appointmentRequest',
    component: Layout,
    hidden: true,
    permissions: ['system:tenant:list'],
    children: [
      {
        path: 'index/:positionId(\\d+)',
        component: () => import('@/views/system/appointmentRequest/appointmentRequest.vue'),
        name: 'positionInfo',
        meta: { title: '岗位申请', activeMenu: '', icon: '' }
      }
    ]
  },
  {
    path: '/system/appointment/positionApplyInfo',
    component: Layout,
    hidden: true,
    permissions: ['system:tenant:list'],
    children: [
      {
        path: 'index',
        component: () => import('@/views/system/appointment/positionApplyInfo.vue'),
        name: 'positionApplyInfo',
        meta: { title: '岗位申请详情', activeMenu: '', icon: '' }
      }
    ]
  },
  {
    path: '/system/appointment/applyInfoDisplay/appointmentRequest',
    component: Layout,
    hidden: true,
    permissions: ['system:tenant:list'],
    children: [
      {
        path: 'index',
        component: () => import('@/views/system/appointment/applyInfoDisplay/appointmentRequest.vue'),
        name: 'applyInfoDisplay',
        meta: { title: '投递详情', activeMenu: '', icon: '' }
      }
    ]
  },
  {
    path: '/system/oss-config',
    component: Layout,
    hidden: true,
    permissions: ['system:ossConfig:list'],
    children: [
      {
        path: 'index',
        component: () => import('@/views/system/oss/config.vue'),
        name: 'OssConfig',
        meta: { title: '配置管理', activeMenu: '/system/oss', icon: '' }
      }
    ]
  },
  {
    path: '/tool/gen-edit',
    component: Layout,
    hidden: true,
    permissions: ['tool:gen:edit'],
    children: [
      {
        path: 'index/:tableId(\\d+)',
        component: () => import('@/views/tool/gen/editTable.vue'),
        name: 'GenEdit',
        meta: { title: '修改生成配置', activeMenu: '/tool/gen', icon: '', noCache: true }
      }
    ]
  },
  //工作流
  {
    path: '/workflow/achievement',
    component: Layout,
    hidden: true,
    permissions: ['achievement:data:router'],
    children: [
      {
        path: 'paper/claim',
        name: 'paperClaim',
        component: () => import('@/views/achievement/paper/components/WFPaperClaim.vue'),
        meta: { title: '论文认领', noCache: true }
      },
      {
        path: 'standard/claim',
        name: 'standardClaim',
        component: () => import('@/views/achievement/standard/components/WFStandardClaim.vue'),
        meta: { title: '标准认领', noCache: true }
      },
      {
        path: 'patent/claim',
        name: 'patentClaim',
        component: () => import('@/views/achievement/patent/components/WFPatentClaim.vue'),
        meta: { title: '专利认领', noCache: true }
      },
      {
        path: 'award/claim',
        name: 'awardClaim',
        component: () => import('@/views/achievement/award/components/WFAwardClaim.vue'),
        meta: { title: '获奖认领', noCache: true }
      },
      {
        path: 'guideline/claim',
        name: 'guidelineClaim',
        component: () => import('@/views/achievement/guideline/components/WFGuidelineClaim.vue'),
        meta: { title: '指南认领', noCache: true }
      },
      {
        path: 'book/claim',
        name: 'bookClaim',
        component: () => import('@/views/achievement/book/components/WFBookClaim.vue'),
        meta: { title: '专著认领', noCache: true }
      }
    ]
  },
  {
    path: '/workflow/leaveEdit',
    component: Layout,
    hidden: true,
    permissions: ['workflow:leave:edit'],
    children: [
      {
        path: 'index',
        component: () => import('@/views/workflow/leave/leaveEdit.vue'),
        name: 'leaveEdit',
        meta: { title: '请假申请', activeMenu: '/workflow/leave', noCache: true }
      }
    ]
  },
  {
    path: '/workflow/appointmentFlowEdit',
    component: Layout,
    hidden: true,
    permissions: ['system:tenant:list'],
    children: [
      {
        path: 'index',
        component: () => import('@/views/workflow/appointmentFlow/appointmentFlowEdit.vue'),
        name: 'appointmentFlowEdit',
        meta: { title: '请假申请', activeMenu: '/workflow/appointmentFlow', noCache: true }
      }
    ]
  },
  {
    path: '/workflow/design',
    component: Layout,
    hidden: true,
    permissions: ['workflow:leave:edit'],
    children: [
      {
        path: 'index',
        component: () => import('@/views/workflow/processDefinition/design.vue'),
        name: 'design',
        meta: { title: '流程设计', activeMenu: '/workflow/processDefinition', noCache: true }
      }
    ]
  },
  {
    name: 'professorDetail', // 路由名称
    path: '/todolist/professorDetail',
    component: () => import('@/views/todolist/professorDetail/index2.vue'),
    meta: { title: '教授详细信息', activeMenu: '/todolist/professorDetail', noCache: true },
    hidden: true
  },
  {
    path: '/staff/review',
    //不加权限报错404
    permissions: ['system:tenant:list'],
    //渲染时的布局组件,左边菜单、右边内容区域,Layout 里面会有 <router-view>，用于展示子路由。
    component: Layout,
    children: [
      {
        path: 'index',
        component: () => import('@/views/staff/review/index.vue'),
        name: 'staffReview',
        meta: { title: '教工卡申请详情', activeMenu: '', noCache: true }
      }
    ]
  },
  {
    path: '/assess/users',
    component: Layout,
    hidden: true,
    permissions: ['workflow:leave:edit'],
    children: [
      {
        path: 'index',
        component: () => import('@/views/assess/manage/assessUsers.vue'),
        name: 'assessUsers',
        meta: { title: '当前考核用户', activeMenu: '/assess/manage', noCache: true }
      }
    ]
  },
  {
    path: '/assess/fillOut',
    component: Layout,
    hidden: true,
    permissions: ['workflow:leave:edit'],
    children: [
      {
        path: 'index',
        component: () => import('@/views/assess/fillOut/assessFillOut.vue'),
        name: 'assessFillOut',
        meta: { title: '考核填写', activeMenu: '/assess/myAssessment', icon: '' }
      }
    ]
  },
  {
    path: '/annualAssess/fillOut',
    component: Layout,
    hidden: true,
    permissions: ['workflow:leave:edit'],
    children: [
      {
        path: 'index',
        component: () => import('@/views/annualAssess/fillOut/assessFillOut.vue'),
        name: 'annualAssessFillOut',
        meta: { title: '考核填写', activeMenu: '/annualAssess/myAssessment', icon: '' }
      }
    ]
  },
  {
    path: '/assess/fillOutShow',
    component: Layout,
    hidden: true,
    permissions: ['workflow:leave:edit'],
    children: [
      {
        path: 'index',
        component: () => import('@/views/assess/fillOutShow/assessFillOut.vue'),
        name: 'assessFillOutShow',
        meta: { title: '考核填写详情', activeMenu: '/assess/assess/users', icon: '' }
      }
    ]
  }

  // {
  //   path: '/assess/fillout',
  //   component: Layout,
  //   hidden: true,
  //   permissions: ['workflow:leave:edit'],
  //   children: [
  //     {
  //       path: 'index',
  //       component: () => import('@/views/assess/fillOut/resumeInfo.vue'),
  //       name: 'fillOut',
  //       meta: { title: '考核详情', activeMenu: '/assess/manage', noCache: true }
  //     }
  //   ]
  // }
];

/**
 * 创建路由
 */
const router = createRouter({
  history: createWebHistory(import.meta.env.VITE_APP_CONTEXT_PATH),
  routes: constantRoutes,
  // 刷新时，滚动条位置还原
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) {
      return savedPosition;
    } else {
      return { top: 0 };
    }
  }
});

export default router;
