<template>
  <div class="my-comments-page">
    <div class="page-header">
      <h1 class="page-title">我的评论</h1>
      <p class="page-desc">您发表的所有评论</p>
    </div>

    <div v-loading="loading" class="comments-content">
      <div v-if="comments.length > 0" class="comment-list">
        <div v-for="comment in comments" :key="comment.id" class="comment-item">
          <div class="comment-header">
            <router-link :to="`/flowers/${comment.flowerId}`" class="flower-name">
              {{ comment.flowerName }}
            </router-link>
            <span class="comment-time">{{ formatDate(comment.createTime) }}</span>
          </div>
          <p class="comment-content">{{ comment.content }}</p>
          <div class="comment-actions">
            <el-button type="danger" text @click="handleDelete(comment)">
              删除
            </el-button>
          </div>
        </div>
      </div>
      
      <el-empty v-else-if="!loading" description="暂无评论" />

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
import { ElMessage, ElMessageBox } from 'element-plus'
import dayjs from 'dayjs'
import { getMyComments, deleteComment } from '@/api/comment'

// 状态
const loading = ref(false)
const comments = ref([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)

// 格式化日期
const formatDate = (date) => dayjs(date).format('YYYY-MM-DD HH:mm')

// 获取评论列表
const fetchComments = async () => {
  loading.value = true
  try {
    const result = await getMyComments({
      page: currentPage.value,
      size: pageSize.value,
    })
    comments.value = result.records || result || []
    total.value = result.total || 0
  } catch (error) {
    console.error('Fetch comments error:', error)
  } finally {
    loading.value = false
  }
}

// 删除评论
const handleDelete = async (comment) => {
  try {
    await ElMessageBox.confirm('确定要删除这条评论吗？', '提示', {
      type: 'warning',
    })
    await deleteComment(comment.id)
    ElMessage.success('删除成功')
    fetchComments()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('Delete comment error:', error)
    }
  }
}

// 分页变化
const handlePageChange = () => {
  fetchComments()
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

onMounted(() => {
  fetchComments()
})
</script>

<style lang="scss" scoped>
.my-comments-page {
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

.comments-content {
  min-height: 400px;
}

.comment-list {
  display: flex;
  flex-direction: column;
  gap: $spacing-md;
}

.comment-item {
  padding: $spacing-lg;
  background: $color-bg-card;
  border-radius: $border-radius-md;
  box-shadow: $shadow-sm;
}

.comment-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: $spacing-sm;
}

.flower-name {
  font-size: $font-size-base;
  font-weight: $font-weight-medium;
  color: $color-primary;
  text-decoration: none;
  
  &:hover {
    text-decoration: underline;
  }
}

.comment-time {
  font-size: $font-size-sm;
  color: $color-text-placeholder;
}

.comment-content {
  font-size: $font-size-base;
  color: $color-text-regular;
  line-height: 1.6;
  margin-bottom: $spacing-md;
}

.comment-actions {
  display: flex;
  justify-content: flex-end;
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: $spacing-2xl;
}
</style>
