<template>
  <div class="category-nav">
    <div class="category-scroll">
      <div
        v-for="category in categories"
        :key="category.id"
        class="category-item"
        :class="{ 'is-active': activeCategory === category.id }"
        @click="handleSelect(category)"
      >
        <div class="category-icon">
          <el-icon :size="24"><Cherry /></el-icon>
        </div>
        <div class="category-info">
          <h4 class="category-name">{{ category.name }}</h4>
          <span class="category-count">{{ category.flowerCount || 0 }}种</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { Cherry } from '@element-plus/icons-vue'

const props = defineProps({
  categories: {
    type: Array,
    default: () => [],
  },
})

const router = useRouter()

// 当前激活分类
const activeCategory = ref(null)

// 选择分类
const handleSelect = (category) => {
  activeCategory.value = category.id
  router.push(`/flowers?category=${category.id}`)
}
</script>

<style lang="scss" scoped>
.category-nav {
  overflow-x: auto;
  -webkit-overflow-scrolling: touch;
  
  &::-webkit-scrollbar {
    display: none;
  }
}

.category-scroll {
  display: flex;
  gap: $spacing-lg;
  padding: $spacing-sm 0;
  
  @include respond-down(sm) {
    gap: $spacing-md;
  }
}

.category-item {
  flex-shrink: 0;
  display: flex;
  align-items: center;
  gap: $spacing-md;
  padding: $spacing-md $spacing-lg;
  background: $color-bg-card;
  border-radius: $border-radius-md;
  box-shadow: $shadow-sm;
  cursor: pointer;
  transition: all $transition-fast;
  
  &:hover {
    box-shadow: $shadow-md;
    transform: translateY(-2px);
  }
  
  &.is-active {
    background: $color-primary;
    color: $color-bg-card;
    
    .category-icon {
      background: rgba($color-bg-card, 0.2);
      color: $color-bg-card;
    }
    
    .category-count {
      color: rgba($color-bg-card, 0.8);
    }
  }
}

.category-icon {
  width: 48px;
  height: 48px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: $color-primary-bg;
  border-radius: $border-radius-sm;
  color: $color-primary;
}

.category-info {
  min-width: 80px;
}

.category-name {
  font-size: $font-size-base;
  font-weight: $font-weight-medium;
  margin-bottom: $spacing-xs;
}

.category-count {
  font-size: $font-size-xs;
  color: $color-text-placeholder;
}
</style>
