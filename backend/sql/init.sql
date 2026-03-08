-- =====================================================
-- 花卉科普网站数据库初始化脚本
-- 数据库版本: MySQL 8.0+
-- 创建日期: 2026-03-07
-- 说明: 包含建库、建表、初始化数据
-- =====================================================

-- -----------------------------------------------------
-- 1. 创建数据库
-- -----------------------------------------------------
DROP DATABASE IF EXISTS flower_science;
CREATE DATABASE flower_science 
    DEFAULT CHARACTER SET utf8mb4 
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE flower_science;

-- -----------------------------------------------------
-- 2. 创建角色表
-- -----------------------------------------------------
DROP TABLE IF EXISTS sys_role;
CREATE TABLE sys_role (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    role_name VARCHAR(50) NOT NULL COMMENT '角色名称',
    role_code VARCHAR(50) NOT NULL COMMENT '角色编码',
    description VARCHAR(255) DEFAULT NULL COMMENT '角色描述',
    sort INT NOT NULL DEFAULT 0 COMMENT '排序号',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用 1-正常',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_role_code (role_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色表';

-- -----------------------------------------------------
-- 3. 创建用户表
-- -----------------------------------------------------
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    username VARCHAR(50) NOT NULL COMMENT '用户名（登录账号）',
    password VARCHAR(255) NOT NULL COMMENT '密码（BCrypt加密）',
    nickname VARCHAR(50) DEFAULT NULL COMMENT '昵称',
    email VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    phone VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    avatar VARCHAR(500) DEFAULT NULL COMMENT '头像URL',
    gender TINYINT DEFAULT 0 COMMENT '性别：0-未知 1-男 2-女',
    role_id BIGINT NOT NULL DEFAULT 2 COMMENT '角色ID',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用 1-正常',
    last_login_time DATETIME DEFAULT NULL COMMENT '最后登录时间',
    last_login_ip VARCHAR(50) DEFAULT NULL COMMENT '最后登录IP',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username),
    KEY idx_phone (phone),
    KEY idx_email (email),
    KEY idx_role_id (role_id),
    KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- -----------------------------------------------------
-- 4. 创建花卉分类表
-- -----------------------------------------------------
DROP TABLE IF EXISTS flower_category;
CREATE TABLE flower_category (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    parent_id BIGINT NOT NULL DEFAULT 0 COMMENT '父分类ID，0表示一级分类',
    category_name VARCHAR(50) NOT NULL COMMENT '分类名称',
    category_icon VARCHAR(255) DEFAULT NULL COMMENT '分类图标URL',
    description VARCHAR(255) DEFAULT NULL COMMENT '分类描述',
    sort INT NOT NULL DEFAULT 0 COMMENT '排序号（升序）',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用 1-正常',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_parent_id (parent_id),
    KEY idx_sort (sort)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='花卉分类表';

-- -----------------------------------------------------
-- 5. 创建花卉信息表
-- -----------------------------------------------------
DROP TABLE IF EXISTS flower;
CREATE TABLE flower (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    category_id BIGINT NOT NULL COMMENT '分类ID',
    name VARCHAR(100) NOT NULL COMMENT '花卉名称',
    scientific_name VARCHAR(100) DEFAULT NULL COMMENT '学名',
    alias VARCHAR(255) DEFAULT NULL COMMENT '别名（逗号分隔）',
    main_image VARCHAR(500) NOT NULL COMMENT '主图URL',
    description TEXT DEFAULT NULL COMMENT '形态特征描述',
    habit TEXT DEFAULT NULL COMMENT '生长习性',
    distribution VARCHAR(255) DEFAULT NULL COMMENT '分布区域',
    flowering_period VARCHAR(50) DEFAULT NULL COMMENT '花期',
    light_requirement VARCHAR(50) DEFAULT NULL COMMENT '光照需求',
    water_requirement VARCHAR(50) DEFAULT NULL COMMENT '水分需求',
    soil_requirement VARCHAR(255) DEFAULT NULL COMMENT '土壤要求',
    temperature VARCHAR(50) DEFAULT NULL COMMENT '适宜温度范围',
    fertilizer TEXT DEFAULT NULL COMMENT '施肥建议',
    propagation VARCHAR(255) DEFAULT NULL COMMENT '繁殖方式',
    difficulty TINYINT NOT NULL DEFAULT 3 COMMENT '养护难度：1-5（1最易）',
    flower_language VARCHAR(255) DEFAULT NULL COMMENT '花语寓意',
    view_count INT NOT NULL DEFAULT 0 COMMENT '浏览量',
    favorite_count INT NOT NULL DEFAULT 0 COMMENT '收藏数',
    comment_count INT NOT NULL DEFAULT 0 COMMENT '评论数',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-下架 1-上架',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_category_id (category_id),
    KEY idx_name (name),
    KEY idx_view_count (view_count),
    KEY idx_status (status),
    KEY idx_create_time (create_time),
    KEY idx_difficulty (difficulty)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='花卉信息表';

-- -----------------------------------------------------
-- 6. 创建花卉图片表
-- -----------------------------------------------------
DROP TABLE IF EXISTS flower_image;
CREATE TABLE flower_image (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    flower_id BIGINT NOT NULL COMMENT '花卉ID',
    image_url VARCHAR(500) NOT NULL COMMENT '图片URL',
    image_title VARCHAR(100) DEFAULT NULL COMMENT '图片标题',
    sort INT NOT NULL DEFAULT 0 COMMENT '排序号',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_flower_id (flower_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='花卉图片表';

-- -----------------------------------------------------
-- 7. 创建养护指南表
-- -----------------------------------------------------
DROP TABLE IF EXISTS care_guide;
CREATE TABLE care_guide (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    flower_id BIGINT DEFAULT NULL COMMENT '关联花卉ID（可为空，通用指南）',
    category_id BIGINT DEFAULT NULL COMMENT '关联分类ID',
    title VARCHAR(200) NOT NULL COMMENT '文章标题',
    cover_image VARCHAR(500) DEFAULT NULL COMMENT '封面图片URL',
    guide_type TINYINT NOT NULL DEFAULT 1 COMMENT '指南类型：1-季节养护 2-花卉养护 3-通用养护',
    season TINYINT DEFAULT NULL COMMENT '季节：1-春 2-夏 3-秋 4-冬',
    content LONGTEXT NOT NULL COMMENT '文章内容（富文本）',
    summary VARCHAR(500) DEFAULT NULL COMMENT '文章摘要',
    view_count INT NOT NULL DEFAULT 0 COMMENT '浏览量',
    sort INT NOT NULL DEFAULT 0 COMMENT '排序号',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-下架 1-上架',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_flower_id (flower_id),
    KEY idx_category_id (category_id),
    KEY idx_guide_type (guide_type),
    KEY idx_season (season),
    KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='养护指南表';

-- -----------------------------------------------------
-- 8. 创建用户收藏表
-- -----------------------------------------------------
DROP TABLE IF EXISTS user_favorite;
CREATE TABLE user_favorite (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    flower_id BIGINT NOT NULL COMMENT '花卉ID',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_flower (user_id, flower_id),
    KEY idx_flower_id (flower_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户收藏表';

-- -----------------------------------------------------
-- 9. 创建用户评论表
-- -----------------------------------------------------
DROP TABLE IF EXISTS user_comment;
CREATE TABLE user_comment (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    flower_id BIGINT NOT NULL COMMENT '花卉ID',
    parent_id BIGINT NOT NULL DEFAULT 0 COMMENT '父评论ID，0表示一级评论',
    reply_user_id BIGINT DEFAULT NULL COMMENT '回复用户ID',
    content VARCHAR(1000) NOT NULL COMMENT '评论内容',
    like_count INT NOT NULL DEFAULT 0 COMMENT '点赞数',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-待审核 1-已发布 2-已屏蔽',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_user_id (user_id),
    KEY idx_flower_id (flower_id),
    KEY idx_parent_id (parent_id),
    KEY idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户评论表';

-- -----------------------------------------------------
-- 10. 创建资讯文章表
-- -----------------------------------------------------
DROP TABLE IF EXISTS article;
CREATE TABLE article (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    title VARCHAR(200) NOT NULL COMMENT '文章标题',
    cover_image VARCHAR(500) DEFAULT NULL COMMENT '封面图片URL',
    author VARCHAR(50) DEFAULT NULL COMMENT '作者',
    source VARCHAR(100) DEFAULT NULL COMMENT '来源',
    article_type TINYINT NOT NULL DEFAULT 1 COMMENT '文章类型：1-资讯 2-动态 3-教程',
    content LONGTEXT NOT NULL COMMENT '文章内容（富文本）',
    summary VARCHAR(500) DEFAULT NULL COMMENT '文章摘要',
    view_count INT NOT NULL DEFAULT 0 COMMENT '浏览量',
    like_count INT NOT NULL DEFAULT 0 COMMENT '点赞数',
    is_top TINYINT NOT NULL DEFAULT 0 COMMENT '是否置顶：0-否 1-是',
    sort INT NOT NULL DEFAULT 0 COMMENT '排序号',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-草稿 1-已发布',
    publish_time DATETIME DEFAULT NULL COMMENT '发布时间',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_article_type (article_type),
    KEY idx_status (status),
    KEY idx_publish_time (publish_time),
    KEY idx_is_top (is_top)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资讯文章表';

-- -----------------------------------------------------
-- 11. 创建轮播图表
-- -----------------------------------------------------
DROP TABLE IF EXISTS banner;
CREATE TABLE banner (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    title VARCHAR(100) NOT NULL COMMENT '轮播图标题',
    image_url VARCHAR(500) NOT NULL COMMENT '图片URL',
    link_url VARCHAR(500) DEFAULT NULL COMMENT '跳转链接',
    link_type TINYINT NOT NULL DEFAULT 1 COMMENT '链接类型：1-花卉详情 2-养护指南 3-资讯 4-外部链接',
    link_id BIGINT DEFAULT NULL COMMENT '关联ID',
    position VARCHAR(50) NOT NULL DEFAULT 'home' COMMENT '展示位置：home-首页',
    sort INT NOT NULL DEFAULT 0 COMMENT '排序号（升序）',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用 1-正常',
    start_time DATETIME DEFAULT NULL COMMENT '开始展示时间',
    end_time DATETIME DEFAULT NULL COMMENT '结束展示时间',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_position (position),
    KEY idx_status (status),
    KEY idx_sort (sort)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='轮播图表';

-- -----------------------------------------------------
-- 12. 创建字典表
-- -----------------------------------------------------
DROP TABLE IF EXISTS sys_dict;
CREATE TABLE sys_dict (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    dict_type VARCHAR(100) NOT NULL COMMENT '字典类型',
    dict_label VARCHAR(100) NOT NULL COMMENT '字典标签',
    dict_value VARCHAR(100) NOT NULL COMMENT '字典值',
    parent_id BIGINT NOT NULL DEFAULT 0 COMMENT '父字典ID',
    sort INT NOT NULL DEFAULT 0 COMMENT '排序号',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用 1-正常',
    remark VARCHAR(255) DEFAULT NULL COMMENT '备注',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_dict_type (dict_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='字典表';

-- =====================================================
-- 初始化数据
-- =====================================================

-- -----------------------------------------------------
-- 初始化角色数据
-- -----------------------------------------------------
INSERT INTO sys_role (id, role_name, role_code, description, sort, status) VALUES
(1, '超级管理员', 'ADMIN', '系统超级管理员，拥有所有权限', 1, 1),
(2, '普通用户', 'USER', '普通注册用户', 2, 1),
(3, '内容管理员', 'EDITOR', '负责内容编辑和管理', 3, 1);

-- -----------------------------------------------------
-- 初始化管理员账号
-- 密码: admin123 (BCrypt加密后的值)
-- 使用 Spring Security BCryptPasswordEncoder 生成
-- -----------------------------------------------------
INSERT INTO sys_user (id, username, password, nickname, email, phone, avatar, gender, role_id, status) VALUES
(1, 'admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZRGdjGj/n3.rsQ5pPjZ5yVlWK5WAe', '超级管理员', 'admin@flower.com', '13800138000', NULL, 1, 1, 1),
(2, 'root', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZRGdjGj/n3.rsQ5pPjZ5yVlWK5WAe', 'Root用户', 'root@flower.com', '13800138001', NULL, 1, 1, 1);

-- -----------------------------------------------------
-- 初始化花卉分类数据
-- -----------------------------------------------------
INSERT INTO flower_category (id, parent_id, category_name, category_icon, description, sort, status) VALUES
-- 一级分类
(1, 0, '观花植物', '/icons/flower.png', '以观赏花朵为主的植物', 1, 1),
(2, 0, '观叶植物', '/icons/leaf.png', '以观赏叶片为主的植物', 2, 1),
(3, 0, '多肉植物', '/icons/succulent.png', '多肉多浆植物', 3, 1),
(4, 0, '水培植物', '/icons/hydroponic.png', '水培养殖的植物', 4, 1),
(5, 0, '球根花卉', '/icons/bulb.png', '具有球根的花卉植物', 5, 1),
(6, 0, '藤本植物', '/icons/vine.png', '攀援或缠绕生长的植物', 6, 1);

-- -----------------------------------------------------
-- 初始化字典数据
-- -----------------------------------------------------
-- 养护难度字典
INSERT INTO sys_dict (dict_type, dict_label, dict_value, sort, status, remark) VALUES
('difficulty', '非常简单', '1', 1, 1, '适合新手'),
('difficulty', '简单', '2', 2, 1, '容易养护'),
('difficulty', '一般', '3', 3, 1, '需要一定经验'),
('difficulty', '困难', '4', 4, 1, '需要较多经验'),
('difficulty', '非常困难', '5', 5, 1, '需要专业养护');

-- 光照需求字典
INSERT INTO sys_dict (dict_type, dict_label, dict_value, sort, status, remark) VALUES
('light_requirement', '全日照', 'full_sun', 1, 1, '每天6小时以上直射光'),
('light_requirement', '半日照', 'partial_sun', 2, 1, '每天3-6小时光照'),
('light_requirement', '散射光', 'bright_indirect', 3, 1, '明亮散射光'),
('light_requirement', '耐阴', 'low_light', 4, 1, '可在弱光环境生长');

-- 水分需求字典
INSERT INTO sys_dict (dict_type, dict_label, dict_value, sort, status, remark) VALUES
('water_requirement', '喜湿润', 'moist', 1, 1, '保持土壤湿润'),
('water_requirement', '适中', 'moderate', 2, 1, '见干见湿'),
('water_requirement', '耐旱', 'drought', 3, 1, '较耐干旱'),
('water_requirement', '干旱', 'very_drought', 4, 1, '极耐干旱');

-- 季节字典
INSERT INTO sys_dict (dict_type, dict_label, dict_value, sort, status) VALUES
('season', '春季', '1', 1, 1),
('season', '夏季', '2', 2, 1),
('season', '秋季', '3', 3, 1),
('season', '冬季', '4', 4, 1);

-- 指南类型字典
INSERT INTO sys_dict (dict_type, dict_label, dict_value, sort, status) VALUES
('guide_type', '季节养护', '1', 1, 1),
('guide_type', '花卉养护', '2', 2, 1),
('guide_type', '通用养护', '3', 3, 1);

-- 文章类型字典
INSERT INTO sys_dict (dict_type, dict_label, dict_value, sort, status) VALUES
('article_type', '资讯', '1', 1, 1),
('article_type', '动态', '2', 2, 1),
('article_type', '教程', '3', 3, 1);

-- 链接类型字典
INSERT INTO sys_dict (dict_type, dict_label, dict_value, sort, status) VALUES
('link_type', '花卉详情', '1', 1, 1),
('link_type', '养护指南', '2', 2, 1),
('link_type', '资讯', '3', 3, 1),
('link_type', '外部链接', '4', 4, 1);

-- -----------------------------------------------------
-- 初始化轮播图数据
-- -----------------------------------------------------
INSERT INTO banner (title, image_url, link_url, link_type, link_id, position, sort, status) VALUES
('春季花卉养护指南', '/images/banner/spring.jpg', NULL, 2, 1, 'home', 1, 1),
('热门花卉推荐', '/images/banner/hot.jpg', NULL, 4, NULL, 'home', 2, 1),
('多肉植物专题', '/images/banner/succulent.jpg', NULL, 1, 1, 'home', 3, 1);

-- -----------------------------------------------------
-- 初始化养护指南数据
-- -----------------------------------------------------
INSERT INTO care_guide (id, flower_id, category_id, title, cover_image, guide_type, season, content, summary, sort, status) VALUES
(1, NULL, NULL, '春季花卉养护要点', '/images/guide/spring.jpg', 1, 1, 
'<h2>春季花卉养护要点</h2><p>春季是花卉生长的重要季节，需要特别注意以下几点：</p><ul><li>适当增加浇水频率</li><li>开始施肥促进生长</li><li>注意通风防止病虫害</li><li>适时换盆换土</li></ul>',
'春季是花卉生长的黄金时期，掌握正确的养护方法至关重要。', 1, 1),
(2, NULL, NULL, '夏季花卉养护要点', '/images/guide/summer.jpg', 1, 2,
'<h2>夏季花卉养护要点</h2><p>夏季高温多雨，花卉养护需要注意：</p><ul><li>避免强光直射</li><li>增加浇水频率</li><li>注意排水防涝</li><li>防治病虫害</li></ul>',
'夏季高温期花卉养护的关键技巧和注意事项。', 2, 1),
(3, NULL, NULL, '秋季花卉养护要点', '/images/guide/autumn.jpg', 1, 3,
'<h2>秋季花卉养护要点</h2><p>秋季是花卉准备越冬的重要时期：</p><ul><li>逐渐减少浇水</li><li>停止施肥</li><li>修剪整形</li><li>准备入室越冬</li></ul>',
'秋季花卉养护的重点工作，为越冬做好准备。', 3, 1),
(4, NULL, NULL, '冬季花卉养护要点', '/images/guide/winter.jpg', 1, 4,
'<h2>冬季花卉养护要点</h2><p>冬季是花卉休眠期，养护要点：</p><ul><li>控制浇水</li><li>保持适宜温度</li><li>增加光照</li><li>停止施肥</li></ul>',
'冬季花卉越冬养护的关键措施和注意事项。', 4, 1);

-- =====================================================
-- 初始化完成
-- =====================================================
SELECT '数据库初始化完成！' AS message;
