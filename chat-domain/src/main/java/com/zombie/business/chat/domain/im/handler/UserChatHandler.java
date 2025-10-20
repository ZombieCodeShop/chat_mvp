package com.zombie.business.chat.domain.im.handler;

import cn.hutool.core.util.StrUtil;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import com.zombie.business.chat.domain.im.service.strategy.UserChatAction;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@ChannelHandler.Sharable
@Service
public class UserChatHandler extends SimpleChannelInboundHandler<WebSocketMessage> {
    @Resource
    private UserChatAction userChatAction;
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, WebSocketMessage msg) {
        if (!StrUtil.equals(userChatAction.type(),msg.getType())) {
            ctx.fireChannelRead(msg); // 传递给下一个 handler
            return;
        }
        log.info("收到消息: {}", msg);
        userChatAction.action(ctx,msg,this);
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        super.exceptionCaught(ctx, cause);
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        super.channelInactive(ctx);
    }
}
