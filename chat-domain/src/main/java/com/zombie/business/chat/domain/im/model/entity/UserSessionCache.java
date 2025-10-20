package com.zombie.business.chat.domain.im.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.checkerframework.checker.units.qual.A;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 用户缓存
 *
 * @author XiePeiXun
 * @since 2025/10/15 09:39
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserSessionCache {

    private String userId;

    private Map<String,UserSessionInfo> sessionInfoList = new ConcurrentHashMap<>(8);


    public void putSessionInfo(String sessionId,UserSessionInfo sessionInfo){
        sessionInfoList.put(sessionId,sessionInfo);
    }
    public void removeSessionInfo(String sessionId){
        sessionInfoList.remove(sessionId);
    }
}
