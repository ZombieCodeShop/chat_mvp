package com.zombie.business.im.service.session;

import io.netty.channel.Channel;
import io.netty.util.AttributeKey;

/**
 * IM服务端通信会话
 *
 * @author XiePeiXun
 * @since 2025/10/14 21:33
 */
public class ServerSession implements ISession {
    private final Channel channel;
    public static final AttributeKey<ServerSession> SESSION_KEY = AttributeKey.valueOf("SESSION_KEY");

    public ServerSession(Channel channel) {
        this.channel = channel;
        channel.attr(SESSION_KEY).set(this);
    }

    @Override
    public void fireTo(Object msg) {
        channel.writeAndFlush(msg);
    }

    @Override
    public void stop() {
        channel.close();
    }
}
