package com.zombie.business.chat.domain.im.service.router;

import cn.hutool.core.util.StrUtil;
import com.zombie.business.chat.common.im.message.type.IMNode;
import com.zombie.business.chat.common.im.coder.JsonDecoder;
import com.zombie.business.chat.common.im.coder.JsonEncoder;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import com.zombie.business.chat.common.util.SpringContextUtil;
import com.zombie.business.chat.domain.im.handler.client.ServerPeerHandler;
import com.zombie.business.chat.domain.im.handler.client.WebSocketClientHandshakeHandler;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.PooledByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.http.DefaultHttpHeaders;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshakerFactory;
import io.netty.handler.codec.http.websocketx.WebSocketVersion;
import lombok.NoArgsConstructor;

import java.net.URI;

/**
 * 服务器路由
 *
 * @author XiePeiXun
 * @since 2025/10/15 10:19
 */
@NoArgsConstructor
public class ServerRouter implements Routable {
    // 关键字段
    private Channel channel;

    private IMNode imNode;

    private boolean autoReconnect = true;


    public ServerRouter(Channel channel,IMNode imNode) {
        this.channel = channel;
        this.imNode = imNode;
    }

    public static void doConnect(IMNode imNode) {
        ServerRouter serverRouter = new ServerRouter();
        serverRouter.imNode = imNode;
        Bootstrap bootstrap = new Bootstrap();
        NioEventLoopGroup group = new NioEventLoopGroup();
        bootstrap.group(group);
        bootstrap.channel(NioSocketChannel.class);
        bootstrap.option(ChannelOption.SO_KEEPALIVE, true);
        bootstrap.option(ChannelOption.ALLOCATOR, PooledByteBufAllocator.DEFAULT);
        bootstrap.remoteAddress(imNode.getHost(), imNode.getPort());
        URI uri = URI.create(StrUtil.format("ws://{}:{}/chat", imNode.getHost(), imNode.getPort()));
        WebSocketClientHandshakeHandler handler = new WebSocketClientHandshakeHandler(
                WebSocketClientHandshakerFactory.newHandshaker(
                        uri, WebSocketVersion.V13, null, true, new DefaultHttpHeaders()
                ),imNode
        );
        try {

            bootstrap.handler(new ChannelInitializer<SocketChannel>() {
                @Override
                protected void initChannel(SocketChannel ch) throws Exception {
                    ChannelPipeline pipeline = ch.pipeline();
                    pipeline.addLast(new HttpClientCodec());
                    pipeline.addLast(new HttpObjectAggregator(8192));
                    // 编解码层
                    pipeline.addLast(new JsonDecoder());  // WebSocketFrame → Java对象(Map/POJO)
                    pipeline.addLast(new JsonEncoder());  // Java对象 → WebSocketFrame
                    // WebSocket 基础协议
                    pipeline.addLast("handshake",handler);
                    pipeline.addLast("ServerPeerHandler", SpringContextUtil.getBean(ServerPeerHandler.class));
                }
            });
            Channel ch = bootstrap.connect(uri.getHost(), uri.getPort()).sync().channel();
            handler.handshakeFuture().sync();  // 等待握手完成
            // 保持客户端运行
            ch.closeFuture().sync();
        }catch (Exception e){
            e.printStackTrace();
            group.shutdownGracefully();
        }
    }


    @Override
    public void route(Object msg) {
        channel.writeAndFlush(msg);
    }

}
