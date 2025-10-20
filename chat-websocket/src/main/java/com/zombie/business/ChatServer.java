package com.zombie.business;

import com.zombie.business.chat.common.cocurrent.CommonTaskScheduler;
import com.zombie.business.chat.common.util.IOUtil;
import com.zombie.business.chat.domain.im.handler.ServerExceptionHandler;
import com.zombie.business.chat.domain.im.handler.ServerHandshakeHandler;
import com.zombie.business.chat.domain.im.handler.UserChatHandler;
import com.zombie.business.chat.domain.im.handler.UserLoginHandler;
import com.zombie.business.chat.domain.im.handler.client.ServerPeerHandler;
import com.zombie.business.chat.domain.im.service.distributed.IMWorkReport;
import com.zombie.business.chat.common.im.coder.JsonDecoder;
import com.zombie.business.chat.common.im.coder.JsonEncoder;
import com.zombie.business.chat.domain.im.service.distributed.IMWorkWatcher;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.buffer.PooledByteBufAllocator;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpServerCodec;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import io.netty.channel.socket.SocketChannel;

import java.io.IOException;
import java.net.InetSocketAddress;

@Data
@Slf4j
@Service("ChatServer")
public class ChatServer {
    // 服务器端口
    @Value("${server.port}")
    private int port;
    // 通过nio方式来接收连接和处理连接
    private EventLoopGroup bg;
    private EventLoopGroup wg;

    @Autowired
    private IMWorkReport imWork;
    @Autowired
    private IMWorkWatcher imWorkWatcher;
    @Autowired
    private ServerHandshakeHandler serverHandshakeHandler;
    @Autowired
    private ServerPeerHandler serverPeerHandler;
    @Autowired
    private ServerExceptionHandler serverExceptionHandler;
    @Autowired
    private UserLoginHandler userLoginHandler;
    @Autowired
    private UserChatHandler userChatHandler;


    // 启动引导器
    private ServerBootstrap b =
            new ServerBootstrap();


    public void run() throws IOException {
        //连接监听线程组
        bg = new NioEventLoopGroup(1);
        //传输处理线程组
        wg = new NioEventLoopGroup();
        //1 设置reactor 线程
        b.group(bg, wg);
        //2 设置nio类型的channel
        b.channel(NioServerSocketChannel.class);
        //3 设置监听端口
        String ip = IOUtil.getHostAddress();
        b.localAddress(new InetSocketAddress(ip, port));
        //4 设置通道选项
        b.option(ChannelOption.SO_KEEPALIVE, true);
        b.option(ChannelOption.ALLOCATOR, PooledByteBufAllocator.DEFAULT);


        //5 装配流水线
        b.childHandler(new ChannelInitializer<SocketChannel>() {
            //有连接到达时会创建一个channel
            protected void initChannel(SocketChannel ch) throws Exception {
                ChannelPipeline pipeline = ch.pipeline();

                //请求解码器和响应编码器,，等价于下面两行
                pipeline.addLast("HttpServerCodec",new HttpServerCodec());
                // HttpObjectAggregator 将HTTP消息的多个部分合成一条完整的HTTP消息
                // HttpObjectAggregator 用于解析Http完整请求
                // 把多个消息转换为一个单一的完全FullHttpRequest或是FullHttpResponse，
                // 原因是HTTP解码器会在解析每个HTTP消息中生成多个消息对象如 HttpRequest/HttpResponse,HttpContent,LastHttpContent
                pipeline.addLast("HttpObjectAggregator",new HttpObjectAggregator(65535));
                // WebSocketServerProtocolHandler是配置websocket的监听地址/协议包长度限制
                pipeline.addLast(new WebSocketServerProtocolHandler("/chat", null, true, 10 * 1024));
                // 编解码层
                pipeline.addLast(new JsonDecoder());  // WebSocketFrame → Java对象(Map/POJO)
                pipeline.addLast(new JsonEncoder());  // Java对象 → WebSocketFrame

                // 业务层
                pipeline.addLast(serverHandshakeHandler);
                pipeline.addLast(serverPeerHandler);
                pipeline.addLast("UserLoginHandler",userLoginHandler);
                pipeline.addLast("userChatHandler",userChatHandler);
                pipeline.addLast("err", serverExceptionHandler);

            }
        });
        // 6 开始绑定server
        // 通过调用sync同步方法阻塞直到绑定成功

        ChannelFuture channelFuture = null;
        boolean isStart = false;
        while (!isStart) {
            try {

                channelFuture = b.bind().sync();
                log.info("疯狂创客圈 CrazyIM 启动, 端口为： " +
                        channelFuture.channel().localAddress());
                isStart = true;
            } catch (Exception e) {
                log.error("发生启动异常", e);
                port++;
                log.info("尝试一个新的端口：" + port);
                b.localAddress(new InetSocketAddress(port));
            }
        }
        // 挂载节点信息
        CommonTaskScheduler.add(()->{
            imWork.init(ip,port);
            imWorkWatcher.init();
        });
        //JVM关闭时的钩子函数
        Runtime.getRuntime().addShutdownHook(
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        // 8 优雅关闭EventLoopGroup，
                        // 释放掉所有资源包括创建的线程
                        wg.shutdownGracefully();
                        bg.shutdownGracefully();
                    }
                }));
        try {
            // 7 监听通道关闭事件
            // 应用程序会一直等待，直到channel关闭
            ChannelFuture closeFuture =
                    channelFuture.channel().closeFuture();
            closeFuture.sync();
        } catch (
                Exception e) {
            log.error("发生其他异常", e);
        } finally {
            // 8 优雅关闭EventLoopGroup，
            // 释放掉所有资源包括创建的线程
            wg.shutdownGracefully();
            bg.shutdownGracefully();
        }

    }

}
