package com.flower.service;

import com.flower.common.PageResult;
import com.flower.dto.CommentDTO;
import com.flower.dto.PageDTO;
import com.flower.vo.CommentVO;

/**
 * 评论服务接口
 */
public interface CommentService {

    /**
     * 分页获取花卉评论
     */
    PageResult<CommentVO> getCommentsByFlowerId(Long flowerId, PageDTO pageDTO);

    /**
     * 发表评论
     */
    void addComment(CommentDTO commentDTO);

    /**
     * 删除评论
     */
    void deleteComment(Long id);

    /**
     * 获取用户评论列表
     */
    PageResult<CommentVO> getUserComments(Long userId, PageDTO pageDTO);

    /**
     * 审核评论
     */
    void auditComment(Long id, Integer status);
}
