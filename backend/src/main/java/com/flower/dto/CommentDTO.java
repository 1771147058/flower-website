package com.flower.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 评论DTO
 */
@Data
@ApiModel(description = "评论信息")
public class CommentDTO {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "花卉ID", required = true)
    @NotNull(message = "花卉ID不能为空")
    private Long flowerId;

    @ApiModelProperty(value = "父评论ID")
    private Long parentId;

    @ApiModelProperty(value = "回复用户ID")
    private Long replyUserId;

    @ApiModelProperty(value = "评论内容", required = true)
    @NotBlank(message = "评论内容不能为空")
    private String content;
}
