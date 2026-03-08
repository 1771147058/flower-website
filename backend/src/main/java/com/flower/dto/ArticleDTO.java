package com.flower.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 资讯文章DTO
 */
@Data
@ApiModel(description = "资讯文章信息")
public class ArticleDTO {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "文章标题", required = true)
    @NotBlank(message = "文章标题不能为空")
    private String title;

    @ApiModelProperty(value = "封面图片URL")
    private String coverImage;

    @ApiModelProperty(value = "作者")
    private String author;

    @ApiModelProperty(value = "来源")
    private String source;

    @ApiModelProperty(value = "文章类型：1-资讯 2-动态 3-教程", required = true)
    @NotNull(message = "文章类型不能为空")
    private Integer articleType;

    @ApiModelProperty(value = "文章内容", required = true)
    @NotBlank(message = "文章内容不能为空")
    private String content;

    @ApiModelProperty(value = "文章摘要")
    private String summary;

    @ApiModelProperty(value = "是否置顶：0-否 1-是")
    private Integer isTop;

    @ApiModelProperty(value = "排序号")
    private Integer sort;

    @ApiModelProperty(value = "状态：0-草稿 1-已发布")
    private Integer status;
}
