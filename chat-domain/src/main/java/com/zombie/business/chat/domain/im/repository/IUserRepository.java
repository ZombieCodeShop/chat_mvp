package com.zombie.business.chat.domain.im.repository;

import com.zombie.business.chat.domain.im.model.entity.ChatUserDTO;

import java.util.List;

/**
 * 用户数据接口
 *
 * @author XiePeiXun
 * @since 2025/10/15 22:01
 */
public interface IUserRepository {
    ChatUserDTO login(String username,String password);

    List<ChatUserDTO> getUserList();

}
