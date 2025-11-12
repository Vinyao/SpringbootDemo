package com.vinyao.service.impl;

import cn.hutool.core.io.FileTypeUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import com.vinyao.service.AppUploadService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.web.multipart.MultipartFile;
import sun.net.www.content.image.jpeg;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class AppUploadServiceImpl implements AppUploadService {
    @Value("${file-upload.path}")
    private String UPLOAD_PATH;
    // 定义图片保存路径
//    private static final String UPLOAD_PATH = "uploads/";

    @Override
    public List<String> upload(MultipartFile[] files, float scale, float quality) throws IOException {
        for (MultipartFile file : files) {
            // 检查类型
            String type = FileTypeUtil.getType(file.getInputStream());
            Assert.isTrue(!file.isEmpty(), "图片错误");
            Assert.isTrue(Arrays.asList("png", "jpg", "jpeg").contains(type.toLowerCase()), "不支持图片类型");
            //       Assert.isTrue(file.getSize() < 8 * 1024, "图片大小超出限制");
        }
        List<String> fileUrls = new ArrayList<>();

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                // 生成唯一文件名
                String originalFilename = file.getOriginalFilename();
                String extName = FileUtil.extName(originalFilename);
                String fileName = IdUtil.fastSimpleUUID() + "." + extName;

                // 创建目标文件
                File destFile = new File(UPLOAD_PATH + fileName);

                // 如果需要压缩处理
                if (scale < 1.0f || quality < 1.0f) {
                    // 压缩图片并保存
                    compressAndSaveImage(file, destFile, scale, quality);
                } else {
                    // 直接保存原图
                    file.transferTo(destFile);
                }

                // 添加访问URL到结果列表
                fileUrls.add("/" + UPLOAD_PATH + fileName);
            }
        }

        return fileUrls;
    }

    /**
     * 压缩并保存图片
     */
    private void compressAndSaveImage(MultipartFile file, File destFile, float scale, float quality) throws IOException {
        // 读取原始图片
        BufferedImage originalImage = ImageIO.read(file.getInputStream());

        // 计算新尺寸
        int newWidth = (int) (originalImage.getWidth() * scale);
        int newHeight = (int) (originalImage.getHeight() * scale);

        // 创建缩放后的图片
        Image scaledImage = originalImage.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
        BufferedImage bufferedImage = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = bufferedImage.createGraphics();
        g2d.drawImage(scaledImage, 0, 0, null);
        g2d.dispose();

        // 获取文件扩展名
        String extName = FileUtil.extName(destFile.getName()).toLowerCase();

        // 保存图片
        if ("png".equals(extName)) {
            ImageIO.write(bufferedImage, "png", destFile);
        } else if ( " jpeg ".equals(extName)) {
            ImageIO.write(bufferedImage, "jpeg", destFile);
        }else {
            // 对于JPEG格式可以设置质量
            ImageIO.write(bufferedImage, "jpg", destFile);
        }
    }
}
