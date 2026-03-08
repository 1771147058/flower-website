// ============================================
// 文件上传相关 API
// ============================================

import { post } from './request'

/**
 * 上传单个图片
 * @param {File} file - 图片文件
 * @param {Function} onProgress - 上传进度回调
 */
export function uploadImage(file, onProgress) {
  const formData = new FormData()
  formData.append('file', file)
  
  return post('/upload/image', formData, {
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
 * 批量上传图片
 * @param {FileList} files - 图片文件列表
 * @param {Function} onProgress - 上传进度回调
 */
export function uploadImages(files, onProgress) {
  const formData = new FormData()
  for (let i = 0; i < files.length; i++) {
    formData.append('files', files[i])
  }
  
  return post('/upload/images', formData, {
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
 * 上传文件
 * @param {File} file - 文件
 * @param {Function} onProgress - 上传进度回调
 */
export function uploadFile(file, onProgress) {
  const formData = new FormData()
  formData.append('file', file)
  
  return post('/upload/file', formData, {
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
 * 上传富文本编辑器图片
 * @param {File} file - 图片文件
 */
export function uploadEditorImage(file) {
  const formData = new FormData()
  formData.append('file', file)
  
  return post('/upload/editor', formData, {
    headers: {
      'Content-Type': 'multipart/form-data',
    },
  })
}

/**
 * 删除文件
 * @param {string} url - 文件URL
 */
export function deleteFile(url) {
  return post('/upload/delete', { url })
}
