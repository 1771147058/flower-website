# 花卉科普网站数据库设计文档

**文档版本**: v1.0  
**创建日期**: 2026-03-07  
**数据库版本**: MySQL 8.0  
**设计人员**: 数据库专家

---

## 1. 数据库概述

### 1.1 数据库信息

| 项目 | 说明 |
|-----|------|
| 数据库名称 | flower_science |
| 字符集 | utf8mb4 |
| 排序规则 | utf8mb4_unicode_ci |
| 存储引擎 | InnoDB |
| 数据库版本 | MySQL 8.0+ |

### 1.2 设计原则

1. **命名规范**：采用下划线命名法（snake_case），表名使用小写字母
2. **主键设计**：所有表使用 `BIGINT` 类型的自增主键
3. **时间字段**：所有表包含 `create_time`（创建时间）和 `update_time`（更新时间）
4. **软删除**：使用 `is_deleted` 字段实现逻辑删除，0-未删除，1-已删除
5. **索引策略**：根据查询模式合理设计索引，避免过度索引
6. **外键约束**：不使用物理外键，通过应用层保证数据一致性

---

## 2. ER图描述

### 2.1 实体关系图

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              花卉科普网站数据库ER图                               │
└─────────────────────────────────────────────────────────────────────────────────┘

                              ┌──────────────┐
                              │   sys_role   │
                              │  (角色表)     │
                              └──────┬───────┘
                                     │ 1
                                     │
                                     │ N
                              ┌──────┴───────┐
                              │   sys_user   │
                              │  (用户表)     │
                              └──────┬───────┘
                                     │
                    ┌────────────────┼────────────────┐
                    │ 1              │ 1              │ 1
                    │                │                │
                    │ N              │ N              │ N
           ┌────────┴──────┐ ┌──────┴──────┐ ┌──────┴──────┐
           │ user_favorite │ │ user_comment│ │             │
           │  (收藏表)      │ │  (评论表)    │ │             │
           └───────┬───────┘ └──────┬──────┘ └─────────────┘
                   │ N              │ N
                   │                │
                   │ 1              │ 1
           ┌───────┴───────┐ ┌──────┴──────┐
           │    flower     │ │   flower    │
           │  (花卉表)      │ │  (花卉表)    │
           └───────┬───────┘ └─────────────┘
                   │
         ┌─────────┼─────────┐
         │ 1       │ 1       │ 1
         │         │         │
         │ N       │ N       │ N
  ┌──────┴──────┐  │  ┌──────┴──────┐
  │flower_image │  │  │ care_guide  │
  │ (花卉图片表) │  │  │ (养护指南表) │
  └─────────────┘  │  └─────────────┘
                   │
                   │ N
                   │ 1
           ┌───────┴───────┐
           │flower_category│
           │  (分类表)      │
           └───────────────┘

  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐
  │   article    │  │    banner    │  │   sys_dict   │
  │  (资讯表)     │  │  (轮播图表)   │  │  (字典表)     │
  └──────────────┘  └──────────────┘  └──────────────┘
```

### 2.2 实体关系说明

| 关系 | 类型 | 说明 |
|-----|------|------|
| sys_role → sys_user | 1:N | 一个角色可分配给多个用户 |
| sys_user → user_favorite | 1:N | 一个用户可有多条收藏记录 |
| sys_user → user_comment | 1:N | 一个用户可发表多条评论 |
| flower_category → flower | 1:N | 一个分类下可有多朵花卉 |
| flower → flower_image | 1:N | 一朵花卉可有多张图片 |
| flower → user_favorite | 1:N | 一朵花卉可被多个用户收藏 |
| flower → user_comment | 1:N | 一朵花卉可有多条评论 |
| flower → care_guide | 1:N | 一朵花卉可有多篇养护指南 |

---

## 3. 表结构详细设计

### 3.1 用户表 (sys_user)

**表说明**：存储系统用户基本信息，包括普通用户和管理员。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| username | VARCHAR(50) | NOT NULL | - | 用户名（登录账号） |
| password | VARCHAR(255) | NOT NULL | - | 密码（BCrypt加密） |
| nickname | VARCHAR(50) | NULL | NULL | 昵称 |
| email | VARCHAR(100) | NULL | NULL | 邮箱 |
| phone | VARCHAR(20) | NULL | NULL | 手机号 |
| avatar | VARCHAR(500) | NULL | NULL | 头像URL |
| gender | TINYINT | NULL | 0 | 性别：0-未知 1-男 2-女 |
| role_id | BIGINT | NOT NULL | 2 | 角色ID |
| status | TINYINT | NOT NULL | 1 | 状态：0-禁用 1-正常 |
| last_login_time | DATETIME | NULL | NULL | 最后登录时间 |
| last_login_ip | VARCHAR(50) | NULL | NULL | 最后登录IP |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| uk_username | 唯一索引 | username | 用户名唯一 |
| idx_phone | 普通索引 | phone | 手机号查询 |
| idx_email | 普通索引 | email | 邮箱查询 |
| idx_role_id | 普通索引 | role_id | 角色查询 |
| idx_status | 普通索引 | status | 状态筛选 |

---

### 3.2 角色表 (sys_role)

**表说明**：存储系统角色信息，用于权限控制。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| role_name | VARCHAR(50) | NOT NULL | - | 角色名称 |
| role_code | VARCHAR(50) | NOT NULL | - | 角色编码 |
| description | VARCHAR(255) | NULL | NULL | 角色描述 |
| sort | INT | NOT NULL | 0 | 排序号 |
| status | TINYINT | NOT NULL | 1 | 状态：0-禁用 1-正常 |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| uk_role_code | 唯一索引 | role_code | 角色编码唯一 |

---

### 3.3 花卉分类表 (flower_category)

**表说明**：存储花卉分类信息，支持二级分类结构。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| parent_id | BIGINT | NOT NULL | 0 | 父分类ID，0表示一级分类 |
| category_name | VARCHAR(50) | NOT NULL | - | 分类名称 |
| category_icon | VARCHAR(255) | NULL | NULL | 分类图标URL |
| description | VARCHAR(255) | NULL | NULL | 分类描述 |
| sort | INT | NOT NULL | 0 | 排序号（升序） |
| status | TINYINT | NOT NULL | 1 | 状态：0-禁用 1-正常 |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| idx_parent_id | 普通索引 | parent_id | 父分类查询 |
| idx_sort | 普通索引 | sort | 排序查询 |

---

### 3.4 花卉信息表 (flower)

**表说明**：存储花卉详细信息，是系统的核心数据表。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| category_id | BIGINT | NOT NULL | - | 分类ID |
| name | VARCHAR(100) | NOT NULL | - | 花卉名称 |
| scientific_name | VARCHAR(100) | NULL | NULL | 学名 |
| alias | VARCHAR(255) | NULL | NULL | 别名（逗号分隔） |
| main_image | VARCHAR(500) | NOT NULL | - | 主图URL |
| description | TEXT | NULL | NULL | 形态特征描述 |
| habit | TEXT | NULL | NULL | 生长习性 |
| distribution | VARCHAR(255) | NULL | NULL | 分布区域 |
| flowering_period | VARCHAR(50) | NULL | NULL | 花期 |
| light_requirement | VARCHAR(50) | NULL | NULL | 光照需求 |
| water_requirement | VARCHAR(50) | NULL | NULL | 水分需求 |
| soil_requirement | VARCHAR(255) | NULL | NULL | 土壤要求 |
| temperature | VARCHAR(50) | NULL | NULL | 适宜温度范围 |
| fertilizer | TEXT | NULL | NULL | 施肥建议 |
| propagation | VARCHAR(255) | NULL | NULL | 繁殖方式 |
| difficulty | TINYINT | NOT NULL | 3 | 养护难度：1-5（1最易） |
| flower_language | VARCHAR(255) | NULL | NULL | 花语寓意 |
| view_count | INT | NOT NULL | 0 | 浏览量 |
| favorite_count | INT | NOT NULL | 0 | 收藏数 |
| comment_count | INT | NOT NULL | 0 | 评论数 |
| status | TINYINT | NOT NULL | 1 | 状态：0-下架 1-上架 |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| idx_category_id | 普通索引 | category_id | 分类查询 |
| idx_name | 普通索引 | name | 名称搜索 |
| idx_view_count | 普通索引 | view_count | 热门排序 |
| idx_status | 普通索引 | status | 状态筛选 |
| idx_create_time | 普通索引 | create_time | 时间排序 |
| idx_difficulty | 普通索引 | difficulty | 难度筛选 |

---

### 3.5 花卉图片表 (flower_image)

**表说明**：存储花卉的多张图片信息。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| flower_id | BIGINT | NOT NULL | - | 花卉ID |
| image_url | VARCHAR(500) | NOT NULL | - | 图片URL |
| image_title | VARCHAR(100) | NULL | NULL | 图片标题 |
| sort | INT | NOT NULL | 0 | 排序号 |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| idx_flower_id | 普通索引 | flower_id | 花卉ID查询 |

---

### 3.6 养护指南表 (care_guide)

**表说明**：存储花卉养护指南文章。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| flower_id | BIGINT | NULL | NULL | 关联花卉ID（可为空，通用指南） |
| category_id | BIGINT | NULL | NULL | 关联分类ID |
| title | VARCHAR(200) | NOT NULL | - | 文章标题 |
| cover_image | VARCHAR(500) | NULL | NULL | 封面图片URL |
| guide_type | TINYINT | NOT NULL | 1 | 指南类型：1-季节养护 2-花卉养护 3-通用养护 |
| season | TINYINT | NULL | NULL | 季节：1-春 2-夏 3-秋 4-冬 |
| content | LONGTEXT | NOT NULL | - | 文章内容（富文本） |
| summary | VARCHAR(500) | NULL | NULL | 文章摘要 |
| view_count | INT | NOT NULL | 0 | 浏览量 |
| sort | INT | NOT NULL | 0 | 排序号 |
| status | TINYINT | NOT NULL | 1 | 状态：0-下架 1-上架 |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| idx_flower_id | 普通索引 | flower_id | 花卉查询 |
| idx_category_id | 普通索引 | category_id | 分类查询 |
| idx_guide_type | 普通索引 | guide_type | 类型筛选 |
| idx_season | 普通索引 | season | 季节筛选 |
| idx_status | 普通索引 | status | 状态筛选 |

---

### 3.7 用户收藏表 (user_favorite)

**表说明**：存储用户收藏花卉的记录。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| user_id | BIGINT | NOT NULL | - | 用户ID |
| flower_id | BIGINT | NOT NULL | - | 花卉ID |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| uk_user_flower | 唯一索引 | user_id, flower_id | 用户花卉唯一 |
| idx_flower_id | 普通索引 | flower_id | 花卉收藏数统计 |

---

### 3.8 用户评论表 (user_comment)

**表说明**：存储用户对花卉的评论记录。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| user_id | BIGINT | NOT NULL | - | 用户ID |
| flower_id | BIGINT | NOT NULL | - | 花卉ID |
| parent_id | BIGINT | NOT NULL | 0 | 父评论ID，0表示一级评论 |
| reply_user_id | BIGINT | NULL | NULL | 回复用户ID |
| content | VARCHAR(1000) | NOT NULL | - | 评论内容 |
| like_count | INT | NOT NULL | 0 | 点赞数 |
| status | TINYINT | NOT NULL | 1 | 状态：0-待审核 1-已发布 2-已屏蔽 |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| idx_user_id | 普通索引 | user_id | 用户评论查询 |
| idx_flower_id | 普通索引 | flower_id | 花卉评论查询 |
| idx_parent_id | 普通索引 | parent_id | 评论回复查询 |
| idx_create_time | 普通索引 | create_time | 时间排序 |

---

### 3.9 资讯文章表 (article)

**表说明**：存储花卉资讯、行业动态等文章。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| title | VARCHAR(200) | NOT NULL | - | 文章标题 |
| cover_image | VARCHAR(500) | NULL | NULL | 封面图片URL |
| author | VARCHAR(50) | NULL | NULL | 作者 |
| source | VARCHAR(100) | NULL | NULL | 来源 |
| article_type | TINYINT | NOT NULL | 1 | 文章类型：1-资讯 2-动态 3-教程 |
| content | LONGTEXT | NOT NULL | - | 文章内容（富文本） |
| summary | VARCHAR(500) | NULL | NULL | 文章摘要 |
| view_count | INT | NOT NULL | 0 | 浏览量 |
| like_count | INT | NOT NULL | 0 | 点赞数 |
| is_top | TINYINT | NOT NULL | 0 | 是否置顶：0-否 1-是 |
| sort | INT | NOT NULL | 0 | 排序号 |
| status | TINYINT | NOT NULL | 1 | 状态：0-草稿 1-已发布 |
| publish_time | DATETIME | NULL | NULL | 发布时间 |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| idx_article_type | 普通索引 | article_type | 类型筛选 |
| idx_status | 普通索引 | status | 状态筛选 |
| idx_publish_time | 普通索引 | publish_time | 发布时间排序 |
| idx_is_top | 普通索引 | is_top | 置顶查询 |

---

### 3.10 轮播图表 (banner)

**表说明**：存储首页轮播图配置。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| title | VARCHAR(100) | NOT NULL | - | 轮播图标题 |
| image_url | VARCHAR(500) | NOT NULL | - | 图片URL |
| link_url | VARCHAR(500) | NULL | NULL | 跳转链接 |
| link_type | TINYINT | NOT NULL | 1 | 链接类型：1-花卉详情 2-养护指南 3-资讯 4-外部链接 |
| link_id | BIGINT | NULL | NULL | 关联ID |
| position | VARCHAR(50) | NOT NULL | home | 展示位置：home-首页 |
| sort | INT | NOT NULL | 0 | 排序号（升序） |
| status | TINYINT | NOT NULL | 1 | 状态：0-禁用 1-正常 |
| start_time | DATETIME | NULL | NULL | 开始展示时间 |
| end_time | DATETIME | NULL | NULL | 结束展示时间 |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| idx_position | 普通索引 | position | 位置查询 |
| idx_status | 普通索引 | status | 状态筛选 |
| idx_sort | 普通索引 | sort | 排序查询 |

---

### 3.11 字典表 (sys_dict)

**表说明**：存储系统字典数据，用于数据字典和下拉选项。

| 字段名 | 数据类型 | 是否为空 | 默认值 | 说明 |
|-------|---------|---------|-------|------|
| id | BIGINT | NOT NULL | AUTO_INCREMENT | 主键ID |
| dict_type | VARCHAR(100) | NOT NULL | - | 字典类型 |
| dict_label | VARCHAR(100) | NOT NULL | - | 字典标签 |
| dict_value | VARCHAR(100) | NOT NULL | - | 字典值 |
| parent_id | BIGINT | NOT NULL | 0 | 父字典ID |
| sort | INT | NOT NULL | 0 | 排序号 |
| status | TINYINT | NOT NULL | 1 | 状态：0-禁用 1-正常 |
| remark | VARCHAR(255) | NULL | NULL | 备注 |
| is_deleted | TINYINT | NOT NULL | 0 | 是否删除：0-否 1-是 |
| create_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 创建时间 |
| update_time | DATETIME | NOT NULL | CURRENT_TIMESTAMP | 更新时间 |

**索引设计**：

| 索引名 | 索引类型 | 字段 | 说明 |
|-------|---------|------|------|
| PRIMARY | 主键索引 | id | 主键 |
| idx_dict_type | 普通索引 | dict_type | 字典类型查询 |

---

## 4. 数据库命名规范

### 4.1 表命名规范

| 规则 | 说明 | 示例 |
|-----|------|------|
| 小写字母 | 全部使用小写字母 | sys_user |
| 下划线分隔 | 多个单词用下划线连接 | flower_category |
| 模块前缀 | 系统表使用 sys_ 前缀 | sys_role |
| 业务表 | 业务表使用业务名称 | flower, article |
| 关联表 | 使用两个表名组合 | user_favorite |

### 4.2 字段命名规范

| 规则 | 说明 | 示例 |
|-----|------|------|
| 小写字母 | 全部使用小写字母 | username |
| 下划线分隔 | 多个单词用下划线连接 | create_time |
| 主键命名 | 统一使用 id | id |
| 外键命名 | 表名_id | user_id, flower_id |
| 布尔字段 | 使用 is_ 前缀 | is_deleted, is_top |
| 时间字段 | 使用 _time 后缀 | create_time |
| 计数字段 | 使用 _count 后缀 | view_count |

### 4.3 索引命名规范

| 索引类型 | 命名规则 | 示例 |
|---------|---------|------|
| 主键索引 | PRIMARY | PRIMARY |
| 唯一索引 | uk_字段名 | uk_username |
| 普通索引 | idx_字段名 | idx_status |
| 复合索引 | idx_字段1_字段2 | idx_user_flower |

---

## 5. 索引设计原则

### 5.1 索引设计策略

1. **主键索引**：所有表必须有主键，使用自增 BIGINT 类型
2. **唯一索引**：业务唯一字段必须创建唯一索引（如用户名）
3. **外键索引**：所有外键字段创建索引，提升关联查询性能
4. **查询索引**：根据 WHERE 条件和 ORDER BY 字段创建索引
5. **复合索引**：遵循最左前缀原则，高选择性字段放左边

### 5.2 索引使用建议

| 场景 | 建议 |
|-----|------|
| 等值查询 | 创建单列索引 |
| 范围查询 | 创建单列索引 |
| 排序查询 | 创建排序字段索引 |
| 组合查询 | 创建复合索引 |
| 模糊查询 | 前缀匹配可使用索引 |

### 5.3 索引维护建议

1. 定期分析慢查询日志，优化索引
2. 避免过度索引，影响写入性能
3. 定期更新统计信息：`ANALYZE TABLE table_name`
4. 监控索引使用率，删除无用索引

---

## 6. 数据完整性约束

### 6.1 实体完整性

- 所有表设置主键约束
- 主键使用自增策略

### 6.2 域完整性

- 字段设置合适的数据类型
- 必填字段设置 NOT NULL 约束
- 枚举字段使用 TINYINT 类型配合注释说明

### 6.3 参照完整性

- 不使用物理外键约束
- 应用层保证数据一致性
- 删除操作使用软删除

### 6.4 业务完整性

- 唯一性约束使用唯一索引
- 状态字段使用默认值
- 时间字段自动更新

---

## 7. 性能优化建议

### 7.1 查询优化

1. 避免 SELECT *，只查询需要的字段
2. 合理使用分页，避免深度分页
3. 使用覆盖索引减少回表
4. 复杂查询考虑拆分

### 7.2 写入优化

1. 批量插入使用批量语句
2. 大事务拆分为小事务
3. 避免在高峰期执行大批量操作

### 7.3 缓存策略

1. 热门数据使用 Redis 缓存
2. 字典数据全量缓存
3. 分类数据缓存

### 7.4 分库分表预留

1. 用户相关表预留分表字段
2. 评论表预留分表策略
3. 收藏表预留分表策略

---

## 8. 数据字典

### 8.1 用户状态 (user_status)

| 值 | 说明 |
|---|------|
| 0 | 禁用 |
| 1 | 正常 |

### 8.2 花卉状态 (flower_status)

| 值 | 说明 |
|---|------|
| 0 | 下架 |
| 1 | 上架 |

### 8.3 养护难度 (difficulty)

| 值 | 说明 |
|---|------|
| 1 | 非常简单 |
| 2 | 简单 |
| 3 | 一般 |
| 4 | 困难 |
| 5 | 非常困难 |

### 8.4 指南类型 (guide_type)

| 值 | 说明 |
|---|------|
| 1 | 季节养护 |
| 2 | 花卉养护 |
| 3 | 通用养护 |

### 8.5 季节类型 (season)

| 值 | 说明 |
|---|------|
| 1 | 春季 |
| 2 | 夏季 |
| 3 | 秋季 |
| 4 | 冬季 |

### 8.6 评论状态 (comment_status)

| 值 | 说明 |
|---|------|
| 0 | 待审核 |
| 1 | 已发布 |
| 2 | 已屏蔽 |

### 8.7 文章类型 (article_type)

| 值 | 说明 |
|---|------|
| 1 | 资讯 |
| 2 | 动态 |
| 3 | 教程 |

### 8.8 链接类型 (link_type)

| 值 | 说明 |
|---|------|
| 1 | 花卉详情 |
| 2 | 养护指南 |
| 3 | 资讯 |
| 4 | 外部链接 |

---

## 9. 版本历史

| 版本 | 日期 | 修订人 | 修订内容 |
|-----|------|-------|---------|
| v1.0 | 2026-03-07 | 数据库专家 | 初始版本 |

---

**文档结束**
