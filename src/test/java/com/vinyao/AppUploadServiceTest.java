package com.vinyao;

import com.vinyao.service.AppUploadService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AppUploadServiceTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AppUploadService appUploadService;

    @Test
    void testUpload() throws Exception {
        // 准备测试文件
        MockMultipartFile file = new MockMultipartFile(
                "files",
                "test.jpg",
                "image/jpeg",
                "test image content".getBytes()
        );

        // 模拟服务返回
        when(appUploadService.upload(any(MultipartFile[].class), anyFloat(), anyFloat()))
                .thenReturn(Arrays.asList("/uploads/test123.jpg"));

        // 执行测试
        mockMvc.perform(multipart("/upload")
                        .file(file)
                        .param("scale", "0.8")
                        .param("quality", "0.9"))
                .andExpect(status().isOk());
    }
}
