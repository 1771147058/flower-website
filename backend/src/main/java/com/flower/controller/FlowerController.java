package com.flower.controller;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 花卉控制器
 */
@Api(tags = "花卉管理")
@RestController
@RequestMapping("/api/flowers")
@RequiredArgsConstructor
public class FlowerController {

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

    @ApiOperation("获取热门花卉")
    @GetMapping("/hot")
    public Result<List<FlowerListVO>> getHotFlowers(@RequestParam(defaultValue = "8") Integer limit) {
        List<FlowerListVO> list = flowerService.getHotFlowers(limit);
        return Result.success(list);
    }
}
