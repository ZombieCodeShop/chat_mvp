package com.zombie.business.chat.infrastructure.zk;

import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zombie.business.chat.common.entity.IMNode;
import com.zombie.business.chat.common.util.ObjectUtil;
import org.apache.curator.framework.recipes.cache.ChildData;

public class ZkDataUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T parseData(ChildData data, Class<T> clazz) {
        byte[] payload = data.getData();
        return ObjectUtil.JsonBytes2Object(payload, clazz);
    }
}
