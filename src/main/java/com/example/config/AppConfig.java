package com.example.config;

import com.example.db.DatebaseConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;


    @Configuration
    @ComponentScan("com.example")
    public class AppConfig {
        @Bean(initMethod = "init" , destroyMethod = "cleanup")
        public DatebaseConnection dbConnection(){
        return new DatebaseConnection();
        }
}
