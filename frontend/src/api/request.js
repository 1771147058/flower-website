// ============================================
// Axios 请求封装
// ============================================

import axios from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getToken, clearAuth } from '@/utils/auth'
import router from '@/router'

// 创建 axios 实例
const service = axios.create({
  baseURL: '/api',
  timeout: 15000,
  headers: {
    'Content-Type': 'application/json;charset=UTF-8',
  },
})

// 请求拦截器
service.interceptors.request.use(
  (config) => {
    // 添加 Token
    const token = getToken()
    if (token) {
      config.headers['Authorization'] = `Bearer ${token}`
    }
    
    // 添加时间戳防止缓存
    if (config.method === 'get') {
      config.params = {
        ...config.params,
        _t: Date.now(),
      }
    }
    
    return config
  },
  (error) => {
    console.error('Request error:', error)
    return Promise.reject(error)
  }
)

// 响应拦截器
service.interceptors.response.use(
  (response) => {
    const res = response.data
    
    // 如果是文件下载，直接返回
    if (response.config.responseType === 'blob') {
      return response
    }
    
    // 根据业务状态码处理
    const { code, message, data } = res
    
    // 成功状态码
    if (code === 200 || code === 0) {
      return data
    }
    
    // Token 过期或未登录
    if (code === 401) {
      ElMessageBox.confirm('登录状态已过期，请重新登录', '提示', {
        confirmButtonText: '重新登录',
        cancelButtonText: '取消',
        type: 'warning',
      }).then(() => {
        clearAuth()
        router.push('/login')
      }).catch(() => {
        clearAuth()
      })
      return Promise.reject(new Error(message || '登录已过期'))
    }
    
    // 权限不足
    if (code === 403) {
      ElMessage.error('权限不足')
      return Promise.reject(new Error(message || '权限不足'))
    }
    
    // 其他错误
    ElMessage.error(message || '请求失败')
    return Promise.reject(new Error(message || '请求失败'))
  },
  (error) => {
    console.error('Response error:', error)
    
    // 处理 HTTP 错误状态
    let message = '请求失败'
    
    if (error.response) {
      switch (error.response.status) {
        case 400:
          message = '请求参数错误'
          break
        case 401:
          message = '未授权，请登录'
          clearAuth()
          router.push('/login')
          break
        case 403:
          message = '拒绝访问'
          break
        case 404:
          message = '请求地址不存在'
          break
        case 408:
          message = '请求超时'
          break
        case 500:
          message = '服务器内部错误'
          break
        case 501:
          message = '服务未实现'
          break
        case 502:
          message = '网关错误'
          break
        case 503:
          message = '服务不可用'
          break
        case 504:
          message = '网关超时'
          break
        case 505:
          message = 'HTTP版本不受支持'
          break
        default:
          message = error.response.data?.message || '请求失败'
      }
    } else if (error.message.includes('timeout')) {
      message = '请求超时'
    } else if (error.message.includes('Network Error')) {
      message = '网络错误，请检查网络连接'
    }
    
    ElMessage.error(message)
    return Promise.reject(error)
  }
)

// ============================================
// 请求方法封装
// ============================================

/**
 * GET 请求
 */
export function get(url, params, config = {}) {
  return service({
    method: 'get',
    url,
    params,
    ...config,
  })
}

/**
 * POST 请求
 */
export function post(url, data, config = {}) {
  return service({
    method: 'post',
    url,
    data,
    ...config,
  })
}

/**
 * PUT 请求
 */
export function put(url, data, config = {}) {
  return service({
    method: 'put',
    url,
    data,
    ...config,
  })
}

/**
 * DELETE 请求
 */
export function del(url, params, config = {}) {
  return service({
    method: 'delete',
    url,
    params,
    ...config,
  })
}

/**
 * 文件上传
 */
export function upload(url, file, onProgress) {
  const formData = new FormData()
  formData.append('file', file)
  
  return service({
    method: 'post',
    url,
    data: formData,
    headers: {
      'Content-Type': 'multipart/form-data',
    },
    onUploadProgress: (progressEvent) => {
      if (onProgress) {
        const percent = Math.round((progressEvent.loaded * 100) / progressEvent.total)
        onProgress(percent)
      }
    },
  })
}

/**
 * 文件下载
 */
export function download(url, params, filename) {
  return service({
    method: 'get',
    url,
    params,
    responseType: 'blob',
  }).then((response) => {
    const blob = new Blob([response.data])
    const link = document.createElement('a')
    link.href = URL.createObjectURL(blob)
    link.download = filename || 'download'
    link.click()
    URL.revokeObjectURL(link.href)
  })
}

export default service
