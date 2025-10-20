package com.zombie.business.chat.domain.im.service.strategy;

import cn.hutool.core.bean.BeanUtil;
import com.zombie.business.chat.common.im.message.type.IMNode;
import com.zombie.business.chat.common.im.message.MessageType;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import com.zombie.business.chat.domain.im.service.router.RouterTable;
import com.zombie.business.chat.domain.im.service.router.ServerRouter;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * IM服务器通信处理器
 *
 * @author XiePeiXun
 * @since 2025/10/14 21:20
 */
@Service("serverHandshake")
@Slf4j
public class ServerHandshakeAction implements IMessageTypeStrategy {

    @Override
    public String type() {
        return MessageType.PEER.getType();
    }

    @Override
    public void action(ChannelHandlerContext ctx, WebSocketMessage msg, ChannelHandler handler) {
        if (msg.getData()==null) {
            return;
        }
        // 序列化
        IMNode imNode = BeanUtil.toBean(msg.getData(), IMNode.class);
        if (imNode==null) {
            log.error("数据序列化异常 {}",msg.getData());
            return;
        }
        // 需要将节点信息维护到本地会话中
        Channel channel = ctx.channel();
        channel.writeAndFlush(new WebSocketMessage(MessageType.PING.getType(), MessageType.PING.getType()));
        RouterTable.serverCache(imNode.getId(),new ServerRouter(channel,imNode));
        channel.pipeline().remove(handler);
    }
}
