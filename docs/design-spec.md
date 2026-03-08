# 花卉科普网站 UI/UX 设计规范

**文档版本**: v1.0  
**创建日期**: 2026-03-07  
**设计负责人**: UI/UX 设计师

---

## 1. 设计概述

### 1.1 设计理念

花卉科普网站的设计理念围绕"自然、清新、专业"展开，通过绿色主色调营造自然生态氛围，结合简洁现代的界面设计，为用户提供愉悦的浏览体验。

### 1.2 设计原则

| 原则 | 说明 |
|-----|------|
| **自然清新** | 采用绿色系配色，营造自然生态氛围 |
| **简洁直观** | 界面布局清晰，信息层次分明 |
| **专业可信** | 设计风格专业，提升内容可信度 |
| **响应式适配** | 支持多终端访问，体验一致 |
| **无障碍设计** | 遵循WCAG 2.1 AA标准，确保可访问性 |

---

## 2. 配色方案

### 2.1 主色调

以绿色为主色调，象征自然、生命与希望，契合花卉主题。

#### 主色系列

| 颜色名称 | 色值 | 用途 | 预览 |
|---------|------|------|------|
| **主绿色** | `#2E7D32` | 品牌主色、主要按钮、重点强调 | ![主绿色](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%232E7D32' width='40' height='20'/></svg>) |
| **主绿色浅** | `#4CAF50` | 悬停状态、次要按钮 | ![主绿色浅](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%234CAF50' width='40' height='20'/></svg>) |
| **主绿色深** | `#1B5E20` | 按下状态、深色背景 | ![主绿色深](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%231B5E20' width='40' height='20'/></svg>) |
| **主绿色背景** | `#E8F5E9` | 背景色、卡片背景 | ![主绿色背景](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%23E8F5E9' width='40' height='20'/></svg>) |

### 2.2 辅助色

#### 辅助色系列

| 颜色名称 | 色值 | 用途 | 预览 |
|---------|------|------|------|
| **辅助绿色** | `#81C784` | 成功提示、图标装饰 | ![辅助绿色](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%2381C784' width='40' height='20'/></svg>) |
| **辅助青色** | `#26A69A` | 特殊强调、标签 | ![辅助青色](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%2326A69A' width='40' height='20'/></svg>) |
| **辅助棕色** | `#8D6E63` | 土壤元素、自然感 | ![辅助棕色](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%238D6E63' width='40' height='20'/></svg>) |

### 2.3 功能色

#### 功能色系列

| 颜色名称 | 色值 | 用途 | 预览 |
|---------|------|------|------|
| **成功色** | `#4CAF50` | 成功状态、正向反馈 | ![成功色](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%234CAF50' width='40' height='20'/></svg>) |
| **警告色** | `#FF9800` | 警告提示、注意事项 | ![警告色](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%23FF9800' width='40' height='20'/></svg>) |
| **错误色** | `#F44336` | 错误状态、危险操作 | ![错误色](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%23F44336' width='40' height='20'/></svg>) |
| **信息色** | `#2196F3` | 信息提示、帮助说明 | ![信息色](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%232196F3' width='40' height='20'/></svg>) |

### 2.4 中性色

#### 中性色系列

| 颜色名称 | 色值 | 用途 | 预览 |
|---------|------|------|------|
| **标题黑** | `#1A1A1A` | 一级标题、重要文字 | ![标题黑](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%231A1A1A' width='40' height='20'/></svg>) |
| **正文灰** | `#333333` | 正文内容、二级标题 | ![正文灰](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%23333333' width='40' height='20'/></svg>) |
| **次要灰** | `#666666` | 次要文字、说明文字 | ![次要灰](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%23666666' width='40' height='20'/></svg>) |
| **辅助灰** | `#999999` | 辅助信息、占位文字 | ![辅助灰](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%23999999' width='40' height='20'/></svg>) |
| **边框灰** | `#E0E0E0` | 边框、分割线 | ![边框灰](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%23E0E0E0' width='40' height='20'/></svg>) |
| **背景灰** | `#F5F5F5` | 页面背景、区块背景 | ![背景灰](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%23F5F5F5' width='40' height='20'/></svg>) |
| **纯白色** | `#FFFFFF` | 卡片背景、内容区域 | ![纯白色](data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' width='40' height='20'><rect fill='%23FFFFFF' width='40' height='20'/></svg>) |

### 2.5 渐变色

#### 渐变色系列

| 渐变名称 | 渐变值 | 用途 |
|---------|--------|------|
| **主渐变** | `linear-gradient(135deg, #2E7D32 0%, #4CAF50 100%)` | 主按钮、Banner背景 |
| **浅绿渐变** | `linear-gradient(180deg, #E8F5E9 0%, #FFFFFF 100%)` | 页面背景渐变 |
| **卡片渐变** | `linear-gradient(180deg, #FFFFFF 0%, #F5F5F5 100%)` | 卡片悬停效果 |

### 2.6 配色对比度

确保所有文字与背景的对比度符合 WCAG 2.1 AA 标准（对比度 >= 4.5:1）。

| 组合 | 对比度 | 是否合规 |
|-----|--------|---------|
| `#1A1A1A` on `#FFFFFF` | 17.4:1 | 符合 AAA |
| `#333333` on `#FFFFFF` | 12.6:1 | 符合 AAA |
| `#666666` on `#FFFFFF` | 5.7:1 | 符合 AA |
| `#FFFFFF` on `#2E7D32` | 5.1:1 | 符合 AA |
| `#2E7D32` on `#FFFFFF` | 5.1:1 | 符合 AA |

---

## 3. 字体规范

### 3.1 字体家族

```css
/* 主字体 */
font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC', 
             'Hiragino Sans GB', 'Microsoft YaHei', 'Helvetica Neue', 
             Helvetica, Arial, sans-serif;

/* 等宽字体（代码展示） */
font-family: 'SF Mono', 'Monaco', 'Inconsolata', 'Fira Mono', 
             'Droid Sans Mono', 'Source Code Pro', monospace;
```

### 3.2 字体大小

采用 8px 基准的字体大小体系，确保视觉层次清晰。

| 层级 | 大小 | 行高 | 字重 | 用途 |
|-----|------|------|------|------|
| **H1** | 32px | 1.25 | 600 | 页面主标题 |
| **H2** | 24px | 1.33 | 600 | 区块标题 |
| **H3** | 20px | 1.4 | 600 | 小节标题 |
| **H4** | 18px | 1.44 | 500 | 卡片标题 |
| **正文大** | 16px | 1.5 | 400 | 主要正文内容 |
| **正文** | 14px | 1.5 | 400 | 常规正文内容 |
| **正文小** | 13px | 1.5 | 400 | 辅助说明文字 |
| **辅助文字** | 12px | 1.5 | 400 | 标签、提示文字 |

### 3.3 字体样式

```scss
// 标题样式
.heading-1 {
  font-size: 32px;
  line-height: 1.25;
  font-weight: 600;
  color: $color-text-primary;
}

.heading-2 {
  font-size: 24px;
  line-height: 1.33;
  font-weight: 600;
  color: $color-text-primary;
}

.heading-3 {
  font-size: 20px;
  line-height: 1.4;
  font-weight: 600;
  color: $color-text-primary;
}

.heading-4 {
  font-size: 18px;
  line-height: 1.44;
  font-weight: 500;
  color: $color-text-primary;
}

// 正文样式
.body-large {
  font-size: 16px;
  line-height: 1.5;
  font-weight: 400;
  color: $color-text-regular;
}

.body-regular {
  font-size: 14px;
  line-height: 1.5;
  font-weight: 400;
  color: $color-text-regular;
}

.body-small {
  font-size: 13px;
  line-height: 1.5;
  font-weight: 400;
  color: $color-text-secondary;
}

.caption {
  font-size: 12px;
  line-height: 1.5;
  font-weight: 400;
  color: $color-text-placeholder;
}
```

---

## 4. 间距规范

### 4.1 间距体系

采用 4px 基准的间距体系，确保布局的一致性和节奏感。

| 间距名称 | 数值 | 用途 |
|---------|------|------|
| **xs** | 4px | 极小间距、图标与文字间距 |
| **sm** | 8px | 小间距、组件内部间距 |
| **md** | 12px | 中等间距、相关元素间距 |
| **lg** | 16px | 大间距、组件间距 |
| **xl** | 24px | 较大间距、区块间距 |
| **2xl** | 32px | 大区块间距 |
| **3xl** | 48px | 页面区块间距 |
| **4xl** | 64px | 页面顶部间距 |

### 4.2 内边距规范

| 组件类型 | 内边距 | 说明 |
|---------|--------|------|
| **按钮（小）** | 8px 16px | 紧凑型按钮 |
| **按钮（默认）** | 12px 24px | 常规按钮 |
| **按钮（大）** | 16px 32px | 主要操作按钮 |
| **卡片** | 20px | 卡片内边距 |
| **表单项** | 12px 16px | 表单输入框内边距 |
| **弹窗** | 24px | 弹窗内容区域内边距 |
| **页面容器** | 24px | 页面两侧内边距（移动端） |
| **页面容器** | 40px | 页面两侧内边距（PC端） |

### 4.3 外边距规范

| 场景 | 外边距 | 说明 |
|-----|--------|------|
| **段落间距** | 16px | 段落之间的间距 |
| **列表项间距** | 12px | 列表项之间的间距 |
| **表单项间距** | 24px | 表单项之间的间距 |
| **卡片间距** | 24px | 卡片之间的间距 |
| **区块间距** | 48px | 页面区块之间的间距 |

---

## 5. 圆角规范

### 5.1 圆角大小

| 圆角名称 | 数值 | 用途 |
|---------|------|------|
| **xs** | 2px | 标签、徽章 |
| **sm** | 4px | 按钮、输入框 |
| **md** | 8px | 卡片、下拉菜单 |
| **lg** | 12px | 弹窗、大卡片 |
| **xl** | 16px | 特殊卡片、图片容器 |
| **full** | 9999px | 圆形头像、圆形按钮 |

### 5.2 圆角应用

```scss
// 按钮圆角
.button {
  border-radius: $border-radius-sm;
}

// 卡片圆角
.card {
  border-radius: $border-radius-md;
}

// 弹窗圆角
.dialog {
  border-radius: $border-radius-lg;
}

// 头像圆角
.avatar {
  border-radius: $border-radius-full;
}
```

---

## 6. 阴影规范

### 6.1 阴影层级

| 阴影名称 | 阴影值 | 用途 |
|---------|--------|------|
| **shadow-sm** | `0 1px 2px rgba(0, 0, 0, 0.05)` | 轻微阴影、悬停效果 |
| **shadow-md** | `0 2px 8px rgba(0, 0, 0, 0.08)` | 卡片、下拉菜单 |
| **shadow-lg** | `0 4px 16px rgba(0, 0, 0, 0.12)` | 弹窗、悬浮卡片 |
| **shadow-xl** | `0 8px 24px rgba(0, 0, 0, 0.16)` | 模态框、重要弹窗 |

### 6.2 阴影应用

```scss
// 卡片阴影
.card {
  box-shadow: $shadow-md;
  
  &:hover {
    box-shadow: $shadow-lg;
    transform: translateY(-2px);
  }
}

// 弹窗阴影
.dialog {
  box-shadow: $shadow-xl;
}
```

---

## 7. 图标规范

### 7.1 图标尺寸

| 尺寸名称 | 数值 | 用途 |
|---------|------|------|
| **xs** | 12px | 极小图标、状态图标 |
| **sm** | 16px | 小图标、按钮图标 |
| **md** | 20px | 常规图标、导航图标 |
| **lg** | 24px | 大图标、功能图标 |
| **xl** | 32px | 特大图标、空状态图标 |

### 7.2 图标风格

- 使用 Element Plus 图标库作为基础
- 线性图标为主，填充图标用于激活状态
- 图标颜色与文字颜色保持一致
- 图标与文字垂直居中对齐

---

## 8. 响应式断点

### 8.1 断点定义

| 断点名称 | 范围 | 设备类型 |
|---------|------|---------|
| **xs** | < 576px | 小型手机 |
| **sm** | >= 576px | 大型手机 |
| **md** | >= 768px | 平板电脑 |
| **lg** | >= 992px | 小型桌面 |
| **xl** | >= 1200px | 标准桌面 |
| **xxl** | >= 1400px | 大型桌面 |

### 8.2 响应式布局

#### 栅格系统

```scss
// 栅格列数
$grid-columns: 24;

// 栅格间距
$grid-gutter-width: 24px;

// 响应式容器宽度
$container-max-widths: (
  sm: 540px,
  md: 720px,
  lg: 960px,
  xl: 1140px,
  xxl: 1320px
);
```

#### 布局适配

| 布局类型 | PC端 (>=1200px) | 平板 (768px-1199px) | 移动端 (<768px) |
|---------|----------------|-------------------|----------------|
| **容器宽度** | 1200px | 100% - 48px | 100% - 32px |
| **导航栏** | 水平导航 | 水平导航 | 汉堡菜单 |
| **侧边栏** | 固定展示 | 可收起 | 隐藏 |
| **卡片列数** | 4列 | 3列 | 2列 |
| **详情布局** | 左右分栏 | 上下分栏 | 单列 |

### 8.3 媒体查询

```scss
// 断点变量
$breakpoints: (
  xs: 0,
  sm: 576px,
  md: 768px,
  lg: 992px,
  xl: 1200px,
  xxl: 1400px
);

// 响应式混入
@mixin respond-to($breakpoint) {
  @if map-has-key($breakpoints, $breakpoint) {
    @media (min-width: map-get($breakpoints, $breakpoint)) {
      @content;
    }
  }
}

@mixin respond-down($breakpoint) {
  @if map-has-key($breakpoints, $breakpoint) {
    @media (max-width: map-get($breakpoints, $breakpoint) - 1) {
      @content;
    }
  }
}

// 使用示例
.container {
  padding: 16px;
  
  @include respond-to(md) {
    padding: 24px;
  }
  
  @include respond-to(xl) {
    padding: 40px;
    max-width: 1200px;
    margin: 0 auto;
  }
}
```

---

## 9. 组件设计规范

### 9.1 按钮组件

#### 按钮类型

| 类型 | 样式 | 用途 |
|-----|------|------|
| **主要按钮** | 绿色填充 | 主要操作、提交表单 |
| **次要按钮** | 绿色描边 | 次要操作、取消 |
| **文字按钮** | 纯文字 | 链接跳转、辅助操作 |
| **危险按钮** | 红色填充 | 删除、危险操作 |

#### 按钮尺寸

| 尺寸 | 高度 | 内边距 | 字体大小 |
|-----|------|--------|---------|
| **小** | 32px | 8px 16px | 13px |
| **默认** | 40px | 12px 24px | 14px |
| **大** | 48px | 16px 32px | 16px |

#### 按钮状态

```scss
// 主要按钮
.btn-primary {
  background-color: $color-primary;
  color: #FFFFFF;
  border-radius: $border-radius-sm;
  
  &:hover {
    background-color: $color-primary-light;
  }
  
  &:active {
    background-color: $color-primary-dark;
  }
  
  &:disabled {
    background-color: $color-primary-light;
    opacity: 0.6;
    cursor: not-allowed;
  }
}
```

### 9.2 表单组件

#### 输入框

| 状态 | 边框颜色 | 说明 |
|-----|---------|------|
| **默认** | `#E0E0E0` | 未聚焦状态 |
| **聚焦** | `#2E7D32` | 输入焦点状态 |
| **错误** | `#F44336` | 验证错误状态 |
| **禁用** | `#F5F5F5` | 禁用状态 |

#### 表单布局

```scss
// 表单项
.form-item {
  margin-bottom: 24px;
  
  .form-label {
    display: block;
    margin-bottom: 8px;
    font-size: 14px;
    color: $color-text-regular;
    
    .required {
      color: $color-danger;
      margin-left: 4px;
    }
  }
  
  .form-input {
    width: 100%;
    height: 40px;
    padding: 0 16px;
    border: 1px solid $color-border;
    border-radius: $border-radius-sm;
    font-size: 14px;
    
    &:focus {
      border-color: $color-primary;
      outline: none;
      box-shadow: 0 0 0 2px rgba($color-primary, 0.1);
    }
  }
  
  .form-error {
    margin-top: 4px;
    font-size: 12px;
    color: $color-danger;
  }
}
```

### 9.3 卡片组件

#### 花卉卡片

```scss
.flower-card {
  background: #FFFFFF;
  border-radius: $border-radius-md;
  overflow: hidden;
  box-shadow: $shadow-md;
  transition: all 0.3s ease;
  
  &:hover {
    box-shadow: $shadow-lg;
    transform: translateY(-4px);
  }
  
  .card-image {
    width: 100%;
    height: 200px;
    object-fit: cover;
  }
  
  .card-content {
    padding: 16px;
    
    .card-title {
      font-size: 16px;
      font-weight: 600;
      color: $color-text-primary;
      margin-bottom: 8px;
    }
    
    .card-tags {
      display: flex;
      gap: 8px;
      flex-wrap: wrap;
      
      .tag {
        padding: 2px 8px;
        background: $color-primary-bg;
        color: $color-primary;
        font-size: 12px;
        border-radius: $border-radius-xs;
      }
    }
  }
}
```

### 9.4 导航组件

#### 顶部导航

```scss
.app-header {
  position: sticky;
  top: 0;
  z-index: 1000;
  background: #FFFFFF;
  box-shadow: $shadow-sm;
  
  .header-container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 24px;
    height: 64px;
    display: flex;
    align-items: center;
    justify-content: space-between;
  }
  
  .logo {
    display: flex;
    align-items: center;
    gap: 12px;
    font-size: 20px;
    font-weight: 600;
    color: $color-primary;
    
    img {
      height: 36px;
    }
  }
  
  .nav-menu {
    display: flex;
    gap: 32px;
    
    .nav-item {
      font-size: 15px;
      color: $color-text-regular;
      transition: color 0.2s;
      
      &:hover,
      &.active {
        color: $color-primary;
      }
    }
  }
  
  .header-actions {
    display: flex;
    align-items: center;
    gap: 16px;
  }
}
```

### 9.5 分页组件

```scss
.pagination {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  margin-top: 32px;
  
  .page-item {
    min-width: 32px;
    height: 32px;
    padding: 0 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    border: 1px solid $color-border;
    border-radius: $border-radius-sm;
    font-size: 14px;
    color: $color-text-regular;
    cursor: pointer;
    transition: all 0.2s;
    
    &:hover {
      border-color: $color-primary;
      color: $color-primary;
    }
    
    &.active {
      background: $color-primary;
      border-color: $color-primary;
      color: #FFFFFF;
    }
    
    &.disabled {
      opacity: 0.5;
      cursor: not-allowed;
    }
  }
}
```

---

## 10. 动效规范

### 10.1 过渡时间

| 类型 | 时长 | 用途 |
|-----|------|------|
| **快速** | 150ms | 按钮状态变化、图标切换 |
| **常规** | 300ms | 卡片悬停、下拉展开 |
| **慢速** | 500ms | 弹窗出现、页面切换 |

### 10.2 缓动函数

```scss
// 缓动函数
$ease-in-out: cubic-bezier(0.4, 0, 0.2, 1);
$ease-out: cubic-bezier(0.0, 0, 0.2, 1);
$ease-in: cubic-bezier(0.4, 0, 1, 1);
```

### 10.3 常用动画

```scss
// 淡入淡出
.fade-enter-active,
.fade-leave-active {
  transition: opacity 300ms $ease-in-out;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

// 滑入滑出
.slide-enter-active,
.slide-leave-active {
  transition: transform 300ms $ease-in-out;
}

.slide-enter-from {
  transform: translateY(-10px);
}

.slide-leave-to {
  transform: translateY(10px);
}

// 缩放
.scale-enter-active,
.scale-leave-active {
  transition: all 300ms $ease-in-out;
}

.scale-enter-from,
.scale-leave-to {
  transform: scale(0.95);
  opacity: 0;
}
```

---

## 11. 无障碍设计

### 11.1 对比度要求

- 正文文字与背景对比度 >= 4.5:1
- 大标题（>=18px 加粗或 >=24px）与背景对比度 >= 3:1
- 图标与背景对比度 >= 3:1

### 11.2 焦点管理

```scss
// 焦点样式
:focus-visible {
  outline: 2px solid $color-primary;
  outline-offset: 2px;
}

// 跳过链接
.skip-link {
  position: absolute;
  top: -40px;
  left: 0;
  padding: 8px 16px;
  background: $color-primary;
  color: #FFFFFF;
  z-index: 9999;
  
  &:focus {
    top: 0;
  }
}
```

### 11.3 语义化标签

- 使用语义化 HTML 标签（header, nav, main, article, section, aside, footer）
- 为图片添加有意义的 alt 属性
- 为表单元素关联 label
- 为交互元素添加适当的 ARIA 属性

---

## 12. 设计交付规范

### 12.1 设计文件命名

```
[项目名]_[页面名]_[版本号].[格式]
例如：flower-website_home_v1.0.fig
```

### 12.2 切图规范

| 类型 | 格式 | 说明 |
|-----|------|------|
| **图标** | SVG | 矢量格式，支持缩放 |
| **照片** | WebP/JPG | 压缩后使用 |
| **透明图** | PNG/WebP | 支持透明背景 |
| **背景图** | WebP | 压缩后使用 |

### 12.3 资源目录结构

```
frontend/src/assets/
├── images/
│   ├── logo/
│   ├── icons/
│   ├── flowers/
│   └── banners/
├── fonts/
└── styles/
    ├── variables.scss
    ├── reset.scss
    ├── common.scss
    └── index.scss
```

---

## 13. 附录

### 13.1 CSS 变量汇总

```scss
:root {
  /* 主色 */
  --color-primary: #2E7D32;
  --color-primary-light: #4CAF50;
  --color-primary-dark: #1B5E20;
  --color-primary-bg: #E8F5E9;
  
  /* 功能色 */
  --color-success: #4CAF50;
  --color-warning: #FF9800;
  --color-danger: #F44336;
  --color-info: #2196F3;
  
  /* 文字色 */
  --color-text-primary: #1A1A1A;
  --color-text-regular: #333333;
  --color-text-secondary: #666666;
  --color-text-placeholder: #999999;
  
  /* 边框色 */
  --color-border: #E0E0E0;
  --color-border-light: #F5F5F5;
  
  /* 背景色 */
  --color-bg-page: #F5F5F5;
  --color-bg-card: #FFFFFF;
  
  /* 圆角 */
  --border-radius-xs: 2px;
  --border-radius-sm: 4px;
  --border-radius-md: 8px;
  --border-radius-lg: 12px;
  --border-radius-xl: 16px;
  
  /* 阴影 */
  --shadow-sm: 0 1px 2px rgba(0, 0, 0, 0.05);
  --shadow-md: 0 2px 8px rgba(0, 0, 0, 0.08);
  --shadow-lg: 0 4px 16px rgba(0, 0, 0, 0.12);
  --shadow-xl: 0 8px 24px rgba(0, 0, 0, 0.16);
  
  /* 间距 */
  --spacing-xs: 4px;
  --spacing-sm: 8px;
  --spacing-md: 12px;
  --spacing-lg: 16px;
  --spacing-xl: 24px;
  --spacing-2xl: 32px;
  --spacing-3xl: 48px;
  --spacing-4xl: 64px;
  
  /* 字体大小 */
  --font-size-xs: 12px;
  --font-size-sm: 13px;
  --font-size-base: 14px;
  --font-size-md: 16px;
  --font-size-lg: 18px;
  --font-size-xl: 20px;
  --font-size-2xl: 24px;
  --font-size-3xl: 32px;
  
  /* 行高 */
  --line-height: 1.5;
  
  /* 过渡 */
  --transition-fast: 150ms;
  --transition-base: 300ms;
  --transition-slow: 500ms;
  
  /* 断点 */
  --breakpoint-xs: 0;
  --breakpoint-sm: 576px;
  --breakpoint-md: 768px;
  --breakpoint-lg: 992px;
  --breakpoint-xl: 1200px;
  --breakpoint-xxl: 1400px;
}
```

### 13.2 参考资源

- [Element Plus 设计规范](https://element-plus.org/zh-CN/guide/design.html)
- [WCAG 2.1 指南](https://www.w3.org/TR/WCAG21/)
- [Material Design 配色工具](https://material.io/resources/color/)
- [Google Fonts](https://fonts.google.com/)

---

**文档结束**
