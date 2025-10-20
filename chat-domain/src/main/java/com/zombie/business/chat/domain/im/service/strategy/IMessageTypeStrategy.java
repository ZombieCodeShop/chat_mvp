package com.zombie.business.chat.domain.im.service.strategy;

import cn.hutool.core.bean.BeanUtil;
import com.zombie.business.chat.common.im.message.MessageType;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import com.zombie.business.chat.common.im.message.type.IMNode;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import lombok.extern.slf4j.Slf4j;

/**
 * 数据处理策略接口
 *
 * @author XiePeiXun
 * @since 2025/10/14 21:18
 */
public interface IMessageTypeStrategy {

    String type();

    void action(ChannelHandlerContext ctx, WebSocketMessage msg, ChannelHandler handler);

    default <T> T getData(WebSocketMessage msg) {
        MessageType message = MessageType.getMessage(type());
        if (message == null) {
            return (T)msg.getData();
        }
        Object bean = BeanUtil.toBean(msg.getData(), message.getMessageClass());
        if (bean==null) {
            return null;
        }
        return (T)bean;
    }
}
