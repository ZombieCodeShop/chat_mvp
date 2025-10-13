-- ==========================================================
-- 聊天系统基础表结构（单聊 / 群聊 / 消息 / 回复 / @ 等）
-- 版本：v1.0
-- 说明：支持文字、图片、表情包、文件消息类型，方便扩展
-- ==========================================================

-- 会话表：记录单聊 / 群聊信息
CREATE TABLE IF NOT EXISTS chat_session (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '会话ID',
    session_type TINYINT NOT NULL COMMENT '会话类型：1=单聊，2=群聊',
    NAME VARCHAR(255) DEFAULT NULL COMMENT '群聊名称（单聊可为空）',
    owner_id BIGINT DEFAULT NULL COMMENT '群主ID（仅群聊有效）',
    avatar_url VARCHAR(512) DEFAULT NULL COMMENT '群头像URL',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_type (session_type),
    INDEX idx_owner (owner_id)
) ENGINE=INNODB DEFAULT CHARSET=utf8mb4 COMMENT='聊天会话表';


-- 会话成员表：管理用户与会话的关系
CREATE TABLE IF NOT EXISTS chat_session_member (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    session_id BIGINT NOT NULL COMMENT '会话ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role TINYINT DEFAULT 0 COMMENT '成员角色：0=普通成员，1=管理员，2=群主',
    joined_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
    last_read_message_id BIGINT DEFAULT NULL COMMENT '最后已读消息ID',
    mute_until DATETIME DEFAULT NULL COMMENT '禁言截止时间',
    INDEX idx_session_user (session_id, user_id),
    INDEX idx_user (user_id),
    FOREIGN KEY (session_id) REFERENCES chat_session(id) ON DELETE CASCADE
) ENGINE=INNODB DEFAULT CHARSET=utf8mb4 COMMENT='会话成员表';


-- 消息主表：存储所有消息元信息
CREATE TABLE IF NOT EXISTS chat_message (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '消息ID',
    session_id BIGINT NOT NULL COMMENT '所属会话ID',
    sender_id BIGINT NOT NULL COMMENT '发送者用户ID',
    message_type VARCHAR(50) NOT NULL COMMENT '消息类型：text/image/emoji/file/system 等',
    reply_to_id BIGINT DEFAULT NULL COMMENT '回复的消息ID（可为空）',
    mentions JSON DEFAULT NULL COMMENT '@提及的用户ID列表（JSON数组）',
    content_json JSON NOT NULL COMMENT '消息内容（JSON结构，支持多类型扩展）',
    STATUS TINYINT DEFAULT 1 COMMENT '状态：1=正常，0=撤回，-1=删除',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '发送时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_session_time (session_id, created_at),
    INDEX idx_sender (sender_id),
    INDEX idx_reply (reply_to_id),
    FOREIGN KEY (session_id) REFERENCES chat_session(id) ON DELETE CASCADE
) ENGINE=INNODB DEFAULT CHARSET=utf8mb4 COMMENT='聊天消息表';


-- 消息扩展表：存储阅读、撤回等附加状态
CREATE TABLE IF NOT EXISTS chat_message_extra (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    message_id BIGINT NOT NULL COMMENT '消息ID',
    read_count INT DEFAULT 0 COMMENT '已读数量',
    read_users JSON DEFAULT NULL COMMENT '已读用户ID列表（JSON数组）',
    recall_by BIGINT DEFAULT NULL COMMENT '撤回人ID',
    recall_at DATETIME DEFAULT NULL COMMENT '撤回时间',
    INDEX idx_message (message_id),
    FOREIGN KEY (message_id) REFERENCES chat_message(id) ON DELETE CASCADE
) ENGINE=INNODB DEFAULT CHARSET=utf8mb4 COMMENT='消息扩展信息表';


-- 文件消息表（可选，存储文件/图片等附件信息）
CREATE TABLE IF NOT EXISTS chat_message_media (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    message_id BIGINT NOT NULL COMMENT '关联消息ID',
    media_type VARCHAR(20) NOT NULL COMMENT '媒体类型：image/file/audio/video 等',
    media_url VARCHAR(1024) NOT NULL COMMENT '媒体文件URL',
    media_name VARCHAR(255) DEFAULT NULL COMMENT '文件名',
    size BIGINT DEFAULT NULL COMMENT '文件大小，单位字节',
    width INT DEFAULT NULL COMMENT '图片宽度（可空）',
    height INT DEFAULT NULL COMMENT '图片高度（可空）',
    duration INT DEFAULT NULL COMMENT '音视频时长（秒）',
    extra JSON DEFAULT NULL COMMENT '扩展字段，如缩略图等',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_media_msg (message_id),
    FOREIGN KEY (message_id) REFERENCES chat_message(id) ON DELETE CASCADE
) ENGINE=INNODB DEFAULT CHARSET=utf8mb4 COMMENT='消息媒体表（图片、文件、音视频）';


-- 用户表（仅示例，方便测试）
CREATE TABLE IF NOT EXISTS chat_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(100) NOT NULL UNIQUE COMMENT '用户名',
    nickname VARCHAR(100) DEFAULT NULL COMMENT '昵称',
    avatar_url VARCHAR(512) DEFAULT NULL COMMENT '头像URL',
    STATUS TINYINT DEFAULT 1 COMMENT '状态：1=正常，0=禁用',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=INNODB DEFAULT CHARSET=utf8mb4 COMMENT='用户表（示例）';
