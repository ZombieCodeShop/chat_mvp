package com.zombie.business.chat.domain.im.model.entity;

import lombok.Data;

@Data
public class ChatUserDTO {
    /** 用户名 */
    private String userId;

    /** 用户名 */
    private String username;

    /** 昵称 */
    private String nickname;

    private String avatarUrl;


    /** 状态：1=正常，0=禁用 */
    private Integer status;
}