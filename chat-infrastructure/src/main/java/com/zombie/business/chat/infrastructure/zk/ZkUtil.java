package com.zombie.business.chat.infrastructure.zk;

import cn.hutool.core.collection.CollUtil;
import com.zombie.business.chat.common.repo.IZkUtil;
import jakarta.annotation.Resource;
import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.recipes.cache.PathChildrenCache;
import org.apache.curator.framework.recipes.cache.PathChildrenCacheListener;
import org.apache.zookeeper.CreateMode;
import org.apache.zookeeper.data.Stat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("zkUtil")
public class ZkUtil implements IZkUtil {

    @Resource
    private CuratorFramework curatorFramework;

    /**
     * 创建持久节点
     */
    public String createPersistentNode(String path, String data) throws Exception {
        return curatorFramework.create().creatingParentsIfNeeded()
                .forPath(path, data.getBytes());
    }

    /**
     * 创建临时节点（会话断开自动删除）
     */
    public String createEphemeralNode(String path, String data) throws Exception {
        return curatorFramework.create().creatingParentsIfNeeded()
                .withMode(CreateMode.EPHEMERAL)
                .forPath(path, data.getBytes());
    }

    /**
     * 创建临时顺序节点（会话断开自动删除）
     */
    public String createEphemeralSeqNode(String path, String data) throws Exception {
        return curatorFramework.create().creatingParentsIfNeeded()
                .withMode(CreateMode.EPHEMERAL_SEQUENTIAL)
                .forPath(path, data.getBytes());
    }

    /**
     * 检查节点是否存在
     */
    public boolean isNodeExist(String path) throws Exception {
        Stat stat = curatorFramework.checkExists().forPath(path);
        return stat != null;
    }

    /**
     * 获取节点数据
     */
    public String getNodeData(String path) throws Exception {
        byte[] data = curatorFramework.getData().forPath(path);
        return new String(data);
    }

    /**
     * 设置节点数据
     */
    public Stat setNodeData(String path, String data) throws Exception {
        return curatorFramework.setData().forPath(path, data.getBytes());
    }

    /**
     * 获取子节点列表
     */
    public List<String> getChildren(String path) throws Exception {
        return curatorFramework.getChildren().forPath(path);
    }

    /**
     * 删除节点
     */
    public void deleteNode(String path) throws Exception {
        curatorFramework.delete().deletingChildrenIfNeeded().forPath(path);
    }

    public void createParentNode(String path) throws Exception {
        if (!isNodeExist(path)) {
            curatorFramework.create()
                    .creatingParentsIfNeeded()
                    .withMode(CreateMode.PERSISTENT)
                    .forPath(path);
        }else {
            // 是否存在子节点
            List<String> children = getChildren(path);
            if (CollUtil.isEmpty(children)) {
                // 删除节点
                deleteNode(path);
                createParentNode(path);
            }
        }
    }

    public void watchChildren(String path,PathChildrenCacheListener listener) throws Exception {
        PathChildrenCache childrenCache = new PathChildrenCache(curatorFramework, path, true);
        childrenCache.getListenable().addListener(listener);
        childrenCache.start(PathChildrenCache.StartMode.BUILD_INITIAL_CACHE);
    }
}