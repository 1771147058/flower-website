// ============================================
// 路由配置
// ============================================

import { createRouter, createWebHistory } from 'vue-router'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'
import { useUserStore } from '@/stores/user'
import { getToken } from '@/utils/auth'

// 配置 NProgress
NProgress.configure({ showSpinner: false })

// 路由配置
const routes = [
  // ============================================
  // 前台路由
  // ============================================
  {
    path: '/',
    component: () => import('@/layouts/DefaultLayout.vue'),
    children: [
      {
        path: '',
        name: 'Home',
        component: () => import('@/views/Home.vue'),
        meta: { title: '首页' },
      },
      {
        path: 'flowers',
        name: 'FlowerList',
        component: () => import('@/views/FlowerList.vue'),
        meta: { title: '花卉百科' },
      },
      {
        path: 'flowers/:id',
        name: 'FlowerDetail',
        component: () => import('@/views/FlowerDetail.vue'),
        meta: { title: '花卉详情' },
      },
      {
        path: 'search',
        name: 'Search',
        component: () => import('@/views/Search.vue'),
        meta: { title: '搜索结果' },
      },
      {
        path: 'care-guide',
        name: 'CareGuide',
        component: () => import('@/views/CareGuide.vue'),
        meta: { title: '养护指南' },
      },
      {
        path: 'articles',
        name: 'ArticleList',
        component: () => import('@/views/ArticleList.vue'),
        meta: { title: '资讯列表' },
      },
      {
        path: 'articles/:id',
        name: 'ArticleDetail',
        component: () => import('@/views/ArticleDetail.vue'),
        meta: { title: '资讯详情' },
      },
      {
        path: 'category/:id',
        name: 'CategoryFlowers',
        component: () => import('@/views/FlowerList.vue'),
        meta: { title: '分类花卉' },
      },
    ],
  },

  // ============================================
  // 用户中心路由（需要登录）
  // ============================================
  {
    path: '/user',
    component: () => import('@/layouts/DefaultLayout.vue'),
    meta: { requiresAuth: true },
    children: [
      {
        path: 'center',
        name: 'UserCenter',
        component: () => import('@/views/UserCenter.vue'),
        meta: { title: '用户中心', requiresAuth: true },
      },
      {
        path: 'favorites',
        name: 'MyFavorites',
        component: () => import('@/views/MyFavorites.vue'),
        meta: { title: '我的收藏', requiresAuth: true },
      },
      {
        path: 'comments',
        name: 'MyComments',
        component: () => import('@/views/MyComments.vue'),
        meta: { title: '我的评论', requiresAuth: true },
      },
    ],
  },

  // ============================================
  // 登录注册路由
  // ============================================
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
    meta: { title: '登录' },
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Register.vue'),
    meta: { title: '注册' },
  },

  // ============================================
  // 后台管理路由（需要管理员权限）
  // ============================================
  {
    path: '/admin',
    component: () => import('@/layouts/AdminLayout.vue'),
    meta: { requiresAuth: true, requiresAdmin: true },
    children: [
      {
        path: '',
        name: 'AdminDashboard',
        component: () => import('@/views/admin/Dashboard.vue'),
        meta: { title: '控制台', requiresAuth: true, requiresAdmin: true },
      },
      {
        path: 'flowers',
        name: 'AdminFlowers',
        component: () => import('@/views/admin/FlowerManage.vue'),
        meta: { title: '花卉管理', requiresAuth: true, requiresAdmin: true },
      },
      {
        path: 'flowers/create',
        name: 'AdminFlowerCreate',
        component: () => import('@/views/admin/FlowerForm.vue'),
        meta: { title: '新增花卉', requiresAuth: true, requiresAdmin: true },
      },
      {
        path: 'flowers/:id/edit',
        name: 'AdminFlowerEdit',
        component: () => import('@/views/admin/FlowerForm.vue'),
        meta: { title: '编辑花卉', requiresAuth: true, requiresAdmin: true },
      },
      {
        path: 'categories',
        name: 'AdminCategories',
        component: () => import('@/views/admin/CategoryManage.vue'),
        meta: { title: '分类管理', requiresAuth: true, requiresAdmin: true },
      },
      {
        path: 'users',
        name: 'AdminUsers',
        component: () => import('@/views/admin/UserManage.vue'),
        meta: { title: '用户管理', requiresAuth: true, requiresAdmin: true },
      },
      {
        path: 'banners',
        name: 'AdminBanners',
        component: () => import('@/views/admin/BannerManage.vue'),
        meta: { title: '轮播图管理', requiresAuth: true, requiresAdmin: true },
      },
      {
        path: 'articles',
        name: 'AdminArticles',
        component: () => import('@/views/admin/ArticleManage.vue'),
        meta: { title: '资讯管理', requiresAuth: true, requiresAdmin: true },
      },
      {
        path: 'care-guides',
        name: 'AdminCareGuides',
        component: () => import('@/views/admin/CareGuideManage.vue'),
        meta: { title: '养护指南管理', requiresAuth: true, requiresAdmin: true },
      },
      {
        path: 'comments',
        name: 'AdminComments',
        component: () => import('@/views/admin/CommentManage.vue'),
        meta: { title: '评论管理', requiresAuth: true, requiresAdmin: true },
      },
    ],
  },

  // ============================================
  // 404 页面
  // ============================================
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('@/views/NotFound.vue'),
    meta: { title: '页面未找到' },
  },
]

// 创建路由实例
const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) {
      return savedPosition
    } else {
      return { top: 0 }
    }
  },
})

// ============================================
// 路由守卫
// ============================================

// 白名单路由（不需要登录）
const whiteList = ['/login', '/register', '/', '/flowers', '/search', '/care-guide', '/articles']

// 前置守卫
router.beforeEach(async (to, from, next) => {
  // 开始进度条
  NProgress.start()
  
  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - 花卉科普网站` : '花卉科普网站'
  
  const token = getToken()
  const userStore = useUserStore()
  
  // 已登录
  if (token) {
    if (to.path === '/login') {
      // 已登录，跳转到首页
      next({ path: '/' })
      NProgress.done()
    } else {
      // 检查是否有用户信息
      if (!userStore.userInfo) {
        try {
          // 获取用户信息
          await userStore.getUserInfoAction()
          
          // 检查管理员权限
          if (to.meta.requiresAdmin && !userStore.isAdmin) {
            next({ path: '/' })
            NProgress.done()
          } else {
            next()
          }
        } catch (error) {
          // 获取用户信息失败，清除登录状态
          userStore.resetState()
          next(`/login?redirect=${to.path}`)
          NProgress.done()
        }
      } else {
        // 已有用户信息，检查管理员权限
        if (to.meta.requiresAdmin && !userStore.isAdmin) {
          next({ path: '/' })
          NProgress.done()
        } else {
          next()
        }
      }
    }
  } else {
    // 未登录
    if (to.meta.requiresAuth) {
      // 需要登录，跳转到登录页
      next(`/login?redirect=${to.path}`)
      NProgress.done()
    } else {
      // 不需要登录，直接进入
      next()
    }
  }
})

// 后置守卫
router.afterEach(() => {
  // 结束进度条
  NProgress.done()
})

export default router
