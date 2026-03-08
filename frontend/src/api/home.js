// ============================================
// 首页相关 API
// ============================================

import { get } from './request'

/**
 * 获取首页数据
 */
export function getHomeData() {
  return get('/home')
}

/**
 * 获取轮播图列表
 */
export function getBannerList() {
  return get('/banners')
}

/**
 * 获取热门花卉
 * @param {number} limit - 数量限制
 */
export function getHotFlowers(limit = 8) {
  return get('/home/hot-flowers', { limit })
}

/**
 * 获取最新资讯
 * @param {number} limit - 数量限制
 */
export function getLatestArticles(limit = 5) {
  return get('/home/latest-articles', { limit })
}

/**
 * 获取推荐花卉
 * @param {number} limit - 数量限制
 */
export function getRecommendFlowers(limit = 12) {
  return get('/home/recommend-flowers', { limit })
}

/**
 * 获取快捷入口
 */
export function getQuickEntries() {
  return get('/home/quick-entries')
}

/**
 * 获取统计数据
 */
export function getStatistics() {
  return get('/home/statistics')
}

/**
 * 获取搜索热词
 */
export function getHotKeywords() {
  return get('/home/hot-keywords')
}
