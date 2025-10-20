package com.zombie.business.chat.domain.im.service.strategy;

import cn.hutool.core.util.StrUtil;
import com.zombie.business.chat.common.im.message.MessageType;
import com.zombie.business.chat.common.im.message.WebSocketMessage;
import com.zombie.business.chat.common.im.message.type.ChatReq;
import com.zombie.business.chat.common.im.message.type.LoginReq;
import com.zombie.business.chat.common.repo.IRedisService;
import com.zombie.business.chat.domain.im.model.entity.ChatUserDTO;
import com.zombie.business.chat.domain.im.model.entity.UserSessionCache;
import com.zombie.business.chat.domain.im.model.entity.UserSessionInfo;
import com.zombie.business.chat.domain.im.repository.IUserRepository;
import com.zombie.business.chat.domain.im.repository.UserSessionCacheRepository;
import com.zombie.business.chat.domain.im.service.distributed.IMWorkReport;
import com.zombie.business.chat.domain.im.service.router.RouterTable;
import com.zombie.business.chat.domain.im.service.session.ISession;
import com.zombie.business.chat.domain.im.service.session.Session;
import com.zombie.business.chat.domain.im.service.session.SessionManage;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


/**
 * IM服务器通信处理器
 *
 * @author XiePeiXun
 * @since 2025/10/14 21:20
 */
@Service("userChatAction")
@Slf4j
public class UserChatAction implements IMessageTypeStrategy {
    @Resource
    private UserSessionCacheRepository userSessionCacheRepository;

    @Override
    public String type() {
        return MessageType.CHAT.getType();
    }

    @Override
    public void action(ChannelHandlerContext ctx, WebSocketMessage msg, ChannelHandler handler) {
        if (msg.getData()==null) {
            return;
        }
        ChatReq data = getData(msg);
        // 通知接收方
        String dataTo = data.getTo();
        // 获取所有会话
        UserSessionCache userSessionCache = userSessionCacheRepository.getUserSessionCache(dataTo);
        // 离线
        if (userSessionCache == null) {
            ctx.channel().writeAndFlush(new WebSocketMessage(type(), StrUtil.format("用户:{} 不在线",dataTo)));
            return;
        }
        userSessionCache.getSessionInfoList().forEach((key, value) -> {
            ISession session = SessionManage.getSession(key);
            if (session != null) {
                session.fireTo(new WebSocketMessage(MessageType.NOTICE.getType(),data));
                return;
            }
            // 需要转发到其他服务器
            RouterTable.route(value.getImNode().getId(), new WebSocketMessage(MessageType.NOTICE.getType(),data));
        });
    }
}
