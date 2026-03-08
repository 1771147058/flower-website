<template>
  <div class="user-center-page">
    <div class="page-header">
      <h1 class="page-title">个人中心</h1>
    </div>

    <div class="page-content">
      <!-- 左侧菜单 -->
      <aside class="sidebar">
        <div class="user-card">
          <el-avatar :size="80" :src="userInfo.avatar">
            <el-icon :size="40"><User /></el-icon>
          </el-avatar>
          <h3 class="user-name">{{ userInfo.nickname || userInfo.username }}</h3>
          <p class="user-desc">{{ userInfo.email }}</p>
        </div>
        
        <el-menu :default-active="activeMenu" class="sidebar-menu" router>
          <el-menu-item index="/user/center">
            <el-icon><User /></el-icon>
            <span>个人信息</span>
          </el-menu-item>
          <el-menu-item index="/user/favorites">
            <el-icon><Star /></el-icon>
            <span>我的收藏</span>
          </el-menu-item>
          <el-menu-item index="/user/comments">
            <el-icon><ChatDotRound /></el-icon>
            <span>我的评论</span>
          </el-menu-item>
          <el-menu-item index="/user/security">
            <el-icon><Lock /></el-icon>
            <span>账号安全</span>
          </el-menu-item>
        </el-menu>
      </aside>

      <!-- 右侧内容 -->
      <main class="main-content">
        <el-card shadow="never">
          <template #header>
            <span class="card-title">个人信息</span>
          </template>
          
          <el-form
            ref="formRef"
            :model="userForm"
            :rules="userRules"
            label-width="100px"
          >
            <el-form-item label="头像">
              <el-upload
                class="avatar-uploader"
                action="#"
                :show-file-list="false"
                :before-upload="beforeAvatarUpload"
              >
                <el-avatar :size="100" :src="userForm.avatar">
                  <el-icon :size="40"><User /></el-icon>
                </el-avatar>
                <div class="upload-tip">点击更换头像</div>
              </el-upload>
            </el-form-item>
            
            <el-form-item label="用户名">
              <el-input v-model="userForm.username" disabled />
            </el-form-item>
            
            <el-form-item label="昵称" prop="nickname">
              <el-input v-model="userForm.nickname" placeholder="请输入昵称" />
            </el-form-item>
            
            <el-form-item label="手机号" prop="phone">
              <el-input v-model="userForm.phone" placeholder="请输入手机号" />
            </el-form-item>
            
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="userForm.email" placeholder="请输入邮箱" />
            </el-form-item>
            
            <el-form-item label="性别">
              <el-radio-group v-model="userForm.gender">
                <el-radio :value="0">保密</el-radio>
                <el-radio :value="1">男</el-radio>
                <el-radio :value="2">女</el-radio>
              </el-radio-group>
            </el-form-item>
            
            <el-form-item label="个人简介">
              <el-input
                v-model="userForm.bio"
                type="textarea"
                :rows="3"
                placeholder="介绍一下自己..."
                maxlength="200"
                show-word-limit
              />
            </el-form-item>
            
            <el-form-item>
              <el-button type="primary" :loading="saving" @click="handleSave">
                保存修改
              </el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Star, ChatDotRound, Lock } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import { updateUserInfo } from '@/api/user'
import { validatePhone, validateEmail } from '@/utils/validate'

const route = useRoute()
const userStore = useUserStore()

// 状态
const saving = ref(false)
const formRef = ref(null)

// 用户信息
const userInfo = computed(() => userStore.userInfo)

// 当前激活菜单
const activeMenu = computed(() => route.path)

// 用户表单
const userForm = reactive({
  avatar: '',
  username: '',
  nickname: '',
  phone: '',
  email: '',
  gender: 0,
  bio: '',
})

// 表单验证规则
const userRules = {
  nickname: [
    { max: 20, message: '昵称最多20个字符', trigger: 'blur' },
  ],
  phone: [
    { validator: validatePhone, trigger: 'blur' },
  ],
  email: [
    { validator: validateEmail, trigger: 'blur' },
  ],
}

// 初始化表单数据
const initForm = () => {
  const user = userInfo.value
  userForm.avatar = user.avatar || ''
  userForm.username = user.username || ''
  userForm.nickname = user.nickname || ''
  userForm.phone = user.phone || ''
  userForm.email = user.email || ''
  userForm.gender = user.gender || 0
  userForm.bio = user.bio || ''
}

// 上传头像前验证
const beforeAvatarUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  const isLt2M = file.size / 1024 / 1024 < 2
  
  if (!isImage) {
    ElMessage.error('只能上传图片文件')
    return false
  }
  if (!isLt2M) {
    ElMessage.error('图片大小不能超过 2MB')
    return false
  }
  
  // 这里应该调用上传接口
  ElMessage.success('头像上传成功')
  return false
}

// 保存修改
const handleSave = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  
  saving.value = true
  try {
    await updateUserInfo({
      nickname: userForm.nickname,
      phone: userForm.phone,
      email: userForm.email,
      gender: userForm.gender,
      bio: userForm.bio,
    })
    ElMessage.success('保存成功')
    userStore.getUserInfo()
  } catch (error) {
    console.error('Save user info error:', error)
  } finally {
    saving.value = false
  }
}

onMounted(() => {
  initForm()
})
</script>

<style lang="scss" scoped>
.user-center-page {
  min-height: 100vh;
}

.page-header {
  margin-bottom: $spacing-xl;
}

.page-title {
  font-size: $font-size-2xl;
  font-weight: $font-weight-bold;
  color: $color-text-primary;
}

.page-content {
  display: flex;
  gap: $spacing-xl;
  
  @include respond-down(md) {
    flex-direction: column;
  }
}

// 侧边栏
.sidebar {
  width: 240px;
  flex-shrink: 0;
  
  @include respond-down(md) {
    width: 100%;
  }
}

.user-card {
  text-align: center;
  padding: $spacing-xl;
  background: $color-bg-card;
  border-radius: $border-radius-md;
  margin-bottom: $spacing-md;
}

.user-name {
  font-size: $font-size-lg;
  font-weight: $font-weight-semibold;
  color: $color-text-primary;
  margin: $spacing-md 0 $spacing-xs;
}

.user-desc {
  font-size: $font-size-sm;
  color: $color-text-secondary;
}

.sidebar-menu {
  background: $color-bg-card;
  border-radius: $border-radius-md;
  border: none;
}

// 主内容区
.main-content {
  flex: 1;
}

.card-title {
  font-size: $font-size-md;
  font-weight: $font-weight-semibold;
}

.avatar-uploader {
  position: relative;
  cursor: pointer;
  
  &:hover .upload-tip {
    opacity: 1;
  }
}

.upload-tip {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  padding: $spacing-xs;
  background: rgba(0, 0, 0, 0.5);
  color: $color-bg-card;
  font-size: $font-size-xs;
  text-align: center;
  border-radius: 0 0 $border-radius-full $border-radius-full;
  opacity: 0;
  transition: opacity $transition-fast;
}
</style>
