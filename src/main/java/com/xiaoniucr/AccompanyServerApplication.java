package com.xiaoniucr;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * 启动类
 */
@MapperScan("com.xiaoniucr.mapper")
@EnableTransactionManagement
@SpringBootApplication
public class AccompanyServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccompanyServerApplication.class, args);
    }

}
