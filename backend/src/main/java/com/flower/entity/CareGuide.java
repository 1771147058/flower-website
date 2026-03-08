package com.flower.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 养护指南实体类
 */
@Data
@TableName("care_guide")
public class CareGuide implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 关联花卉ID（可为空，通用指南）
     */
    private Long flowerId;

    /**
     * 关联分类ID
     */
    private Long categoryId;

    /**
     * 文章标题
     */
    private String title;

    /**
     * 封面图片URL
     */
    private String coverImage;

    /**
     * 指南类型：1-季节养护 2-花卉养护 3-通用养护
     */
    private Integer guideType;

    /**
     * 季节：1-春 2-夏 3-秋 4-冬
     */
    private Integer season;

    /**
     * 文章内容（富文本）
     */
    private String content;

    /**
     * 文章摘要
     */
    private String summary;

    /**
     * 浏览量
     */
    private Integer viewCount;

    /**
     * 排序号
     */
    private Integer sort;

    /**
     * 状态：0-下架 1-上架
     */
    private Integer status;

    /**
     * 是否删除：0-否 1-是
     */
    @TableLogic
    private Integer isDeleted;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
