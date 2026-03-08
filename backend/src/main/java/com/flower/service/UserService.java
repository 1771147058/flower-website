package com.flower.service;

import com.flower.common.PageResult;
import com.flower.dto.PageDTO;
import com.flower.dto.PasswordDTO;
import com.flower.dto.UserUpdateDTO;
import com.flower.vo.UserVO;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 获取用户详情
     */
    UserVO getUserDetail(Long id);

    /**
     * 更新用户信息
     */
    void updateUser(UserUpdateDTO userUpdateDTO);

    /**
     * 修改密码
     */
    void updatePassword(PasswordDTO passwordDTO);

    /**
     * 分页获取用户列表
     */
    PageResult<UserVO> getUserList(PageDTO pageDTO);

    /**
     * 禁用/启用用户
     */
    void updateUserStatus(Long id, Integer status);
}
