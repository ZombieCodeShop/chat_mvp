package com.zombie.business.chat.infrastructure.mybatis.po;

import lombok.Data;
import com.baomidou.mybatisplus.annotation.*;
import java.util.Date;

@Data
@TableName("chat_message_media")
public class ChatMessageMedia {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 关联消息ID */
    private Long messageId;

    /** 媒体类型 image/file/audio/video */
    private String mediaType;

    /** 媒体文件URL */
    private String mediaUrl;

    /** 文件名 */
    private String mediaName;

    /** 文件大小（字节） */
    private Long size;

    /** 图片宽度 */
    private Integer width;

    /** 图片高度 */
    private Integer height;

    /** 音视频时长（秒） */
    private Integer duration;

    /** 扩展JSON（缩略图、元数据等） */
    private String extra;

    /** 创建时间 */
    private Date createdAt;
}
