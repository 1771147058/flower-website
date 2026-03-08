package com.flower.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.flower.entity.UserComment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户评论Mapper接口
 */
@Mapper
public interface UserCommentMapper extends BaseMapper<UserComment> {
}
