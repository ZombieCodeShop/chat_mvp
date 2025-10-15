package com.zombie.business.chat.common.im.coder;

import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;

import java.util.List;

public class JsonDecoder extends MessageToMessageDecoder<TextWebSocketFrame> {
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    @Override
    protected void decode(ChannelHandlerContext ctx, TextWebSocketFrame frame, List<Object> out) throws Exception {
        String json = frame.text();
        WebSocketMessage message = JSONUtil.toBean(json, WebSocketMessage.class);
        out.add(message);
    }
}
