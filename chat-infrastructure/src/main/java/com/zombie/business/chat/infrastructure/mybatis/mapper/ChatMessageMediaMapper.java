package com.zombie.business.chat.infrastructure.mybatis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zombie.business.chat.infrastructure.mybatis.po.ChatMessageMedia;
import org.apache.ibatis.annotations.Mapper;

/**
 * 聊天室会话
 *
 * @author XiePeiXun
 * @since 2025/10/13 12:18
 */
@Mapper
public interface ChatMessageMediaMapper extends BaseMapper<ChatMessageMedia> {

}
