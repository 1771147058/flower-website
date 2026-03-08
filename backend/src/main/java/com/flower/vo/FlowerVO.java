package com.flower.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 花卉详情VO
 */
@Data
@ApiModel(description = "花卉详情信息")
public class FlowerVO {

    @ApiModelProperty(value = "花卉ID")
    private Long id;

    @ApiModelProperty(value = "分类ID")
    private Long categoryId;

    @ApiModelProperty(value = "分类名称")
    private String categoryName;

    @ApiModelProperty(value = "花卉名称")
    private String name;

    @ApiModelProperty(value = "学名")
    private String scientificName;

    @ApiModelProperty(value = "别名")
    private String alias;

    @ApiModelProperty(value = "主图URL")
    private String mainImage;

    @ApiModelProperty(value = "图片列表")
    private List<String> images;

    @ApiModelProperty(value = "形态特征描述")
    private String description;

    @ApiModelProperty(value = "生长习性")
    private String habit;

    @ApiModelProperty(value = "分布区域")
    private String distribution;

    @ApiModelProperty(value = "花期")
    private String floweringPeriod;

    @ApiModelProperty(value = "光照需求")
    private String lightRequirement;

    @ApiModelProperty(value = "水分需求")
    private String waterRequirement;

    @ApiModelProperty(value = "土壤要求")
    private String soilRequirement;

    @ApiModelProperty(value = "适宜温度")
    private String temperature;

    @ApiModelProperty(value = "施肥建议")
    private String fertilizer;

    @ApiModelProperty(value = "繁殖方式")
    private String propagation;

    @ApiModelProperty(value = "养护难度")
    private Integer difficulty;

    @ApiModelProperty(value = "花语寓意")
    private String flowerLanguage;

    @ApiModelProperty(value = "浏览量")
    private Integer viewCount;

    @ApiModelProperty(value = "收藏数")
    private Integer favoriteCount;

    @ApiModelProperty(value = "评论数")
    private Integer commentCount;

    @ApiModelProperty(value = "是否已收藏")
    private Boolean isFavorited;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "更新时间")
    private LocalDateTime updateTime;
}
