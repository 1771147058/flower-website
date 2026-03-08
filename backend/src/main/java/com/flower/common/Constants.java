package com.flower.common;

/**
 * 系统常量
 */
public class Constants {

    /**
     * 状态 - 禁用
     */
    public static final Integer STATUS_DISABLED = 0;

    /**
     * 状态 - 正常
     */
    public static final Integer STATUS_ENABLED = 1;

    /**
     * 是否删除 - 否
     */
    public static final Integer NOT_DELETED = 0;

    /**
     * 是否删除 - 是
     */
    public static final Integer DELETED = 1;

    /**
     * 用户状态 - 禁用
     */
    public static final Integer USER_STATUS_DISABLED = 0;

    /**
     * 用户状态 - 正常
     */
    public static final Integer USER_STATUS_NORMAL = 1;

    /**
     * 花卉状态 - 下架
     */
    public static final Integer FLOWER_STATUS_OFF = 0;

    /**
     * 花卉状态 - 上架
     */
    public static final Integer FLOWER_STATUS_ON = 1;

    /**
     * 评论状态 - 待审核
     */
    public static final Integer COMMENT_STATUS_PENDING = 0;

    /**
     * 评论状态 - 已发布
     */
    public static final Integer COMMENT_STATUS_PUBLISHED = 1;

    /**
     * 评论状态 - 已屏蔽
     */
    public static final Integer COMMENT_STATUS_BLOCKED = 2;

    /**
     * 文章状态 - 草稿
     */
    public static final Integer ARTICLE_STATUS_DRAFT = 0;

    /**
     * 文章状态 - 已发布
     */
    public static final Integer ARTICLE_STATUS_PUBLISHED = 1;

    /**
     * 是否置顶 - 否
     */
    public static final Integer NOT_TOP = 0;

    /**
     * 是否置顶 - 是
     */
    public static final Integer IS_TOP = 1;

    /**
     * 角色ID - 管理员
     */
    public static final Long ROLE_ADMIN = 1L;

    /**
     * 角色ID - 普通用户
     */
    public static final Long ROLE_USER = 2L;

    /**
     * 指南类型 - 季节养护
     */
    public static final Integer GUIDE_TYPE_SEASON = 1;

    /**
     * 指南类型 - 花卉养护
     */
    public static final Integer GUIDE_TYPE_FLOWER = 2;

    /**
     * 指南类型 - 通用养护
     */
    public static final Integer GUIDE_TYPE_GENERAL = 3;

    /**
     * 季节 - 春
     */
    public static final Integer SEASON_SPRING = 1;

    /**
     * 季节 - 夏
     */
    public static final Integer SEASON_SUMMER = 2;

    /**
     * 季节 - 秋
     */
    public static final Integer SEASON_AUTUMN = 3;

    /**
     * 季节 - 冬
     */
    public static final Integer SEASON_WINTER = 4;

    /**
     * 文章类型 - 资讯
     */
    public static final Integer ARTICLE_TYPE_NEWS = 1;

    /**
     * 文章类型 - 动态
     */
    public static final Integer ARTICLE_TYPE_DYNAMIC = 2;

    /**
     * 文章类型 - 教程
     */
    public static final Integer ARTICLE_TYPE_TUTORIAL = 3;

    /**
     * 链接类型 - 花卉详情
     */
    public static final Integer LINK_TYPE_FLOWER = 1;

    /**
     * 链接类型 - 养护指南
     */
    public static final Integer LINK_TYPE_GUIDE = 2;

    /**
     * 链接类型 - 资讯
     */
    public static final Integer LINK_TYPE_ARTICLE = 3;

    /**
     * 链接类型 - 外部链接
     */
    public static final Integer LINK_TYPE_EXTERNAL = 4;
}
