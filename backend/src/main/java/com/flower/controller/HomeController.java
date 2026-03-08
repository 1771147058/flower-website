package com.flower.controller;

import com.flower.common.Result;
import com.flower.service.HomeService;
import com.flower.vo.HomeVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 首页控制器
 */
@Api(tags = "首页管理")
@RestController
@RequestMapping("/api/home")
@RequiredArgsConstructor
public class HomeController {

    private final HomeService homeService;

    @ApiOperation("获取首页数据")
    @GetMapping
    public Result<HomeVO> getHomeData() {
        HomeVO homeVO = homeService.getHomeData();
        return Result.success(homeVO);
    }
}
