<template>
  <div class="search-bar">
    <el-input
      v-model="searchKeyword"
      :placeholder="placeholder"
      :prefix-icon="Search"
      size="large"
      clearable
      class="search-input"
      @keyup.enter="handleSearch"
    >
      <template #append>
        <el-button type="primary" :icon="Search" @click="handleSearch">
          搜索
        </el-button>
      </template>
    </el-input>

    <!-- 热门搜索 -->
    <div v-if="showHotKeywords && hotKeywords.length > 0" class="hot-keywords">
      <span class="hot-label">热门搜索：</span>
      <div class="keywords-list">
        <span
          v-for="(keyword, index) in hotKeywords"
          :key="index"
          class="keyword-item"
          @click="handleKeywordClick(keyword)"
        >
          {{ keyword }}
        </span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { Search } from '@element-plus/icons-vue'

const props = defineProps({
  placeholder: {
    type: String,
    default: '搜索花卉名称、别名、科属...',
  },
  showHotKeywords: {
    type: Boolean,
    default: true,
  },
  hotKeywords: {
    type: Array,
    default: () => ['玫瑰', '兰花', '多肉', '百合', '向日葵', '茉莉'],
  },
})

const emit = defineEmits(['search'])

const router = useRouter()

const searchKeyword = ref('')

// 搜索
const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    emit('search', searchKeyword.value.trim())
    router.push(`/search?keyword=${encodeURIComponent(searchKeyword.value.trim())}`)
  }
}

// 点击关键词
const handleKeywordClick = (keyword) => {
  searchKeyword.value = keyword
  handleSearch()
}
</script>

<style lang="scss" scoped>
.search-bar {
  width: 100%;
}

.search-input {
  :deep(.el-input__wrapper) {
    border-radius: $border-radius-lg;
  }
  
  :deep(.el-input-group__append) {
    background: $color-primary;
    border-color: $color-primary;
    color: $color-bg-card;
    
    .el-button {
      background: transparent;
      border: none;
      color: $color-bg-card;
      
      &:hover {
        background: rgba($color-bg-card, 0.1);
      }
    }
  }
}

.hot-keywords {
  display: flex;
  align-items: center;
  gap: $spacing-sm;
  margin-top: $spacing-md;
  flex-wrap: wrap;
}

.hot-label {
  font-size: $font-size-sm;
  color: $color-text-secondary;
}

.keywords-list {
  display: flex;
  align-items: center;
  gap: $spacing-sm;
  flex-wrap: wrap;
}

.keyword-item {
  font-size: $font-size-sm;
  color: $color-text-regular;
  padding: $spacing-xs $spacing-sm;
  background: $color-bg-page;
  border-radius: $border-radius-sm;
  cursor: pointer;
  transition: all $transition-fast;
  
  &:hover {
    background: $color-primary-bg;
    color: $color-primary;
  }
}
</style>
