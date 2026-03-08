package com.flower.controller;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.dto.CommentDTO;
import com.flower.dto.PageDTO;
import com.flower.security.LoginUser;
import com.flower.service.CommentService;
import com.flower.vo.CommentVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 评论控制器
 */
@Api(tags = "评论管理")
@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @ApiOperation("获取花卉评论列表")
    @GetMapping("/flower/{flowerId}")
    public Result<PageResult<CommentVO>> getCommentsByFlowerId(
            @PathVariable Long flowerId,
            PageDTO pageDTO) {
        PageResult<CommentVO> result = commentService.getCommentsByFlowerId(flowerId, pageDTO);
        return Result.success(result);
    }

    @ApiOperation("发表评论")
    @PostMapping
    public Result<Void> addComment(@Validated @RequestBody CommentDTO commentDTO) {
        commentService.addComment(commentDTO);
        return Result.success();
    }

    @ApiOperation("删除评论")
    @DeleteMapping("/{id}")
    public Result<Void> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return Result.success();
    }

    @ApiOperation("获取当前用户评论列表")
    @GetMapping("/my")
    public Result<PageResult<CommentVO>> getMyComments(PageDTO pageDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        PageResult<CommentVO> result = commentService.getUserComments(loginUser.getUser().getId(), pageDTO);
        return Result.success(result);
    }
}
