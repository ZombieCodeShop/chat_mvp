package com.zombie.business.chat.common.cocurrent;

/**
 * 任务接口
 *
 * @author XiePeiXun
 * @since 2025/10/14 14:09
 */
public interface CallbackTask<R> {

    R execute();

    void onBack(R r);

    void onException(Throwable e);

}
