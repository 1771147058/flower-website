// ============================================
// 加载状态组合式函数
// ============================================

import { ref, computed } from 'vue'

/**
 * 加载状态 Hook
 * @param {Object} options - 配置选项
 */
export function useLoading(options = {}) {
  const {
    initialLoading = false,
    minLoadingTime = 200,
  } = options

  // 状态
  const loading = ref(initialLoading)
  const loadingText = ref('')
  const startTime = ref(0)

  // 是否正在加载
  const isLoading = computed(() => loading.value)

  /**
   * 开始加载
   */
  const startLoading = (text = '') => {
    loading.value = true
    loadingText.value = text
    startTime.value = Date.now()
  }

  /**
   * 结束加载
   */
  const stopLoading = () => {
    const elapsed = Date.now() - startTime.value
    
    // 确保最小加载时间
    if (elapsed < minLoadingTime) {
      setTimeout(() => {
        loading.value = false
        loadingText.value = ''
      }, minLoadingTime - elapsed)
    } else {
      loading.value = false
      loadingText.value = ''
    }
  }

  /**
   * 包装异步函数
   */
  const withLoading = async (fn, text = '') => {
    startLoading(text)
    try {
      const result = await fn()
      return result
    } finally {
      stopLoading()
    }
  }

  return {
    loading,
    loadingText,
    isLoading,
    startLoading,
    stopLoading,
    withLoading,
  }
}

/**
 * 全局加载状态 Hook
 */
const globalLoading = ref(false)
const globalLoadingText = ref('')

export function useGlobalLoading() {
  const startGlobalLoading = (text = '') => {
    globalLoading.value = true
    globalLoadingText.value = text
  }

  const stopGlobalLoading = () => {
    globalLoading.value = false
    globalLoadingText.value = ''
  }

  const withGlobalLoading = async (fn, text = '') => {
    startGlobalLoading(text)
    try {
      const result = await fn()
      return result
    } finally {
      stopGlobalLoading()
    }
  }

  return {
    globalLoading,
    globalLoadingText,
    startGlobalLoading,
    stopGlobalLoading,
    withGlobalLoading,
  }
}
