package com.zombie.business.chat.infrastructure.repository;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zombie.business.chat.common.repo.IRedisService;
import com.zombie.business.chat.domain.im.model.entity.ChatUserDTO;
import com.zombie.business.chat.domain.im.model.entity.UserSessionCache;
import com.zombie.business.chat.domain.im.model.entity.UserSessionInfo;
import com.zombie.business.chat.domain.im.repository.IUserRepository;
import com.zombie.business.chat.domain.im.repository.UserSessionCacheRepository;
import com.zombie.business.chat.infrastructure.mybatis.mapper.ChatUserMapper;
import com.zombie.business.chat.infrastructure.mybatis.po.ChatUser;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RMap;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 用户数据服务
 *
 * @author XiePeiXun
 * @since 2025/10/15 22:34
 */
@Repository
@Slf4j
public class UserRepository implements IUserRepository, UserSessionCacheRepository {
    @Resource
    private ChatUserMapper chatUserMapper;
    @Resource
    private IRedisService redisService;
    @Override
    public ChatUserDTO login(String username, String password) {
        ChatUser chatUser = chatUserMapper.selectOne(new LambdaQueryWrapper<ChatUser>()
                .eq(ChatUser::getUsername, username)
                .eq(ChatUser::getPassword, password)
                .eq(ChatUser::getStatus, 1)
                .last("limit 1")
        );
        return BeanUtil.copyProperties(chatUser, ChatUserDTO.class);
    }

    @Override
    public List<ChatUserDTO> getUserList() {
        List<ChatUser> chatUser = chatUserMapper.selectList(new LambdaQueryWrapper<ChatUser>()
                .eq(ChatUser::getStatus, 1)
        );
        return BeanUtil.copyToList(chatUser, ChatUserDTO.class);
    }

    @Override
    public UserSessionCache getUserSessionCache(String userId) {
        RMap<String, UserSessionInfo> map = redisService.getMap("session:" + userId);
        return new UserSessionCache(userId,map);
    }

    @Override
    public void removeUserSession(String userId, String sessionId) {
        log.info("待实现");
    }

    @Override
    public void removeUserSession(String userId) {
        log.info("待实现");
    }

    @Override
    public void addUserSession(String userId, UserSessionInfo session) {
        RMap<String, UserSessionInfo> map = redisService.getMap("session:" + userId);
        map.put(session.getSessionId(), session);
    }
}
