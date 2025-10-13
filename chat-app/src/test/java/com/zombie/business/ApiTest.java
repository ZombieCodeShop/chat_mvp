package com.zombie.business;

import com.zombie.business.chat.infrastructure.mybatis.mapper.ChatUserMapper;
import com.zombie.business.chat.infrastructure.mybatis.po.ChatUser;
import com.zombie.business.chat.infrastructure.redis.IRedisService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;

/**
 * 测试类
 *
 * @author XiePeiXun
 * @since 2025/10/13 12:21
 */
@SpringBootTest(classes = ChatApp.class)
@RunWith(SpringJUnit4ClassRunner.class)
@Slf4j
public class ApiTest {
    @Resource
    private ChatUserMapper mapper;
    @Resource
    private IRedisService redisService;


    @Test
    public void testMybatis() {
        List<ChatUser> userList = mapper.selectList(null);
        log.info("{}",userList);
    }

    @Test
    public void testRedis() {
        redisService.setValue("test","test");
    }
}
