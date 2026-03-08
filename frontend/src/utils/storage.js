// ============================================
// 本地存储工具
// ============================================

/**
 * 存储数据到 localStorage
 * @param {string} key 键名
 * @param {any} value 值
 */
export function setStorage(key, value) {
  try {
    localStorage.setItem(key, JSON.stringify(value))
  } catch (e) {
    console.error('Storage set error:', e)
  }
}

/**
 * 从 localStorage 获取数据
 * @param {string} key 键名
 * @returns {any} 值
 */
export function getStorage(key) {
  try {
    const value = localStorage.getItem(key)
    if (value) {
      return JSON.parse(value)
    }
    return null
  } catch (e) {
    console.error('Storage get error:', e)
    return null
  }
}

/**
 * 从 localStorage 移除数据
 * @param {string} key 键名
 */
export function removeStorage(key) {
  try {
    localStorage.removeItem(key)
  } catch (e) {
    console.error('Storage remove error:', e)
  }
}

/**
 * 清空 localStorage
 */
export function clearStorage() {
  try {
    localStorage.clear()
  } catch (e) {
    console.error('Storage clear error:', e)
  }
}

/**
 * 存储数据到 sessionStorage
 * @param {string} key 键名
 * @param {any} value 值
 */
export function setSession(key, value) {
  try {
    sessionStorage.setItem(key, JSON.stringify(value))
  } catch (e) {
    console.error('Session set error:', e)
  }
}

/**
 * 从 sessionStorage 获取数据
 * @param {string} key 键名
 * @returns {any} 值
 */
export function getSession(key) {
  try {
    const value = sessionStorage.getItem(key)
    if (value) {
      return JSON.parse(value)
    }
    return null
  } catch (e) {
    console.error('Session get error:', e)
    return null
  }
}

/**
 * 从 sessionStorage 移除数据
 * @param {string} key 键名
 */
export function removeSession(key) {
  try {
    sessionStorage.removeItem(key)
  } catch (e) {
    console.error('Session remove error:', e)
  }
}

/**
 * 清空 sessionStorage
 */
export function clearSession() {
  try {
    sessionStorage.clear()
  } catch (e) {
    console.error('Session clear error:', e)
  }
}

/**
 * 搜索历史管理
 */
const SEARCH_HISTORY_KEY = 'flower_search_history'
const MAX_HISTORY_COUNT = 10

/**
 * 获取搜索历史
 */
export function getSearchHistory() {
  return getStorage(SEARCH_HISTORY_KEY) || []
}

/**
 * 添加搜索历史
 */
export function addSearchHistory(keyword) {
  if (!keyword || !keyword.trim()) return
  
  const history = getSearchHistory()
  const index = history.indexOf(keyword)
  
  // 如果已存在，先移除
  if (index > -1) {
    history.splice(index, 1)
  }
  
  // 添加到最前面
  history.unshift(keyword)
  
  // 限制数量
  if (history.length > MAX_HISTORY_COUNT) {
    history.pop()
  }
  
  setStorage(SEARCH_HISTORY_KEY, history)
}

/**
 * 清空搜索历史
 */
export function clearSearchHistory() {
  removeStorage(SEARCH_HISTORY_KEY)
}
