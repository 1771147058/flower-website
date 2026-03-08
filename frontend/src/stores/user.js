// ============================================
// 用户状态管理
// ============================================

import { defineStore } from 'pinia'
import { login, logout, getUserInfo } from '@/api/auth'
import { getToken, setToken, removeToken, setUserInfo, removeUserInfo, clearAuth } from '@/utils/auth'
import router from '@/router'

export const useUserStore = defineStore('user', {
  state: () => ({
    token: getToken() || '',
    userInfo: null,
    isLoggedIn: !!getToken(),
  }),

  getters: {
    // 用户ID
    userId: (state) => state.userInfo?.id,
    
    // 用户名
    username: (state) => state.userInfo?.username || '',
    
    // 昵称
    nickname: (state) => state.userInfo?.nickname || state.userInfo?.username || '',
    
    // 头像
    avatar: (state) => state.userInfo?.avatar || '',
    
    // 角色
    role: (state) => state.userInfo?.role || 'user',
    
    // 是否是管理员
    isAdmin: (state) => state.userInfo?.role === 'admin',
  },

  actions: {
    /**
     * 用户登录
     */
    async loginAction(loginForm) {
      try {
        const data = await login(loginForm)
        this.token = data.token
        this.isLoggedIn = true
        setToken(data.token)
        
        // 登录成功后获取用户信息
        await this.getUserInfoAction()
        
        return data
      } catch (error) {
        throw error
      }
    },

    /**
     * 获取用户信息
     */
    async getUserInfoAction() {
      try {
        const data = await getUserInfo()
        this.userInfo = data
        setUserInfo(data)
        return data
      } catch (error) {
        throw error
      }
    },

    /**
     * 用户退出登录
     */
    async logoutAction() {
      try {
        await logout()
      } catch (error) {
        console.error('Logout error:', error)
      } finally {
        this.resetState()
        router.push('/login')
      }
    },

    /**
     * 重置状态
     */
    resetState() {
      this.token = ''
      this.userInfo = null
      this.isLoggedIn = false
      clearAuth()
    },

    /**
     * 更新用户信息
     */
    updateUserInfo(info) {
      this.userInfo = { ...this.userInfo, ...info }
      setUserInfo(this.userInfo)
    },
  },

  // 持久化配置
  persist: {
    key: 'flower_user_store',
    paths: ['token', 'userInfo', 'isLoggedIn'],
  },
})
