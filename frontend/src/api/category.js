// ============================================
// 分类相关 API
// ============================================

import { get, post, put, del } from './request'

/**
 * 获取分类列表
 */
export function getCategoryList() {
  return get('/categories')
}

/**
 * 获取分类树形结构
 */
export function getCategoryTree() {
  return get('/categories/tree')
}

/**
 * 获取分类详情
 * @param {number} id - 分类ID
 */
export function getCategoryDetail(id) {
  return get(`/categories/${id}`)
}

/**
 * 新增分类（后台）
 * @param {Object} data - 分类信息
 */
export function createCategory(data) {
  return post('/admin/categories', data)
}

/**
 * 更新分类（后台）
 * @param {number} id - 分类ID
 * @param {Object} data - 分类信息
 */
export function updateCategory(id, data) {
  return put(`/admin/categories/${id}`, data)
}

/**
 * 删除分类（后台）
 * @param {number} id - 分类ID
 */
export function deleteCategory(id) {
  return del(`/admin/categories/${id}`)
}

/**
 * 更新分类排序（后台）
 * @param {Array} data - 排序数据
 */
export function updateCategorySort(data) {
  return put('/admin/categories/sort', data)
}

/**
 * 获取分类下的花卉数量（后台）
 */
export function getCategoryFlowerCount() {
  return get('/admin/categories/flower-count')
}
