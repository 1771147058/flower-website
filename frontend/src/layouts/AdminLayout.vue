<template>
  <div class="admin-layout">
    <!-- 跳过链接（无障碍） -->
    <a href="#main-content" class="skip-link">跳转到主要内容</a>
    
    <!-- 侧边栏 -->
    <aside
      class="admin-sidebar"
      :class="{ 'is-collapsed': isCollapsed }"
      @mouseenter="handleMouseEnter"
      @mouseleave="handleMouseLeave"
    >
      <!-- Logo -->
      <div class="sidebar-logo">
        <router-link to="/" class="logo-link">
          <el-icon class="logo-icon"><Cherry /></el-icon>
          <span v-show="!isCollapsed" class="logo-text">花卉科普</span>
        </router-link>
      </div>
      
      <!-- 导航菜单 -->
      <el-scrollbar class="sidebar-menu-wrapper">
        <el-menu
          :default-active="activeMenu"
          :collapse="isCollapsed"
          :collapse-transition="false"
          :router="true"
          class="sidebar-menu"
        >
          <el-menu-item index="/admin">
            <el-icon><HomeFilled /></el-icon>
            <template #title>控制台</template>
          </el-menu-item>
          
          <el-sub-menu index="flowers">
            <template #title>
              <el-icon><Cherry /></el-icon>
              <span>花卉管理</span>
            </template>
            <el-menu-item index="/admin/flowers">花卉列表</el-menu-item>
            <el-menu-item index="/admin/flowers/create">新增花卉</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="categories">
            <template #title>
              <el-icon><Grid /></el-icon>
              <span>分类管理</span>
            </template>
            <el-menu-item index="/admin/categories">分类列表</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="content">
            <template #title>
              <el-icon><Document /></el-icon>
              <span>内容管理</span>
            </template>
            <el-menu-item index="/admin/banners">轮播图管理</el-menu-item>
            <el-menu-item index="/admin/articles">文章管理</el-menu-item>
            <el-menu-item index="/admin/care-guides">养护指南</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="users">
            <template #title>
              <el-icon><User /></el-icon>
              <span>用户管理</span>
            </template>
            <el-menu-item index="/admin/users">用户列表</el-menu-item>
            <el-menu-item index="/admin/comments">评论管理</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="statistics">
            <template #title>
              <el-icon><TrendCharts /></el-icon>
              <span>数据统计</span>
            </template>
            <el-menu-item index="/admin/statistics/overview">数据概览</el-menu-item>
            <el-menu-item index="/admin/statistics/visits">访问统计</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="system">
            <template #title>
              <el-icon><Setting /></el-icon>
              <span>系统设置</span>
            </template>
            <el-menu-item index="/admin/settings/basic">基本设置</el-menu-item>
            <el-menu-item index="/admin/settings/security">安全设置</el-menu-item>
          </el-sub-menu>
        </el-menu>
      </el-scrollbar>
      
      <!-- 折叠按钮 -->
      <div class="sidebar-footer">
        <button
          class="collapse-btn"
          @click="toggleCollapse"
          :aria-label="isCollapsed ? '展开侧边栏' : '收起侧边栏'"
        >
          <el-icon :size="20">
            <Fold v-if="!isCollapsed" />
            <Expand v-else />
          </el-icon>
        </button>
      </div>
    </aside>
    
    <!-- 主内容区 -->
    <div class="admin-main" :class="{ 'is-expanded': isCollapsed }">
      <!-- 顶部栏 -->
      <header class="admin-header">
        <div class="header-left">
          <button
            class="mobile-menu-btn"
            @click="toggleMobileSidebar"
            aria-label="菜单"
          >
            <el-icon :size="24"><Menu /></el-icon>
          </button>
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/admin' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item v-for="(item, index) in breadcrumbs" :key="index">
              {{ item }}
            </el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        
        <div class="header-right">
          <!-- 搜索 -->
          <el-input
            v-model="searchText"
            placeholder="搜索..."
            :prefix-icon="Search"
            class="header-search"
            clearable
          />
          
          <!-- 通知 -->
          <el-badge :value="notificationCount" :hidden="notificationCount === 0" class="notification-badge">
            <el-button :icon="Bell" circle />
          </el-badge>
          
          <!-- 用户菜单 -->
          <el-dropdown trigger="click" @command="handleUserCommand">
            <div class="user-info">
              <el-avatar :size="36" :src="userInfo.avatar">
                <el-icon><User /></el-icon>
              </el-avatar>
              <span class="user-name">{{ userInfo.name }}</span>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <el-icon><User /></el-icon>
                  个人信息
                </el-dropdown-item>
                <el-dropdown-item command="password">
                  <el-icon><Lock /></el-icon>
                  修改密码
                </el-dropdown-item>
                <el-dropdown-item divided command="logout">
                  <el-icon><SwitchButton /></el-icon>
                  退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </header>
      
      <!-- 内容区域 -->
      <main id="main-content" class="admin-content">
        <router-view v-slot="{ Component }">
          <transition name="slide-fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </main>
    </div>
    
    <!-- 移动端侧边栏遮罩 -->
    <transition name="fade">
      <div
        v-if="showMobileSidebar"
        class="mobile-overlay"
        @click="toggleMobileSidebar"
      ></div>
    </transition>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import {
  Cherry,
  HomeFilled,
  Grid,
  Document,
  User,
  TrendCharts,
  Setting,
  Fold,
  Expand,
  Menu,
  Search,
  Bell,
  Lock,
  SwitchButton,
} from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()

// 侧边栏折叠状态
const isCollapsed = ref(false)

// 移动端侧边栏显示状态
const showMobileSidebar = ref(false)

// 搜索文本
const searchText = ref('')

// 通知数量
const notificationCount = ref(3)

// 用户信息
const userInfo = ref({
  name: '管理员',
  avatar: '',
})

// 当前激活菜单
const activeMenu = computed(() => route.path)

// 面包屑
const breadcrumbs = computed(() => {
  const matched = route.matched.filter((item) => item.meta?.title)
  return matched.map((item) => item.meta?.title as string).filter(Boolean)
})

// 切换折叠
const toggleCollapse = () => {
  isCollapsed.value = !isCollapsed.value
}

// 鼠标进入
const handleMouseEnter = () => {
  if (isCollapsed.value) {
    isCollapsed.value = false
  }
}

// 鼠标离开
const handleMouseLeave = () => {
  // 可以在这里添加自动折叠逻辑
}

// 切换移动端侧边栏
const toggleMobileSidebar = () => {
  showMobileSidebar.value = !showMobileSidebar.value
}

// 用户菜单操作
const handleUserCommand = (command: string) => {
  switch (command) {
    case 'profile':
      router.push('/admin/profile')
      break
    case 'password':
      router.push('/admin/password')
      break
    case 'logout':
      // 处理退出登录
      router.push('/login')
      break
  }
}
</script>

<style lang="scss" scoped>
.admin-layout {
  display: flex;
  min-height: 100vh;
  background: $color-bg-page;
}

// 侧边栏
.admin-sidebar {
  position: fixed;
  top: 0;
  left: 0;
  bottom: 0;
  width: $sidebar-width;
  background: linear-gradient(180deg, $color-primary-dark 0%, $color-primary 100%);
  display: flex;
  flex-direction: column;
  z-index: $z-index-fixed;
  transition: width $transition-base $ease-in-out;
  
  &.is-collapsed {
    width: $sidebar-width-collapsed;
    
    .logo-text {
      display: none;
    }
  }
  
  @include respond-down(lg) {
    transform: translateX(-100%);
    
    &.is-mobile-open {
      transform: translateX(0);
    }
  }
}

.sidebar-logo {
  height: $header-height;
  display: flex;
  align-items: center;
  justify-content: center;
  border-bottom: 1px solid rgba($color-bg-card, 0.1);
}

.logo-link {
  display: flex;
  align-items: center;
  gap: $spacing-sm;
  color: $color-bg-card;
  text-decoration: none;
}

.logo-icon {
  font-size: 28px;
}

.logo-text {
  font-size: $font-size-lg;
  font-weight: $font-weight-semibold;
}

.sidebar-menu-wrapper {
  flex: 1;
  overflow: hidden;
}

.sidebar-menu {
  border: none;
  background: transparent;
  
  :deep(.el-menu-item),
  :deep(.el-sub-menu__title) {
    color: rgba($color-bg-card, 0.8);
    height: 48px;
    line-height: 48px;
    
    &:hover {
      background: rgba($color-bg-card, 0.1);
      color: $color-bg-card;
    }
    
    .el-icon {
      color: rgba($color-bg-card, 0.8);
    }
  }
  
  :deep(.el-menu-item.is-active) {
    background: rgba($color-bg-card, 0.15);
    color: $color-bg-card;
    
    .el-icon {
      color: $color-bg-card;
    }
  }
  
  :deep(.el-sub-menu.is-active > .el-sub-menu__title) {
    color: $color-bg-card;
  }
  
  :deep(.el-menu) {
    background: transparent;
  }
}

.sidebar-footer {
  padding: $spacing-md;
  border-top: 1px solid rgba($color-bg-card, 0.1);
}

.collapse-btn {
  width: 100%;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: rgba($color-bg-card, 0.8);
  background: rgba($color-bg-card, 0.1);
  border: none;
  border-radius: $border-radius-sm;
  cursor: pointer;
  transition: all $transition-fast;
  
  &:hover {
    background: rgba($color-bg-card, 0.2);
    color: $color-bg-card;
  }
}

// 主内容区
.admin-main {
  flex: 1;
  margin-left: $sidebar-width;
  display: flex;
  flex-direction: column;
  min-height: 100vh;
  transition: margin-left $transition-base $ease-in-out;
  
  &.is-expanded {
    margin-left: $sidebar-width-collapsed;
  }
  
  @include respond-down(lg) {
    margin-left: 0;
  }
}

// 顶部栏
.admin-header {
  height: $header-height;
  padding: 0 $spacing-xl;
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: $color-bg-card;
  box-shadow: $shadow-sm;
  position: sticky;
  top: 0;
  z-index: $z-index-sticky;
  
  @include respond-down(md) {
    padding: 0 $spacing-md;
  }
}

.header-left {
  display: flex;
  align-items: center;
  gap: $spacing-md;
}

.mobile-menu-btn {
  display: none;
  align-items: center;
  justify-content: center;
  width: 40px;
  height: 40px;
  padding: 0;
  color: $color-text-regular;
  background: transparent;
  border: none;
  cursor: pointer;
  
  @include respond-down(lg) {
    display: flex;
  }
}

.header-right {
  display: flex;
  align-items: center;
  gap: $spacing-lg;
}

.header-search {
  width: 240px;
  
  @include respond-down(md) {
    display: none;
  }
}

.notification-badge {
  :deep(.el-badge__content) {
    background: $color-danger;
  }
}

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

// 内容区域
.admin-content {
  flex: 1;
  padding: $spacing-xl;
  overflow: auto;
  
  @include respond-down(md) {
    padding: $spacing-md;
  }
}

// 移动端遮罩
.mobile-overlay {
  display: none;
  position: fixed;
  top: 0;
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

.slide-fade-enter-active,
.slide-fade-leave-active {
  transition: all $transition-base $ease-in-out;
}

.slide-fade-enter-from {
  opacity: 0;
  transform: translateX(20px);
}

.slide-fade-leave-to {
  opacity: 0;
  transform: translateX(-20px);
}
</style>
