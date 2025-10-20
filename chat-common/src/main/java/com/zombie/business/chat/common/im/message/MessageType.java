package com.zombie.business.chat.common.im.message;

import com.zombie.business.chat.common.im.message.type.ChatReq;
import com.zombie.business.chat.common.im.message.type.IMNode;
import com.zombie.business.chat.common.im.message.type.LoginReq;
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
    LOGIN("LOGIN", LoginReq.class),
    LOGOUT("LOGOUT"),
    PEER("PEER", IMNode.class),
    PING("PING"),
    CHAT("CHAT", ChatReq.class),
    NOTICE("NOTICE", ChatReq.class),
    ;
    private String type;

    MessageType(String type) {
        this.type = type;
    }

    private Class<?> messageClass = Object.class;

    public static MessageType getMessage(String type) {
        for (MessageType messageType : MessageType.values()) {
            if (messageType.type.equals(type)) {
                return messageType;
            }
        }
        return null;
    }
}
