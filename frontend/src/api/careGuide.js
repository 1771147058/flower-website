// ============================================
// 养护指南相关 API
// ============================================

import { get, post, put, del } from './request'

/**
 * 获取养护指南列表
 * @param {Object} params - 查询参数
 */
export function getCareGuideList(params) {
  return get('/care-guides', params)
}

/**
 * 获取养护指南详情
 * @param {number} id - 指南ID
 */
export function getCareGuideDetail(id) {
  return get(`/care-guides/${id}`)
}

/**
 * 按季节获取养护指南
 * @param {string} season - 季节 (spring|summer|autumn|winter)
 */
export function getCareGuidesBySeason(season) {
  return get('/care-guides/season', { season })
}

/**
 * 按花卉类型获取养护指南
 * @param {string} type - 花卉类型
 */
export function getCareGuidesByType(type) {
  return get('/care-guides/type', { type })
}

/**
 * 获取养护指南分类
 */
export function getCareGuideCategories() {
  return get('/care-guides/categories')
}

// ============================================
// 后台管理接口
// ============================================

/**
 * 获取养护指南管理列表（后台）
 * @param {Object} params - 查询参数
 */
export function getAdminCareGuideList(params) {
  return get('/admin/care-guides', params)
}

/**
 * 新增养护指南（后台）
 * @param {Object} data - 指南信息
 */
export function createCareGuide(data) {
  return post('/admin/care-guides', data)
}

/**
 * 更新养护指南（后台）
 * @param {number} id - 指南ID
 * @param {Object} data - 指南信息
 */
export function updateCareGuide(id, data) {
  return put(`/admin/care-guides/${id}`, data)
}

/**
 * 删除养护指南（后台）
 * @param {number} id - 指南ID
 */
export function deleteCareGuide(id) {
  return del(`/admin/care-guides/${id}`)
}

/**
 * 批量删除养护指南（后台）
 * @param {Array} ids - 指南ID数组
 */
export function batchDeleteCareGuides(ids) {
  return del('/admin/care-guides/batch', { ids })
}
