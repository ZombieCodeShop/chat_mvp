package com.zombie.business.im.handler.client;

import com.zombie.business.chat.common.im.message.WebSocketMessage;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import lombok.extern.slf4j.Slf4j;

/**
 * 服务器通信handler
 *
 * @author XiePeiXun
 * @since 2025/10/15 13:59
 */
@Slf4j
public class ServerPeerHandler extends SimpleChannelInboundHandler<Object> {

    @Override
    protected void channelRead0(ChannelHandlerContext channelHandlerContext, Object webSocketMessage) throws Exception {
        log.info("接收到信息：{}",webSocketMessage);
    }
}

