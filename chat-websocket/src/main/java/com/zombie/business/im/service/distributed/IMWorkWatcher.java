package com.zombie.business.im.service.distributed;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.zombie.business.chat.common.entity.IMNode;
import com.zombie.business.chat.infrastructure.zk.ZkDataUtil;
import com.zombie.business.chat.infrastructure.zk.ZkUtil;
import com.zombie.business.im.config.ImProperties;
import com.zombie.business.im.service.router.ServerRouter;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.curator.framework.recipes.cache.ChildData;
import org.apache.curator.framework.recipes.cache.PathChildrenCacheEvent;
import org.springframework.stereotype.Component;

/**
 * im 服务器注册监听
 *
 * @author XiePeiXun
 * @since 2025/10/14 14:30
 */
@Component
@Slf4j
public class IMWorkWatcher {

    @Resource
    private ZkUtil zkUtil;

    @Resource
    private ImProperties imProperties;

    public synchronized void init()  {
        try {
            zkUtil.watchChildren(imProperties.getZkPath(),(cf,e)->{
                PathChildrenCacheEvent.Type type = e.getType();
                ChildData data = e.getData();
                switch (type) {
                    case CHILD_ADDED:
                        serverUp(ZkDataUtil.parseData(data, IMNode.class));
                        break;
                    case CHILD_REMOVED:
                        serverDown(data.getPath());
                        break;
                    case CHILD_UPDATED:
                        serverUpdate(ZkDataUtil.parseData(data, IMNode.class));
                        break;
                    default:
                        break;
                }
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void serverUpdate(IMNode imNode) {
        log.info("{} 配置更新啦",imNode);

    }

    private void serverDown(String path) {
        log.info("{} 下线了",path);
    }

    private void serverUp(IMNode imNode) {
        log.info("{} 上线了",imNode);
        // 尝试作为客户端，连接服务器
        ServerRouter.doConnect(imNode);
    }
}
