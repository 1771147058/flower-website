package com.flower.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.flower.dto.CategoryDTO;
import com.flower.entity.Flower;
import com.flower.entity.FlowerCategory;
import com.flower.exception.BusinessException;
import com.flower.mapper.FlowerCategoryMapper;
import com.flower.mapper.FlowerMapper;
import com.flower.service.CategoryService;
import com.flower.vo.CategoryVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 分类服务实现类
 */
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final FlowerCategoryMapper categoryMapper;
    private final FlowerMapper flowerMapper;

    @Override
    public List<CategoryVO> getCategoryTree() {
        // 获取所有分类
        LambdaQueryWrapper<FlowerCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FlowerCategory::getStatus, 1)
                .orderByAsc(FlowerCategory::getSort);
        List<FlowerCategory> allCategories = categoryMapper.selectList(wrapper);

        // 统计每个分类下的花卉数量
        Map<Long, Integer> flowerCountMap = getFlowerCountMap();

        // 构建树形结构
        List<CategoryVO> tree = new ArrayList<>();
        for (FlowerCategory category : allCategories) {
            if (category.getParentId() == 0) {
                CategoryVO vo = convertToVO(category, flowerCountMap);
                vo.setChildren(getChildren(category.getId(), allCategories, flowerCountMap));
                tree.add(vo);
            }
        }
        return tree;
    }

    @Override
    public List<CategoryVO> getCategoryList() {
        LambdaQueryWrapper<FlowerCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FlowerCategory::getStatus, 1)
                .orderByAsc(FlowerCategory::getSort);
        List<FlowerCategory> list = categoryMapper.selectList(wrapper);
        Map<Long, Integer> flowerCountMap = getFlowerCountMap();
        return list.stream()
                .map(c -> convertToVO(c, flowerCountMap))
                .collect(Collectors.toList());
    }

    @Override
    public CategoryVO getCategoryDetail(Long id) {
        FlowerCategory category = categoryMapper.selectById(id);
        if (category == null) {
            throw new BusinessException("分类不存在");
        }
        Map<Long, Integer> flowerCountMap = getFlowerCountMap();
        return convertToVO(category, flowerCountMap);
    }

    @Override
    public void addCategory(CategoryDTO categoryDTO) {
        // 检查分类名称是否重复
        LambdaQueryWrapper<FlowerCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FlowerCategory::getCategoryName, categoryDTO.getCategoryName());
        if (categoryMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("分类名称已存在");
        }

        FlowerCategory category = new FlowerCategory();
        BeanUtils.copyProperties(categoryDTO, category);
        category.setParentId(categoryDTO.getParentId() != null ? categoryDTO.getParentId() : 0L);
        category.setStatus(categoryDTO.getStatus() != null ? categoryDTO.getStatus() : 1);
        categoryMapper.insert(category);
    }

    @Override
    public void updateCategory(CategoryDTO categoryDTO) {
        FlowerCategory category = categoryMapper.selectById(categoryDTO.getId());
        if (category == null) {
            throw new BusinessException("分类不存在");
        }

        // 检查分类名称是否重复
        LambdaQueryWrapper<FlowerCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FlowerCategory::getCategoryName, categoryDTO.getCategoryName())
                .ne(FlowerCategory::getId, categoryDTO.getId());
        if (categoryMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("分类名称已存在");
        }

        BeanUtils.copyProperties(categoryDTO, category);
        categoryMapper.updateById(category);
    }

    @Override
    public void deleteCategory(Long id) {
        // 检查是否有子分类
        LambdaQueryWrapper<FlowerCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FlowerCategory::getParentId, id);
        if (categoryMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("存在子分类，无法删除");
        }

        // 检查是否有花卉
        LambdaQueryWrapper<Flower> flowerWrapper = new LambdaQueryWrapper<>();
        flowerWrapper.eq(Flower::getCategoryId, id);
        if (flowerMapper.selectCount(flowerWrapper) > 0) {
            throw new BusinessException("分类下存在花卉，无法删除");
        }

        categoryMapper.deleteById(id);
    }

    private List<CategoryVO> getChildren(Long parentId, List<FlowerCategory> allCategories, Map<Long, Integer> flowerCountMap) {
        List<CategoryVO> children = new ArrayList<>();
        for (FlowerCategory category : allCategories) {
            if (parentId.equals(category.getParentId())) {
                children.add(convertToVO(category, flowerCountMap));
            }
        }
        return children;
    }

    private CategoryVO convertToVO(FlowerCategory category, Map<Long, Integer> flowerCountMap) {
        CategoryVO vo = new CategoryVO();
        BeanUtils.copyProperties(category, vo);
        vo.setFlowerCount(flowerCountMap.getOrDefault(category.getId(), 0));
        return vo;
    }

    private Map<Long, Integer> getFlowerCountMap() {
        // 统计每个分类下的花卉数量
        List<Flower> flowers = flowerMapper.selectList(null);
        return flowers.stream()
                .collect(Collectors.groupingBy(Flower::getCategoryId, Collectors.summingInt(e -> 1)));
    }
}
