package com.flower.controller.admin;

import com.flower.common.Result;
import com.flower.dto.BannerDTO;
import com.flower.service.BannerService;
import com.flower.vo.BannerVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 后台轮播图管理控制器
 */
@Api(tags = "后台-轮播图管理")
@RestController
@RequestMapping("/api/admin/banners")
@RequiredArgsConstructor
public class AdminBannerController {

    private final BannerService bannerService;

    @ApiOperation("获取所有轮播图列表")
    @GetMapping
    public Result<List<BannerVO>> getAllBanners() {
        List<BannerVO> list = bannerService.getAllBanners();
        return Result.success(list);
    }

    @ApiOperation("获取轮播图详情")
    @GetMapping("/{id}")
    public Result<BannerVO> getBannerDetail(@PathVariable Long id) {
        BannerVO bannerVO = bannerService.getBannerDetail(id);
        return Result.success(bannerVO);
    }

    @ApiOperation("新增轮播图")
    @PostMapping
    public Result<Void> addBanner(@Validated @RequestBody BannerDTO bannerDTO) {
        bannerService.addBanner(bannerDTO);
        return Result.success();
    }

    @ApiOperation("更新轮播图")
    @PutMapping
    public Result<Void> updateBanner(@Validated @RequestBody BannerDTO bannerDTO) {
        bannerService.updateBanner(bannerDTO);
        return Result.success();
    }

    @ApiOperation("删除轮播图")
    @DeleteMapping("/{id}")
    public Result<Void> deleteBanner(@PathVariable Long id) {
        bannerService.deleteBanner(id);
        return Result.success();
    }
}
