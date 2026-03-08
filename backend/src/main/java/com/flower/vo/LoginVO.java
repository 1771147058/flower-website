package com.flower.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 登录响应VO
 */
@Data
@ApiModel(description = "登录响应信息")
public class LoginVO {

    @ApiModelProperty(value = "访问令牌")
    private String token;

    @ApiModelProperty(value = "令牌类型")
    private String tokenType = "Bearer";

    @ApiModelProperty(value = "用户信息")
    private UserVO user;
}
