package com.zombie.business.chat.common.cocurrent;

import com.zombie.business.chat.common.util.ThreadUtil;

import java.util.concurrent.ThreadPoolExecutor;

/**
 * 普通任务调度器
 *
 * @author XiePeiXun
 * @since 2025/10/14 14:12
 */
public class CommonTaskScheduler {
    private static final ThreadPoolExecutor mixedTargetThreadPool = ThreadUtil.getMixedTargetThreadPool();

    public static void add(Runnable task) {
        mixedTargetThreadPool.submit(task);
    }
}
