package com.zombie.business.chat.infrastructure.mybatis.po;

import lombok.Data;
import com.baomidou.mybatisplus.annotation.*;
import java.util.Date;

@Data
@TableName("chat_session_member")
public class ChatSessionMember {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 会话ID */
    private Long sessionId;

    /** 用户ID */
    private Long userId;

    /** 成员角色：0=普通，1=管理员，2=群主 */
    private Integer role;

    /** 加入时间 */
    private Date joinedAt;

    /** 最后已读消息ID */
    private Long lastReadMessageId;

    /** 禁言截止时间 */
    private Date muteUntil;
}
