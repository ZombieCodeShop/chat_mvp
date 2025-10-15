package com.zombie.business.chat.common.im.message;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 信息类型
 *
 * @author XiePeiXun
 * @since 2025/10/14 14:01
 */
@AllArgsConstructor
@Getter
public enum MessageType {
    LOGIN("LOGIN"),
    LOGOUT("LOGOUT"),
    PEER("PEER"),
    PING("PING"),
    ;
    private String type;
}
