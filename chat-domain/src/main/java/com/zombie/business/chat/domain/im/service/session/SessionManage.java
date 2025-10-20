package com.zombie.business.chat.domain.im.service.session;

import io.netty.channel.Channel;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 会话管理
 *
 * @author XiePeiXun
 * @since 2025/10/16 15:59
 */
public class SessionManage {

    private static final Map<String,ISession> sessions = new ConcurrentHashMap<>();

    public static ISession getSession(Channel channel)
    {
        return channel.attr(Attr.SESSION).get();
    }

    public static ISession getSession(String sessionId)
    {
        return sessions.get(sessionId);
    }

    public static void addSession(ISession session)
    {
        sessions.put(session.sessionId(),session);
    }
}
