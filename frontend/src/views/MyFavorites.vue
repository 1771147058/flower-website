<template>
  <div class="my-favorites-page">
    <div class="page-header">
      <h1 class="page-title">我的收藏</h1>
      <p class="page-desc">您收藏的花卉都在这里</p>
    </div>

    <div v-loading="loading" class="favorites-content">
      <div v-if="favorites.length > 0" class="flower-grid">
        <FlowerCard
          v-for="flower in favorites"
          :key="flower.id"
          :flower="flower"
        />
      </div>
      
      <el-empty v-else-if="!loading" description="暂无收藏">
        <el-button type="primary" @click="$router.push('/flowers')">
          去逛逛
        </el-button>
      </el-empty>

      <!-- 分页 -->
      <div v-if="total > pageSize" class="pagination-wrapper">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :total="total"
          layout="prev, pager, next"
          @current-change="handlePageChange"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import FlowerCard from '@/components/FlowerCard.vue'
import { getFavoriteList } from '@/api/favorite'

// 状态
const loading = ref(false)
const favorites = ref([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(12)

// 获取收藏列表
const fetchFavorites = async () => {
  loading.value = true
  try {
    const result = await getFavoriteList({
      page: currentPage.value,
      size: pageSize.value,
    })
    favorites.value = result.records || result || []
    total.value = result.total || 0
  } catch (error) {
    console.error('Fetch favorites error:', error)
  } finally {
    loading.value = false
  }
}

// 分页变化
const handlePageChange = () => {
  fetchFavorites()
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

onMounted(() => {
  fetchFavorites()
})
</script>

<style lang="scss" scoped>
.my-favorites-page {
  min-height: 100vh;
}

.page-header {
  margin-bottom: $spacing-xl;
}

.page-title {
  font-size: $font-size-2xl;
  font-weight: $font-weight-bold;
  color: $color-text-primary;
  margin-bottom: $spacing-sm;
}

.page-desc {
  font-size: $font-size-base;
  color: $color-text-secondary;
}

.favorites-content {
  min-height: 400px;
}

.flower-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: $spacing-lg;
  
  @include respond-down(lg) {
    grid-template-columns: repeat(3, 1fr);
  }
  
  @include respond-down(md) {
    grid-template-columns: repeat(2, 1fr);
  }
  
  @include respond-down(sm) {
    grid-template-columns: 1fr;
  }
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: $spacing-2xl;
}
</style>
