package com.zombie.business.chat.domain.im.handler;

import cn.hutool.core.util.StrUtil;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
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
public class UserLoginHandler extends SimpleChannelInboundHandler<WebSocketMessage> {
    @Resource
    private IMessageTypeStrategy userLoginAction;
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, WebSocketMessage msg) {
        if (!StrUtil.equals(userLoginAction.type(),msg.getType())) {
            return;
        }
        // 不纠结登录流程，账号存在即可登录成功
        log.info("收到消息: {}", msg);
        userLoginAction.action(ctx,msg,this);
    }
}
