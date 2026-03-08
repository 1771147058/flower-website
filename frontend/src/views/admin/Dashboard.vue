<template>
  <div class="dashboard-page">
    <div class="page-header">
      <h1 class="page-title">控制台</h1>
      <p class="page-desc">欢迎回来，管理员</p>
    </div>

    <!-- 统计卡片 -->
    <div class="stats-grid">
      <div v-for="stat in stats" :key="stat.key" class="stat-card">
        <div class="stat-icon" :style="{ background: stat.color }">
          <el-icon :size="32"><component :is="stat.icon" /></el-icon>
        </div>
        <div class="stat-info">
          <div class="stat-value">{{ stat.value }}</div>
          <div class="stat-label">{{ stat.label }}</div>
        </div>
      </div>
    </div>

    <!-- 快捷操作 -->
    <div class="quick-actions">
      <h3 class="section-title">快捷操作</h3>
      <div class="action-grid">
        <div
          v-for="action in quickActions"
          :key="action.path"
          class="action-card"
          @click="handleAction(action)"
        >
          <el-icon :size="24"><component :is="action.icon" /></el-icon>
          <span>{{ action.label }}</span>
        </div>
      </div>
    </div>

    <!-- 数据概览 -->
    <div class="data-overview">
      <el-row :gutter="20">
        <el-col :span="16">
          <el-card shadow="never">
            <template #header>
              <span>访问趋势</span>
            </template>
            <div class="chart-placeholder">
              <el-empty description="图表组件待集成" />
            </div>
          </el-card>
        </el-col>
        <el-col :span="8">
          <el-card shadow="never">
            <template #header>
              <span>最新动态</span>
            </template>
            <el-timeline>
              <el-timeline-item
                v-for="(item, index) in recentActivities"
                :key="index"
                :timestamp="item.time"
                placement="top"
              >
                {{ item.content }}
              </el-timeline-item>
            </el-timeline>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Cherry, User, Document, View, TrendCharts, Plus, Setting, Upload } from '@element-plus/icons-vue'
import { getStatistics } from '@/api/home'

const router = useRouter()

// 统计数据
const stats = ref([
  { key: 'flowers', label: '花卉总数', value: 0, icon: Cherry, color: '#67C23A' },
  { key: 'users', label: '注册用户', value: 0, icon: User, color: '#409EFF' },
  { key: 'articles', label: '文章数量', value: 0, icon: Document, color: '#E6A23C' },
  { key: 'views', label: '累计访问', value: 0, icon: View, color: '#F56C6C' },
])

// 快捷操作
const quickActions = ref([
  { label: '新增花卉', path: '/admin/flowers/create', icon: Plus },
  { label: '新增文章', path: '/admin/articles/create', icon: Document },
  { label: '上传图片', path: '/admin/upload', icon: Upload },
  { label: '系统设置', path: '/admin/settings/basic', icon: Setting },
])

// 最新动态
const recentActivities = ref([
  { content: '用户 张三 注册成功', time: '2024-01-15 10:30' },
  { content: '新增花卉 玫瑰', time: '2024-01-15 09:20' },
  { content: '文章《春季花卉养护》发布', time: '2024-01-14 16:45' },
  { content: '用户 李四 收藏了兰花', time: '2024-01-14 14:30' },
])

// 获取统计数据
const fetchStatistics = async () => {
  try {
    const result = await getStatistics()
    if (result) {
      stats.value[0].value = result.flowerCount || 0
      stats.value[1].value = result.userCount || 0
      stats.value[2].value = result.articleCount || 0
      stats.value[3].value = result.viewCount || 0
    }
  } catch (error) {
    console.error('Fetch statistics error:', error)
  }
}

// 快捷操作点击
const handleAction = (action) => {
  router.push(action.path)
}

onMounted(() => {
  fetchStatistics()
})
</script>

<style lang="scss" scoped>
.dashboard-page {
  .page-header {
    margin-bottom: $spacing-xl;
  }
  
  .page-title {
    font-size: $font-size-2xl;
    font-weight: $font-weight-bold;
    color: $color-text-primary;
    margin-bottom: $spacing-xs;
  }
  
  .page-desc {
    font-size: $font-size-base;
    color: $color-text-secondary;
  }
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: $spacing-lg;
  margin-bottom: $spacing-2xl;
  
  @include respond-down(lg) {
    grid-template-columns: repeat(2, 1fr);
  }
  
  @include respond-down(sm) {
    grid-template-columns: 1fr;
  }
}

.stat-card {
  display: flex;
  align-items: center;
  gap: $spacing-lg;
  padding: $spacing-lg;
  background: $color-bg-card;
  border-radius: $border-radius-md;
  box-shadow: $shadow-sm;
}

.stat-icon {
  width: 64px;
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: $border-radius-md;
  color: $color-bg-card;
}

.stat-value {
  font-size: 28px;
  font-weight: $font-weight-bold;
  color: $color-text-primary;
}

.stat-label {
  font-size: $font-size-sm;
  color: $color-text-secondary;
  margin-top: $spacing-xs;
}

.quick-actions {
  margin-bottom: $spacing-2xl;
  
  .section-title {
    font-size: $font-size-lg;
    font-weight: $font-weight-semibold;
    color: $color-text-primary;
    margin-bottom: $spacing-lg;
  }
}

.action-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: $spacing-md;
  
  @include respond-down(md) {
    grid-template-columns: repeat(2, 1fr);
  }
}

.action-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: $spacing-sm;
  padding: $spacing-lg;
  background: $color-bg-card;
  border-radius: $border-radius-md;
  box-shadow: $shadow-sm;
  cursor: pointer;
  transition: all $transition-fast;
  
  &:hover {
    box-shadow: $shadow-md;
    transform: translateY(-2px);
    color: $color-primary;
  }
}

.chart-placeholder {
  height: 300px;
  display: flex;
  align-items: center;
  justify-content: center;
}
</style>
