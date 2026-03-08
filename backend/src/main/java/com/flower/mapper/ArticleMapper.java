package com.flower.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.flower.entity.Article;
import org.apache.ibatis.annotations.Mapper;

/**
 * 资讯文章Mapper接口
 */
@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
}
