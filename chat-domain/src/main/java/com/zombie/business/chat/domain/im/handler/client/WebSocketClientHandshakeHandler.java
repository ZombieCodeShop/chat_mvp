package com.zombie.business.chat.domain.im.handler.client;

import com.zombie.business.chat.common.im.message.type.IMNode;
import com.zombie.business.chat.common.im.message.MessageType;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import com.zombie.business.chat.common.util.SpringContextUtil;
import com.zombie.business.chat.domain.im.service.distributed.IMWorkReport;
import com.zombie.business.chat.domain.im.service.router.RouterTable;
import com.zombie.business.chat.domain.im.service.router.ServerRouter;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker;
import jakarta.annotation.Resource;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 服务器通信handler
 *
 * @author XiePeiXun
 * @since 2025/10/15 13:59
 */
@Slf4j
@ChannelHandler.Sharable
public class WebSocketClientHandshakeHandler extends SimpleChannelInboundHandler<Object> {
    private WebSocketClientHandshaker handshaker;
    private ChannelPromise handshakeFuture;
    private IMNode imNode;


    public WebSocketClientHandshakeHandler(WebSocketClientHandshaker handshaker, IMNode imNode) {
        this.handshaker = handshaker;
        this.imNode = imNode;
    }

    public ChannelFuture handshakeFuture() {
        return handshakeFuture;
    }

    @Override
    public void handlerAdded(ChannelHandlerContext ctx) {
        handshakeFuture = ctx.newPromise();
    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) {
        handshaker.handshake(ctx.channel());
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) {
        Channel ch = ctx.channel();
        if (!handshaker.isHandshakeComplete()) {
            handshaker.finishHandshake(ch, (FullHttpResponse) msg);
            log.info("WebSocket handshake completed!");
            handshakeFuture.setSuccess();

            // 发送连接成功
            ch.writeAndFlush(new WebSocketMessage(MessageType.PEER.getType(), IMWorkReport.getInst().getIMNode()));
            RouterTable.serverCache(imNode.getId(),new ServerRouter(ch,imNode));
            ctx.pipeline().remove(this);
            return;
        }

    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        cause.printStackTrace();
        if (!handshakeFuture.isDone()) handshakeFuture.setFailure(cause);
        ctx.close();
    }
}

