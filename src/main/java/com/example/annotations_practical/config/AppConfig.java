package com.example.annotations_practical.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages ={"outSidePackage", "job_swith_ai"})
//@ComponentScan(basePackages = "job_swith_ai")
public class AppConfig {
}
