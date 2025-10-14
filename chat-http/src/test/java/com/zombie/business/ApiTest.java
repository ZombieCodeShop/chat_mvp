package com.zombie.business;

import com.zombie.business.chat.infrastructure.mybatis.mapper.ChatUserMapper;
import com.zombie.business.chat.infrastructure.mybatis.po.ChatUser;
import com.zombie.business.chat.infrastructure.redis.IRedisService;
import com.zombie.business.chat.infrastructure.zk.ZkUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;
import java.util.concurrent.CountDownLatch;

/**
 * 测试类
 *
 * @author XiePeiXun
 * @since 2025/10/13 12:21
 */
@SpringBootTest(classes = ChatHttpApp.class)
@RunWith(SpringJUnit4ClassRunner.class)
@Slf4j
public class ApiTest {
    @Resource
    private ChatUserMapper mapper;
    @Resource
    private IRedisService redisService;
    @Resource
    private ZkUtil zkUtil;


    @Test
    public void testMybatis() {
        List<ChatUser> userList = mapper.selectList(null);
        log.info("{}",userList);
    }

    @Test
    public void testRedis() {
        redisService.setValue("test","test");
    }

    @Test
    public void testZK() throws Exception {
        String path = zkUtil.createEphemeralSeqNode("/test", "test");
        log.info("{}",path);
        new CountDownLatch(1).await();
    }
}
