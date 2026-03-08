<template>
  <div class="login-page">
    <div class="login-container">
      <!-- 左侧装饰 -->
      <div class="login-banner">
        <div class="banner-content">
          <h1>花卉科普网站</h1>
          <p>探索花卉世界，发现自然之美</p>
          <div class="features">
            <div class="feature-item">
              <el-icon :size="24"><Cherry /></el-icon>
              <span>海量花卉知识</span>
            </div>
            <div class="feature-item">
              <el-icon :size="24"><Reading /></el-icon>
              <span>专业养护指南</span>
            </div>
            <div class="feature-item">
              <el-icon :size="24"><ChatDotRound /></el-icon>
              <span>互动交流社区</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧登录表单 -->
      <div class="login-form-wrapper">
        <div class="login-form-container">
          <div class="form-header">
            <h2>欢迎登录</h2>
            <p>登录后享受更多精彩内容</p>
          </div>

          <!-- 登录方式切换 -->
          <div class="login-tabs">
            <div
              v-for="tab in loginTabs"
              :key="tab.value"
              class="tab-item"
              :class="{ active: loginType === tab.value }"
              @click="loginType = tab.value"
            >
              {{ tab.label }}
            </div>
          </div>

          <!-- 账号密码登录 -->
          <el-form
            v-if="loginType === 'password'"
            ref="loginFormRef"
            :model="loginForm"
            :rules="loginRules"
            class="login-form"
            @submit.prevent="handleLogin"
          >
            <el-form-item prop="username">
              <el-input
                v-model="loginForm.username"
                placeholder="请输入用户名/手机号/邮箱"
                :prefix-icon="User"
                size="large"
              />
            </el-form-item>

            <el-form-item prop="password">
              <el-input
                v-model="loginForm.password"
                type="password"
                placeholder="请输入密码"
                :prefix-icon="Lock"
                size="large"
                show-password
              />
            </el-form-item>

            <div class="form-options">
              <el-checkbox v-model="rememberMe">记住登录</el-checkbox>
              <router-link to="/forgot-password" class="forgot-link">
                忘记密码？
              </router-link>
            </div>

            <el-form-item>
              <el-button
                type="primary"
                size="large"
                :loading="loading"
                class="login-btn"
                @click="handleLogin"
              >
                登录
              </el-button>
            </el-form-item>
          </el-form>

          <!-- 手机验证码登录 -->
          <el-form
            v-else
            ref="codeFormRef"
            :model="codeForm"
            :rules="codeRules"
            class="login-form"
            @submit.prevent="handleCodeLogin"
          >
            <el-form-item prop="phone">
              <el-input
                v-model="codeForm.phone"
                placeholder="请输入手机号"
                :prefix-icon="Phone"
                size="large"
              />
            </el-form-item>

            <el-form-item prop="code">
              <el-input
                v-model="codeForm.code"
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

            <el-form-item>
              <el-button
                type="primary"
                size="large"
                :loading="loading"
                class="login-btn"
                @click="handleCodeLogin"
              >
                登录
              </el-button>
            </el-form-item>
          </el-form>

          <!-- 其他登录方式 -->
          <div class="other-login">
            <div class="divider">
              <span>其他登录方式</span>
            </div>
            <div class="social-login">
              <el-button circle :icon="ChatDotRound" title="微信登录" />
              <el-button circle :icon="Message" title="邮箱登录" />
            </div>
          </div>

          <!-- 注册链接 -->
          <div class="register-link">
            还没有账号？
            <router-link to="/register">立即注册</router-link>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock, Phone, Key, Cherry, Reading, ChatDotRound, Message } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import { sendCode as sendCodeApi } from '@/api/auth'
import { validatePhone, validateRequired } from '@/utils/validate'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

// 状态
const loading = ref(false)
const sendingCode = ref(false)
const countdown = ref(0)
const rememberMe = ref(false)
const loginType = ref('password')
const loginFormRef = ref(null)
const codeFormRef = ref(null)

// 登录方式
const loginTabs = [
  { label: '账号密码', value: 'password' },
  { label: '验证码登录', value: 'code' },
]

// 账号密码登录表单
const loginForm = reactive({
  username: '',
  password: '',
})

// 验证码登录表单
const codeForm = reactive({
  phone: '',
  code: '',
})

// 登录表单验证规则
const loginRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度为6-20位', trigger: 'blur' },
  ],
}

// 验证码表单验证规则
const codeRules = {
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { validator: validatePhone, trigger: 'blur' },
  ],
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
    { len: 6, message: '验证码为6位数字', trigger: 'blur' },
  ],
}

// 发送验证码
const sendCode = async () => {
  // 验证手机号
  if (!codeForm.phone) {
    ElMessage.warning('请输入手机号')
    return
  }
  
  const phoneReg = /^1[3-9]\d{9}$/
  if (!phoneReg.test(codeForm.phone)) {
    ElMessage.warning('请输入正确的手机号')
    return
  }
  
  sendingCode.value = true
  try {
    await sendCodeApi({ phone: codeForm.phone, type: 'login' })
    ElMessage.success('验证码已发送')
    
    // 开始倒计时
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

// 账号密码登录
const handleLogin = async () => {
  const valid = await loginFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  loading.value = true
  try {
    await userStore.loginAction(loginForm)
    ElMessage.success('登录成功')
    
    // 跳转到之前的页面或首页
    const redirect = route.query.redirect || '/'
    router.push(redirect)
  } catch (error) {
    console.error('Login error:', error)
  } finally {
    loading.value = false
  }
}

// 验证码登录
const handleCodeLogin = async () => {
  const valid = await codeFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  loading.value = true
  try {
    await userStore.loginAction({
      phone: codeForm.phone,
      code: codeForm.code,
      loginType: 'code',
    })
    ElMessage.success('登录成功')
    
    const redirect = route.query.redirect || '/'
    router.push(redirect)
  } catch (error) {
    console.error('Login error:', error)
  } finally {
    loading.value = false
  }
}
</script>

<style lang="scss" scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: $color-bg-page;
}

.login-container {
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
.login-banner {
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
.login-form-wrapper {
  flex: 1;
  padding: $spacing-3xl;
  display: flex;
  align-items: center;
  justify-content: center;
  
  @include respond-down(md) {
    padding: $spacing-xl;
  }
}

.login-form-container {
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

// 登录方式切换
.login-tabs {
  display: flex;
  margin-bottom: $spacing-xl;
  border-bottom: 1px solid $color-border-light;
}

.tab-item {
  flex: 1;
  text-align: center;
  padding: $spacing-md 0;
  font-size: $font-size-base;
  color: $color-text-secondary;
  cursor: pointer;
  transition: all $transition-fast;
  border-bottom: 2px solid transparent;
  
  &:hover {
    color: $color-primary;
  }
  
  &.active {
    color: $color-primary;
    border-bottom-color: $color-primary;
  }
}

.login-form {
  .el-form-item {
    margin-bottom: $spacing-lg;
  }
}

.form-options {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: $spacing-lg;
}

.forgot-link {
  font-size: $font-size-sm;
  color: $color-primary;
  text-decoration: none;
  
  &:hover {
    color: $color-primary-light;
  }
}

.login-btn {
  width: 100%;
}

// 其他登录方式
.other-login {
  margin-top: $spacing-xl;
}

.divider {
  display: flex;
  align-items: center;
  margin-bottom: $spacing-lg;
  
  &::before,
  &::after {
    content: '';
    flex: 1;
    height: 1px;
    background: $color-border-light;
  }
  
  span {
    padding: 0 $spacing-md;
    font-size: $font-size-sm;
    color: $color-text-placeholder;
  }
}

.social-login {
  display: flex;
  justify-content: center;
  gap: $spacing-lg;
}

// 注册链接
.register-link {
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
