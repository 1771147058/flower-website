<template>
  <header class="app-header">
    <div class="container">
      <div class="header-content">
        <!-- Logo -->
        <router-link to="/" class="logo">
          <el-icon class="logo-icon"><Cherry /></el-icon>
          <span class="logo-text">花卉科普</span>
        </router-link>

        <!-- 导航菜单 -->
        <nav class="nav-menu" :class="{ 'is-open': isMobileMenuOpen }">
          <router-link
            v-for="item in navItems"
            :key="item.path"
            :to="item.path"
            class="nav-item"
            :class="{ 'is-active': isActive(item.path) }"
            @click="closeMobileMenu"
          >
            <el-icon v-if="item.icon"><component :is="item.icon" /></el-icon>
            <span>{{ item.label }}</span>
          </router-link>
        </nav>

        <!-- 右侧操作区 -->
        <div class="header-actions">
          <!-- 搜索 -->
          <div class="search-wrapper" :class="{ 'is-expanded': isSearchExpanded }">
            <el-input
              ref="searchInputRef"
              v-model="searchKeyword"
              placeholder="搜索花卉..."
              class="search-input"
              @keyup.enter="handleSearch"
              @blur="handleSearchBlur"
            >
              <template #prefix>
                <el-icon class="search-icon" @click="toggleSearch"><Search /></el-icon>
              </template>
            </el-input>
          </div>

          <!-- 用户信息 -->
          <template v-if="isLoggedIn">
            <el-dropdown trigger="click" @command="handleUserCommand">
              <div class="user-info">
                <el-avatar :size="36" :src="userInfo.avatar">
                  <el-icon><User /></el-icon>
                </el-avatar>
                <span class="user-name">{{ userInfo.nickname || userInfo.username }}</span>
              </div>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="center">
                    <el-icon><User /></el-icon>
                    个人中心
                  </el-dropdown-item>
                  <el-dropdown-item command="favorites">
                    <el-icon><Star /></el-icon>
                    我的收藏
                  </el-dropdown-item>
                  <el-dropdown-item command="comments">
                    <el-icon><ChatDotRound /></el-icon>
                    我的评论
                  </el-dropdown-item>
                  <el-dropdown-item divided command="logout">
                    <el-icon><SwitchButton /></el-icon>
                    退出登录
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>

          <template v-else>
            <div class="auth-buttons">
              <router-link to="/login" class="login-btn">登录</router-link>
              <router-link to="/register" class="register-btn">注册</router-link>
            </div>
          </template>

          <!-- 移动端菜单按钮 -->
          <button
            class="mobile-menu-btn"
            :class="{ 'is-active': isMobileMenuOpen }"
            @click="toggleMobileMenu"
            aria-label="菜单"
          >
            <span class="menu-line"></span>
            <span class="menu-line"></span>
            <span class="menu-line"></span>
          </button>
        </div>
      </div>
    </div>

    <!-- 移动端菜单遮罩 -->
    <transition name="fade">
      <div
        v-if="isMobileMenuOpen"
        class="mobile-menu-overlay"
        @click="closeMobileMenu"
      ></div>
    </transition>
  </header>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Cherry, Search, User, Star, ChatDotRound, SwitchButton, HomeFilled, Grid, Document, Reading } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

// 状态
const isMobileMenuOpen = ref(false)
const isSearchExpanded = ref(false)
const searchKeyword = ref('')
const searchInputRef = ref(null)

// 导航项
const navItems = [
  { path: '/', label: '首页', icon: HomeFilled },
  { path: '/flowers', label: '花卉百科', icon: Cherry },
  { path: '/care-guide', label: '养护指南', icon: Reading },
  { path: '/articles', label: '资讯文章', icon: Document },
]

// 用户信息
const isLoggedIn = computed(() => userStore.isLoggedIn)
const userInfo = computed(() => userStore.userInfo)

// 判断是否激活
const isActive = (path) => {
  if (path === '/') {
    return route.path === '/'
  }
  return route.path.startsWith(path)
}

// 切换移动端菜单
const toggleMobileMenu = () => {
  isMobileMenuOpen.value = !isMobileMenuOpen.value
}

// 关闭移动端菜单
const closeMobileMenu = () => {
  isMobileMenuOpen.value = false
}

// 切换搜索
const toggleSearch = () => {
  isSearchExpanded.value = !isSearchExpanded.value
  if (isSearchExpanded.value) {
    setTimeout(() => {
      searchInputRef.value?.focus()
    }, 100)
  }
}

// 搜索
const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    router.push(`/search?keyword=${encodeURIComponent(searchKeyword.value.trim())}`)
    isSearchExpanded.value = false
    searchKeyword.value = ''
  }
}

// 搜索失焦
const handleSearchBlur = () => {
  if (!searchKeyword.value) {
    setTimeout(() => {
      isSearchExpanded.value = false
    }, 200)
  }
}

// 用户菜单操作
const handleUserCommand = async (command) => {
  switch (command) {
    case 'center':
      router.push('/user/center')
      break
    case 'favorites':
      router.push('/user/favorites')
      break
    case 'comments':
      router.push('/user/comments')
      break
    case 'logout':
      await userStore.logout()
      ElMessage.success('退出登录成功')
      router.push('/')
      break
  }
}
</script>

<style lang="scss" scoped>
.app-header {
  position: sticky;
  top: 0;
  z-index: $z-index-sticky;
  background: $color-bg-card;
  box-shadow: $shadow-sm;
}

.header-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: $header-height;
}

// Logo
.logo {
  display: flex;
  align-items: center;
  gap: $spacing-sm;
  text-decoration: none;
  color: $color-text-primary;
}

.logo-icon {
  font-size: 32px;
  color: $color-primary;
}

.logo-text {
  font-size: $font-size-xl;
  font-weight: $font-weight-bold;
  color: $color-primary;
}

// 导航菜单
.nav-menu {
  display: flex;
  align-items: center;
  gap: $spacing-xl;
  
  @include respond-down(lg) {
    position: fixed;
    top: $header-height;
    left: 0;
    right: 0;
    bottom: 0;
    flex-direction: column;
    justify-content: flex-start;
    padding-top: $spacing-xl;
    gap: $spacing-lg;
    background: $color-bg-card;
    transform: translateX(-100%);
    transition: transform $transition-base $ease-in-out;
    
    &.is-open {
      transform: translateX(0);
    }
  }
}

.nav-item {
  display: flex;
  align-items: center;
  gap: $spacing-xs;
  font-size: $font-size-base;
  color: $color-text-regular;
  text-decoration: none;
  transition: color $transition-fast;
  
  &:hover {
    color: $color-primary;
  }
  
  &.is-active {
    color: $color-primary;
    font-weight: $font-weight-medium;
  }
  
  @include respond-down(lg) {
    font-size: $font-size-lg;
    padding: $spacing-md;
  }
}

// 右侧操作区
.header-actions {
  display: flex;
  align-items: center;
  gap: $spacing-lg;
}

// 搜索
.search-wrapper {
  position: relative;
  
  @include respond-down(sm) {
    position: static;
  }
}

.search-input {
  width: 0;
  opacity: 0;
  transition: all $transition-base $ease-in-out;
  
  .search-wrapper.is-expanded & {
    width: 200px;
    opacity: 1;
  }
  
  @include respond-down(sm) {
    position: absolute;
    top: 100%;
    right: 0;
    width: 100%;
    opacity: 1;
    background: $color-bg-card;
    padding: $spacing-md;
    box-shadow: $shadow-md;
    border-radius: $border-radius-md;
    display: none;
    
    .search-wrapper.is-expanded & {
      display: block;
      width: 300px;
    }
  }
}

.search-icon {
  cursor: pointer;
  padding: $spacing-sm;
  border-radius: $border-radius-full;
  transition: background $transition-fast;
  
  &:hover {
    background: $color-bg-page;
  }
}

// 用户信息
.user-info {
  display: flex;
  align-items: center;
  gap: $spacing-sm;
  cursor: pointer;
}

.user-name {
  font-size: $font-size-base;
  color: $color-text-regular;
  
  @include respond-down(sm) {
    display: none;
  }
}

// 登录注册按钮
.auth-buttons {
  display: flex;
  align-items: center;
  gap: $spacing-md;
}

.login-btn,
.register-btn {
  font-size: $font-size-base;
  text-decoration: none;
  padding: $spacing-sm $spacing-lg;
  border-radius: $border-radius-sm;
  transition: all $transition-fast;
}

.login-btn {
  color: $color-text-regular;
  
  &:hover {
    color: $color-primary;
  }
}

.register-btn {
  color: $color-bg-card;
  background: $color-primary;
  
  &:hover {
    background: $color-primary-light;
  }
}

// 移动端菜单按钮
.mobile-menu-btn {
  display: none;
  flex-direction: column;
  justify-content: center;
  gap: 5px;
  width: 32px;
  height: 32px;
  padding: 0;
  background: transparent;
  border: none;
  cursor: pointer;
  
  @include respond-down(lg) {
    display: flex;
  }
}

.menu-line {
  width: 24px;
  height: 2px;
  background: $color-text-primary;
  border-radius: 1px;
  transition: all $transition-fast;
  
  .mobile-menu-btn.is-active & {
    &:nth-child(1) {
      transform: rotate(45deg) translate(5px, 5px);
    }
    
    &:nth-child(2) {
      opacity: 0;
    }
    
    &:nth-child(3) {
      transform: rotate(-45deg) translate(5px, -5px);
    }
  }
}

// 移动端菜单遮罩
.mobile-menu-overlay {
  display: none;
  position: fixed;
  top: $header-height;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  z-index: $z-index-fixed - 1;
  
  @include respond-down(lg) {
    display: block;
  }
}

// 过渡动画
.fade-enter-active,
.fade-leave-active {
  transition: opacity $transition-base;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>
