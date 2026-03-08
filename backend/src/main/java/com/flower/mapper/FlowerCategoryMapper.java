package com.flower.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.flower.entity.FlowerCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 花卉分类Mapper接口
 */
@Mapper
public interface FlowerCategoryMapper extends BaseMapper<FlowerCategory> {
}
