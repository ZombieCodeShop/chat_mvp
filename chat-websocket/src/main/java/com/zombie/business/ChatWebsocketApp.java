package com.zombie.business;

import com.zombie.business.im.ChatServer;
import org.apache.rocketmq.spring.autoconfigure.RocketMQAutoConfiguration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import javax.net.ssl.SSLException;

/**
 * 聊天入口
 *
 * @author XiePeiXun
 * @since 2025/10/13 12:05
 */
@SpringBootApplication
public class ChatWebsocketApp {

    public static void main(String[] args) throws Exception {
        ApplicationContext context = SpringApplication.run(ChatWebsocketApp.class, args);
        ChatServer chatServer = context.getBean(ChatServer.class);
        chatServer.run();
    }
}
