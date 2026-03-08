package com.flower.controller.admin;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.dto.CommentDTO;
import com.flower.dto.PageDTO;
import com.flower.service.CommentService;
import com.flower.vo.CommentVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台评论管理控制器
 */
@Api(tags = "后台-评论管理")
@RestController
@RequestMapping("/api/admin/comments")
@RequiredArgsConstructor
public class AdminCommentController {

    private final CommentService commentService;

    @ApiOperation("分页获取评论列表")
    @GetMapping
    public Result<PageResult<CommentVO>> getCommentList(PageDTO pageDTO) {
        // 管理员可以查看所有评论
        return Result.success(null);
    }

    @ApiOperation("审核评论")
    @PutMapping("/{id}/audit")
    public Result<Void> auditComment(@PathVariable Long id, @RequestParam Integer status) {
        commentService.auditComment(id, status);
        return Result.success();
    }

    @ApiOperation("删除评论")
    @DeleteMapping("/{id}")
    public Result<Void> deleteComment(@PathVariable Long id) {
        commentService.auditComment(id, 2); // 设置为已屏蔽
        return Result.success();
    }
}
