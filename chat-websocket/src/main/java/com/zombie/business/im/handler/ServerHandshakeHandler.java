package com.zombie.business.im.handler;

import cn.hutool.core.util.StrUtil;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import com.zombie.business.chat.infrastructure.zk.ZkUtil;
import com.zombie.business.im.service.strategy.IMessageTypeStrategy;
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
    private ZkUtil zkUtil;
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, WebSocketMessage msg) {
        if (!StrUtil.equals(serverHandshake.type(),msg.getType())) {
            return;
        }
        log.info("收到消息: {}", msg);
        serverHandshake.action(ctx,msg);
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception
    {
        //捕捉异常信息
        cause.printStackTrace();
        log.error(cause.getMessage());
        ctx.close();

    }
}
