package com.zombie.business.im.handler;

import com.zombie.business.chat.common.im.message.WebSocketMessage;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ChatMessageHandler extends SimpleChannelInboundHandler<WebSocketMessage> {

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, WebSocketMessage msg) {
        log.info("收到消息: {}", msg);
        ctx.writeAndFlush(msg);
    }
}
