package com.example.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
	@Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // http://localhost:8080/images/xxx.jpg でアクセスできるようにする
        registry.addResourceHandler("/images/**")
                // 末尾に必ずスラッシュを入れる。
                .addResourceLocations("file:/Users/koto/Documents/images/"); 
    }
}
