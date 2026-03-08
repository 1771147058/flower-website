package com.flower.controller.admin;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.dto.PageDTO;
import com.flower.service.UserService;
import com.flower.vo.UserVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台用户管理控制器
 */
@Api(tags = "后台-用户管理")
@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserService userService;

    @ApiOperation("分页获取用户列表")
    @GetMapping
    public Result<PageResult<UserVO>> getUserList(PageDTO pageDTO) {
        PageResult<UserVO> result = userService.getUserList(pageDTO);
        return Result.success(result);
    }

    @ApiOperation("获取用户详情")
    @GetMapping("/{id}")
    public Result<UserVO> getUserDetail(@PathVariable Long id) {
        UserVO userVO = userService.getUserDetail(id);
        return Result.success(userVO);
    }

    @ApiOperation("禁用/启用用户")
    @PutMapping("/{id}/status")
    public Result<Void> updateUserStatus(@PathVariable Long id, @RequestParam Integer status) {
        userService.updateUserStatus(id, status);
        return Result.success();
    }
}
