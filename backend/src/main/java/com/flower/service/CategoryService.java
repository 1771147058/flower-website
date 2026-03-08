package com.flower.service;

import com.flower.dto.CategoryDTO;
import com.flower.vo.CategoryVO;

import java.util.List;

/**
 * 分类服务接口
 */
public interface CategoryService {

    /**
     * 获取分类树
     */
    List<CategoryVO> getCategoryTree();

    /**
     * 获取所有分类列表
     */
    List<CategoryVO> getCategoryList();

    /**
     * 获取分类详情
     */
    CategoryVO getCategoryDetail(Long id);

    /**
     * 新增分类
     */
    void addCategory(CategoryDTO categoryDTO);

    /**
     * 更新分类
     */
    void updateCategory(CategoryDTO categoryDTO);

    /**
     * 删除分类
     */
    void deleteCategory(Long id);
}
