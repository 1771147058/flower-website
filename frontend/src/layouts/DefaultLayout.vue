<template>
  <div class="default-layout">
    <!-- 顶部导航 -->
    <AppHeader />
    
    <!-- 主内容区 -->
    <main class="main-content">
      <div class="container">
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </div>
    </main>
    
    <!-- 底部 -->
    <AppFooter />
    
    <!-- 回到顶部 -->
    <el-backtop :right="40" :bottom="40">
      <el-icon :size="20"><CaretTop /></el-icon>
    </el-backtop>
  </div>
</template>

<script setup>
import { CaretTop } from '@element-plus/icons-vue'
import AppHeader from '@/components/AppHeader.vue'
import AppFooter from '@/components/AppFooter.vue'
</script>

<style lang="scss" scoped>
.default-layout {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
}

.main-content {
  flex: 1;
  padding: $spacing-xl 0;
  background: $color-bg-page;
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
