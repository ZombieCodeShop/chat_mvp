package com.zombie.business.chat.infrastructure.mybatis.po;

import lombok.Data;
import com.baomidou.mybatisplus.annotation.*;
import java.util.Date;

@Data
@TableName("chat_message")
public class ChatMessage {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 所属会话ID */
    private Long sessionId;

    /** 发送者ID */
    private Long senderId;

    /** 消息类型 text/image/emoji/file/system */
    private String messageType;

    /** 回复的消息ID（可为空） */
    private Long replyToId;

    /** @提及的用户ID列表（JSON 数组） */
    private String mentions;

    /** 消息内容（JSON结构，包含文字、URL等） */
    private String contentJson;

    /** 状态：1=正常，0=撤回，-1=删除 */
    private Integer status;

    /** 创建时间 */
    private Date createdAt;

    /** 更新时间 */
    private Date updatedAt;
}
