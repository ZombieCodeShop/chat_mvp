package com.zombie.business.chat.common.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.curator.framework.recipes.cache.ChildData;

public class ZkDataUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T parseData(ChildData data, Class<T> clazz) {
        byte[] payload = data.getData();
        return ObjectUtil.JsonBytes2Object(payload, clazz);
    }

    public static <T> T parseData(String data, Class<T> clazz) {
        return ObjectUtil.JsonBytes2Object(data.getBytes(), clazz);
    }
}
