package com.zombie.business.chat.domain.im.service.session;

import io.netty.util.AttributeKey;

/**
 * 会话属性
 *
 * @author XiePeiXun
 * @since 2025/10/16 16:00
 */
public class Attr {
    public static final AttributeKey<Session> SESSION = AttributeKey.valueOf("SESSION");
    public static final AttributeKey<String> SESSION_ID = AttributeKey.valueOf("SESSION_ID");
}
