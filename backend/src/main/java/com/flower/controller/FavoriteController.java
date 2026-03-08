package com.flower.controller;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.dto.PageDTO;
import com.flower.security.LoginUser;
import com.flower.service.FavoriteService;
import com.flower.vo.FavoriteVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 收藏控制器
 */
@Api(tags = "收藏管理")
@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @ApiOperation("添加收藏")
    @PostMapping("/{flowerId}")
    public Result<Void> addFavorite(@PathVariable Long flowerId) {
        favoriteService.addFavorite(flowerId);
        return Result.success();
    }

    @ApiOperation("取消收藏")
    @DeleteMapping("/{flowerId}")
    public Result<Void> removeFavorite(@PathVariable Long flowerId) {
        favoriteService.removeFavorite(flowerId);
        return Result.success();
    }

    @ApiOperation("获取当前用户收藏列表")
    @GetMapping("/my")
    public Result<PageResult<FavoriteVO>> getMyFavorites(PageDTO pageDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        PageResult<FavoriteVO> result = favoriteService.getUserFavorites(loginUser.getUser().getId(), pageDTO);
        return Result.success(result);
    }
}
