package com.flower.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 养护指南DTO
 */
@Data
@ApiModel(description = "养护指南信息")
public class CareGuideDTO {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "关联花卉ID")
    private Long flowerId;

    @ApiModelProperty(value = "关联分类ID")
    private Long categoryId;

    @ApiModelProperty(value = "文章标题", required = true)
    @NotBlank(message = "文章标题不能为空")
    private String title;

    @ApiModelProperty(value = "封面图片URL")
    private String coverImage;

    @ApiModelProperty(value = "指南类型：1-季节养护 2-花卉养护 3-通用养护", required = true)
    @NotNull(message = "指南类型不能为空")
    private Integer guideType;

    @ApiModelProperty(value = "季节：1-春 2-夏 3-秋 4-冬")
    private Integer season;

    @ApiModelProperty(value = "文章内容", required = true)
    @NotBlank(message = "文章内容不能为空")
    private String content;

    @ApiModelProperty(value = "文章摘要")
    private String summary;

    @ApiModelProperty(value = "排序号")
    private Integer sort;

    @ApiModelProperty(value = "状态：0-下架 1-上架")
    private Integer status;
}
