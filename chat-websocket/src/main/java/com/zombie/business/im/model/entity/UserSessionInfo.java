package com.zombie.business.im.model.entity;

import com.zombie.business.chat.common.entity.IMNode;
import lombok.Data;

/**
 * 会话详情信息
 *
 * @author XiePeiXun
 * @since 2025/10/15 09:42
 */
@Data
public class UserSessionInfo {

    private String sessionId;
    // 所属服务器节点信息
    private IMNode imNode;
    // 平台 默认web
    private int platform = 3;
}
