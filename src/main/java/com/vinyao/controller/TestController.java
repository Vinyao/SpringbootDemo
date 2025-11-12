package com.vinyao.controller;

import com.vinyao.common.exception.HubException;
import com.vinyao.entity.SysUser;
import com.vinyao.service.SysUserService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
public class TestController {
    @Resource
    SysUserService sysUserService;
    @RequestMapping("/test")
    public Object test() {
//        throw new HubException("自定义异常test");
//        sysUserService.save(new SysUser());
        return sysUserService.list();
    }

    @PostMapping("/save")
    public Object save(@Validated @RequestBody SysUser sysUser) {
//        throw new HubException("自定义异常test");
        return sysUser.toString();
    }
}
