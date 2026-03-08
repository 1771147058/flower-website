// ============================================
// 应用状态管理
// ============================================

import { defineStore } from 'pinia'

export const useAppStore = defineStore('app', {
  state: () => ({
    // 侧边栏折叠状态
    sidebarCollapsed: false,
    
    // 移动端侧边栏显示状态
    mobileSidebarShow: false,
    
    // 主题
    theme: 'light',
    
    // 语言
    language: 'zh-CN',
    
    // 加载状态
    loading: false,
    
    // 系统配置
    config: {
      siteName: '花卉科普网站',
      siteDescription: '专业、全面、易用的花卉知识服务平台',
      icp: '',
      copyright: '',
    },
    
    // 分类列表（缓存）
    categories: [],
    
    // 搜索历史
    searchHistory: [],
  }),

  getters: {
    // 是否暗色主题
    isDarkTheme: (state) => state.theme === 'dark',
  },

  actions: {
    /**
     * 切换侧边栏折叠
     */
    toggleSidebar() {
      this.sidebarCollapsed = !this.sidebarCollapsed
    },

    /**
     * 设置侧边栏折叠状态
     */
    setSidebarCollapsed(collapsed) {
      this.sidebarCollapsed = collapsed
    },

    /**
     * 切换移动端侧边栏
     */
    toggleMobileSidebar() {
      this.mobileSidebarShow = !this.mobileSidebarShow
    },

    /**
     * 设置移动端侧边栏状态
     */
    setMobileSidebarShow(show) {
      this.mobileSidebarShow = show
    },

    /**
     * 设置主题
     */
    setTheme(theme) {
      this.theme = theme
      document.documentElement.setAttribute('data-theme', theme)
    },

    /**
     * 切换主题
     */
    toggleTheme() {
      this.setTheme(this.theme === 'light' ? 'dark' : 'light')
    },

    /**
     * 设置语言
     */
    setLanguage(language) {
      this.language = language
    },

    /**
     * 设置加载状态
     */
    setLoading(loading) {
      this.loading = loading
    },

    /**
     * 设置系统配置
     */
    setConfig(config) {
      this.config = { ...this.config, ...config }
    },

    /**
     * 设置分类列表
     */
    setCategories(categories) {
      this.categories = categories
    },

    /**
     * 添加搜索历史
     */
    addSearchHistory(keyword) {
      if (!keyword || !keyword.trim()) return
      
      const index = this.searchHistory.indexOf(keyword)
      if (index > -1) {
        this.searchHistory.splice(index, 1)
      }
      
      this.searchHistory.unshift(keyword)
      
      // 限制数量
      if (this.searchHistory.length > 10) {
        this.searchHistory.pop()
      }
    },

    /**
     * 清空搜索历史
     */
    clearSearchHistory() {
      this.searchHistory = []
    },

    /**
     * 移除单个搜索历史
     */
    removeSearchHistory(keyword) {
      const index = this.searchHistory.indexOf(keyword)
      if (index > -1) {
        this.searchHistory.splice(index, 1)
      }
    },
  },

  // 持久化配置
  persist: {
    key: 'flower_app_store',
    paths: ['sidebarCollapsed', 'theme', 'language', 'searchHistory'],
  },
})
