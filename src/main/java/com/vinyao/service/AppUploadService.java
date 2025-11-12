package com.vinyao.service;


import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface AppUploadService {
    /**
     *图片上传
     * @param pics 图片
     * @param scale 缩小比例
     * @param quality 压缩比例
     * @return
     */
    List<String> upload(MultipartFile[] files, float scale, float quality) throws IOException;
}
