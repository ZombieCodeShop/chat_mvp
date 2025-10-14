package com.zombie.business.chat.common.entity;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 服务节点信息
 *
 * @author XiePeiXun
 * @since 2025/10/14 14:32
 */
@Data
@NoArgsConstructor
public class IMNode {
    private String id;

    private String host;

    private int port;

    private long userSize = 0L;
}
