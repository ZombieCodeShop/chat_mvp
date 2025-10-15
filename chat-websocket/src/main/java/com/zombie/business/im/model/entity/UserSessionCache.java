package com.zombie.business.im.model.entity;

import lombok.Data;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 用户缓存
 *
 * @author XiePeiXun
 * @since 2025/10/15 09:39
 */
@Data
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
