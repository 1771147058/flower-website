package com.flower.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 花卉信息实体类
 */
@Data
@TableName("flower")
public class Flower implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 分类ID
     */
    private Long categoryId;

    /**
     * 花卉名称
     */
    private String name;

    /**
     * 学名
     */
    private String scientificName;

    /**
     * 别名（逗号分隔）
     */
    private String alias;

    /**
     * 主图URL
     */
    private String mainImage;

    /**
     * 形态特征描述
     */
    private String description;

    /**
     * 生长习性
     */
    private String habit;

    /**
     * 分布区域
     */
    private String distribution;

    /**
     * 花期
     */
    private String floweringPeriod;

    /**
     * 光照需求
     */
    private String lightRequirement;

    /**
     * 水分需求
     */
    private String waterRequirement;

    /**
     * 土壤要求
     */
    private String soilRequirement;

    /**
     * 适宜温度范围
     */
    private String temperature;

    /**
     * 施肥建议
     */
    private String fertilizer;

    /**
     * 繁殖方式
     */
    private String propagation;

    /**
     * 养护难度：1-5（1最易）
     */
    private Integer difficulty;

    /**
     * 花语寓意
     */
    private String flowerLanguage;

    /**
     * 浏览量
     */
    private Integer viewCount;

    /**
     * 收藏数
     */
    private Integer favoriteCount;

    /**
     * 评论数
     */
    private Integer commentCount;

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
