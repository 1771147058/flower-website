package com.flower.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 轮播图VO
 */
@Data
@ApiModel(description = "轮播图信息")
public class BannerVO {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "轮播图标题")
    private String title;

    @ApiModelProperty(value = "图片URL")
    private String imageUrl;

    @ApiModelProperty(value = "跳转链接")
    private String linkUrl;

    @ApiModelProperty(value = "链接类型：1-花卉详情 2-养护指南 3-资讯 4-外部链接")
    private Integer linkType;

    @ApiModelProperty(value = "关联ID")
    private Long linkId;

    @ApiModelProperty(value = "展示位置")
    private String position;

    @ApiModelProperty(value = "排序号")
    private Integer sort;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "开始展示时间")
    private LocalDateTime startTime;

    @ApiModelProperty(value = "结束展示时间")
    private LocalDateTime endTime;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createTime;
}
