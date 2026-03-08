package com.flower.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.flower.common.PageResult;
import com.flower.dto.CommentDTO;
import com.flower.dto.PageDTO;
import com.flower.entity.Flower;
import com.flower.entity.User;
import com.flower.entity.UserComment;
import com.flower.exception.BusinessException;
import com.flower.mapper.FlowerMapper;
import com.flower.mapper.UserCommentMapper;
import com.flower.mapper.UserMapper;
import com.flower.security.LoginUser;
import com.flower.service.CommentService;
import com.flower.vo.CommentVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 评论服务实现类
 */
@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final UserCommentMapper commentMapper;
    private final UserMapper userMapper;
    private final FlowerMapper flowerMapper;

    @Override
    public PageResult<CommentVO> getCommentsByFlowerId(Long flowerId, PageDTO pageDTO) {
        Page<UserComment> page = new Page<>(pageDTO.getPageNum(), pageDTO.getPageSize());
        LambdaQueryWrapper<UserComment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserComment::getFlowerId, flowerId)
                .eq(UserComment::getStatus, 1)
                .orderByDesc(UserComment::getCreateTime);
        Page<UserComment> result = commentMapper.selectPage(page, wrapper);
        List<CommentVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return new PageResult<>(voList, result.getTotal(), result.getCurrent(), result.getSize());
    }

    @Override
    public void addComment(CommentDTO commentDTO) {
        // 检查花卉是否存在
        Flower flower = flowerMapper.selectById(commentDTO.getFlowerId());
        if (flower == null) {
            throw new BusinessException("花卉不存在");
        }

        // 获取当前登录用户
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();

        UserComment comment = new UserComment();
        comment.setUserId(loginUser.getUser().getId());
        comment.setFlowerId(commentDTO.getFlowerId());
        comment.setParentId(commentDTO.getParentId() != null ? commentDTO.getParentId() : 0L);
        comment.setReplyUserId(commentDTO.getReplyUserId());
        comment.setContent(commentDTO.getContent());
        comment.setLikeCount(0);
        comment.setStatus(1); // 直接发布，不需要审核
        commentMapper.insert(comment);

        // 更新花卉评论数
        flower.setCommentCount(flower.getCommentCount() + 1);
        flowerMapper.updateById(flower);
    }

    @Override
    public void deleteComment(Long id) {
        UserComment comment = commentMapper.selectById(id);
        if (comment == null) {
            throw new BusinessException("评论不存在");
        }

        // 获取当前登录用户
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();

        // 只能删除自己的评论
        if (!comment.getUserId().equals(loginUser.getUser().getId())) {
            throw new BusinessException("无权删除此评论");
        }

        commentMapper.deleteById(id);

        // 更新花卉评论数
        Flower flower = flowerMapper.selectById(comment.getFlowerId());
        if (flower != null) {
            flower.setCommentCount(Math.max(0, flower.getCommentCount() - 1));
            flowerMapper.updateById(flower);
        }
    }

    @Override
    public PageResult<CommentVO> getUserComments(Long userId, PageDTO pageDTO) {
        Page<UserComment> page = new Page<>(pageDTO.getPageNum(), pageDTO.getPageSize());
        LambdaQueryWrapper<UserComment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserComment::getUserId, userId)
                .orderByDesc(UserComment::getCreateTime);
        Page<UserComment> result = commentMapper.selectPage(page, wrapper);
        List<CommentVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return new PageResult<>(voList, result.getTotal(), result.getCurrent(), result.getSize());
    }

    @Override
    public void auditComment(Long id, Integer status) {
        UserComment comment = commentMapper.selectById(id);
        if (comment == null) {
            throw new BusinessException("评论不存在");
        }
        comment.setStatus(status);
        commentMapper.updateById(comment);
    }

    private CommentVO convertToVO(UserComment comment) {
        CommentVO vo = new CommentVO();
        BeanUtils.copyProperties(comment, vo);

        // 获取用户信息
        User user = userMapper.selectById(comment.getUserId());
        if (user != null) {
            vo.setUsername(user.getNickname() != null ? user.getNickname() : user.getUsername());
            vo.setUserAvatar(user.getAvatar());
        }

        // 获取回复用户信息
        if (comment.getReplyUserId() != null) {
            User replyUser = userMapper.selectById(comment.getReplyUserId());
            if (replyUser != null) {
                vo.setReplyUsername(replyUser.getNickname() != null ? replyUser.getNickname() : replyUser.getUsername());
            }
        }

        return vo;
    }
}
