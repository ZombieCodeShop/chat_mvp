package com.zombie.business.im.service.router;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 服务器路由表实现
 *
 * @author XiePeiXun
 * @since 2025/10/15 10:12
 */
public class RouterTable {
    private static final Map<String, Routable> serverIdMap = new ConcurrentHashMap<>(16);

    public static void serverCache(String serverId,Routable server){
        serverIdMap.put(serverId,server);
    }
}
