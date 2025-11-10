package com.example.demo;

import java.sql.Connection;

import javax.sql.DataSource;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;


import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.demo"})
@EntityScan(basePackages = "com.example.demo.Entity")
@EnableJpaRepositories(basePackages = "com.example.demo.Repositories")
public class Test1Application {

	public static void main(String[] args) {
		SpringApplication.run(Test1Application.class, args);
	}
	
//	@EventListener
//    public void handleContextRefresh(ContextRefreshedEvent event) {
//        Environment env = event.getApplicationContext().getEnvironment();
//        String url = env.getProperty("spring.datasource.url");
//        System.out.println("DEBUG: DB URL = " + url);
//    }
//    
//    @Bean
//    public CommandLineRunner testConnection(DataSource dataSource) {
//        return args -> {
//            System.out.println("✅ DataSource available: " + dataSource);
//            try (Connection conn = dataSource.getConnection()) {
//                System.out.println("✅ Successfully connected to: " + 
//                    conn.getMetaData().getDatabaseProductName());
//            }
//        };
//    }
}
