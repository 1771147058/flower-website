<template>
  <div class="banner-component">
    <el-carousel
      :interval="5000"
      :arrow="banners.length > 1 ? 'hover' : 'never'"
      :indicator-position="banners.length > 1 ? 'none' : 'none'"
      height="400px"
    >
      <el-carousel-item v-for="banner in banners" :key="banner.id">
        <div class="banner-item" @click="handleClick(banner)">
          <img :src="banner.image" :alt="banner.title" />
          <div class="banner-content">
            <h2 class="banner-title">{{ banner.title }}</h2>
            <p class="banner-desc">{{ banner.description }}</p>
          </div>
        </div>
      </el-carousel-item>
    </el-carousel>
    
    <!-- 自定义指示器 -->
    <div v-if="banners.length > 1" class="banner-indicators">
      <span
        v-for="(banner, index) in banners"
        :key="banner.id"
        class="indicator"
        :class="{ 'is-active': activeIndex === index }"
        @click="setActiveItem(index)"
      ></span>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'

const props = defineProps({
  banners: {
    type: Array,
    default: () => [],
  },
})

const router = useRouter()

// 当前激活索引
const activeIndex = ref(0)

// 自动轮播定时器
let timer = null

// 点击轮播图
const handleClick = (banner) => {
  if (banner.link) {
    router.push(banner.link)
  }
}

// 设置激活项
const setActiveItem = (index) => {
  activeIndex.value = index
}

// 启动自动轮播
const startAutoPlay = () => {
  if (props.banners.length > 1) {
    timer = setInterval(() => {
      activeIndex.value = (activeIndex.value + 1) % props.banners.length
    }, 5000)
  }
}

// 停止自动轮播
const stopAutoPlay = () => {
  if (timer) {
    clearInterval(timer)
    timer = null
  }
}

onMounted(() => {
  startAutoPlay()
})

onUnmounted(() => {
  stopAutoPlay()
})
</script>

<style lang="scss" scoped>
.banner-component {
  position: relative;
  width: 100%;
}

.banner-item {
  position: relative;
  width: 100%;
  height: 400px;
  cursor: pointer;
  
  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }
  
  @include respond-down(md) {
    height: 300px;
  }
  
  @include respond-down(sm) {
    height: 200px;
  }
}

.banner-content {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  padding: $spacing-2xl;
  background: linear-gradient(to top, rgba(0, 0, 0, 0.7), transparent);
  color: $color-bg-card;
  
  @include respond-down(sm) {
    padding: $spacing-lg;
  }
}

.banner-title {
  font-size: $font-size-2xl;
  font-weight: $font-weight-bold;
  margin-bottom: $spacing-sm;
  
  @include respond-down(sm) {
    font-size: $font-size-lg;
  }
}

.banner-desc {
  font-size: $font-size-base;
  opacity: 0.9;
  
  @include respond-down(sm) {
    font-size: $font-size-sm;
  }
}

.banner-indicators {
  position: absolute;
  bottom: $spacing-lg;
  right: $spacing-xl;
  display: flex;
  gap: $spacing-sm;
  z-index: 10;
}

.indicator {
  width: 24px;
  height: 4px;
  background: rgba($color-bg-card, 0.5);
  border-radius: 2px;
  cursor: pointer;
  transition: all $transition-fast;
  
  &:hover {
    background: rgba($color-bg-card, 0.8);
  }
  
  &.is-active {
    width: 36px;
    background: $color-bg-card;
  }
}
</style>
