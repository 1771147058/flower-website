package com.flower.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 花卉列表VO
 */
@Data
@ApiModel(description = "花卉列表信息")
public class FlowerListVO {

    @ApiModelProperty(value = "花卉ID")
    private Long id;

    @ApiModelProperty(value = "花卉名称")
    private String name;

    @ApiModelProperty(value = "学名")
    private String scientificName;

    @ApiModelProperty(value = "主图URL")
    private String mainImage;

    @ApiModelProperty(value = "分类ID")
    private Long categoryId;

    @ApiModelProperty(value = "分类名称")
    private String categoryName;

    @ApiModelProperty(value = "花期")
    private String floweringPeriod;

    @ApiModelProperty(value = "养护难度")
    private Integer difficulty;

    @ApiModelProperty(value = "浏览量")
    private Integer viewCount;

    @ApiModelProperty(value = "收藏数")
    private Integer favoriteCount;

    @ApiModelProperty(value = "评论数")
    private Integer commentCount;

    @ApiModelProperty(value = "是否已收藏")
    private Boolean isFavorited;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createTime;
}
