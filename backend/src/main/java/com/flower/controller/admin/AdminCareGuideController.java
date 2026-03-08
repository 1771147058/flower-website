package com.flower.controller.admin;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.dto.CareGuideDTO;
import com.flower.dto.PageDTO;
import com.flower.service.CareGuideService;
import com.flower.vo.CareGuideVO;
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

/**
 * 后台养护指南管理控制器
 */
@Api(tags = "后台-养护指南管理")
@RestController
@RequestMapping("/api/admin/care-guides")
@RequiredArgsConstructor
public class AdminCareGuideController {

    private final CareGuideService careGuideService;

    @ApiOperation("分页查询养护指南")
    @GetMapping
    public Result<PageResult<CareGuideVO>> getCareGuideList(PageDTO pageDTO) {
        PageResult<CareGuideVO> result = careGuideService.getCareGuideList(pageDTO);
        return Result.success(result);
    }

    @ApiOperation("获取养护指南详情")
    @GetMapping("/{id}")
    public Result<CareGuideVO> getCareGuideDetail(@PathVariable Long id) {
        CareGuideVO careGuideVO = careGuideService.getCareGuideDetail(id);
        return Result.success(careGuideVO);
    }

    @ApiOperation("新增养护指南")
    @PostMapping
    public Result<Void> addCareGuide(@Validated @RequestBody CareGuideDTO careGuideDTO) {
        careGuideService.addCareGuide(careGuideDTO);
        return Result.success();
    }

    @ApiOperation("更新养护指南")
    @PutMapping
    public Result<Void> updateCareGuide(@Validated @RequestBody CareGuideDTO careGuideDTO) {
        careGuideService.updateCareGuide(careGuideDTO);
        return Result.success();
    }

    @ApiOperation("删除养护指南")
    @DeleteMapping("/{id}")
    public Result<Void> deleteCareGuide(@PathVariable Long id) {
        careGuideService.deleteCareGuide(id);
        return Result.success();
    }
}
