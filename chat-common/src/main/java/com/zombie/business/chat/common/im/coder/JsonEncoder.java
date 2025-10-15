package com.zombie.business.chat.common.im.coder;

import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;

import java.util.List;

public class JsonEncoder extends MessageToMessageEncoder<WebSocketMessage> {
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    @Override
    protected void encode(ChannelHandlerContext ctx, WebSocketMessage message, List<Object> out) throws Exception {
        String json = JSONUtil.toJsonStr(message);
        out.add(new TextWebSocketFrame(json));
    }
}