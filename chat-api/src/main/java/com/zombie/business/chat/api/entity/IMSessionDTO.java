package com.zombie.business.chat.api.entity;

import lombok.Data;

/**
 * IM 服务器DTO
 *
 * @author XiePeiXun
 * @since 2025/10/17 13:54
 */
@Data
public class IMSessionDTO {
    private String userId;
    private String username;
    private String nickname;
    private String avatarUrl;
}
