package com.vinyao.controller;

import com.vinyao.common.exception.HubException;
import com.vinyao.entity.SysUser;
import com.vinyao.service.AppUploadService;
import com.vinyao.service.SysUserService;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.List;

@RestController
public class TestController {
    @Resource
    SysUserService sysUserService;
    @Resource
    AppUploadService appUploadService;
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

    @PostMapping(value = "/upload")
    public Object upload(@RequestParam("pics") MultipartFile[] pics) throws IOException {
        List<String> urls = appUploadService.upload(pics, 0.5f, 0.5f);
        return urls;
    }
}
