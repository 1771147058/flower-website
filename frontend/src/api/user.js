// ============================================
// 用户相关 API
// ============================================

import { get, put, del } from './request'

/**
 * 获取用户列表（后台）
 * @param {Object} params - 查询参数
 */
export function getUserList(params) {
  return get('/admin/users', params)
}

/**
 * 获取用户详情
 * @param {number} id - 用户ID
 */
export function getUserDetail(id) {
  return get(`/admin/users/${id}`)
}

/**
 * 更新用户信息
 * @param {Object} data - 用户信息
 */
export function updateUserProfile(data) {
  return put('/user/profile', data)
}

/**
 * 上传用户头像
 * @param {File} file - 头像文件
 */
export function uploadAvatar(file) {
  const formData = new FormData()
  formData.append('file', file)
  return post('/user/avatar', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

/**
 * 修改密码
 * @param {Object} data - 密码信息
 */
export function changePassword(data) {
  return put('/user/password', data)
}

/**
 * 禁用/启用用户（后台）
 * @param {number} id - 用户ID
 * @param {number} status - 状态
 */
export function updateUserStatus(id, status) {
  return put(`/admin/users/${id}/status`, { status })
}

/**
 * 删除用户（后台）
 * @param {number} id - 用户ID
 */
export function deleteUser(id) {
  return del(`/admin/users/${id}`)
}

/**
 * 获取用户统计数据（后台）
 */
export function getUserStatistics() {
  return get('/admin/users/statistics')
}
