package com.zombie.business.chat.domain.im.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * im 配置类
 *
 * @author XiePeiXun
 * @since 2025/10/14 14:56
 */
@Data
@ConfigurationProperties(prefix = "im")
@Configuration
public class ImProperties {

    private String zkPath="/im/nodes";

    private String zkNodePath="/seq-";
}
