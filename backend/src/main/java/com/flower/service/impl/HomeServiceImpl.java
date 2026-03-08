package com.flower.service.impl;

import com.flower.service.ArticleService;
import com.flower.service.BannerService;
import com.flower.service.CategoryService;
import com.flower.service.FlowerService;
import com.flower.service.HomeService;
import com.flower.vo.ArticleVO;
import com.flower.vo.BannerVO;
import com.flower.vo.CategoryVO;
import com.flower.vo.FlowerListVO;
import com.flower.vo.HomeVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 首页服务实现类
 */
@Service
@RequiredArgsConstructor
public class HomeServiceImpl implements HomeService {

    private final BannerService bannerService;
    private final FlowerService flowerService;
    private final ArticleService articleService;
    private final CategoryService categoryService;

    @Override
    public HomeVO getHomeData() {
        HomeVO homeVO = new HomeVO();

        // 获取轮播图
        List<BannerVO> banners = bannerService.getActiveBanners("home");
        homeVO.setBanners(banners);

        // 获取热门花卉
        List<FlowerListVO> hotFlowers = flowerService.getHotFlowers(8);
        homeVO.setHotFlowers(hotFlowers);

        // 获取最新资讯
        List<ArticleVO> latestArticles = articleService.getLatestArticles(5);
        homeVO.setLatestArticles(latestArticles);

        // 获取分类列表
        List<CategoryVO> categories = categoryService.getCategoryTree();
        homeVO.setCategories(categories);

        return homeVO;
    }
}
