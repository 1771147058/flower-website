// ============================================
// 表单验证工具
// ============================================

/**
 * 验证手机号
 */
export function validatePhone(rule, value, callback) {
  if (!value) {
    return callback(new Error('请输入手机号'))
  }
  const phoneReg = /^1[3-9]\d{9}$/
  if (!phoneReg.test(value)) {
    return callback(new Error('请输入正确的手机号'))
  }
  callback()
}

/**
 * 验证邮箱
 */
export function validateEmail(rule, value, callback) {
  if (!value) {
    return callback(new Error('请输入邮箱'))
  }
  const emailReg = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/
  if (!emailReg.test(value)) {
    return callback(new Error('请输入正确的邮箱地址'))
  }
  callback()
}

/**
 * 验证密码
 */
export function validatePassword(rule, value, callback) {
  if (!value) {
    return callback(new Error('请输入密码'))
  }
  if (value.length < 6 || value.length > 20) {
    return callback(new Error('密码长度为6-20位'))
  }
  // 至少包含字母和数字
  const passwordReg = /^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d@$!%*#?&]{6,20}$/
  if (!passwordReg.test(value)) {
    return callback(new Error('密码必须包含字母和数字'))
  }
  callback()
}

/**
 * 验证用户名
 */
export function validateUsername(rule, value, callback) {
  if (!value) {
    return callback(new Error('请输入用户名'))
  }
  if (value.length < 3 || value.length > 20) {
    return callback(new Error('用户名长度为3-20位'))
  }
  // 只能包含字母、数字、下划线
  const usernameReg = /^[a-zA-Z0-9_]+$/
  if (!usernameReg.test(value)) {
    return callback(new Error('用户名只能包含字母、数字、下划线'))
  }
  callback()
}

/**
 * 验证验证码
 */
export function validateCode(rule, value, callback) {
  if (!value) {
    return callback(new Error('请输入验证码'))
  }
  if (!/^\d{6}$/.test(value)) {
    return callback(new Error('验证码为6位数字'))
  }
  callback()
}

/**
 * 验证 URL
 */
export function validateUrl(rule, value, callback) {
  if (!value) {
    return callback()
  }
  const urlReg = /^(https?:\/\/)?([\da-z.-]+)\.([a-z.]{2,6})([/\w .-]*)*\/?$/
  if (!urlReg.test(value)) {
    return callback(new Error('请输入正确的URL'))
  }
  callback()
}

/**
 * 验证非空
 */
export function validateRequired(message = '此项为必填项') {
  return (rule, value, callback) => {
    if (value === undefined || value === null || value === '') {
      return callback(new Error(message))
    }
    if (Array.isArray(value) && value.length === 0) {
      return callback(new Error(message))
    }
    callback()
  }
}

/**
 * 验证数字范围
 */
export function validateRange(min, max, message) {
  return (rule, value, callback) => {
    if (value === '' || value === undefined || value === null) {
      return callback()
    }
    const num = Number(value)
    if (isNaN(num)) {
      return callback(new Error('请输入数字'))
    }
    if (num < min || num > max) {
      return callback(new Error(message || `数值范围应在 ${min} 到 ${max} 之间`))
    }
    callback()
  }
}

/**
 * 验证字符串长度
 */
export function validateLength(min, max, message) {
  return (rule, value, callback) => {
    if (!value) {
      return callback()
    }
    const length = value.length
    if (length < min || length > max) {
      return callback(new Error(message || `长度应在 ${min} 到 ${max} 个字符之间`))
    }
    callback()
  }
}

/**
 * 常用验证规则
 */
export const commonRules = {
  // 必填
  required: (message = '此项为必填项') => ({
    required: true,
    message,
    trigger: 'blur',
  }),
  
  // 手机号
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { validator: validatePhone, trigger: 'blur' },
  ],
  
  // 邮箱
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' },
  ],
  
  // 密码
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度为6-20位', trigger: 'blur' },
  ],
  
  // 用户名
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度为3-20位', trigger: 'blur' },
  ],
  
  // 验证码
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
    { len: 6, message: '验证码为6位数字', trigger: 'blur' },
  ],
}
