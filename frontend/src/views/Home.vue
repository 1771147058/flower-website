<template>
  <div class="home-page">
    <!-- 轮播图 -->
    <section class="banner-section">
      <Banner :banners="banners" />
    </section>

    <!-- 快捷入口 -->
    <section class="quick-entry-section">
      <div class="container">
        <div class="quick-entry-grid">
          <div
            v-for="entry in quickEntries"
            :key="entry.id"
            class="quick-entry-item"
            @click="handleEntryClick(entry)"
          >
            <div class="entry-icon" :style="{ backgroundColor: entry.color }">
              <el-icon :size="32"><component :is="entry.icon" /></el-icon>
            </div>
            <div class="entry-info">
              <h3 class="entry-title">{{ entry.title }}</h3>
              <p class="entry-desc">{{ entry.description }}</p>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 热门花卉 -->
    <section class="hot-flowers-section">
      <div class="container">
        <div class="section-header">
          <h2 class="section-title">
            <el-icon><TrendCharts /></el-icon>
            热门花卉
          </h2>
          <router-link to="/flowers" class="view-more">
            查看更多
            <el-icon><ArrowRight /></el-icon>
          </router-link>
        </div>
        
        <div v-loading="loading" class="flower-grid">
          <FlowerCard
            v-for="flower in hotFlowers"
            :key="flower.id"
            :flower="flower"
          />
        </div>
        
        <el-empty v-if="!loading && hotFlowers.length === 0" description="暂无热门花卉" />
      </div>
    </section>

    <!-- 分类导航 -->
    <section class="category-section">
      <div class="container">
        <div class="section-header">
          <h2 class="section-title">
            <el-icon><Grid /></el-icon>
            花卉分类
          </h2>
        </div>
        
        <CategoryNav :categories="categories" />
      </div>
    </section>

    <!-- 最新资讯 -->
    <section class="latest-articles-section">
      <div class="container">
        <div class="section-header">
          <h2 class="section-title">
            <el-icon><Document /></el-icon>
            最新资讯
          </h2>
          <router-link to="/articles" class="view-more">
            查看更多
            <el-icon><ArrowRight /></el-icon>
          </router-link>
        </div>
        
        <div v-loading="articlesLoading" class="article-list">
          <div
            v-for="article in latestArticles"
            :key="article.id"
            class="article-item"
            @click="handleArticleClick(article)"
          >
            <img
              v-if="article.cover"
              :src="article.cover"
              :alt="article.title"
              class="article-cover"
            />
            <div class="article-content">
              <h3 class="article-title">{{ article.title }}</h3>
              <p class="article-summary">{{ article.summary }}</p>
              <div class="article-meta">
                <span class="article-date">{{ formatDate(article.createTime) }}</span>
                <span class="article-views">
                  <el-icon><View /></el-icon>
                  {{ article.viewCount || 0 }}
                </span>
              </div>
            </div>
          </div>
        </div>
        
        <el-empty v-if="!articlesLoading && latestArticles.length === 0" description="暂无资讯" />
      </div>
    </section>

    <!-- 养护指南推荐 -->
    <section class="care-guide-section">
      <div class="container">
        <div class="section-header">
          <h2 class="section-title">
            <el-icon><Reading /></el-icon>
            养护指南
          </h2>
          <router-link to="/care-guide" class="view-more">
            查看更多
            <el-icon><ArrowRight /></el-icon>
          </router-link>
        </div>
        
        <div class="guide-grid">
          <div
            v-for="guide in careGuides"
            :key="guide.id"
            class="guide-card"
            @click="handleGuideClick(guide)"
          >
            <div class="guide-icon">
              <el-icon :size="40"><component :is="guide.icon" /></el-icon>
            </div>
            <h3 class="guide-title">{{ guide.title }}</h3>
            <p class="guide-desc">{{ guide.description }}</p>
          </div>
        </div>
      </div>
    </section>

    <!-- 统计数据 -->
    <section class="statistics-section">
      <div class="container">
        <div class="statistics-grid">
          <div class="stat-item">
            <div class="stat-number">{{ statistics.flowerCount || 0 }}</div>
            <div class="stat-label">花卉品种</div>
          </div>
          <div class="stat-item">
            <div class="stat-number">{{ statistics.userCount || 0 }}</div>
            <div class="stat-label">注册用户</div>
          </div>
          <div class="stat-item">
            <div class="stat-number">{{ statistics.articleCount || 0 }}</div>
            <div class="stat-label">养护文章</div>
          </div>
          <div class="stat-item">
            <div class="stat-number">{{ statistics.viewCount || 0 }}</div>
            <div class="stat-label">累计访问</div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { TrendCharts, ArrowRight, Grid, Document, View, Reading, Sunny, Cloudy, Drizzling, Moon } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import Banner from '@/components/Banner.vue'
import FlowerCard from '@/components/FlowerCard.vue'
import CategoryNav from '@/components/CategoryNav.vue'
import { getBannerList, getHotFlowers, getLatestArticles, getStatistics } from '@/api/home'
import { getCategoryList } from '@/api/category'
import { getCareGuideList } from '@/api/careGuide'

const router = useRouter()

// 状态
const loading = ref(false)
const articlesLoading = ref(false)
const banners = ref([])
const hotFlowers = ref([])
const categories = ref([])
const latestArticles = ref([])
const careGuides = ref([])
const statistics = ref({})

// 快捷入口
const quickEntries = ref([
  {
    id: 1,
    title: '花卉百科',
    description: '探索花卉世界',
    icon: 'Cherry',
    color: '#E8F5E9',
    path: '/flowers',
  },
  {
    id: 2,
    title: '养护指南',
    description: '专业养护知识',
    icon: 'Reading',
    color: '#FFF3E0',
    path: '/care-guide',
  },
  {
    id: 3,
    title: '春季花卉',
    description: '当季推荐',
    icon: 'Sunny',
    color: '#E3F2FD',
    path: '/flowers?season=spring',
  },
  {
    id: 4,
    title: '多肉植物',
    description: '萌宠绿植',
    icon: 'Cherry',
    color: '#FCE4EC',
    path: '/flowers?category=succulent',
  },
])

// 养护指南图标映射
const guideIcons = {
  spring: Sunny,
  summer: Cloudy,
  autumn: Drizzling,
  winter: Moon,
}

// 格式化日期
const formatDate = (date) => {
  return dayjs(date).format('YYYY-MM-DD')
}

// 获取首页数据
const fetchHomeData = async () => {
  loading.value = true
  try {
    // 并行请求
    const [bannersRes, flowersRes, categoriesRes, articlesRes, statsRes, guidesRes] = await Promise.all([
      getBannerList(),
      getHotFlowers(8),
      getCategoryList(),
      getLatestArticles(5),
      getStatistics(),
      getCareGuideList({ page: 1, size: 4 }),
    ])
    
    banners.value = bannersRes || []
    hotFlowers.value = flowersRes || []
    categories.value = categoriesRes || []
    latestArticles.value = articlesRes || []
    statistics.value = statsRes || {}
    
    // 处理养护指南
    if (guidesRes && guidesRes.records) {
      careGuides.value = guidesRes.records.map(item => ({
        ...item,
        icon: guideIcons[item.season] || Reading,
      }))
    }
  } catch (error) {
    console.error('Fetch home data error:', error)
  } finally {
    loading.value = false
  }
}

// 点击快捷入口
const handleEntryClick = (entry) => {
  router.push(entry.path)
}

// 点击文章
const handleArticleClick = (article) => {
  router.push(`/articles/${article.id}`)
}

// 点击养护指南
const handleGuideClick = (guide) => {
  router.push(`/care-guide/${guide.id}`)
}

onMounted(() => {
  fetchHomeData()
})
</script>

<style lang="scss" scoped>
.home-page {
  min-height: 100vh;
}

// 轮播图区域
.banner-section {
  margin-bottom: $spacing-3xl;
}

// 快捷入口
.quick-entry-section {
  margin-bottom: $spacing-3xl;
}

.quick-entry-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: $spacing-lg;
  
  @include respond-down(md) {
    grid-template-columns: repeat(2, 1fr);
  }
  
  @include respond-down(sm) {
    grid-template-columns: 1fr;
  }
}

.quick-entry-item {
  display: flex;
  align-items: center;
  gap: $spacing-md;
  padding: $spacing-lg;
  background: $color-bg-card;
  border-radius: $border-radius-md;
  box-shadow: $shadow-sm;
  cursor: pointer;
  transition: all $transition-base;
  
  &:hover {
    box-shadow: $shadow-md;
    transform: translateY(-4px);
  }
}

.entry-icon {
  width: 64px;
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: $border-radius-md;
  color: $color-primary;
  flex-shrink: 0;
}

.entry-info {
  flex: 1;
}

.entry-title {
  font-size: $font-size-md;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
  margin-bottom: $spacing-xs;
}

.entry-desc {
  font-size: $font-size-sm;
  color: $color-text-secondary;
}

// 通用区块样式
.section-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: $spacing-xl;
}

.section-title {
  display: flex;
  align-items: center;
  gap: $spacing-sm;
  font-size: $font-size-2xl;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
  
  .el-icon {
    color: $color-primary;
  }
}

.view-more {
  display: flex;
  align-items: center;
  gap: $spacing-xs;
  font-size: $font-size-base;
  color: $color-primary;
  text-decoration: none;
  transition: color $transition-fast;
  
  &:hover {
    color: $color-primary-light;
  }
}

// 热门花卉
.hot-flowers-section {
  margin-bottom: $spacing-3xl;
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

// 分类导航
.category-section {
  margin-bottom: $spacing-3xl;
  padding: $spacing-3xl 0;
  background: $color-primary-bg;
}

// 最新资讯
.latest-articles-section {
  margin-bottom: $spacing-3xl;
}

.article-list {
  display: flex;
  flex-direction: column;
  gap: $spacing-lg;
}

.article-item {
  display: flex;
  gap: $spacing-lg;
  padding: $spacing-lg;
  background: $color-bg-card;
  border-radius: $border-radius-md;
  box-shadow: $shadow-sm;
  cursor: pointer;
  transition: all $transition-base;
  
  &:hover {
    box-shadow: $shadow-md;
    transform: translateX(4px);
  }
  
  @include respond-down(sm) {
    flex-direction: column;
  }
}

.article-cover {
  width: 200px;
  height: 120px;
  object-fit: cover;
  border-radius: $border-radius-sm;
  flex-shrink: 0;
  
  @include respond-down(sm) {
    width: 100%;
    height: 180px;
  }
}

.article-content {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.article-title {
  font-size: $font-size-lg;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
  margin-bottom: $spacing-sm;
  
  @include text-ellipsis(1);
}

.article-summary {
  flex: 1;
  font-size: $font-size-base;
  color: $color-text-secondary;
  line-height: 1.6;
  
  @include text-ellipsis(2);
}

.article-meta {
  display: flex;
  align-items: center;
  gap: $spacing-lg;
  font-size: $font-size-sm;
  color: $color-text-placeholder;
}

.article-views {
  display: flex;
  align-items: center;
  gap: $spacing-xs;
}

// 养护指南
.care-guide-section {
  margin-bottom: $spacing-3xl;
}

.guide-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: $spacing-lg;
  
  @include respond-down(md) {
    grid-template-columns: repeat(2, 1fr);
  }
  
  @include respond-down(sm) {
    grid-template-columns: 1fr;
  }
}

.guide-card {
  padding: $spacing-xl;
  background: $color-bg-card;
  border-radius: $border-radius-md;
  box-shadow: $shadow-sm;
  text-align: center;
  cursor: pointer;
  transition: all $transition-base;
  
  &:hover {
    box-shadow: $shadow-md;
    transform: translateY(-4px);
  }
}

.guide-icon {
  width: 80px;
  height: 80px;
  margin: 0 auto $spacing-md;
  display: flex;
  align-items: center;
  justify-content: center;
  background: $color-primary-bg;
  border-radius: $border-radius-full;
  color: $color-primary;
}

.guide-title {
  font-size: $font-size-md;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
  margin-bottom: $spacing-sm;
}

.guide-desc {
  font-size: $font-size-sm;
  color: $color-text-secondary;
  
  @include text-ellipsis(2);
}

// 统计数据
.statistics-section {
  padding: $spacing-3xl 0;
  background: $gradient-primary;
}

.statistics-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: $spacing-xl;
  
  @include respond-down(md) {
    grid-template-columns: repeat(2, 1fr);
  }
  
  @include respond-down(sm) {
    grid-template-columns: 1fr;
  }
}

.stat-item {
  text-align: center;
  color: $color-bg-card;
}

.stat-number {
  font-size: 48px;
  font-weight: $font-weight-bold;
  margin-bottom: $spacing-sm;
  
  @include respond-down(sm) {
    font-size: 36px;
  }
}

.stat-label {
  font-size: $font-size-md;
  opacity: 0.9;
}
</style>
