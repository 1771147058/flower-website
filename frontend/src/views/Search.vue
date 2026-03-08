<template>
  <div class="search-page">
    <div class="page-header">
      <h1 class="page-title">搜索结果</h1>
      <p class="page-desc" v-if="keyword">
        搜索 "{{ keyword }}" 共找到 {{ total }} 条结果
      </p>
    </div>

    <!-- 搜索栏 -->
    <div class="search-bar-wrapper">
      <SearchBar :show-hot-keywords="false" @search="handleSearch" />
    </div>

    <!-- 搜索结果 -->
    <div v-loading="loading" class="search-results">
      <div v-if="results.length > 0" class="flower-grid">
        <FlowerCard
          v-for="flower in results"
          :key="flower.id"
          :flower="flower"
        />
      </div>
      
      <el-empty v-else-if="!loading && keyword" description="未找到相关结果">
        <template #description>
          <p>试试其他关键词？</p>
        </template>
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
import { ref, watch, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import SearchBar from '@/components/SearchBar.vue'
import FlowerCard from '@/components/FlowerCard.vue'
import { searchFlowers } from '@/api/flower'

const route = useRoute()
const router = useRouter()

// 状态
const loading = ref(false)
const keyword = ref('')
const results = ref([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(12)

// 搜索
const handleSearch = (value) => {
  keyword.value = value
  currentPage.value = 1
  router.push({ query: { keyword: value } })
  fetchResults()
}

// 获取搜索结果
const fetchResults = async () => {
  if (!keyword.value) return
  
  loading.value = true
  try {
    const result = await searchFlowers({
      keyword: keyword.value,
      page: currentPage.value,
      size: pageSize.value,
    })
    results.value = result.records || result || []
    total.value = result.total || 0
  } catch (error) {
    console.error('Search error:', error)
  } finally {
    loading.value = false
  }
}

// 分页变化
const handlePageChange = () => {
  fetchResults()
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

// 监听路由参数
watch(
  () => route.query.keyword,
  (value) => {
    if (value) {
      keyword.value = value
      fetchResults()
    }
  },
  { immediate: true }
)

onMounted(() => {
  if (route.query.keyword) {
    keyword.value = route.query.keyword
    fetchResults()
  }
})
</script>

<style lang="scss" scoped>
.search-page {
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

.search-bar-wrapper {
  margin-bottom: $spacing-2xl;
}

.search-results {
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
