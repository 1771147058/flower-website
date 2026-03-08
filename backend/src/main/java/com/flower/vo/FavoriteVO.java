package com.flower.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 收藏VO
 */
@Data
@ApiModel(description = "收藏信息")
public class FavoriteVO {

    @ApiModelProperty(value = "收藏ID")
    private Long id;

    @ApiModelProperty(value = "花卉ID")
    private Long flowerId;

    @ApiModelProperty(value = "花卉名称")
    private String flowerName;

    @ApiModelProperty(value = "花卉主图")
    private String flowerImage;

    @ApiModelProperty(value = "分类名称")
    private String categoryName;

    @ApiModelProperty(value = "收藏时间")
    private LocalDateTime createTime;
}
