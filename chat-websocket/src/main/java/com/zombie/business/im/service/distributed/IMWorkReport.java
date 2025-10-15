package com.zombie.business.im.service.distributed;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.zombie.business.chat.common.entity.IMNode;
import com.zombie.business.chat.infrastructure.zk.ZkUtil;
import com.zombie.business.im.config.ImProperties;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * im 服务器注册/上报
 *
 * @author XiePeiXun
 * @since 2025/10/14 14:30
 */
@Component
@Slf4j
public class IMWorkReport {
    private static IMWorkReport instance;  // 🔥 静态持有实例

    private IMNode imNode;

    @Resource
    private ZkUtil zkUtil;

    @Resource
    private ImProperties imProperties;

    @PostConstruct
    public void init(){
        instance = this;
    }

    public static IMWorkReport getInst(){
        return instance;
    }

    public synchronized void init(String host,int port)  {
        // 初始化imNode
        imNode = new IMNode();
        imNode.setHost(host);
        imNode.setPort(port);
        // 注册服务节点信息
        try {
            zkUtil.createParentNode(imProperties.getZkPath());
            String id = zkUtil.createEphemeralSeqNode(StrUtil.concat(false, imProperties.getZkPath(), imProperties.getZkNodePath()), JSONUtil.toJsonStr(imNode));
            imNode.setId(id);
            zkUtil.setNodeData(id, JSONUtil.toJsonStr(imNode));
            log.info("成功注册服务节点信息:{}",imNode);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public IMNode getIMNode() {
        return this.imNode;
    }

}
