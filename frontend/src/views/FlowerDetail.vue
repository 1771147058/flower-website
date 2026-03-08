<template>
  <div class="flower-detail-page">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/flowers' }">花卉百科</el-breadcrumb-item>
      <el-breadcrumb-item>{{ flower.name }}</el-breadcrumb-item>
    </el-breadcrumb>

    <div v-loading="loading" class="detail-content">
      <!-- 花卉基本信息 -->
      <div class="flower-header">
        <div class="flower-image">
          <el-image :src="flower.image" :alt="flower.name" fit="cover">
            <template #error>
              <div class="image-placeholder">
                <el-icon :size="48"><Picture /></el-icon>
              </div>
            </template>
          </el-image>
        </div>
        
        <div class="flower-info">
          <h1 class="flower-name">{{ flower.name }}</h1>
          <p v-if="flower.alias" class="flower-alias">别名：{{ flower.alias }}</p>
          
          <div class="info-tags">
            <el-tag v-if="flower.categoryName" type="primary">
              <el-icon><Cherry /></el-icon>
              {{ flower.categoryName }}
            </el-tag>
            <el-tag v-if="difficultyText" :type="difficultyType">
              难度：{{ difficultyText }}
            </el-tag>
            <el-tag v-if="flower.floweringPeriod" type="info">
              花期：{{ flower.floweringPeriod }}
            </el-tag>
          </div>
          
          <div class="info-stats">
            <div class="stat-item">
              <el-icon><View /></el-icon>
              <span>{{ flower.viewCount || 0 }} 浏览</span>
            </div>
            <div class="stat-item">
              <el-icon><Star /></el-icon>
              <span>{{ flower.favoriteCount || 0 }} 收藏</span>
            </div>
          </div>
          
          <div class="action-buttons">
            <el-button
              type="primary"
              :icon="isFavorited ? StarFilled : Star"
              @click="handleFavorite"
            >
              {{ isFavorited ? '已收藏' : '收藏' }}
            </el-button>
            <el-button :icon="Share">分享</el-button>
          </div>
        </div>
      </div>

      <!-- 详细信息标签页 -->
      <el-tabs v-model="activeTab" class="detail-tabs">
        <el-tab-pane label="基本信息" name="basic">
          <div class="info-section">
            <h3 class="section-title">基本信息</h3>
            <el-descriptions :column="2" border>
              <el-descriptions-item label="中文名">{{ flower.name }}</el-descriptions-item>
              <el-descriptions-item label="别名">{{ flower.alias || '暂无' }}</el-descriptions-item>
              <el-descriptions-item label="科属">{{ flower.family || '暂无' }}</el-descriptions-item>
              <el-descriptions-item label="分类">{{ flower.categoryName || '暂无' }}</el-descriptions-item>
              <el-descriptions-item label="原产地">{{ flower.origin || '暂无' }}</el-descriptions-item>
              <el-descriptions-item label="花期">{{ flower.floweringPeriod || '暂无' }}</el-descriptions-item>
              <el-descriptions-item label="养护难度">{{ difficultyText || '暂无' }}</el-descriptions-item>
              <el-descriptions-item label="适宜温度">{{ flower.temperature || '暂无' }}</el-descriptions-item>
            </el-descriptions>
          </div>
        </el-tab-pane>

        <el-tab-pane label="形态特征" name="morphology">
          <div class="info-section">
            <h3 class="section-title">形态特征</h3>
            <div class="content-text" v-html="flower.morphology || '暂无内容'"></div>
          </div>
        </el-tab-pane>

        <el-tab-pane label="生长习性" name="habits">
          <div class="info-section">
            <h3 class="section-title">生长习性</h3>
            <div class="content-text" v-html="flower.habits || '暂无内容'"></div>
          </div>
        </el-tab-pane>

        <el-tab-pane label="养护方法" name="care">
          <div class="info-section">
            <h3 class="section-title">养护方法</h3>
            <div class="content-text" v-html="flower.careMethod || '暂无内容'"></div>
          </div>
        </el-tab-pane>

        <el-tab-pane label="繁殖方式" name="propagation">
          <div class="info-section">
            <h3 class="section-title">繁殖方式</h3>
            <div class="content-text" v-html="flower.propagation || '暂无内容'"></div>
          </div>
        </el-tab-pane>
      </el-tabs>

      <!-- 评论区 -->
      <div class="comment-section">
        <h3 class="section-title">用户评论</h3>
        
        <!-- 发表评论 -->
        <div v-if="isLoggedIn" class="comment-form">
          <el-input
            v-model="commentContent"
            type="textarea"
            :rows="3"
            placeholder="写下你的评论..."
            maxlength="500"
            show-word-limit
          />
          <el-button type="primary" :loading="submitting" @click="submitComment">
            发表评论
          </el-button>
        </div>
        
        <div v-else class="login-tip">
          <router-link to="/login">登录</router-link> 后参与评论
        </div>

        <!-- 评论列表 -->
        <div class="comment-list">
          <div v-for="comment in comments" :key="comment.id" class="comment-item">
            <el-avatar :size="40" :src="comment.userAvatar">
              <el-icon><User /></el-icon>
            </el-avatar>
            <div class="comment-content">
              <div class="comment-header">
                <span class="user-name">{{ comment.userName }}</span>
                <span class="comment-time">{{ formatDate(comment.createTime) }}</span>
              </div>
              <p class="comment-text">{{ comment.content }}</p>
            </div>
          </div>
          
          <el-empty v-if="comments.length === 0" description="暂无评论" />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Picture, Cherry, View, Star, StarFilled, Share, User } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import { getFlowerDetail } from '@/api/flower'
import { toggleFavorite } from '@/api/favorite'
import { getCommentList, addComment } from '@/api/comment'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const userStore = useUserStore()

// 状态
const loading = ref(false)
const submitting = ref(false)
const flower = ref({})
const comments = ref([])
const activeTab = ref('basic')
const commentContent = ref('')
const isFavorited = ref(false)

// 是否登录
const isLoggedIn = computed(() => userStore.isLoggedIn)

// 难度文本
const difficultyText = computed(() => {
  const map = { 1: '简单', 2: '较易', 3: '中等', 4: '较难', 5: '困难' }
  return map[flower.value.difficulty] || ''
})

// 难度标签类型
const difficultyType = computed(() => {
  const d = flower.value.difficulty
  if (d <= 2) return 'success'
  if (d <= 3) return 'warning'
  return 'danger'
})

// 格式化日期
const formatDate = (date) => dayjs(date).format('YYYY-MM-DD HH:mm')

// 获取花卉详情
const fetchFlowerDetail = async () => {
  loading.value = true
  try {
    const result = await getFlowerDetail(route.params.id)
    flower.value = result
    isFavorited.value = result.isFavorited || false
  } catch (error) {
    console.error('Fetch flower detail error:', error)
  } finally {
    loading.value = false
  }
}

// 获取评论列表
const fetchComments = async () => {
  try {
    const result = await getCommentList({ flowerId: route.params.id })
    comments.value = result.records || result || []
  } catch (error) {
    console.error('Fetch comments error:', error)
  }
}

// 收藏/取消收藏
const handleFavorite = async () => {
  if (!isLoggedIn.value) {
    ElMessage.warning('请先登录')
    return
  }
  
  try {
    await toggleFavorite(flower.value.id)
    isFavorited.value = !isFavorited.value
    ElMessage.success(isFavorited.value ? '收藏成功' : '取消收藏')
  } catch (error) {
    console.error('Favorite error:', error)
  }
}

// 提交评论
const submitComment = async () => {
  if (!commentContent.value.trim()) {
    ElMessage.warning('请输入评论内容')
    return
  }
  
  submitting.value = true
  try {
    await addComment({
      flowerId: route.params.id,
      content: commentContent.value.trim(),
    })
    ElMessage.success('评论发表成功')
    commentContent.value = ''
    fetchComments()
  } catch (error) {
    console.error('Submit comment error:', error)
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  fetchFlowerDetail()
  fetchComments()
})
</script>

<style lang="scss" scoped>
.flower-detail-page {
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

// 花卉头部
.flower-header {
  display: flex;
  gap: $spacing-xl;
  margin-bottom: $spacing-2xl;
  
  @include respond-down(md) {
    flex-direction: column;
  }
}

.flower-image {
  width: 400px;
  height: 300px;
  flex-shrink: 0;
  border-radius: $border-radius-md;
  overflow: hidden;
  
  @include respond-down(md) {
    width: 100%;
    height: 250px;
  }
  
  .el-image {
    width: 100%;
    height: 100%;
  }
}

.image-placeholder {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  background: $color-bg-page;
  color: $color-text-placeholder;
}

.flower-info {
  flex: 1;
}

.flower-name {
  font-size: $font-size-2xl;
  font-weight: $font-weight-bold;
  color: $color-text-primary;
  margin-bottom: $spacing-sm;
}

.flower-alias {
  font-size: $font-size-base;
  color: $color-text-secondary;
  margin-bottom: $spacing-md;
}

.info-tags {
  display: flex;
  flex-wrap: wrap;
  gap: $spacing-sm;
  margin-bottom: $spacing-lg;
}

.info-stats {
  display: flex;
  gap: $spacing-xl;
  margin-bottom: $spacing-lg;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: $spacing-xs;
  font-size: $font-size-sm;
  color: $color-text-secondary;
}

.action-buttons {
  display: flex;
  gap: $spacing-md;
}

// 标签页
.detail-tabs {
  margin-bottom: $spacing-2xl;
}

.info-section {
  padding: $spacing-lg 0;
}

.section-title {
  font-size: $font-size-lg;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
  margin-bottom: $spacing-lg;
  padding-bottom: $spacing-md;
  border-bottom: 1px solid $color-border-light;
}

.content-text {
  font-size: $font-size-base;
  line-height: 1.8;
  color: $color-text-regular;
}

// 评论区
.comment-section {
  border-top: 1px solid $color-border-light;
  padding-top: $spacing-xl;
}

.comment-form {
  margin-bottom: $spacing-xl;
  
  .el-textarea {
    margin-bottom: $spacing-md;
  }
}

.login-tip {
  text-align: center;
  padding: $spacing-xl;
  background: $color-bg-page;
  border-radius: $border-radius-md;
  margin-bottom: $spacing-xl;
  
  a {
    color: $color-primary;
  }
}

.comment-list {
  display: flex;
  flex-direction: column;
  gap: $spacing-lg;
}

.comment-item {
  display: flex;
  gap: $spacing-md;
}

.comment-content {
  flex: 1;
}

.comment-header {
  display: flex;
  align-items: center;
  gap: $spacing-md;
  margin-bottom: $spacing-xs;
}

.user-name {
  font-weight: $font-weight-medium;
  color: $color-text-primary;
}

.comment-time {
  font-size: $font-size-xs;
  color: $color-text-placeholder;
}

.comment-text {
  font-size: $font-size-base;
  color: $color-text-regular;
  line-height: 1.6;
}
</style>
