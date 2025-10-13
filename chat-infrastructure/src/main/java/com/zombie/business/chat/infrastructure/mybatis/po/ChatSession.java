package com.zombie.business.chat.infrastructure.mybatis.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.util.Date;

@Data
@TableName("chat_session")
public class ChatSession {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 会话类型：1=单聊，2=群聊 */
    private Integer sessionType;

    /** 群名称（单聊可为空） */
    private String name;

    /** 群主ID（仅群聊有效） */
    private Long ownerId;

    /** 群头像URL */
    private String avatarUrl;

    /** 创建时间 */
    private Date createdAt;

    /** 更新时间 */
    private Date updatedAt;
}
