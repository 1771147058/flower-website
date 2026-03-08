// ============================================
// 花卉相关 API
// ============================================

import { get, post, put, del } from './request'

/**
 * 获取花卉列表
 * @param {Object} params - 查询参数
 * @param {number} params.page - 页码
 * @param {number} params.size - 每页数量
 * @param {number} params.categoryId - 分类ID
 * @param {string} params.keyword - 搜索关键词
 * @param {string} params.sortBy - 排序字段
 * @param {string} params.sortOrder - 排序方式
 */
export function getFlowerList(params) {
  return get('/flowers', params)
}

/**
 * 获取花卉详情
 * @param {number} id - 花卉ID
 */
export function getFlowerDetail(id) {
  return get(`/flowers/${id}`)
}

/**
 * 获取热门花卉
 * @param {number} limit - 数量限制
 */
export function getHotFlowers(limit = 8) {
  return get('/flowers/hot', { limit })
}

/**
 * 获取推荐花卉
 * @param {number} id - 当前花卉ID
 * @param {number} limit - 数量限制
 */
export function getRelatedFlowers(id, limit = 6) {
  return get(`/flowers/${id}/related`, { limit })
}

/**
 * 新增花卉（后台）
 * @param {Object} data - 花卉信息
 */
export function createFlower(data) {
  return post('/admin/flowers', data)
}

/**
 * 更新花卉（后台）
 * @param {number} id - 花卉ID
 * @param {Object} data - 花卉信息
 */
export function updateFlower(id, data) {
  return put(`/admin/flowers/${id}`, data)
}

/**
 * 删除花卉（后台）
 * @param {number} id - 花卉ID
 */
export function deleteFlower(id) {
  return del(`/admin/flowers/${id}`)
}

/**
 * 批量删除花卉（后台）
 * @param {Array} ids - 花卉ID数组
 */
export function batchDeleteFlowers(ids) {
  return del('/admin/flowers/batch', { ids })
}

/**
 * 更新花卉状态（后台）
 * @param {number} id - 花卉ID
 * @param {number} status - 状态
 */
export function updateFlowerStatus(id, status) {
  return put(`/admin/flowers/${id}/status`, { status })
}

/**
 * 获取花卉统计数据（后台）
 */
export function getFlowerStatistics() {
  return get('/admin/flowers/statistics')
}
