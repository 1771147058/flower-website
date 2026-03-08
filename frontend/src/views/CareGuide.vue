<template>
  <div class="care-guide-page">
    <div class="page-header">
      <h1 class="page-title">养护指南</h1>
      <p class="page-desc">专业的花卉养护知识，让您的花卉茁壮成长</p>
    </div>

    <!-- 季节筛选 -->
    <div class="season-filter">
      <el-radio-group v-model="selectedSeason" @change="handleSeasonChange">
        <el-radio-button value="">全部</el-radio-button>
        <el-radio-button value="spring">春季</el-radio-button>
        <el-radio-button value="summer">夏季</el-radio-button>
        <el-radio-button value="autumn">秋季</el-radio-button>
        <el-radio-button value="winter">冬季</el-radio-button>
      </el-radio-group>
    </div>

    <!-- 指南列表 -->
    <div v-loading="loading" class="guide-list">
      <div v-if="guides.length > 0" class="guide-grid">
        <div
          v-for="guide in guides"
          :key="guide.id"
          class="guide-card"
          @click="handleGuideClick(guide)"
        >
          <div class="guide-icon">
            <el-icon :size="40"><component :is="getSeasonIcon(guide.season)" /></el-icon>
          </div>
          <div class="guide-content">
            <h3 class="guide-title">{{ guide.title }}</h3>
            <p class="guide-desc">{{ guide.description }}</p>
            <div class="guide-meta">
              <el-tag size="small" :type="getSeasonType(guide.season)">
                {{ getSeasonText(guide.season) }}
              </el-tag>
              <span class="view-count">
                <el-icon><View /></el-icon>
                {{ guide.viewCount || 0 }}
              </span>
            </div>
          </div>
        </div>
      </div>
      
      <el-empty v-else-if="!loading" description="暂无养护指南" />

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
import { useRouter } from 'vue-router'
import { View, Sunny, Cloudy, Drizzling, Moon } from '@element-plus/icons-vue'
import { getCareGuideList } from '@/api/careGuide'

const router = useRouter()

// 状态
const loading = ref(false)
const guides = ref([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(12)
const selectedSeason = ref('')

// 季节图标映射
const seasonIcons = {
  spring: Sunny,
  summer: Cloudy,
  autumn: Drizzling,
  winter: Moon,
}

// 季节文本映射
const seasonTexts = {
  spring: '春季',
  summer: '夏季',
  autumn: '秋季',
  winter: '冬季',
}

// 季节标签类型
const seasonTypes = {
  spring: 'success',
  summer: 'warning',
  autumn: 'info',
  winter: 'primary',
}

// 获取季节图标
const getSeasonIcon = (season) => seasonIcons[season] || Sunny

// 获取季节文本
const getSeasonText = (season) => seasonTexts[season] || '未知'

// 获取季节标签类型
const getSeasonType = (season) => seasonTypes[season] || 'info'

// 获取指南列表
const fetchGuides = async () => {
  loading.value = true
  try {
    const result = await getCareGuideList({
      page: currentPage.value,
      size: pageSize.value,
      season: selectedSeason.value || undefined,
    })
    guides.value = result.records || result || []
    total.value = result.total || 0
  } catch (error) {
    console.error('Fetch guides error:', error)
  } finally {
    loading.value = false
  }
}

// 季节变化
const handleSeasonChange = () => {
  currentPage.value = 1
  fetchGuides()
}

// 点击指南
const handleGuideClick = (guide) => {
  router.push(`/care-guide/${guide.id}`)
}

// 分页变化
const handlePageChange = () => {
  fetchGuides()
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

onMounted(() => {
  fetchGuides()
})
</script>

<style lang="scss" scoped>
.care-guide-page {
  min-height: 100vh;
}

.page-header {
  text-align: center;
  margin-bottom: $spacing-2xl;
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

.season-filter {
  display: flex;
  justify-content: center;
  margin-bottom: $spacing-2xl;
}

.guide-list {
  min-height: 400px;
}

.guide-grid {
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

.guide-card {
  display: flex;
  gap: $spacing-lg;
  padding: $spacing-lg;
  background: $color-bg-card;
  border-radius: $border-radius-md;
  box-shadow: $shadow-sm;
  cursor: pointer;
  transition: all $transition-fast;
  
  &:hover {
    box-shadow: $shadow-md;
    transform: translateY(-2px);
  }
}

.guide-icon {
  width: 80px;
  height: 80px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: $color-primary-bg;
  border-radius: $border-radius-md;
  color: $color-primary;
  flex-shrink: 0;
}

.guide-content {
  flex: 1;
  min-width: 0;
}

.guide-title {
  font-size: $font-size-md;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
  margin-bottom: $spacing-sm;
  
  @include text-ellipsis(1);
}

.guide-desc {
  font-size: $font-size-sm;
  color: $color-text-secondary;
  line-height: 1.5;
  margin-bottom: $spacing-sm;
  
  @include text-ellipsis(2);
}

.guide-meta {
  display: flex;
  align-items: center;
  gap: $spacing-md;
}

.view-count {
  display: flex;
  align-items: center;
  gap: $spacing-xs;
  font-size: $font-size-xs;
  color: $color-text-placeholder;
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: $spacing-2xl;
}
</style>
