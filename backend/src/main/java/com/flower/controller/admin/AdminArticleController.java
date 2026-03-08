package com.flower.controller.admin;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.dto.ArticleDTO;
import com.flower.dto.PageDTO;
import com.flower.service.ArticleService;
import com.flower.vo.ArticleVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 后台资讯文章管理控制器
 */
@Api(tags = "后台-资讯文章管理")
@RestController
@RequestMapping("/api/admin/articles")
@RequiredArgsConstructor
public class AdminArticleController {

    private final ArticleService articleService;

    @ApiOperation("分页查询文章")
    @GetMapping
    public Result<PageResult<ArticleVO>> getArticleList(PageDTO pageDTO) {
        PageResult<ArticleVO> result = articleService.getArticleList(pageDTO);
        return Result.success(result);
    }

    @ApiOperation("获取文章详情")
    @GetMapping("/{id}")
    public Result<ArticleVO> getArticleDetail(@PathVariable Long id) {
        ArticleVO articleVO = articleService.getArticleDetail(id);
        return Result.success(articleVO);
    }

    @ApiOperation("新增文章")
    @PostMapping
    public Result<Void> addArticle(@Validated @RequestBody ArticleDTO articleDTO) {
        articleService.addArticle(articleDTO);
        return Result.success();
    }

    @ApiOperation("更新文章")
    @PutMapping
    public Result<Void> updateArticle(@Validated @RequestBody ArticleDTO articleDTO) {
        articleService.updateArticle(articleDTO);
        return Result.success();
    }

    @ApiOperation("删除文章")
    @DeleteMapping("/{id}")
    public Result<Void> deleteArticle(@PathVariable Long id) {
        articleService.deleteArticle(id);
        return Result.success();
    }

    @ApiOperation("发布文章")
    @PutMapping("/{id}/publish")
    public Result<Void> publishArticle(@PathVariable Long id) {
        articleService.publishArticle(id);
        return Result.success();
    }
}
