package com.flower.controller;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.dto.PageDTO;
import com.flower.service.ArticleService;
import com.flower.vo.ArticleVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 资讯文章控制器
 */
@Api(tags = "资讯文章管理")
@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    @ApiOperation("分页查询文章")
    @GetMapping
    public Result<PageResult<ArticleVO>> getArticleList(PageDTO pageDTO) {
        PageResult<ArticleVO> result = articleService.getArticleList(pageDTO);
        return Result.success(result);
    }

    @ApiOperation("按类型查询文章")
    @GetMapping("/type")
    public Result<PageResult<ArticleVO>> getArticleListByType(
            @RequestParam(required = false) Integer articleType,
            PageDTO pageDTO) {
        PageResult<ArticleVO> result = articleService.getArticleListByType(articleType, pageDTO);
        return Result.success(result);
    }

    @ApiOperation("获取文章详情")
    @GetMapping("/{id}")
    public Result<ArticleVO> getArticleDetail(@PathVariable Long id) {
        ArticleVO articleVO = articleService.getArticleDetail(id);
        return Result.success(articleVO);
    }

    @ApiOperation("获取最新文章")
    @GetMapping("/latest")
    public Result<List<ArticleVO>> getLatestArticles(@RequestParam(defaultValue = "5") Integer limit) {
        List<ArticleVO> list = articleService.getLatestArticles(limit);
        return Result.success(list);
    }
}
