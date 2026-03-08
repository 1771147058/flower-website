package com.flower.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.flower.common.PageResult;
import com.flower.dto.ArticleDTO;
import com.flower.dto.PageDTO;
import com.flower.entity.Article;
import com.flower.exception.BusinessException;
import com.flower.mapper.ArticleMapper;
import com.flower.service.ArticleService;
import com.flower.vo.ArticleVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 资讯文章服务实现类
 */
@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {

    private final ArticleMapper articleMapper;

    @Override
    public PageResult<ArticleVO> getArticleList(PageDTO pageDTO) {
        Page<Article> page = new Page<>(pageDTO.getPageNum(), pageDTO.getPageSize());
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Article::getStatus, 1)
                .orderByDesc(Article::getIsTop)
                .orderByDesc(Article::getPublishTime);
        Page<Article> result = articleMapper.selectPage(page, wrapper);
        List<ArticleVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return new PageResult<>(voList, result.getTotal(), result.getCurrent(), result.getSize());
    }

    @Override
    public PageResult<ArticleVO> getArticleListByType(Integer articleType, PageDTO pageDTO) {
        Page<Article> page = new Page<>(pageDTO.getPageNum(), pageDTO.getPageSize());
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Article::getStatus, 1)
                .eq(articleType != null, Article::getArticleType, articleType)
                .orderByDesc(Article::getIsTop)
                .orderByDesc(Article::getPublishTime);
        Page<Article> result = articleMapper.selectPage(page, wrapper);
        List<ArticleVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return new PageResult<>(voList, result.getTotal(), result.getCurrent(), result.getSize());
    }

    @Override
    public ArticleVO getArticleDetail(Long id) {
        Article article = articleMapper.selectById(id);
        if (article == null) {
            throw new BusinessException("文章不存在");
        }
        // 增加浏览量
        article.setViewCount(article.getViewCount() + 1);
        articleMapper.updateById(article);
        return convertToVO(article);
    }

    @Override
    public void addArticle(ArticleDTO articleDTO) {
        Article article = new Article();
        BeanUtils.copyProperties(articleDTO, article);
        article.setViewCount(0);
        article.setLikeCount(0);
        article.setIsTop(articleDTO.getIsTop() != null ? articleDTO.getIsTop() : 0);
        article.setStatus(articleDTO.getStatus() != null ? articleDTO.getStatus() : 0);
        if (article.getStatus() == 1) {
            article.setPublishTime(LocalDateTime.now());
        }
        articleMapper.insert(article);
    }

    @Override
    public void updateArticle(ArticleDTO articleDTO) {
        Article article = articleMapper.selectById(articleDTO.getId());
        if (article == null) {
            throw new BusinessException("文章不存在");
        }
        BeanUtils.copyProperties(articleDTO, article);
        articleMapper.updateById(article);
    }

    @Override
    public void deleteArticle(Long id) {
        articleMapper.deleteById(id);
    }

    @Override
    public List<ArticleVO> getLatestArticles(Integer limit) {
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Article::getStatus, 1)
                .orderByDesc(Article::getPublishTime)
                .last("LIMIT " + limit);
        List<Article> list = articleMapper.selectList(wrapper);
        return list.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public void publishArticle(Long id) {
        Article article = articleMapper.selectById(id);
        if (article == null) {
            throw new BusinessException("文章不存在");
        }
        article.setStatus(1);
        article.setPublishTime(LocalDateTime.now());
        articleMapper.updateById(article);
    }

    private ArticleVO convertToVO(Article article) {
        ArticleVO vo = new ArticleVO();
        BeanUtils.copyProperties(article, vo);
        vo.setArticleTypeName(getArticleTypeName(article.getArticleType()));
        return vo;
    }

    private String getArticleTypeName(Integer articleType) {
        if (articleType == null) {
            return null;
        }
        switch (articleType) {
            case 1:
                return "资讯";
            case 2:
                return "动态";
            case 3:
                return "教程";
            default:
                return "未知";
        }
    }
}
