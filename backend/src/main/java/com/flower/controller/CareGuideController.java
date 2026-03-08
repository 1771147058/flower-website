package com.flower.controller;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.dto.CareGuideDTO;
import com.flower.dto.PageDTO;
import com.flower.service.CareGuideService;
import com.flower.vo.CareGuideVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 养护指南控制器
 */
@Api(tags = "养护指南管理")
@RestController
@RequestMapping("/api/care-guides")
@RequiredArgsConstructor
public class CareGuideController {

    private final CareGuideService careGuideService;

    @ApiOperation("分页查询养护指南")
    @GetMapping
    public Result<PageResult<CareGuideVO>> getCareGuideList(PageDTO pageDTO) {
        PageResult<CareGuideVO> result = careGuideService.getCareGuideList(pageDTO);
        return Result.success(result);
    }

    @ApiOperation("按类型查询养护指南")
    @GetMapping("/type")
    public Result<PageResult<CareGuideVO>> getCareGuideListByType(
            @RequestParam(required = false) Integer guideType,
            @RequestParam(required = false) Integer season,
            PageDTO pageDTO) {
        PageResult<CareGuideVO> result = careGuideService.getCareGuideListByType(guideType, season, pageDTO);
        return Result.success(result);
    }

    @ApiOperation("获取养护指南详情")
    @GetMapping("/{id}")
    public Result<CareGuideVO> getCareGuideDetail(@PathVariable Long id) {
        CareGuideVO careGuideVO = careGuideService.getCareGuideDetail(id);
        return Result.success(careGuideVO);
    }
}
