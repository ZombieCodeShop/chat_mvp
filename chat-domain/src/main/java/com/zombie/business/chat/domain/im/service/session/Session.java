package com.zombie.business.chat.domain.im.service.session;

import io.netty.channel.Channel;
import io.netty.util.AttributeKey;

import java.security.SecureRandom;
import java.util.Base64;

/**
 * IM服务端通信会话
 *
 * @author XiePeiXun
 * @since 2025/10/14 21:33
 */
public class Session implements ISession {
    private final Channel channel;
    private String sessionId;

    public Session(Channel channel) {
        this.channel = channel;
        this.sessionId = generateSecureSessionId();
        channel.attr(Attr.SESSION).set(this);
        channel.attr(Attr.SESSION_ID).set(this.sessionId);
    }

    @Override
    public void fireTo(Object msg) {
        channel.writeAndFlush(msg);
    }

    @Override
    public void stop() {
        channel.close();
    }

    @Override
    public String sessionId() {
        return this.sessionId;
    }

    public static String generateSecureSessionId() {
        byte[] bytes = new byte[32];
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
