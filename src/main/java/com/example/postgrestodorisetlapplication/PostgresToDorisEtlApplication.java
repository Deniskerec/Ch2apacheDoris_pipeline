package com.example.postgrestodorisetlapplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class PostgresToDorisEtlApplication {

    public static void main(String[] args) {
        SpringApplication.run(PostgresToDorisEtlApplication.class, args);
        System.out.println("===============================================");
        System.out.println("🚀 PostgreSQL to Doris ETL Started!");
        System.out.println("===============================================");
    }
}