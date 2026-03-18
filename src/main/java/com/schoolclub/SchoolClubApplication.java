package com.schoolclub;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.schoolclub.mapper")
public class SchoolClubApplication {
    public static void main(String[] args) {
        SpringApplication.run(SchoolClubApplication.class, args);
    }
}
