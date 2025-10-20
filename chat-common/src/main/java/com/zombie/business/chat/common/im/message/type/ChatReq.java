package com.zombie.business.chat.common.im.message.type;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户聊天
 *
 * @author XiePeiXun
 * @since 2025/10/14 14:32
 */
@Data
@NoArgsConstructor
public class ChatReq {

    private String from;

    private String to;

    private Object msg;

}
