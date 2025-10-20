package com.zombie.business.api;

import com.zombie.business.chat.api.IServerInfo;
import com.zombie.business.chat.api.entity.IMServerDTO;
import com.zombie.business.chat.api.entity.IMSessionDTO;
import com.zombie.business.chat.domain.http.ServerInfoService;
import com.zombie.business.resp.CommonResponse;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 服务器调配
 *
 * @author XiePeiXun
 * @since 2025/10/17 14:06
 */
@RestController
@RequestMapping("/server")
@CrossOrigin
public class ServerController{
    @Resource
    private IServerInfo serverInfo;

    @GetMapping("/list")
    public CommonResponse<List<IMServerDTO>> getServerList() {
        return CommonResponse.success(serverInfo.getServerList());
    }

    @GetMapping("/userList")
    public CommonResponse<List<IMSessionDTO>> getUserList() {
        return CommonResponse.success(serverInfo.getUserList());
    }
}
