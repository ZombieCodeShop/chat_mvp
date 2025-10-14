package com.zombie.business.chat.common.cocurrent;

import com.zombie.business.chat.common.util.ThreadUtil;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 普通任务调度器
 *
 * @author XiePeiXun
 * @since 2025/10/14 14:12
 */
public class CallbackTaskScheduler {
    private static final ThreadPoolExecutor mixedTargetThreadPool = ThreadUtil.getMixedTargetThreadPool();

    public static <R> void add(CallbackTask<R> task) {
        CompletableFuture.supplyAsync(task::execute, mixedTargetThreadPool)
                .thenAccept(task::onBack)
                .exceptionally(t -> {
                    task.onException(t);
                    return null;
                });
    }
}
