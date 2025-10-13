package com.zombie.business.chat.infrastructure.mybatis.po;

import lombok.Data;
import com.baomidou.mybatisplus.annotation.*;
import java.util.Date;

@Data
@TableName("chat_message_extra")
public class ChatMessageExtra {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 消息ID */
    private Long messageId;

    /** 已读数量 */
    private Integer readCount;

    /** 已读用户ID列表（JSON 数组） */
    private String readUsers;

    /** 撤回人ID */
    private Long recallBy;

    /** 撤回时间 */
    private Date recallAt;
}
