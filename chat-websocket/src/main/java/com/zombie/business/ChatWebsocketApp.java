package com.zombie.business;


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
public class ChatWebsocketApp {

    public static void main(String[] args) throws Exception {
        ApplicationContext context = SpringApplication.run(ChatWebsocketApp.class, args);
        ChatServer chatServer = context.getBean(ChatServer.class);
        chatServer.run();
    }
}
