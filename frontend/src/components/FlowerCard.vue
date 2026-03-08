<template>
  <div class="flower-card" @click="handleClick">
    <!-- 图片 -->
    <div class="card-image">
      <img
        :src="flower.image || defaultImage"
        :alt="flower.name"
        @error="handleImageError"
      />
      <div class="card-overlay">
        <el-button
          type="primary"
          circle
          :icon="isFavorited ? StarFilled : Star"
          :class="{ 'is-favorited': isFavorited }"
          @click.stop="handleFavorite"
        />
      </div>
      <div v-if="flower.difficulty" class="difficulty-badge" :class="difficultyClass">
        {{ difficultyText }}
      </div>
    </div>

    <!-- 内容 -->
    <div class="card-content">
      <h3 class="card-title">{{ flower.name }}</h3>
      <p class="card-desc">{{ flower.alias || flower.description }}</p>
      
      <div class="card-meta">
        <span class="meta-item">
          <el-icon><View /></el-icon>
          {{ flower.viewCount || 0 }}
        </span>
        <span class="meta-item">
          <el-icon><Star /></el-icon>
          {{ flower.favoriteCount || 0 }}
        </span>
        <span v-if="flower.categoryName" class="meta-item category">
          <el-icon><Cherry /></el-icon>
          {{ flower.categoryName }}
        </span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { View, Star, StarFilled, Cherry } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import { toggleFavorite } from '@/api/favorite'

const props = defineProps({
  flower: {
    type: Object,
    required: true,
  },
})

const router = useRouter()
const userStore = useUserStore()

// 默认图片 (使用本地占位图)
const defaultImage = '/images/flower-placeholder.png'

// 是否已收藏
const isFavorited = ref(props.flower.isFavorited || false)

// 图片加载错误
const handleImageError = (e) => {
  e.target.src = 'data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMzAwIiBoZWlnaHQ9IjIwMCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMTAwJSIgaGVpZ2h0PSIxMDAlIiBmaWxsPSIjZjVmNWY1Ii8+PHRleHQgeD0iNTAlIiB5PSI1MCUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxNiIgZmlsbD0iIzk5OSIgdGV4dC1hbmNob3I9Im1pZGRsZSIgZHk9Ii4zZW0iPuWuoeafpeWbveWkp+WbveWklTwvdGV4dD48L3N2Zz4='
}

// 难度文本
const difficultyText = computed(() => {
  const difficultyMap = {
    1: '简单',
    2: '较易',
    3: '中等',
    4: '较难',
    5: '困难',
  }
  return difficultyMap[props.flower.difficulty] || ''
})

// 难度样式类
const difficultyClass = computed(() => {
  const difficulty = props.flower.difficulty
  if (difficulty <= 2) return 'easy'
  if (difficulty <= 3) return 'medium'
  return 'hard'
})

// 点击卡片
const handleClick = () => {
  router.push(`/flowers/${props.flower.id}`)
}

// 收藏/取消收藏
const handleFavorite = async () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  
  try {
    await toggleFavorite(props.flower.id)
    isFavorited.value = !isFavorited.value
    ElMessage.success(isFavorited.value ? '收藏成功' : '取消收藏')
  } catch (error) {
    console.error('Favorite error:', error)
  }
}
</script>

<style lang="scss" scoped>
.flower-card {
  background: $color-bg-card;
  border-radius: $border-radius-md;
  overflow: hidden;
  box-shadow: $shadow-sm;
  cursor: pointer;
  transition: all $transition-base;
  
  &:hover {
    box-shadow: $shadow-lg;
    transform: translateY(-4px);
    
    .card-image img {
      transform: scale(1.05);
    }
    
    .card-overlay {
      opacity: 1;
    }
  }
}

.card-image {
  position: relative;
  width: 100%;
  height: 200px;
  overflow: hidden;
  
  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    transition: transform $transition-base;
  }
}

.card-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.3);
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity $transition-fast;
  
  .el-button {
    background: rgba($color-bg-card, 0.9);
    border-color: transparent;
    color: $color-text-secondary;
    
    &:hover {
      background: $color-bg-card;
      color: $color-primary;
    }
    
    &.is-favorited {
      color: $color-warning;
    }
  }
}

.difficulty-badge {
  position: absolute;
  top: $spacing-sm;
  right: $spacing-sm;
  padding: $spacing-xs $spacing-sm;
  font-size: $font-size-xs;
  border-radius: $border-radius-sm;
  color: $color-bg-card;
  
  &.easy {
    background: $color-success;
  }
  
  &.medium {
    background: $color-warning;
  }
  
  &.hard {
    background: $color-danger;
  }
}

.card-content {
  padding: $spacing-md;
}

.card-title {
  font-size: $font-size-md;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
  margin-bottom: $spacing-xs;
  
  @include text-ellipsis(1);
}

.card-desc {
  font-size: $font-size-sm;
  color: $color-text-secondary;
  line-height: 1.5;
  margin-bottom: $spacing-sm;
  
  @include text-ellipsis(2);
}

.card-meta {
  display: flex;
  align-items: center;
  gap: $spacing-md;
  font-size: $font-size-xs;
  color: $color-text-placeholder;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: $spacing-xs;
  
  &.category {
    margin-left: auto;
    color: $color-primary;
  }
}
</style>
