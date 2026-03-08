<template>
  <div class="article-detail-page">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/articles' }">资讯文章</el-breadcrumb-item>
      <el-breadcrumb-item>{{ article.title }}</el-breadcrumb-item>
    </el-breadcrumb>

    <div v-loading="loading" class="detail-content">
      <!-- 文章头部 -->
      <div class="article-header">
        <h1 class="article-title">{{ article.title }}</h1>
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
            {{ article.viewCount || 0 }} 阅读
          </span>
        </div>
      </div>

      <!-- 文章封面 -->
      <div v-if="article.cover" class="article-cover">
        <el-image :src="article.cover" :alt="article.title" fit="cover" />
      </div>

      <!-- 文章内容 -->
      <div class="article-body" v-html="article.content"></div>

      <!-- 相关推荐 -->
      <div v-if="relatedArticles.length > 0" class="related-section">
        <h3 class="section-title">相关推荐</h3>
        <div class="related-list">
          <div
            v-for="item in relatedArticles"
            :key="item.id"
            class="related-item"
            @click="handleRelatedClick(item)"
          >
            <img v-if="item.cover" :src="item.cover" :alt="item.title" />
            <div class="related-info">
              <h4>{{ item.title }}</h4>
              <span>{{ formatDate(item.createTime) }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { User, Calendar, View } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import { getArticleDetail, getRelatedArticles } from '@/api/article'

const route = useRoute()
const router = useRouter()

// 状态
const loading = ref(false)
const article = ref({})
const relatedArticles = ref([])

// 格式化日期
const formatDate = (date) => dayjs(date).format('YYYY-MM-DD')

// 获取文章详情
const fetchArticleDetail = async () => {
  loading.value = true
  try {
    const result = await getArticleDetail(route.params.id)
    article.value = result
    
    // 获取相关文章
    fetchRelatedArticles()
  } catch (error) {
    console.error('Fetch article detail error:', error)
  } finally {
    loading.value = false
  }
}

// 获取相关文章
const fetchRelatedArticles = async () => {
  try {
    const result = await getRelatedArticles(route.params.id, 4)
    relatedArticles.value = result || []
  } catch (error) {
    console.error('Fetch related articles error:', error)
  }
}

// 点击相关文章
const handleRelatedClick = (item) => {
  router.push(`/articles/${item.id}`)
  window.scrollTo({ top: 0 })
}

onMounted(() => {
  fetchArticleDetail()
})
</script>

<style lang="scss" scoped>
.article-detail-page {
  min-height: 100vh;
}

.breadcrumb {
  margin-bottom: $spacing-xl;
}

.detail-content {
  background: $color-bg-card;
  border-radius: $border-radius-md;
  padding: $spacing-xl;
}

// 文章头部
.article-header {
  margin-bottom: $spacing-xl;
}

.article-title {
  font-size: $font-size-2xl;
  font-weight: $font-weight-bold;
  color: $color-text-primary;
  margin-bottom: $spacing-md;
}

.article-meta {
  display: flex;
  align-items: center;
  gap: $spacing-xl;
  font-size: $font-size-sm;
  color: $color-text-secondary;
}

.author,
.date,
.views {
  display: flex;
  align-items: center;
  gap: $spacing-xs;
}

// 文章封面
.article-cover {
  margin-bottom: $spacing-xl;
  border-radius: $border-radius-md;
  overflow: hidden;
  
  .el-image {
    width: 100%;
    max-height: 400px;
  }
}

// 文章内容
.article-body {
  font-size: $font-size-base;
  line-height: 1.8;
  color: $color-text-regular;
  
  :deep(h1),
  :deep(h2),
  :deep(h3) {
    margin: $spacing-xl 0 $spacing-md;
    color: $color-text-primary;
  }
  
  :deep(p) {
    margin-bottom: $spacing-md;
  }
  
  :deep(img) {
    max-width: 100%;
    border-radius: $border-radius-sm;
  }
  
  :deep(ul),
  :deep(ol) {
    padding-left: $spacing-xl;
    margin-bottom: $spacing-md;
  }
  
  :deep(blockquote) {
    padding: $spacing-md $spacing-lg;
    background: $color-bg-page;
    border-left: 4px solid $color-primary;
    margin-bottom: $spacing-md;
  }
}

// 相关推荐
.related-section {
  margin-top: $spacing-2xl;
  padding-top: $spacing-xl;
  border-top: 1px solid $color-border-light;
}

.section-title {
  font-size: $font-size-lg;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
  margin-bottom: $spacing-lg;
}

.related-list {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: $spacing-md;
  
  @include respond-down(md) {
    grid-template-columns: repeat(2, 1fr);
  }
  
  @include respond-down(sm) {
    grid-template-columns: 1fr;
  }
}

.related-item {
  cursor: pointer;
  transition: transform $transition-fast;
  
  &:hover {
    transform: translateY(-2px);
  }
  
  img {
    width: 100%;
    height: 120px;
    object-fit: cover;
    border-radius: $border-radius-sm;
    margin-bottom: $spacing-sm;
  }
}

.related-info {
  h4 {
    font-size: $font-size-sm;
    color: $color-text-primary;
    margin-bottom: $spacing-xs;
    
    @include text-ellipsis(2);
  }
  
  span {
    font-size: $font-size-xs;
    color: $color-text-placeholder;
  }
}
</style>
