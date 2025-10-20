package com.zombie.business.chat.api;

import com.zombie.business.chat.api.entity.IMServerDTO;
import com.zombie.business.chat.api.entity.IMSessionDTO;

import java.util.List;

/**
 * 服务配置接口
 *
 * @author XiePeiXun
 * @since 2025/10/17 13:53
 */
public interface IServerInfo {
    List<IMServerDTO> getServerList();

    List<IMSessionDTO> getUserList();
}
