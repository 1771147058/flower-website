<template>
  <footer class="app-footer">
    <div class="footer-content">
      <!-- 上部分 -->
      <div class="footer-top">
        <div class="container">
          <div class="footer-grid">
            <!-- 网站介绍 -->
            <div class="footer-section">
              <h3 class="section-title">花卉科普网站</h3>
              <p class="section-desc">
                致力于为广大花卉爱好者提供专业、全面的花卉知识科普平台，让每个人都能轻松了解花卉知识，享受园艺乐趣。
              </p>
              <div class="social-links">
                <a href="#" class="social-link" title="微信">
                  <el-icon :size="20"><ChatDotRound /></el-icon>
                </a>
                <a href="#" class="social-link" title="微博">
                  <el-icon :size="20"><Connection /></el-icon>
                </a>
                <a href="#" class="social-link" title="邮箱">
                  <el-icon :size="20"><Message /></el-icon>
                </a>
              </div>
            </div>

            <!-- 快速链接 -->
            <div class="footer-section">
              <h4 class="section-title">快速链接</h4>
              <ul class="link-list">
                <li><router-link to="/flowers">花卉百科</router-link></li>
                <li><router-link to="/care-guide">养护指南</router-link></li>
                <li><router-link to="/articles">资讯文章</router-link></li>
                <li><router-link to="/search">搜索花卉</router-link></li>
              </ul>
            </div>

            <!-- 热门分类 -->
            <div class="footer-section">
              <h4 class="section-title">热门分类</h4>
              <ul class="link-list">
                <li><router-link to="/flowers?category=rose">玫瑰</router-link></li>
                <li><router-link to="/flowers?category=orchid">兰花</router-link></li>
                <li><router-link to="/flowers?category=succulent">多肉植物</router-link></li>
                <li><router-link to="/flowers?category=lily">百合</router-link></li>
              </ul>
            </div>

            <!-- 联系我们 -->
            <div class="footer-section">
              <h4 class="section-title">联系我们</h4>
              <ul class="contact-list">
                <li>
                  <el-icon><Location /></el-icon>
                  <span>北京市朝阳区花卉科技园</span>
                </li>
                <li>
                  <el-icon><Phone /></el-icon>
                  <span>400-888-8888</span>
                </li>
                <li>
                  <el-icon><Message /></el-icon>
                  <span>contact@flower-science.com</span>
                </li>
                <li>
                  <el-icon><Clock /></el-icon>
                  <span>周一至周五 9:00-18:00</span>
                </li>
              </ul>
            </div>
          </div>
        </div>
      </div>

      <!-- 下部分 -->
      <div class="footer-bottom">
        <div class="container">
          <div class="bottom-content">
            <p class="copyright">
              Copyright 2024 花卉科普网站 All Rights Reserved
            </p>
            <div class="bottom-links">
              <a href="#">隐私政策</a>
              <span class="divider">|</span>
              <a href="#">用户协议</a>
              <span class="divider">|</span>
              <a href="#">网站地图</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  </footer>
</template>

<script setup>
import { ChatDotRound, Connection, Message, Location, Phone, Clock } from '@element-plus/icons-vue'
</script>

<style lang="scss" scoped>
.app-footer {
  background: $color-text-primary;
  color: $color-bg-card;
}

.footer-top {
  padding: $spacing-3xl 0;
}

.footer-grid {
  display: grid;
  grid-template-columns: 2fr 1fr 1fr 1.5fr;
  gap: $spacing-2xl;
  
  @include respond-down(lg) {
    grid-template-columns: repeat(2, 1fr);
  }
  
  @include respond-down(sm) {
    grid-template-columns: 1fr;
  }
}

.footer-section {
  .section-title {
    font-size: $font-size-lg;
    font-weight: $font-weight-semibold;
    margin-bottom: $spacing-lg;
    color: $color-bg-card;
  }
  
  .section-desc {
    font-size: $font-size-sm;
    line-height: 1.8;
    color: rgba($color-bg-card, 0.7);
    margin-bottom: $spacing-lg;
  }
}

.social-links {
  display: flex;
  gap: $spacing-md;
}

.social-link {
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: rgba($color-bg-card, 0.1);
  border-radius: $border-radius-full;
  color: $color-bg-card;
  transition: all $transition-fast;
  
  &:hover {
    background: $color-primary;
    transform: translateY(-2px);
  }
}

.link-list {
  list-style: none;
  padding: 0;
  margin: 0;
  
  li {
    margin-bottom: $spacing-sm;
  }
  
  a {
    font-size: $font-size-sm;
    color: rgba($color-bg-card, 0.7);
    text-decoration: none;
    transition: color $transition-fast;
    
    &:hover {
      color: $color-bg-card;
    }
  }
}

.contact-list {
  list-style: none;
  padding: 0;
  margin: 0;
  
  li {
    display: flex;
    align-items: center;
    gap: $spacing-sm;
    font-size: $font-size-sm;
    color: rgba($color-bg-card, 0.7);
    margin-bottom: $spacing-md;
    
    .el-icon {
      color: $color-primary;
    }
  }
}

.footer-bottom {
  padding: $spacing-lg 0;
  border-top: 1px solid rgba($color-bg-card, 0.1);
}

.bottom-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
  
  @include respond-down(sm) {
    flex-direction: column;
    gap: $spacing-md;
    text-align: center;
  }
}

.copyright {
  font-size: $font-size-sm;
  color: rgba($color-bg-card, 0.6);
  margin: 0;
}

.bottom-links {
  display: flex;
  align-items: center;
  gap: $spacing-sm;
  
  a {
    font-size: $font-size-sm;
    color: rgba($color-bg-card, 0.6);
    text-decoration: none;
    transition: color $transition-fast;
    
    &:hover {
      color: $color-bg-card;
    }
  }
  
  .divider {
    color: rgba($color-bg-card, 0.3);
  }
}
</style>
