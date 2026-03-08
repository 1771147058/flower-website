package com.flower.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.flower.common.PageResult;
import com.flower.dto.FlowerQueryDTO;
import com.flower.dto.FlowerDTO;
import com.flower.entity.Flower;
import com.flower.entity.FlowerCategory;
import com.flower.entity.FlowerImage;
import com.flower.exception.BusinessException;
import com.flower.mapper.FlowerCategoryMapper;
import com.flower.mapper.FlowerImageMapper;
import com.flower.mapper.FlowerMapper;
import com.flower.security.LoginUser;
import com.flower.service.FavoriteService;
import com.flower.service.FlowerService;
import com.flower.vo.FlowerListVO;
import com.flower.vo.FlowerVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 花卉服务实现类
 */
@Service
@RequiredArgsConstructor
public class FlowerServiceImpl implements FlowerService {

    private final FlowerMapper flowerMapper;
    private final FlowerCategoryMapper categoryMapper;
    private final FlowerImageMapper flowerImageMapper;
    private final FavoriteService favoriteService;

    @Override
    public PageResult<FlowerListVO> getFlowerList(FlowerQueryDTO queryDTO) {
        Page<Flower> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());
        LambdaQueryWrapper<Flower> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(queryDTO.getCategoryId() != null, Flower::getCategoryId, queryDTO.getCategoryId())
                .eq(queryDTO.getDifficulty() != null, Flower::getDifficulty, queryDTO.getDifficulty())
                .eq(queryDTO.getStatus() != null, Flower::getStatus, queryDTO.getStatus())
                .and(StringUtils.hasText(queryDTO.getKeyword()), w -> w
                        .like(Flower::getName, queryDTO.getKeyword())
                        .or()
                        .like(Flower::getScientificName, queryDTO.getKeyword())
                        .or()
                        .like(Flower::getAlias, queryDTO.getKeyword()));

        // 排序
        if (StringUtils.hasText(queryDTO.getSortField())) {
            if ("viewCount".equals(queryDTO.getSortField())) {
                wrapper.orderByDesc(Flower::getViewCount);
            } else if ("createTime".equals(queryDTO.getSortField())) {
                wrapper.orderByDesc(Flower::getCreateTime);
            } else if ("favoriteCount".equals(queryDTO.getSortField())) {
                wrapper.orderByDesc(Flower::getFavoriteCount);
            }
        } else {
            wrapper.orderByDesc(Flower::getCreateTime);
        }

        Page<Flower> result = flowerMapper.selectPage(page, wrapper);
        List<FlowerListVO> voList = result.getRecords().stream()
                .map(this::convertToListVO)
                .collect(Collectors.toList());
        return new PageResult<>(voList, result.getTotal(), result.getCurrent(), result.getSize());
    }

    @Override
    public FlowerVO getFlowerDetail(Long id) {
        Flower flower = flowerMapper.selectById(id);
        if (flower == null) {
            throw new BusinessException("花卉不存在");
        }

        // 增加浏览量
        flower.setViewCount(flower.getViewCount() + 1);
        flowerMapper.updateById(flower);

        FlowerVO vo = convertToVO(flower);

        // 检查是否已收藏
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.getPrincipal() instanceof LoginUser) {
                LoginUser loginUser = (LoginUser) authentication.getPrincipal();
                vo.setIsFavorited(favoriteService.isFavorited(id, loginUser.getUser().getId()));
            }
        } catch (Exception e) {
            vo.setIsFavorited(false);
        }

        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addFlower(FlowerDTO flowerDTO) {
        // 检查分类是否存在
        FlowerCategory category = categoryMapper.selectById(flowerDTO.getCategoryId());
        if (category == null) {
            throw new BusinessException("分类不存在");
        }

        Flower flower = new Flower();
        BeanUtils.copyProperties(flowerDTO, flower);
        flower.setViewCount(0);
        flower.setFavoriteCount(0);
        flower.setCommentCount(0);
        flower.setStatus(flowerDTO.getStatus() != null ? flowerDTO.getStatus() : 1);
        flowerMapper.insert(flower);

        // 保存图片
        saveFlowerImages(flower.getId(), flowerDTO.getImages());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateFlower(FlowerDTO flowerDTO) {
        Flower flower = flowerMapper.selectById(flowerDTO.getId());
        if (flower == null) {
            throw new BusinessException("花卉不存在");
        }

        // 检查分类是否存在
        if (flowerDTO.getCategoryId() != null) {
            FlowerCategory category = categoryMapper.selectById(flowerDTO.getCategoryId());
            if (category == null) {
                throw new BusinessException("分类不存在");
            }
        }

        BeanUtils.copyProperties(flowerDTO, flower);
        flowerMapper.updateById(flower);

        // 更新图片
        if (flowerDTO.getImages() != null) {
            // 删除旧图片
            LambdaQueryWrapper<FlowerImage> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(FlowerImage::getFlowerId, flower.getId());
            flowerImageMapper.delete(wrapper);
            // 保存新图片
            saveFlowerImages(flower.getId(), flowerDTO.getImages());
        }
    }

    @Override
    public void deleteFlower(Long id) {
        flowerMapper.deleteById(id);
    }

    @Override
    public void incrementViewCount(Long id) {
        Flower flower = flowerMapper.selectById(id);
        if (flower != null) {
            flower.setViewCount(flower.getViewCount() + 1);
            flowerMapper.updateById(flower);
        }
    }

    @Override
    public List<FlowerListVO> getHotFlowers(Integer limit) {
        LambdaQueryWrapper<Flower> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Flower::getStatus, 1)
                .orderByDesc(Flower::getViewCount)
                .last("LIMIT " + limit);
        List<Flower> list = flowerMapper.selectList(wrapper);
        return list.stream().map(this::convertToListVO).collect(Collectors.toList());
    }

    private void saveFlowerImages(Long flowerId, List<String> images) {
        if (images == null || images.isEmpty()) {
            return;
        }
        for (int i = 0; i < images.size(); i++) {
            FlowerImage flowerImage = new FlowerImage();
            flowerImage.setFlowerId(flowerId);
            flowerImage.setImageUrl(images.get(i));
            flowerImage.setSort(i);
            flowerImageMapper.insert(flowerImage);
        }
    }

    private FlowerListVO convertToListVO(Flower flower) {
        FlowerListVO vo = new FlowerListVO();
        BeanUtils.copyProperties(flower, vo);

        // 获取分类名称
        FlowerCategory category = categoryMapper.selectById(flower.getCategoryId());
        if (category != null) {
            vo.setCategoryName(category.getCategoryName());
        }

        return vo;
    }

    private FlowerVO convertToVO(Flower flower) {
        FlowerVO vo = new FlowerVO();
        BeanUtils.copyProperties(flower, vo);

        // 获取分类名称
        FlowerCategory category = categoryMapper.selectById(flower.getCategoryId());
        if (category != null) {
            vo.setCategoryName(category.getCategoryName());
        }

        // 获取图片列表
        LambdaQueryWrapper<FlowerImage> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FlowerImage::getFlowerId, flower.getId())
                .orderByAsc(FlowerImage::getSort);
        List<FlowerImage> images = flowerImageMapper.selectList(wrapper);
        vo.setImages(images.stream().map(FlowerImage::getImageUrl).collect(Collectors.toList()));

        return vo;
    }
}
