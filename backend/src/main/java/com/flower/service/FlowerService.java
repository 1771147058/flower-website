package com.flower.service;

import com.flower.common.PageResult;
import com.flower.dto.FlowerQueryDTO;
import com.flower.dto.FlowerDTO;
import com.flower.vo.FlowerListVO;
import com.flower.vo.FlowerVO;

/**
 * 花卉服务接口
 */
public interface FlowerService {

    /**
     * 分页查询花卉列表
     */
    PageResult<FlowerListVO> getFlowerList(FlowerQueryDTO queryDTO);

    /**
     * 获取花卉详情
     */
    FlowerVO getFlowerDetail(Long id);

    /**
     * 新增花卉
     */
    void addFlower(FlowerDTO flowerDTO);

    /**
     * 更新花卉
     */
    void updateFlower(FlowerDTO flowerDTO);

    /**
     * 删除花卉
     */
    void deleteFlower(Long id);

    /**
     * 增加浏览量
     */
    void incrementViewCount(Long id);

    /**
     * 获取热门花卉
     */
    java.util.List<FlowerListVO> getHotFlowers(Integer limit);
}
