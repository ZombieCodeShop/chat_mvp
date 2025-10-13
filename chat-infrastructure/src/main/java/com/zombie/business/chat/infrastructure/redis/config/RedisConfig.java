package com.zombie.business.chat.infrastructure.redis.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.codec.JsonJacksonCodec;
import org.redisson.config.Config;
import org.springframework.boot.autoconfigure.data.redis.RedisProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class RedisConfig {

    @Bean
    public RedissonClient redissonClient(RedisProperties redisProperties) {
        Config config = new Config();
        // 设置单节点模式
        config.useSingleServer()
                .setAddress("redis://"+redisProperties.getHost()+":"+redisProperties.getPort()) // 换成你自己的 Redis 地址
                .setPassword(redisProperties.getPassword());        // 如果有密码的话

        // 设置全局序列化为 StringCodec
        config.setCodec(new JsonJacksonCodec());

        return Redisson.create(config);
    }

}
