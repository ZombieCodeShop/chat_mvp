package com.zombie.business.chat.domain.im.handler;

import cn.hutool.core.util.StrUtil;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import com.zombie.business.chat.common.repo.IZkUtil;
import com.zombie.business.chat.domain.im.service.strategy.IMessageTypeStrategy;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@ChannelHandler.Sharable
@Service
public class ServerHandshakeHandler extends SimpleChannelInboundHandler<WebSocketMessage> {
    @Resource
    private IMessageTypeStrategy serverHandshake;
    @Resource
    private IZkUtil zkUtil;
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, WebSocketMessage msg) throws Exception {
        if (!StrUtil.equals(serverHandshake.type(),msg.getType())) {
            ctx.fireChannelRead(msg);
            return;
        }
        log.info("收到消息: {}", msg);
        serverHandshake.action(ctx,msg,this);
    }
}
