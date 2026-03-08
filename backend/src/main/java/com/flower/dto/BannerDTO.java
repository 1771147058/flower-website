package com.flower.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 轮播图DTO
 */
@Data
@ApiModel(description = "轮播图信息")
public class BannerDTO {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "轮播图标题", required = true)
    @NotBlank(message = "轮播图标题不能为空")
    private String title;

    @ApiModelProperty(value = "图片URL", required = true)
    @NotBlank(message = "图片URL不能为空")
    private String imageUrl;

    @ApiModelProperty(value = "跳转链接")
    private String linkUrl;

    @ApiModelProperty(value = "链接类型：1-花卉详情 2-养护指南 3-资讯 4-外部链接", required = true)
    @NotNull(message = "链接类型不能为空")
    private Integer linkType;

    @ApiModelProperty(value = "关联ID")
    private Long linkId;

    @ApiModelProperty(value = "展示位置")
    private String position;

    @ApiModelProperty(value = "排序号")
    private Integer sort;

    @ApiModelProperty(value = "状态：0-禁用 1-正常")
    private Integer status;

    @ApiModelProperty(value = "开始展示时间")
    private String startTime;

    @ApiModelProperty(value = "结束展示时间")
    private String endTime;
}
