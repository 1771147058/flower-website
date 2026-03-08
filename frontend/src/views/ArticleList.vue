<template>
  <div class="article-list-page">
    <div class="page-header">
      <h1 class="page-title">资讯文章</h1>
      <p class="page-desc">了解最新花卉资讯和养护知识</p>
    </div>

    <!-- 文章列表 -->
    <div v-loading="loading" class="article-list">
      <div v-if="articles.length > 0" class="article-items">
        <div
          v-for="article in articles"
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
              <span class="author">
                <el-icon><User /></el-icon>
                {{ article.authorName || '管理员' }}
              </span>
              <span class="date">
                <el-icon><Calendar /></el-icon>
                {{ formatDate(article.createTime) }}
              </span>
              <span class="views">
                <el-icon><View /></el-icon>
                {{ article.viewCount || 0 }}
              </span>
            </div>
          </div>
        </div>
      </div>
      
      <el-empty v-else-if="!loading" description="暂无文章" />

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
import { User, Calendar, View } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import { getArticleList } from '@/api/article'

const router = useRouter()

// 状态
const loading = ref(false)
const articles = ref([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)

// 格式化日期
const formatDate = (date) => dayjs(date).format('YYYY-MM-DD')

// 获取文章列表
const fetchArticles = async () => {
  loading.value = true
  try {
    const result = await getArticleList({
      page: currentPage.value,
      size: pageSize.value,
    })
    articles.value = result.records || result || []
    total.value = result.total || 0
  } catch (error) {
    console.error('Fetch articles error:', error)
  } finally {
    loading.value = false
  }
}

// 点击文章
const handleArticleClick = (article) => {
  router.push(`/articles/${article.id}`)
}

// 分页变化
const handlePageChange = () => {
  fetchArticles()
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

onMounted(() => {
  fetchArticles()
})
</script>

<style lang="scss" scoped>
.article-list-page {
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

.article-list {
  min-height: 400px;
}

.article-items {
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
  transition: all $transition-fast;
  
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
  margin-top: $spacing-md;
  font-size: $font-size-sm;
  color: $color-text-placeholder;
}

.author,
.date,
.views {
  display: flex;
  align-items: center;
  gap: $spacing-xs;
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: $spacing-2xl;
}
</style>
