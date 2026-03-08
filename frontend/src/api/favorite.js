// ============================================
// 收藏相关 API
// ============================================

import { get, post, del } from './request'

/**
 * 获取收藏列表
 * @param {Object} params - 查询参数
 */
export function getFavoriteList(params) {
  return get('/favorites/my', params)
}

/**
 * 添加收藏
 * @param {number} flowerId - 花卉ID
 */
export function addFavorite(flowerId) {
  return post(`/favorites/${flowerId}`)
}

/**
 * 取消收藏
 * @param {number} flowerId - 花卉ID
 */
export function removeFavorite(flowerId) {
  return del(`/favorites/${flowerId}`)
}

/**
 * 检查是否已收藏
 * @param {number} flowerId - 花卉ID
 */
export function checkFavorite(flowerId) {
  return get(`/favorites/check/${flowerId}`)
}

/**
 * 切换收藏状态
 * @param {number} flowerId - 花卉ID
 */
export function toggleFavorite(flowerId) {
  return post(`/favorites/toggle/${flowerId}`)
}

/**
 * 批量取消收藏
 * @param {Array} flowerIds - 花卉ID数组
 */
export function batchRemoveFavorites(flowerIds) {
  return del('/favorites/batch', { flowerIds })
}

/**
 * 获取收藏数量
 */
export function getFavoriteCount() {
  return get('/favorites/count')
}
