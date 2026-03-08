package com.flower.service;

import com.flower.common.PageResult;
import com.flower.dto.CareGuideDTO;
import com.flower.dto.PageDTO;
import com.flower.vo.CareGuideVO;

import java.util.List;

/**
 * 养护指南服务接口
 */
public interface CareGuideService {

    /**
     * 分页查询养护指南
     */
    PageResult<CareGuideVO> getCareGuideList(PageDTO pageDTO);

    /**
     * 按类型查询养护指南
     */
    PageResult<CareGuideVO> getCareGuideListByType(Integer guideType, Integer season, PageDTO pageDTO);

    /**
     * 获取养护指南详情
     */
    CareGuideVO getCareGuideDetail(Long id);

    /**
     * 新增养护指南
     */
    void addCareGuide(CareGuideDTO careGuideDTO);

    /**
     * 更新养护指南
     */
    void updateCareGuide(CareGuideDTO careGuideDTO);

    /**
     * 删除养护指南
     */
    void deleteCareGuide(Long id);

    /**
     * 获取季节养护列表
     */
    List<CareGuideVO> getSeasonCareGuides(Integer season);
}
