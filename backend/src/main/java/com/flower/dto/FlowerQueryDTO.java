package com.flower.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 花卉查询DTO
 */
@Data
@ApiModel(description = "花卉查询参数")
public class FlowerQueryDTO extends PageDTO {

    @ApiModelProperty(value = "分类ID")
    private Long categoryId;

    @ApiModelProperty(value = "关键词")
    private String keyword;

    @ApiModelProperty(value = "养护难度")
    private Integer difficulty;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "排序字段")
    private String sortField;

    @ApiModelProperty(value = "排序方式：asc-升序 desc-降序")
    private String sortOrder;
}
