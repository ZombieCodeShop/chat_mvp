package com.zombie.business.chat.domain.im.service.strategy;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.zombie.business.chat.common.im.message.MessageType;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import com.zombie.business.chat.common.im.message.type.LoginReq;
import com.zombie.business.chat.common.repo.IRedisService;
import com.zombie.business.chat.common.util.JWT;
import com.zombie.business.chat.domain.im.model.entity.ChatUserDTO;
import com.zombie.business.chat.domain.im.model.entity.UserSessionInfo;
import com.zombie.business.chat.domain.im.repository.IUserRepository;
import com.zombie.business.chat.domain.im.repository.UserSessionCacheRepository;
import com.zombie.business.chat.domain.im.service.distributed.IMWorkReport;
import com.zombie.business.chat.domain.im.service.session.Session;
import com.zombie.business.chat.domain.im.service.session.SessionManage;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


/**
 * IM服务器通信处理器
 *
 * @author XiePeiXun
 * @since 2025/10/14 21:20
 */
@Service("userLoginAction")
@Slf4j
public class UserLoginAction implements IMessageTypeStrategy {

    @Resource
    private IUserRepository userRepository;
    @Resource
    private IRedisService redisService;
    @Resource
    private UserSessionCacheRepository userSessionCacheRepository;

    @Override
    public String type() {
        return MessageType.LOGIN.getType();
    }

    @Override
    public void action(ChannelHandlerContext ctx, WebSocketMessage msg, ChannelHandler handler) {
        if (msg.getData()==null) {
            return;
        }
        LoginReq data = getData(msg);
        ChatUserDTO user = userRepository.login(data.getUsername(), data.getPassword());
        // 如果为空
        if (user==null) {
            throw new RuntimeException("用户异常登录");
        }
        // 创建会话
        Session session = new Session(ctx.channel());
        // 会话管理
        SessionManage.addSession(session);
        // 用户多会话管理(可用于多平台登录，下线等扩展)
        userSessionCacheRepository.addUserSession(user.getUserId(),
                UserSessionInfo.builder()
                        .sessionId(session.sessionId())
                        .imNode(IMWorkReport.getInst().getIMNode())
                        .platform(data.getPlatform())
                        .build()
                );
        ctx.pipeline().remove(handler);
        ctx.channel().writeAndFlush(new WebSocketMessage(type(), StrUtil.format("{}", JSONUtil.toJsonStr(user))));
    }
}
