package com.flower.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.flower.common.PageResult;
import com.flower.dto.CareGuideDTO;
import com.flower.dto.PageDTO;
import com.flower.entity.CareGuide;
import com.flower.entity.Flower;
import com.flower.entity.FlowerCategory;
import com.flower.exception.BusinessException;
import com.flower.mapper.CareGuideMapper;
import com.flower.mapper.FlowerCategoryMapper;
import com.flower.mapper.FlowerMapper;
import com.flower.service.CareGuideService;
import com.flower.vo.CareGuideVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 养护指南服务实现类
 */
@Service
@RequiredArgsConstructor
public class CareGuideServiceImpl implements CareGuideService {

    private final CareGuideMapper careGuideMapper;
    private final FlowerMapper flowerMapper;
    private final FlowerCategoryMapper categoryMapper;

    @Override
    public PageResult<CareGuideVO> getCareGuideList(PageDTO pageDTO) {
        Page<CareGuide> page = new Page<>(pageDTO.getPageNum(), pageDTO.getPageSize());
        LambdaQueryWrapper<CareGuide> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CareGuide::getStatus, 1)
                .orderByDesc(CareGuide::getSort)
                .orderByDesc(CareGuide::getCreateTime);
        Page<CareGuide> result = careGuideMapper.selectPage(page, wrapper);
        List<CareGuideVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return new PageResult<>(voList, result.getTotal(), result.getCurrent(), result.getSize());
    }

    @Override
    public PageResult<CareGuideVO> getCareGuideListByType(Integer guideType, Integer season, PageDTO pageDTO) {
        Page<CareGuide> page = new Page<>(pageDTO.getPageNum(), pageDTO.getPageSize());
        LambdaQueryWrapper<CareGuide> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CareGuide::getStatus, 1);
        if (guideType != null) {
            wrapper.eq(CareGuide::getGuideType, guideType);
        }
        if (season != null) {
            wrapper.eq(CareGuide::getSeason, season);
        }
        wrapper.orderByDesc(CareGuide::getSort)
                .orderByDesc(CareGuide::getCreateTime);
        Page<CareGuide> result = careGuideMapper.selectPage(page, wrapper);
        List<CareGuideVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return new PageResult<>(voList, result.getTotal(), result.getCurrent(), result.getSize());
    }

    @Override
    public CareGuideVO getCareGuideDetail(Long id) {
        CareGuide careGuide = careGuideMapper.selectById(id);
        if (careGuide == null) {
            throw new BusinessException("养护指南不存在");
        }
        // 增加浏览量
        careGuide.setViewCount(careGuide.getViewCount() + 1);
        careGuideMapper.updateById(careGuide);
        return convertToVO(careGuide);
    }

    @Override
    public void addCareGuide(CareGuideDTO careGuideDTO) {
        CareGuide careGuide = new CareGuide();
        BeanUtils.copyProperties(careGuideDTO, careGuide);
        careGuide.setViewCount(0);
        careGuide.setStatus(careGuideDTO.getStatus() != null ? careGuideDTO.getStatus() : 1);
        careGuideMapper.insert(careGuide);
    }

    @Override
    public void updateCareGuide(CareGuideDTO careGuideDTO) {
        CareGuide careGuide = careGuideMapper.selectById(careGuideDTO.getId());
        if (careGuide == null) {
            throw new BusinessException("养护指南不存在");
        }
        BeanUtils.copyProperties(careGuideDTO, careGuide);
        careGuideMapper.updateById(careGuide);
    }

    @Override
    public void deleteCareGuide(Long id) {
        careGuideMapper.deleteById(id);
    }

    @Override
    public List<CareGuideVO> getSeasonCareGuides(Integer season) {
        LambdaQueryWrapper<CareGuide> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CareGuide::getStatus, 1)
                .eq(CareGuide::getGuideType, 1)
                .eq(CareGuide::getSeason, season)
                .orderByDesc(CareGuide::getSort)
                .orderByDesc(CareGuide::getCreateTime);
        List<CareGuide> list = careGuideMapper.selectList(wrapper);
        return list.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    private CareGuideVO convertToVO(CareGuide careGuide) {
        CareGuideVO vo = new CareGuideVO();
        BeanUtils.copyProperties(careGuide, vo);
        // 设置指南类型名称
        vo.setGuideTypeName(getGuideTypeName(careGuide.getGuideType()));
        // 设置季节名称
        vo.setSeasonName(getSeasonName(careGuide.getSeason()));
        // 设置花卉名称
        if (careGuide.getFlowerId() != null) {
            Flower flower = flowerMapper.selectById(careGuide.getFlowerId());
            if (flower != null) {
                vo.setFlowerName(flower.getName());
            }
        }
        // 设置分类名称
        if (careGuide.getCategoryId() != null) {
            FlowerCategory category = categoryMapper.selectById(careGuide.getCategoryId());
            if (category != null) {
                vo.setCategoryName(category.getCategoryName());
            }
        }
        return vo;
    }

    private String getGuideTypeName(Integer guideType) {
        if (guideType == null) {
            return null;
        }
        switch (guideType) {
            case 1:
                return "季节养护";
            case 2:
                return "花卉养护";
            case 3:
                return "通用养护";
            default:
                return "未知";
        }
    }

    private String getSeasonName(Integer season) {
        if (season == null) {
            return null;
        }
        switch (season) {
            case 1:
                return "春季";
            case 2:
                return "夏季";
            case 3:
                return "秋季";
            case 4:
                return "冬季";
            default:
                return "未知";
        }
    }
}
