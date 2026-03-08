package com.flower.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.flower.common.PageResult;
import com.flower.dto.PageDTO;
import com.flower.entity.Flower;
import com.flower.entity.UserFavorite;
import com.flower.exception.BusinessException;
import com.flower.mapper.FlowerMapper;
import com.flower.mapper.UserFavoriteMapper;
import com.flower.security.LoginUser;
import com.flower.service.FavoriteService;
import com.flower.vo.FavoriteVO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 收藏服务实现类
 */
@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final UserFavoriteMapper favoriteMapper;
    private final FlowerMapper flowerMapper;

    @Override
    public void addFavorite(Long flowerId) {
        // 检查花卉是否存在
        Flower flower = flowerMapper.selectById(flowerId);
        if (flower == null) {
            throw new BusinessException("花卉不存在");
        }

        // 获取当前登录用户
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        Long userId = loginUser.getUser().getId();

        // 检查是否已收藏
        LambdaQueryWrapper<UserFavorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFavorite::getUserId, userId)
                .eq(UserFavorite::getFlowerId, flowerId);
        if (favoriteMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("已收藏过该花卉");
        }

        // 添加收藏
        UserFavorite favorite = new UserFavorite();
        favorite.setUserId(userId);
        favorite.setFlowerId(flowerId);
        favoriteMapper.insert(favorite);

        // 更新花卉收藏数
        flower.setFavoriteCount(flower.getFavoriteCount() + 1);
        flowerMapper.updateById(flower);
    }

    @Override
    public void removeFavorite(Long flowerId) {
        // 获取当前登录用户
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        Long userId = loginUser.getUser().getId();

        // 查找收藏记录
        LambdaQueryWrapper<UserFavorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFavorite::getUserId, userId)
                .eq(UserFavorite::getFlowerId, flowerId);
        UserFavorite favorite = favoriteMapper.selectOne(wrapper);
        if (favorite == null) {
            throw new BusinessException("未收藏该花卉");
        }

        // 删除收藏
        favoriteMapper.deleteById(favorite.getId());

        // 更新花卉收藏数
        Flower flower = flowerMapper.selectById(flowerId);
        if (flower != null) {
            flower.setFavoriteCount(Math.max(0, flower.getFavoriteCount() - 1));
            flowerMapper.updateById(flower);
        }
    }

    @Override
    public boolean isFavorited(Long flowerId, Long userId) {
        if (userId == null) {
            return false;
        }
        LambdaQueryWrapper<UserFavorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFavorite::getUserId, userId)
                .eq(UserFavorite::getFlowerId, flowerId);
        return favoriteMapper.selectCount(wrapper) > 0;
    }

    @Override
    public PageResult<FavoriteVO> getUserFavorites(Long userId, PageDTO pageDTO) {
        Page<UserFavorite> page = new Page<>(pageDTO.getPageNum(), pageDTO.getPageSize());
        LambdaQueryWrapper<UserFavorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFavorite::getUserId, userId)
                .orderByDesc(UserFavorite::getCreateTime);
        Page<UserFavorite> result = favoriteMapper.selectPage(page, wrapper);
        List<FavoriteVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return new PageResult<>(voList, result.getTotal(), result.getCurrent(), result.getSize());
    }

    private FavoriteVO convertToVO(UserFavorite favorite) {
        FavoriteVO vo = new FavoriteVO();
        vo.setId(favorite.getId());
        vo.setFlowerId(favorite.getFlowerId());
        vo.setCreateTime(favorite.getCreateTime());

        // 获取花卉信息
        Flower flower = flowerMapper.selectById(favorite.getFlowerId());
        if (flower != null) {
            vo.setFlowerName(flower.getName());
            vo.setFlowerImage(flower.getMainImage());
        }

        return vo;
    }
}
