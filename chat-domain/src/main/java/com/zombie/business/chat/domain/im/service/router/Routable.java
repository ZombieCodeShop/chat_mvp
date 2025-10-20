package com.zombie.business.chat.domain.im.service.router;

import com.zombie.business.chat.common.im.message.WebSocketMessage;

/**
 * channel通道抽象
 *
 * @author XiePeiXun
 * @since 2025/10/15 10:13
 */
public interface Routable {

    void route(Object msg);

}
