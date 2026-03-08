package com.flower.service;

import com.flower.dto.LoginDTO;
import com.flower.dto.RegisterDTO;
import com.flower.vo.LoginVO;
import com.flower.vo.UserVO;

/**
 * 认证服务接口
 */
public interface AuthService {

    /**
     * 用户登录
     */
    LoginVO login(LoginDTO loginDTO);

    /**
     * 用户注册
     */
    void register(RegisterDTO registerDTO);

    /**
     * 获取当前登录用户
     */
    UserVO getCurrentUser();

    /**
     * 退出登录
     */
    void logout();
}
