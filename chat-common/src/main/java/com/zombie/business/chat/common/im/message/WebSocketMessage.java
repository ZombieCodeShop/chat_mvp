package com.zombie.business.chat.common.im.message;

import cn.hutool.core.date.DateTime;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

/**
 * 消息体
 *
 * @author XiePeiXun
 * @since 2025/10/14 11:27
 */
@Data
@AllArgsConstructor
public class WebSocketMessage implements Serializable {
    private String type;        // 消息类型：login、chat、heartbeat等
    private String from;        // 发送者
    private String to;          // 接收者
    private Object data;        // 消息数据
    private long timestamp;     // 时间戳
    private String token;       // 认证令牌

    public WebSocketMessage(String type, Object data) {
        this.type = type;
        this.data = data;
        this.timestamp = DateTime.now().getTime();
    }
}
