package com.zombie.business;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.http.*;
import io.netty.handler.codec.http.websocketx.*;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;

public class NettyWebSocketServer {

    private final int port;

    public NettyWebSocketServer(int port) {
        this.port = port;
    }

    public void start() throws InterruptedException {
        EventLoopGroup bossGroup = new NioEventLoopGroup();
        EventLoopGroup workerGroup = new NioEventLoopGroup();

        try {
            ServerBootstrap b = new ServerBootstrap();
            b.group(bossGroup, workerGroup)
             .channel(NioServerSocketChannel.class)
             .handler(new LoggingHandler(LogLevel.INFO))
             .childHandler(new ChannelInitializer<SocketChannel>() {
                 @Override
                 protected void initChannel(SocketChannel ch) {
                     ChannelPipeline p = ch.pipeline();
                     p.addLast(new HttpServerCodec());
                     p.addLast(new HttpObjectAggregator(65536));
                     p.addLast(new WebSocketServerProtocolHandler("/ws"));
                     p.addLast(new SimpleChannelInboundHandler<WebSocketFrame>() {
                         @Override
                         protected void channelRead0(ChannelHandlerContext ctx, WebSocketFrame frame) {
                             if (frame instanceof TextWebSocketFrame) {
                                 String msg = ((TextWebSocketFrame) frame).text();
                                 System.out.println("Received: " + msg);
                                 ctx.channel().writeAndFlush(new TextWebSocketFrame(msg)); // 回显
                             } else if (frame instanceof CloseWebSocketFrame) {
                                 ctx.close();
                             }
                         }
                     });
                 }
             });

            Channel ch = b.bind(port).sync().channel();
            System.out.println("WebSocket Server started at ws://localhost:" + port + "/ws");
            ch.closeFuture().sync();
        } finally {
            bossGroup.shutdownGracefully();
            workerGroup.shutdownGracefully();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        new NettyWebSocketServer(8080).start();
    }
}
