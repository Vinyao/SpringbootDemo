package com.vinyao;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootDemoApplication {
    public static void main(String[] args) {
        System.out.println("启动成功！！！");
        SpringApplication.run(SpringbootDemoApplication.class, args);
    }
}
