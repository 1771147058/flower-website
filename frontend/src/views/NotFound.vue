<template>
  <div class="not-found-page">
    <div class="not-found-content">
      <h1 class="error-code">404</h1>
      <h2 class="error-title">页面未找到</h2>
      <p class="error-desc">抱歉，您访问的页面不存在</p>
      <div class="action-buttons">
        <el-button type="primary" @click="$router.push('/')">返回首页</el-button>
        <el-button @click="$router.back()">返回上页</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
// 404 页面
</script>

<style lang="scss" scoped>
.not-found-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: $color-bg-page;
}

.not-found-content {
  text-align: center;
}

.error-code {
  font-size: 120px;
  font-weight: $font-weight-bold;
  color: $color-primary;
  line-height: 1;
  margin-bottom: $spacing-lg;
  
  @include respond-down(sm) {
    font-size: 80px;
  }
}

.error-title {
  font-size: $font-size-2xl;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
  margin-bottom: $spacing-md;
}

.error-desc {
  font-size: $font-size-md;
  color: $color-text-secondary;
  margin-bottom: $spacing-2xl;
}

.action-buttons {
  display: flex;
  gap: $spacing-md;
  justify-content: center;
}
</style>
