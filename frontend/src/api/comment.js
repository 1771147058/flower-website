// ============================================
// 评论相关 API
// ============================================

import { get, post, put, del } from './request'

/**
 * 获取评论列表
 * @param {Object} params - 查询参数
 * @param {number} params.flowerId - 花卉ID
 * @param {number} params.page - 页码
 * @param {number} params.size - 每页数量
 */
export function getCommentList(params) {
  return get('/comments', params)
}

/**
 * 获取我的评论列表
 * @param {Object} params - 查询参数
 */
export function getMyComments(params) {
  return get('/user/comments', params)
}

/**
 * 发表评论
 * @param {Object} data - 评论信息
 */
export function createComment(data) {
  return post('/comments', data)
}

/**
 * 回复评论
 * @param {Object} data - 回复信息
 */
export function replyComment(data) {
  return post('/comments/reply', data)
}

/**
 * 删除评论
 * @param {number} id - 评论ID
 */
export function deleteComment(id) {
  return del(`/comments/${id}`)
}

/**
 * 点赞评论
 * @param {number} id - 评论ID
 */
export function likeComment(id) {
  return post(`/comments/${id}/like`)
}

/**
 * 获取评论统计
 * @param {number} flowerId - 花卉ID
 */
export function getCommentStatistics(flowerId) {
  return get(`/comments/statistics/${flowerId}`)
}

// ============================================
// 后台管理接口
// ============================================

/**
 * 获取评论管理列表（后台）
 * @param {Object} params - 查询参数
 */
export function getAdminCommentList(params) {
  return get('/admin/comments', params)
}

/**
 * 审核评论（后台）
 * @param {number} id - 评论ID
 * @param {number} status - 状态
 */
export function auditComment(id, status) {
  return put(`/admin/comments/${id}/audit`, { status })
}

/**
 * 批量删除评论（后台）
 * @param {Array} ids - 评论ID数组
 */
export function batchDeleteComments(ids) {
  return del('/admin/comments/batch', { ids })
}
