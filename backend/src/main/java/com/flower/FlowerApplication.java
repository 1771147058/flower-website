package com.flower;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 花卉科普网站启动类
 */
@SpringBootApplication
@MapperScan("com.flower.mapper")
public class FlowerApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlowerApplication.class, args);
        System.out.println("==========================================");
        System.out.println("花卉科普网站启动成功！");
        System.out.println("API文档地址: http://localhost:8080/doc.html");
        System.out.println("==========================================");
    }
}
