package com.zombie.business.chat.infrastruture.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zombie.business.chat.infrastruture.po.ChatSessionMember;
import org.apache.ibatis.annotations.Mapper;

/**
 * 聊天室会话
 *
 * @author XiePeiXun
 * @since 2025/10/13 12:18
 */
@Mapper
public interface ChatSessionMemberMapper extends BaseMapper<ChatSessionMember> {

}
