// ============================================
// 搜索逻辑组合式函数
// ============================================

import { ref, computed, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { debounce } from 'lodash-es'

/**
 * 搜索逻辑 Hook
 * @param {Object} options - 配置选项
 */
export function useSearch(options = {}) {
  const {
    immediate = false,
    debounceTime = 300,
    minKeywordLength = 2,
    onSearch,
  } = options

  const router = useRouter()
  const route = useRoute()

  // 状态
  const keyword = ref('')
  const searching = ref(false)
  const searchResults = ref([])
  const searchHistory = ref([])
  const hotKeywords = ref([])

  // 是否可搜索
  const canSearch = computed(() => {
    return keyword.value.trim().length >= minKeywordLength
  })

  // 是否有搜索结果
  const hasResults = computed(() => {
    return searchResults.value.length > 0
  })

  /**
   * 执行搜索
   */
  const executeSearch = async (searchKeyword) => {
    const kw = searchKeyword || keyword.value.trim()
    
    if (!kw || kw.length < minKeywordLength) {
      return
    }

    searching.value = true
    
    try {
      // 如果有自定义搜索函数
      if (onSearch) {
        const results = await onSearch(kw)
        searchResults.value = results
      }
      
      // 添加到搜索历史
      addSearchHistory(kw)
      
      return searchResults.value
    } catch (error) {
      console.error('Search error:', error)
      throw error
    } finally {
      searching.value = false
    }
  }

  /**
   * 防抖搜索
   */
  const debouncedSearch = debounce(executeSearch, debounceTime)

  /**
   * 输入变化时搜索
   */
  const handleInput = () => {
    if (canSearch.value) {
      debouncedSearch()
    }
  }

  /**
   * 提交搜索
   */
  const submitSearch = async () => {
    const kw = keyword.value.trim()
    
    if (!kw) {
      return
    }

    // 跳转到搜索页面
    router.push({
      path: '/search',
      query: { keyword: kw },
    })
  }

  /**
   * 清空搜索关键词
   */
  const clearKeyword = () => {
    keyword.value = ''
    searchResults.value = []
  }

  /**
   * 添加搜索历史
   */
  const addSearchHistory = (kw) => {
    const index = searchHistory.value.indexOf(kw)
    if (index > -1) {
      searchHistory.value.splice(index, 1)
    }
    
    searchHistory.value.unshift(kw)
    
    // 限制数量
    if (searchHistory.value.length > 10) {
      searchHistory.value.pop()
    }
    
    // 保存到本地存储
    saveSearchHistory()
  }

  /**
   * 移除搜索历史
   */
  const removeSearchHistory = (kw) => {
    const index = searchHistory.value.indexOf(kw)
    if (index > -1) {
      searchHistory.value.splice(index, 1)
      saveSearchHistory()
    }
  }

  /**
   * 清空搜索历史
   */
  const clearSearchHistory = () => {
    searchHistory.value = []
    saveSearchHistory()
  }

  /**
   * 保存搜索历史到本地存储
   */
  const saveSearchHistory = () => {
    try {
      localStorage.setItem('flower_search_history', JSON.stringify(searchHistory.value))
    } catch (error) {
      console.error('Save search history error:', error)
    }
  }

  /**
   * 从本地存储加载搜索历史
   */
  const loadSearchHistory = () => {
    try {
      const history = localStorage.getItem('flower_search_history')
      if (history) {
        searchHistory.value = JSON.parse(history)
      }
    } catch (error) {
      console.error('Load search history error:', error)
    }
  }

  /**
   * 设置热门关键词
   */
  const setHotKeywords = (keywords) => {
    hotKeywords.value = keywords
  }

  /**
   * 点击历史记录
   */
  const clickHistory = (kw) => {
    keyword.value = kw
    submitSearch()
  }

  /**
   * 点击热门关键词
   */
  const clickHotKeyword = (kw) => {
    keyword.value = kw
    submitSearch()
  }

  // 监听路由变化
  watch(
    () => route.query.keyword,
    (newKeyword) => {
      if (newKeyword) {
        keyword.value = newKeyword
        if (immediate) {
          executeSearch(newKeyword)
        }
      }
    },
    { immediate: true }
  )

  // 加载搜索历史
  loadSearchHistory()

  return {
    keyword,
    searching,
    searchResults,
    searchHistory,
    hotKeywords,
    canSearch,
    hasResults,
    executeSearch,
    debouncedSearch,
    handleInput,
    submitSearch,
    clearKeyword,
    addSearchHistory,
    removeSearchHistory,
    clearSearchHistory,
    setHotKeywords,
    clickHistory,
    clickHotKeyword,
  }
}
