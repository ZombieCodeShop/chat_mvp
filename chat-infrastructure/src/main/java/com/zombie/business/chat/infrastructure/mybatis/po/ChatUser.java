package com.zombie.business.chat.infrastructure.mybatis.po;

import lombok.Data;
import com.baomidou.mybatisplus.annotation.*;
import java.util.Date;

@Data
@TableName("chat_user")
public class ChatUser {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户名 */
    private String username;

    /** 昵称 */
    private String nickname;

    /** 头像URL */
    private String avatarUrl;

    /** 状态：1=正常，0=禁用 */
    private Integer status;

    private Date createdAt;

    private Date updatedAt;
}
