package com.flower.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 花卉DTO
 */
@Data
@ApiModel(description = "花卉信息")
public class FlowerDTO {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "分类ID", required = true)
    @NotNull(message = "分类ID不能为空")
    private Long categoryId;

    @ApiModelProperty(value = "花卉名称", required = true)
    @NotBlank(message = "花卉名称不能为空")
    private String name;

    @ApiModelProperty(value = "学名")
    private String scientificName;

    @ApiModelProperty(value = "别名")
    private String alias;

    @ApiModelProperty(value = "主图URL", required = true)
    @NotBlank(message = "主图不能为空")
    private String mainImage;

    @ApiModelProperty(value = "图片列表")
    private List<String> images;

    @ApiModelProperty(value = "形态特征描述")
    private String description;

    @ApiModelProperty(value = "生长习性")
    private String habit;

    @ApiModelProperty(value = "分布区域")
    private String distribution;

    @ApiModelProperty(value = "花期")
    private String floweringPeriod;

    @ApiModelProperty(value = "光照需求")
    private String lightRequirement;

    @ApiModelProperty(value = "水分需求")
    private String waterRequirement;

    @ApiModelProperty(value = "土壤要求")
    private String soilRequirement;

    @ApiModelProperty(value = "适宜温度")
    private String temperature;

    @ApiModelProperty(value = "施肥建议")
    private String fertilizer;

    @ApiModelProperty(value = "繁殖方式")
    private String propagation;

    @ApiModelProperty(value = "养护难度：1-5", required = true)
    @NotNull(message = "养护难度不能为空")
    private Integer difficulty;

    @ApiModelProperty(value = "花语寓意")
    private String flowerLanguage;

    @ApiModelProperty(value = "状态：0-下架 1-上架")
    private Integer status;
}
