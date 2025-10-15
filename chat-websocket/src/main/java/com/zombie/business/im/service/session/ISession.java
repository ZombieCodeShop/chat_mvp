package com.zombie.business.im.service.session;

/**
 * 会话接口
 *
 * @author XiePeiXun
 * @since 2025/10/14 21:26
 */
public interface ISession {

    void fireTo(Object msg);

    void stop();
}
