// ============================================
// 资讯文章相关 API
// ============================================

import { get, post, put, del } from './request'

/**
 * 获取资讯列表
 * @param {Object} params - 查询参数
 */
export function getArticleList(params) {
  return get('/articles', params)
}

/**
 * 获取资讯详情
 * @param {number} id - 文章ID
 */
export function getArticleDetail(id) {
  return get(`/articles/${id}`)
}

/**
 * 获取最新资讯
 * @param {number} limit - 数量限制
 */
export function getLatestArticles(limit = 5) {
  return get('/articles/latest', { limit })
}

/**
 * 获取热门资讯
 * @param {number} limit - 数量限制
 */
export function getHotArticles(limit = 5) {
  return get('/articles/hot', { limit })
}

/**
 * 增加文章浏览量
 * @param {number} id - 文章ID
 */
export function incrementArticleView(id) {
  return post(`/articles/${id}/view`)
}

/**
 * 获取相关文章
 * @param {number} id - 文章ID
 * @param {number} limit - 数量限制
 */
export function getRelatedArticles(id, limit = 5) {
  return get(`/articles/${id}/related`, { limit })
}

// ============================================
// 后台管理接口
// ============================================

/**
 * 获取资讯管理列表（后台）
 * @param {Object} params - 查询参数
 */
export function getAdminArticleList(params) {
  return get('/admin/articles', params)
}

/**
 * 新增资讯（后台）
 * @param {Object} data - 资讯信息
 */
export function createArticle(data) {
  return post('/admin/articles', data)
}

/**
 * 更新资讯（后台）
 * @param {number} id - 文章ID
 * @param {Object} data - 资讯信息
 */
export function updateArticle(id, data) {
  return put(`/admin/articles/${id}`, data)
}

/**
 * 删除资讯（后台）
 * @param {number} id - 文章ID
 */
export function deleteArticle(id) {
  return del(`/admin/articles/${id}`)
}

/**
 * 批量删除资讯（后台）
 * @param {Array} ids - 文章ID数组
 */
export function batchDeleteArticles(ids) {
  return del('/admin/articles/batch', { ids })
}

/**
 * 更新资讯状态（后台）
 * @param {number} id - 文章ID
 * @param {number} status - 状态
 */
export function updateArticleStatus(id, status) {
  return put(`/admin/articles/${id}/status`, { status })
}
