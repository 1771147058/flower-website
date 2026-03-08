<template>
  <div class="flower-list-page">
    <!-- 页面标题 -->
    <div class="page-header">
      <h1 class="page-title">花卉百科</h1>
      <p class="page-desc">探索花卉世界，了解花卉知识</p>
    </div>

    <div class="page-content">
      <!-- 左侧分类导航 -->
      <aside class="category-sidebar">
        <div class="sidebar-header">
          <h3 class="sidebar-title">花卉分类</h3>
        </div>
        <el-menu
          :default-active="activeCategory"
          class="category-menu"
          @select="handleCategorySelect"
        >
          <el-menu-item index="">
            <el-icon><Grid /></el-icon>
            <span>全部花卉</span>
          </el-menu-item>
          <el-menu-item
            v-for="category in categories"
            :key="category.id"
            :index="String(category.id)"
          >
            <el-icon><Cherry /></el-icon>
            <span>{{ category.name }}</span>
            <span class="category-count">{{ category.flowerCount || 0 }}</span>
          </el-menu-item>
        </el-menu>
      </aside>

      <!-- 右侧内容区 -->
      <main class="main-content">
        <!-- 搜索和筛选 -->
        <div class="filter-bar">
          <el-input
            v-model="searchKeyword"
            placeholder="搜索花卉名称、别名..."
            :prefix-icon="Search"
            clearable
            class="search-input"
            @keyup.enter="handleSearch"
          >
            <template #append>
              <el-button :icon="Search" @click="handleSearch">搜索</el-button>
            </template>
          </el-input>

          <div class="filter-options">
            <el-select
              v-model="filterDifficulty"
              placeholder="养护难度"
              clearable
              class="filter-select"
              @change="handleFilterChange"
            >
              <el-option label="简单" :value="1" />
              <el-option label="较易" :value="2" />
              <el-option label="中等" :value="3" />
              <el-option label="较难" :value="4" />
              <el-option label="困难" :value="5" />
            </el-select>

            <el-select
              v-model="sortBy"
              placeholder="排序方式"
              class="filter-select"
              @change="handleFilterChange"
            >
              <el-option label="最新更新" value="updateTime" />
              <el-option label="浏览最多" value="viewCount" />
              <el-option label="收藏最多" value="favoriteCount" />
              <el-option label="按名称" value="name" />
            </el-select>
          </div>
        </div>

        <!-- 花卉列表 -->
        <div v-loading="loading" class="flower-list">
          <div v-if="flowerList.length > 0" class="flower-grid">
            <FlowerCard
              v-for="flower in flowerList"
              :key="flower.id"
              :flower="flower"
            />
          </div>
          
          <el-empty
            v-else-if="!loading"
            description="暂无花卉数据"
          >
            <el-button type="primary" @click="resetFilters">重置筛选</el-button>
          </el-empty>
        </div>

        <!-- 分页 -->
        <div v-if="total > 0" class="pagination-wrapper">
          <el-pagination
            v-model:current-page="currentPage"
            v-model:page-size="pageSize"
            :total="total"
            :page-sizes="[12, 24, 36, 48]"
            layout="total, sizes, prev, pager, next, jumper"
            @size-change="handleSizeChange"
            @current-change="handlePageChange"
          />
        </div>
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Grid, Cherry, Search } from '@element-plus/icons-vue'
import FlowerCard from '@/components/FlowerCard.vue'
import { getFlowerList } from '@/api/flower'
import { getCategoryList } from '@/api/category'

const route = useRoute()
const router = useRouter()

// 状态
const loading = ref(false)
const categories = ref([])
const flowerList = ref([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(12)

// 筛选条件
const activeCategory = ref('')
const searchKeyword = ref('')
const filterDifficulty = ref('')
const sortBy = ref('updateTime')

// 获取分类列表
const fetchCategories = async () => {
  try {
    const result = await getCategoryList()
    categories.value = result || []
  } catch (error) {
    console.error('Fetch categories error:', error)
  }
}

// 获取花卉列表
const fetchFlowers = async () => {
  loading.value = true
  try {
    const params = {
      page: currentPage.value,
      size: pageSize.value,
      categoryId: activeCategory.value || undefined,
      keyword: searchKeyword.value || undefined,
      difficulty: filterDifficulty.value || undefined,
      sortBy: sortBy.value,
      sortOrder: 'desc',
    }
    
    const result = await getFlowerList(params)
    
    if (result.records) {
      flowerList.value = result.records
      total.value = result.total
    } else {
      flowerList.value = result || []
      total.value = result.length || 0
    }
  } catch (error) {
    console.error('Fetch flowers error:', error)
  } finally {
    loading.value = false
  }
}

// 选择分类
const handleCategorySelect = (categoryId) => {
  activeCategory.value = categoryId
  currentPage.value = 1
  fetchFlowers()
  
  // 更新 URL
  router.push({
    query: {
      ...route.query,
      category: categoryId || undefined,
      page: 1,
    },
  })
}

// 搜索
const handleSearch = () => {
  currentPage.value = 1
  fetchFlowers()
  
  router.push({
    query: {
      ...route.query,
      keyword: searchKeyword.value || undefined,
      page: 1,
    },
  })
}

// 筛选变化
const handleFilterChange = () => {
  currentPage.value = 1
  fetchFlowers()
}

// 重置筛选
const resetFilters = () => {
  activeCategory.value = ''
  searchKeyword.value = ''
  filterDifficulty.value = ''
  sortBy.value = 'updateTime'
  currentPage.value = 1
  fetchFlowers()
  
  router.push({ query: {} })
}

// 分页大小变化
const handleSizeChange = (size) => {
  pageSize.value = size
  currentPage.value = 1
  fetchFlowers()
}

// 页码变化
const handlePageChange = (page) => {
  currentPage.value = page
  fetchFlowers()
  
  // 滚动到顶部
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

// 监听路由参数
watch(
  () => route.query,
  (query) => {
    if (query.category) {
      activeCategory.value = query.category
    }
    if (query.keyword) {
      searchKeyword.value = query.keyword
    }
    if (query.page) {
      currentPage.value = Number(query.page)
    }
    fetchFlowers()
  },
  { immediate: true }
)

onMounted(() => {
  fetchCategories()
})
</script>

<style lang="scss" scoped>
.flower-list-page {
  min-height: 100vh;
}

.page-header {
  text-align: center;
  margin-bottom: $spacing-3xl;
}

.page-title {
  font-size: $font-size-3xl;
  font-weight: $font-weight-bold;
  color: $color-text-primary;
  margin-bottom: $spacing-sm;
}

.page-desc {
  font-size: $font-size-md;
  color: $color-text-secondary;
}

.page-content {
  display: flex;
  gap: $spacing-xl;
  
  @include respond-down(md) {
    flex-direction: column;
  }
}

// 左侧分类导航
.category-sidebar {
  width: 240px;
  flex-shrink: 0;
  background: $color-bg-card;
  border-radius: $border-radius-md;
  box-shadow: $shadow-sm;
  overflow: hidden;
  
  @include respond-down(md) {
    width: 100%;
  }
}

.sidebar-header {
  padding: $spacing-lg;
  border-bottom: 1px solid $color-border-light;
}

.sidebar-title {
  font-size: $font-size-md;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
}

.category-menu {
  border: none;
  
  :deep(.el-menu-item) {
    height: 48px;
    line-height: 48px;
    
    &.is-active {
      background-color: $color-bg-active;
      color: $color-primary;
    }
  }
}

.category-count {
  margin-left: auto;
  font-size: $font-size-xs;
  color: $color-text-placeholder;
}

// 右侧内容区
.main-content {
  flex: 1;
  min-width: 0;
}

// 筛选栏
.filter-bar {
  display: flex;
  gap: $spacing-md;
  margin-bottom: $spacing-xl;
  flex-wrap: wrap;
  
  @include respond-down(sm) {
    flex-direction: column;
  }
}

.search-input {
  flex: 1;
  min-width: 300px;
  
  @include respond-down(sm) {
    min-width: 100%;
  }
}

.filter-options {
  display: flex;
  gap: $spacing-md;
  
  @include respond-down(sm) {
    width: 100%;
  }
}

.filter-select {
  width: 140px;
  
  @include respond-down(sm) {
    flex: 1;
  }
}

// 花卉列表
.flower-list {
  min-height: 400px;
}

.flower-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: $spacing-lg;
  
  @include respond-down(lg) {
    grid-template-columns: repeat(2, 1fr);
  }
  
  @include respond-down(sm) {
    grid-template-columns: 1fr;
  }
}

// 分页
.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: $spacing-3xl;
}
</style>
