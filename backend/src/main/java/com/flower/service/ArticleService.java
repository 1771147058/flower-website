package com.flower.service;

import com.flower.common.PageResult;
import com.flower.dto.ArticleDTO;
import com.flower.dto.PageDTO;
import com.flower.vo.ArticleVO;

import java.util.List;

/**
 * 资讯文章服务接口
 */
public interface ArticleService {

    /**
     * 分页查询文章
     */
    PageResult<ArticleVO> getArticleList(PageDTO pageDTO);

    /**
     * 按类型查询文章
     */
    PageResult<ArticleVO> getArticleListByType(Integer articleType, PageDTO pageDTO);

    /**
     * 获取文章详情
     */
    ArticleVO getArticleDetail(Long id);

    /**
     * 新增文章
     */
    void addArticle(ArticleDTO articleDTO);

    /**
     * 更新文章
     */
    void updateArticle(ArticleDTO articleDTO);

    /**
     * 删除文章
     */
    void deleteArticle(Long id);

    /**
     * 获取最新文章
     */
    List<ArticleVO> getLatestArticles(Integer limit);

    /**
     * 发布文章
     */
    void publishArticle(Long id);
}
