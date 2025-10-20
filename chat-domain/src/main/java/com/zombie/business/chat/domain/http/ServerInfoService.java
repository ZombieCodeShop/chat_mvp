package com.zombie.business.chat.domain.http;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.zombie.business.chat.api.IServerInfo;
import com.zombie.business.chat.api.entity.IMServerDTO;
import com.zombie.business.chat.api.entity.IMSessionDTO;
import com.zombie.business.chat.common.im.message.type.IMNode;
import com.zombie.business.chat.common.repo.IZkUtil;
import com.zombie.business.chat.common.util.ZkDataUtil;
import com.zombie.business.chat.domain.im.config.ImProperties;
import com.zombie.business.chat.domain.im.repository.IUserRepository;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 服务器调度
 *
 * @author XiePeiXun
 * @since 2025/10/17 13:56
 */
@Service
@Slf4j
public class ServerInfoService implements IServerInfo {

    @Resource
    private IZkUtil zkUtil;
    @Resource
    private ImProperties imProperties;
    @Resource
    private IUserRepository userRepository;
    @Override
    public List<IMServerDTO> getServerList() {
        try {
            List<String> children = zkUtil.getChildren(imProperties.getZkPath());
            if (CollUtil.isEmpty(children)) {
                return List.of();
            }
            List<IMServerDTO> list = new ArrayList<>();
            for (String path : children) {
                String nodeData = zkUtil.getNodeData(imProperties.getZkPath()+"/"+path);
                IMNode imNode = ZkDataUtil.parseData(nodeData, IMNode.class);
                IMServerDTO imServerDTO = new IMServerDTO();
                imServerDTO.setIp(imNode.getHost()+":"+imNode.getPort());
                imServerDTO.setPath("/chat");
                list.add(imServerDTO);
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<IMSessionDTO> getUserList() {
        return BeanUtil.copyToList(userRepository.getUserList(), IMSessionDTO.class);
    }
}
