// ============================================
// 分页逻辑组合式函数
// ============================================

import { ref, reactive, computed } from 'vue'

/**
 * 分页逻辑 Hook
 * @param {Function} fetchFn - 获取数据的函数
 * @param {Object} options - 配置选项
 */
export function usePagination(fetchFn, options = {}) {
  const {
    pageSize = 12,
    immediate = true,
    params = {},
  } = options

  // 状态
  const loading = ref(false)
  const list = ref([])
  const total = ref(0)
  const currentPage = ref(1)
  const pageSizeRef = ref(pageSize)

  // 分页参数
  const pagination = reactive({
    page: currentPage,
    size: pageSizeRef,
    total: total,
  })

  // 查询参数
  const queryParams = ref({ ...params })

  // 是否有数据
  const hasData = computed(() => list.value.length > 0)

  // 是否有更多数据
  const hasMore = computed(() => {
    return list.value.length < total.value
  })

  // 总页数
  const totalPages = computed(() => {
    return Math.ceil(total.value / pageSizeRef.value)
  })

  /**
   * 获取数据
   */
  const fetchData = async () => {
    loading.value = true
    try {
      const params = {
        page: currentPage.value,
        size: pageSizeRef.value,
        ...queryParams.value,
      }
      
      const result = await fetchFn(params)
      
      // 处理返回数据格式
      if (result.records) {
        list.value = result.records
        total.value = result.total
      } else if (Array.isArray(result)) {
        list.value = result
        total.value = result.length
      } else {
        list.value = result.list || []
        total.value = result.total || 0
      }
      
      return result
    } catch (error) {
      console.error('Fetch data error:', error)
      throw error
    } finally {
      loading.value = false
    }
  }

  /**
   * 切换页码
   */
  const changePage = async (page) => {
    currentPage.value = page
    await fetchData()
  }

  /**
   * 切换每页数量
   */
  const changePageSize = async (size) => {
    pageSizeRef.value = size
    currentPage.value = 1
    await fetchData()
  }

  /**
   * 刷新当前页
   */
  const refresh = async () => {
    await fetchData()
  }

  /**
   * 重置并刷新
   */
  const reset = async () => {
    currentPage.value = 1
    queryParams.value = { ...params }
    await fetchData()
  }

  /**
   * 搜索
   */
  const search = async (newParams) => {
    queryParams.value = { ...params, ...newParams }
    currentPage.value = 1
    await fetchData()
  }

  /**
   * 加载更多
   */
  const loadMore = async () => {
    if (!hasMore.value || loading.value) return
    
    currentPage.value++
    loading.value = true
    
    try {
      const params = {
        page: currentPage.value,
        size: pageSizeRef.value,
        ...queryParams.value,
      }
      
      const result = await fetchFn(params)
      
      if (result.records) {
        list.value = [...list.value, ...result.records]
      } else if (Array.isArray(result)) {
        list.value = [...list.value, ...result]
      } else {
        list.value = [...list.value, ...(result.list || [])]
      }
      
      return result
    } catch (error) {
      currentPage.value--
      throw error
    } finally {
      loading.value = false
    }
  }

  // 立即执行
  if (immediate) {
    fetchData()
  }

  return {
    loading,
    list,
    total,
    currentPage,
    pageSize: pageSizeRef,
    pagination,
    queryParams,
    hasData,
    hasMore,
    totalPages,
    fetchData,
    changePage,
    changePageSize,
    refresh,
    reset,
    search,
    loadMore,
  }
}
