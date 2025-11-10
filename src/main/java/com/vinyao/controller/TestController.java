package com.vinyao.controller;

import com.vinyao.service.SysUserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
public class TestController {
    @Resource
    SysUserService sysUserService;
    @RequestMapping("/test")
    public Object test() {
        return sysUserService.list();
    }
}
