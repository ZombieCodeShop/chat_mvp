package com.zombie.business.chat.common.repo;

import org.apache.curator.framework.recipes.cache.PathChildrenCacheListener;
import org.apache.zookeeper.data.Stat;

import java.util.List;

public interface IZkUtil {

    /**
     * 创建持久节点
     */
    String createPersistentNode(String path, String data) throws Exception;

    /**
     * 创建临时节点
     */
    String createEphemeralNode(String path, String data) throws Exception;

    /**
     * 创建临时顺序节点
     */
    String createEphemeralSeqNode(String path, String data) throws Exception;

    /**
     * 检查节点是否存在
     */
    boolean isNodeExist(String path) throws Exception;

    /**
     * 获取节点数据
     */
    String getNodeData(String path) throws Exception;

    /**
     * 设置节点数据
     */
    Stat setNodeData(String path, String data) throws Exception;

    /**
     * 获取子节点
     */
    List<String> getChildren(String path) throws Exception;

    /**
     * 删除节点（包含子节点）
     */
    void deleteNode(String path) throws Exception;

    /**
     * 创建父节点（若存在空节点则重建）
     */
    void createParentNode(String path) throws Exception;

    /**
     * 监听子节点变化
     */
    void watchChildren(String path, PathChildrenCacheListener listener) throws Exception;
}
