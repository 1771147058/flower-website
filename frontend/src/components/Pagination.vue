<template>
  <div class="pagination-component">
    <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      :total="total"
      :page-sizes="pageSizes"
      :layout="layout"
      :background="background"
      @size-change="handleSizeChange"
      @current-change="handlePageChange"
    />
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  page: {
    type: Number,
    default: 1,
  },
  size: {
    type: Number,
    default: 10,
  },
  total: {
    type: Number,
    default: 0,
  },
  pageSizes: {
    type: Array,
    default: () => [10, 20, 50, 100],
  },
  layout: {
    type: String,
    default: 'total, sizes, prev, pager, next, jumper',
  },
  background: {
    type: Boolean,
    default: true,
  },
})

const emit = defineEmits(['update:page', 'update:size', 'change'])

const currentPage = computed({
  get: () => props.page,
  set: (val) => emit('update:page', val),
})

const pageSize = computed({
  get: () => props.size,
  set: (val) => emit('update:size', val),
})

// 页码大小变化
const handleSizeChange = (size) => {
  emit('change', { page: 1, size })
}

// 页码变化
const handlePageChange = (page) => {
  emit('change', { page, size: props.size })
  
  // 滚动到顶部
  window.scrollTo({ top: 0, behavior: 'smooth' })
}
</script>

<style lang="scss" scoped>
.pagination-component {
  display: flex;
  justify-content: center;
  margin-top: $spacing-xl;
  
  :deep(.el-pagination) {
    .el-pager li {
      &.is-active {
        background: $color-primary;
        color: $color-bg-card;
      }
    }
  }
}
</style>
