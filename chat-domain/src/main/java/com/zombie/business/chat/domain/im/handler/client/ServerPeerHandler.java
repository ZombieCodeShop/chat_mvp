package com.zombie.business.chat.domain.im.handler.client;

import cn.hutool.core.util.StrUtil;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import com.zombie.business.chat.domain.im.service.strategy.UserNoticeAction;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 服务器通信handler
 *
 * @author XiePeiXun
 * @since 2025/10/15 13:59
 */
@Slf4j
@ChannelHandler.Sharable
@Service("serverPeerHandler")
public class ServerPeerHandler extends SimpleChannelInboundHandler<WebSocketMessage> {

    @Resource
    private UserNoticeAction action;
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, WebSocketMessage msg) {
        if (!StrUtil.equals(action.type(),msg.getType())) {
            ctx.fireChannelRead(msg); // 传递给下一个 handler
            return;
        }
        log.info("收到消息: {}", msg);
        action.action(ctx,msg,this);
    }
}

