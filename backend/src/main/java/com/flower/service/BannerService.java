package com.flower.service;

import com.flower.dto.BannerDTO;
import com.flower.vo.BannerVO;

import java.util.List;

/**
 * 轮播图服务接口
 */
public interface BannerService {

    /**
     * 获取启用的轮播图列表
     */
    List<BannerVO> getActiveBanners(String position);

    /**
     * 获取所有轮播图列表
     */
    List<BannerVO> getAllBanners();

    /**
     * 获取轮播图详情
     */
    BannerVO getBannerDetail(Long id);

    /**
     * 新增轮播图
     */
    void addBanner(BannerDTO bannerDTO);

    /**
     * 更新轮播图
     */
    void updateBanner(BannerDTO bannerDTO);

    /**
     * 删除轮播图
     */
    void deleteBanner(Long id);
}
