package com.flower.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 分类VO
 */
@Data
@ApiModel(description = "分类信息")
public class CategoryVO {

    @ApiModelProperty(value = "分类ID")
    private Long id;

    @ApiModelProperty(value = "父分类ID")
    private Long parentId;

    @ApiModelProperty(value = "分类名称")
    private String categoryName;

    @ApiModelProperty(value = "分类图标URL")
    private String categoryIcon;

    @ApiModelProperty(value = "分类描述")
    private String description;

    @ApiModelProperty(value = "排序号")
    private Integer sort;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "花卉数量")
    private Integer flowerCount;

    @ApiModelProperty(value = "子分类列表")
    private List<CategoryVO> children;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createTime;
}
