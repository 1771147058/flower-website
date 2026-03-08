// ============================================
// 认证相关 API
// ============================================

import { get, post, put } from './request'

/**
 * 用户登录
 * @param {Object} data - 登录信息
 * @param {string} data.username - 用户名
 * @param {string} data.password - 密码
 */
export function login(data) {
  return post('/auth/login', data)
}

/**
 * 用户注册
 * @param {Object} data - 注册信息
 */
export function register(data) {
  return post('/auth/register', data)
}

/**
 * 退出登录
 */
export function logout() {
  return post('/auth/logout')
}

/**
 * 获取当前用户信息
 */
export function getUserInfo() {
  return get('/auth/current')
}

/**
 * 更新用户信息
 * @param {Object} data - 用户信息
 */
export function updateUserInfo(data) {
  return put('/auth/user-info', data)
}

/**
 * 修改密码
 * @param {Object} data - 密码信息
 * @param {string} data.oldPassword - 旧密码
 * @param {string} data.newPassword - 新密码
 */
export function changePassword(data) {
  return put('/auth/password', data)
}

/**
 * 发送验证码
 * @param {Object} data - 验证码信息
 * @param {string} data.type - 类型 (register|reset|login)
 * @param {string} data.phone - 手机号
 */
export function sendCode(data) {
  return post('/auth/send-code', data)
}

/**
 * 重置密码
 * @param {Object} data - 重置密码信息
 */
export function resetPassword(data) {
  return post('/auth/reset-password', data)
}

/**
 * 刷新 Token
 */
export function refreshToken() {
  return post('/auth/refresh-token')
}
