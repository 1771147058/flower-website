package com.flower.service;

import com.flower.common.PageResult;
import com.flower.dto.PageDTO;
import com.flower.vo.FavoriteVO;

/**
 * 收藏服务接口
 */
public interface FavoriteService {

    /**
     * 添加收藏
     */
    void addFavorite(Long flowerId);

    /**
     * 取消收藏
     */
    void removeFavorite(Long flowerId);

    /**
     * 检查是否已收藏
     */
    boolean isFavorited(Long flowerId, Long userId);

    /**
     * 获取用户收藏列表
     */
    PageResult<FavoriteVO> getUserFavorites(Long userId, PageDTO pageDTO);
}
