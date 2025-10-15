package com.zombie.business.im.service.strategy;

import com.zombie.business.chat.common.im.message.WebSocketMessage;
import io.netty.channel.ChannelHandlerContext;

/**
 * 数据处理策略接口
 *
 * @author XiePeiXun
 * @since 2025/10/14 21:18
 */
public interface IMessageTypeStrategy {

    String type();

    void action(ChannelHandlerContext ctx, WebSocketMessage msg);
}
