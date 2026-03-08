package com.flower.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 分类DTO
 */
@Data
@ApiModel(description = "分类信息")
public class CategoryDTO {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "父分类ID")
    private Long parentId;

    @ApiModelProperty(value = "分类名称", required = true)
    @NotBlank(message = "分类名称不能为空")
    private String categoryName;

    @ApiModelProperty(value = "分类图标URL")
    private String categoryIcon;

    @ApiModelProperty(value = "分类描述")
    private String description;

    @ApiModelProperty(value = "排序号")
    private Integer sort;

    @ApiModelProperty(value = "状态：0-禁用 1-正常")
    private Integer status;
}
