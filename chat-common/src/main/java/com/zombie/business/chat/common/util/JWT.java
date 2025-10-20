package com.zombie.business.chat.common.util;

import cn.hutool.jwt.JWTUtil;

import java.util.HashMap;
import java.util.Map;

/**
 * JWT 工具类
 *
 * @author XiePeiXun
 * @since 2025/10/15 21:54
 */
public class JWT {
    // 放在配置里
    private static String secretKey = "my-secret-key";
    // 默认有效期
    private static long expireTime = 60*60*1000;

    public static String token(String userId,String userName) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("userId", userId);
        payload.put("username", userName);
        payload.put("exp", System.currentTimeMillis() + expireTime); // 1小时有效期
        // 生成 JWT Token
        return JWTUtil.createToken(payload, secretKey.getBytes());
    }
    public static boolean check(String token) {
        return JWTUtil.verify(token, secretKey.getBytes());
    }

    public static <T> T parseToken(String token,String key) {
        Object attr = JWTUtil.parseToken(token).getPayload(key);
        return (T)attr;
    }

}
