<template>
  <div class="register-page">
    <div class="register-container">
      <!-- 左侧装饰 -->
      <div class="register-banner">
        <div class="banner-content">
          <h1>花卉科普网站</h1>
          <p>加入我们，探索花卉世界</p>
          <div class="features">
            <div class="feature-item">
              <el-icon :size="24"><Cherry /></el-icon>
              <span>海量花卉知识</span>
            </div>
            <div class="feature-item">
              <el-icon :size="24"><Star /></el-icon>
              <span>收藏喜欢的花卉</span>
            </div>
            <div class="feature-item">
              <el-icon :size="24"><ChatDotRound /></el-icon>
              <span>参与互动交流</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧注册表单 -->
      <div class="register-form-wrapper">
        <div class="register-form-container">
          <div class="form-header">
            <h2>注册账号</h2>
            <p>创建账号，开启花卉之旅</p>
          </div>

          <el-form
            ref="registerFormRef"
            :model="registerForm"
            :rules="registerRules"
            class="register-form"
            @submit.prevent="handleRegister"
          >
            <el-form-item prop="username">
              <el-input
                v-model="registerForm.username"
                placeholder="请输入用户名"
                :prefix-icon="User"
                size="large"
              />
            </el-form-item>

            <el-form-item prop="phone">
              <el-input
                v-model="registerForm.phone"
                placeholder="请输入手机号"
                :prefix-icon="Phone"
                size="large"
              />
            </el-form-item>

            <el-form-item prop="email">
              <el-input
                v-model="registerForm.email"
                placeholder="请输入邮箱"
                :prefix-icon="Message"
                size="large"
              />
            </el-form-item>

            <el-form-item prop="password">
              <el-input
                v-model="registerForm.password"
                type="password"
                placeholder="请输入密码"
                :prefix-icon="Lock"
                size="large"
                show-password
              />
            </el-form-item>

            <el-form-item prop="confirmPassword">
              <el-input
                v-model="registerForm.confirmPassword"
                type="password"
                placeholder="请确认密码"
                :prefix-icon="Lock"
                size="large"
                show-password
              />
            </el-form-item>

            <el-form-item prop="code">
              <el-input
                v-model="registerForm.code"
                placeholder="请输入验证码"
                :prefix-icon="Key"
                size="large"
                maxlength="6"
              >
                <template #append>
                  <el-button
                    :disabled="countdown > 0"
                    :loading="sendingCode"
                    @click="sendCode"
                  >
                    {{ countdown > 0 ? `${countdown}s后重发` : '获取验证码' }}
                  </el-button>
                </template>
              </el-input>
            </el-form-item>

            <el-form-item prop="agreement">
              <el-checkbox v-model="registerForm.agreement">
                我已阅读并同意
                <a href="#" @click.prevent>用户协议</a>
                和
                <a href="#" @click.prevent>隐私政策</a>
              </el-checkbox>
            </el-form-item>

            <el-form-item>
              <el-button
                type="primary"
                size="large"
                :loading="loading"
                class="register-btn"
                @click="handleRegister"
              >
                注册
              </el-button>
            </el-form-item>
          </el-form>

          <!-- 登录链接 -->
          <div class="login-link">
            已有账号？
            <router-link to="/login">立即登录</router-link>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Phone, Message, Lock, Key, Cherry, Star, ChatDotRound } from '@element-plus/icons-vue'
import { register, sendCode as sendCodeApi } from '@/api/auth'
import { validatePhone, validateEmail } from '@/utils/validate'

const router = useRouter()

// 状态
const loading = ref(false)
const sendingCode = ref(false)
const countdown = ref(0)
const registerFormRef = ref(null)

// 注册表单
const registerForm = reactive({
  username: '',
  phone: '',
  email: '',
  password: '',
  confirmPassword: '',
  code: '',
  agreement: false,
})

// 确认密码验证
const validateConfirmPassword = (rule, value, callback) => {
  if (value !== registerForm.password) {
    callback(new Error('两次输入的密码不一致'))
  } else {
    callback()
  }
}

// 注册表单验证规则
const registerRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度为3-20位', trigger: 'blur' },
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { validator: validatePhone, trigger: 'blur' },
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { validator: validateEmail, trigger: 'blur' },
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度为6-20位', trigger: 'blur' },
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    { validator: validateConfirmPassword, trigger: 'blur' },
  ],
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
    { len: 6, message: '验证码为6位数字', trigger: 'blur' },
  ],
  agreement: [
    {
      validator: (rule, value, callback) => {
        if (!value) {
          callback(new Error('请阅读并同意用户协议'))
        } else {
          callback()
        }
      },
      trigger: 'change',
    },
  ],
}

// 发送验证码
const sendCode = async () => {
  if (!registerForm.phone) {
    ElMessage.warning('请输入手机号')
    return
  }
  
  const phoneReg = /^1[3-9]\d{9}$/
  if (!phoneReg.test(registerForm.phone)) {
    ElMessage.warning('请输入正确的手机号')
    return
  }
  
  sendingCode.value = true
  try {
    await sendCodeApi({ phone: registerForm.phone, type: 'register' })
    ElMessage.success('验证码已发送')
    
    countdown.value = 60
    const timer = setInterval(() => {
      countdown.value--
      if (countdown.value <= 0) {
        clearInterval(timer)
      }
    }, 1000)
  } catch (error) {
    console.error('Send code error:', error)
  } finally {
    sendingCode.value = false
  }
}

// 注册
const handleRegister = async () => {
  const valid = await registerFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  loading.value = true
  try {
    await register({
      username: registerForm.username,
      phone: registerForm.phone,
      email: registerForm.email,
      password: registerForm.password,
      code: registerForm.code,
    })
    ElMessage.success('注册成功，请登录')
    router.push('/login')
  } catch (error) {
    console.error('Register error:', error)
  } finally {
    loading.value = false
  }
}
</script>

<style lang="scss" scoped>
.register-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: $color-bg-page;
}

.register-container {
  display: flex;
  width: 1000px;
  min-height: 600px;
  background: $color-bg-card;
  border-radius: $border-radius-lg;
  box-shadow: $shadow-xl;
  overflow: hidden;
  
  @include respond-down(md) {
    width: 100%;
    min-height: auto;
    flex-direction: column;
  }
}

// 左侧装饰
.register-banner {
  width: 400px;
  background: $gradient-primary;
  padding: $spacing-3xl;
  display: flex;
  align-items: center;
  justify-content: center;
  
  @include respond-down(md) {
    width: 100%;
    padding: $spacing-xl;
  }
}

.banner-content {
  color: $color-bg-card;
  text-align: center;
  
  h1 {
    font-size: 32px;
    font-weight: $font-weight-bold;
    margin-bottom: $spacing-md;
  }
  
  p {
    font-size: $font-size-md;
    opacity: 0.9;
    margin-bottom: $spacing-2xl;
  }
}

.features {
  display: flex;
  flex-direction: column;
  gap: $spacing-lg;
}

.feature-item {
  display: flex;
  align-items: center;
  gap: $spacing-md;
  font-size: $font-size-base;
  opacity: 0.9;
}

// 右侧表单
.register-form-wrapper {
  flex: 1;
  padding: $spacing-3xl;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow-y: auto;
  
  @include respond-down(md) {
    padding: $spacing-xl;
  }
}

.register-form-container {
  width: 100%;
  max-width: 360px;
}

.form-header {
  text-align: center;
  margin-bottom: $spacing-xl;
  
  h2 {
    font-size: $font-size-2xl;
    font-weight: $font-weight-semibold;
    color: $color-text-primary;
    margin-bottom: $spacing-sm;
  }
  
  p {
    font-size: $font-size-base;
    color: $color-text-secondary;
  }
}

.register-form {
  .el-form-item {
    margin-bottom: $spacing-md;
  }
  
  a {
    color: $color-primary;
    text-decoration: none;
    
    &:hover {
      text-decoration: underline;
    }
  }
}

.register-btn {
  width: 100%;
}

// 登录链接
.login-link {
  text-align: center;
  margin-top: $spacing-xl;
  font-size: $font-size-base;
  color: $color-text-secondary;
  
  a {
    color: $color-primary;
    font-weight: $font-weight-medium;
    text-decoration: none;
    
    &:hover {
      color: $color-primary-light;
    }
  }
}
</style>
