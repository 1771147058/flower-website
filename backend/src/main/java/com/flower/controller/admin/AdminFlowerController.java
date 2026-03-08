package com.flower.controller.admin;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.dto.FlowerQueryDTO;
import com.flower.dto.FlowerDTO;
import com.flower.service.FlowerService;
import com.flower.vo.FlowerListVO;
import com.flower.vo.FlowerVO;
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
 * 后台花卉管理控制器
 */
@Api(tags = "后台-花卉管理")
@RestController
@RequestMapping("/api/admin/flowers")
@RequiredArgsConstructor
public class AdminFlowerController {

    private final FlowerService flowerService;

    @ApiOperation("分页查询花卉列表")
    @GetMapping
    public Result<PageResult<FlowerListVO>> getFlowerList(FlowerQueryDTO queryDTO) {
        PageResult<FlowerListVO> result = flowerService.getFlowerList(queryDTO);
        return Result.success(result);
    }

    @ApiOperation("获取花卉详情")
    @GetMapping("/{id}")
    public Result<FlowerVO> getFlowerDetail(@PathVariable Long id) {
        FlowerVO flowerVO = flowerService.getFlowerDetail(id);
        return Result.success(flowerVO);
    }

    @ApiOperation("新增花卉")
    @PostMapping
    public Result<Void> addFlower(@Validated @RequestBody FlowerDTO flowerDTO) {
        flowerService.addFlower(flowerDTO);
        return Result.success();
    }

    @ApiOperation("更新花卉")
    @PutMapping
    public Result<Void> updateFlower(@Validated @RequestBody FlowerDTO flowerDTO) {
        flowerService.updateFlower(flowerDTO);
        return Result.success();
    }

    @ApiOperation("删除花卉")
    @DeleteMapping("/{id}")
    public Result<Void> deleteFlower(@PathVariable Long id) {
        flowerService.deleteFlower(id);
        return Result.success();
    }
}
