package com.zombie.business;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.http.*;
import io.netty.handler.codec.http.websocketx.*;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;

import java.net.URI;

public class NettyWebSocketClient {

    public static void main(String[] args) throws Exception {
        URI uri = new URI("ws://localhost:8080/ws");
        String host = uri.getHost();
        int port = uri.getPort();

        EventLoopGroup group = new NioEventLoopGroup();
        try {
            WebSocketClientHandshaker handshaker = WebSocketClientHandshakerFactory.newHandshaker(
                    uri, WebSocketVersion.V13, null, true, new DefaultHttpHeaders());

            Bootstrap b = new Bootstrap();
            b.group(group)
             .channel(NioSocketChannel.class)
             .handler(new ChannelInitializer<Channel>() {
                 @Override
                 protected void initChannel(Channel ch) {
                     ChannelPipeline p = ch.pipeline();
                     p.addLast(new LoggingHandler(LogLevel.INFO));
                     p.addLast(new HttpClientCodec());
                     p.addLast(new HttpObjectAggregator(8192));
                     p.addLast(new SimpleChannelInboundHandler<Object>() {
                         private ChannelPromise handshakeFuture;

                         @Override
                         public void handlerAdded(ChannelHandlerContext ctx) {
                             handshakeFuture = ctx.newPromise();
                         }

                         @Override
                         public void channelActive(ChannelHandlerContext ctx) {
                             handshaker.handshake(ctx.channel());
                         }

                         @Override
                         protected void channelRead0(ChannelHandlerContext ctx, Object msg) throws Exception {
                             Channel ch = ctx.channel();
                             if (!handshaker.isHandshakeComplete()) {
                                 handshaker.finishHandshake(ch, (FullHttpResponse) msg);
                                 System.out.println("WebSocket Client connected!");
                                 handshakeFuture.setSuccess();

                                 // 发送测试消息
                                 ch.writeAndFlush(new TextWebSocketFrame("Hello Netty Server!"));
                                 return;
                             }

                             if (msg instanceof TextWebSocketFrame) {
                                 TextWebSocketFrame frame = (TextWebSocketFrame) msg;
                                 System.out.println("Received: " + frame.text());
                                 ch.writeAndFlush(new TextWebSocketFrame("Echo: " + frame.text()));
                             } else if (msg instanceof CloseWebSocketFrame) {
                                 ch.close();
                             }
                         }
                     });
                 }
             });

            Channel ch = b.connect(host, port).sync().channel();
            ch.closeFuture().sync();
        } finally {
            group.shutdownGracefully();
        }
    }
}
