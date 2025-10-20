package com.zombie.business.chat.domain.im.model.valobj;

/**
 * 平台枚举
 *
 * @author XiePeiXun
 * @since 2025/10/15
 */
public enum PlatformEnum {

    ANDROID(1, "Android 客户端"),
    IOS(2, "iOS 客户端"),
    WEB(3, "Web 浏览器"),
    WINDOWS(4, "Windows 客户端"),
    MAC(5, "Mac 客户端"),
    LINUX(6, "Linux 客户端"),
    SERVER(7, "服务器节点");

    private final int type;
    private final String desc;

    PlatformEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public int getType() {
        return type;
    }

    public String getDesc() {
        return desc;
    }

    /**
     * 根据类型值获取对应的枚举
     */
    public static PlatformEnum fromType(int type) {
        for (PlatformEnum platform : values()) {
            if (platform.type == type) {
                return platform;
            }
        }
        return null;
    }

    /**
     * 根据描述模糊查找
     */
    public static PlatformEnum fromDesc(String desc) {
        for (PlatformEnum platform : values()) {
            if (platform.desc.equalsIgnoreCase(desc)) {
                return platform;
            }
        }
        return null;
    }
}

