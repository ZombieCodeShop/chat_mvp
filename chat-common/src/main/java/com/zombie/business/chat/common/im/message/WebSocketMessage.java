package com.zombie.business.chat.common.im.message;

import lombok.Data;

/**
 * 消息体
 *
 * @author XiePeiXun
 * @since 2025/10/14 11:27
 */
@Data
public class WebSocketMessage {
    private String type;        // 消息类型：login、chat、heartbeat等
    private String from;        // 发送者
    private String to;          // 接收者
    private Object data;        // 消息数据
    private Long timestamp;     // 时间戳
    private String token;       // 认证令牌
}
