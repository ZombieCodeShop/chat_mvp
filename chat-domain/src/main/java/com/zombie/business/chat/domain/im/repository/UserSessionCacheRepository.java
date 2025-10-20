package com.zombie.business.chat.domain.im.repository;

import com.zombie.business.chat.domain.im.model.entity.UserSessionCache;
import com.zombie.business.chat.domain.im.model.entity.UserSessionInfo;

/**
 * 用户会话缓存数据服务接口
 *
 * @author XiePeiXun
 * @since 2025/10/15 09:51
 */
public interface UserSessionCacheRepository {
    UserSessionCache getUserSessionCache(String userId);

    void removeUserSession(String userId,String sessionId);

    void removeUserSession(String userId);

    void addUserSession(String userId, UserSessionInfo session);
}
