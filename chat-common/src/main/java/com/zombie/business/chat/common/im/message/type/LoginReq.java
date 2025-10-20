package com.zombie.business.chat.common.im.message.type;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 登录请求
 *
 * @author XiePeiXun
 * @since 2025/10/14 14:32
 */
@Data
@NoArgsConstructor
public class LoginReq {
    private String username;
    private String password;
    private int platform;
}
