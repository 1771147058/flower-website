package com.flower.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 养护指南VO
 */
@Data
@ApiModel(description = "养护指南信息")
public class CareGuideVO {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "关联花卉ID")
    private Long flowerId;

    @ApiModelProperty(value = "关联花卉名称")
    private String flowerName;

    @ApiModelProperty(value = "关联分类ID")
    private Long categoryId;

    @ApiModelProperty(value = "关联分类名称")
    private String categoryName;

    @ApiModelProperty(value = "文章标题")
    private String title;

    @ApiModelProperty(value = "封面图片URL")
    private String coverImage;

    @ApiModelProperty(value = "指南类型：1-季节养护 2-花卉养护 3-通用养护")
    private Integer guideType;

    @ApiModelProperty(value = "指南类型名称")
    private String guideTypeName;

    @ApiModelProperty(value = "季节：1-春 2-夏 3-秋 4-冬")
    private Integer season;

    @ApiModelProperty(value = "季节名称")
    private String seasonName;

    @ApiModelProperty(value = "文章内容")
    private String content;

    @ApiModelProperty(value = "文章摘要")
    private String summary;

    @ApiModelProperty(value = "浏览量")
    private Integer viewCount;

    @ApiModelProperty(value = "排序号")
    private Integer sort;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createTime;
}
