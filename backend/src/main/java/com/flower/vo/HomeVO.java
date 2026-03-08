package com.flower.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 首页VO
 */
@Data
@ApiModel(description = "首页信息")
public class HomeVO {

    @ApiModelProperty(value = "轮播图列表")
    private List<BannerVO> banners;

    @ApiModelProperty(value = "热门花卉列表")
    private List<FlowerListVO> hotFlowers;

    @ApiModelProperty(value = "最新资讯列表")
    private List<ArticleVO> latestArticles;

    @ApiModelProperty(value = "分类列表")
    private List<CategoryVO> categories;
}
