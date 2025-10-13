package com.zombie.business;

import com.zombie.business.chat.infrastructure.redis.IRedisService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

/**
 * 聊天入口
 *
 * @author XiePeiXun
 * @since 2025/10/13 12:05
 */
@SpringBootApplication
public class ChatApp {

    public static void main(String[] args){
        SpringApplication.run(ChatApp.class);
    }
}
