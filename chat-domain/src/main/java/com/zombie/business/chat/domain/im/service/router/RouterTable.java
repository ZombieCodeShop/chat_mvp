package com.zombie.business.chat.domain.im.service.router;

import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 服务器路由表实现
 *
 * @author XiePeiXun
 * @since 2025/10/15 10:12
 */
@Slf4j
public class RouterTable {
    private static final Map<String, Routable> serverIdMap = new ConcurrentHashMap<>(16);

    public static void serverCache(String serverId,Routable server){
        serverIdMap.put(serverId,server);
        log.info("server cache serverId:{}",serverId);
    }

    public static void route(String serverId,Object msg) {
        Routable routable = serverIdMap.get(serverId);
        if (routable == null) {
            log.error("server id not found,{}",serverId);
            return;
        }
        routable.route(msg);
    }
}
