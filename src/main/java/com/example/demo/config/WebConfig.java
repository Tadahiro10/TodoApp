package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{
	@Override
	public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**") // /api/ 配下のパスすべてを対象
            .allowedOrigins("http://localhost:3000") // 許可するオリジン (React側のアドレス)
            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 許可するHTTPメソッド
            .allowCredentials(false); // クッキーなどの認証情報を許可(ログイン情報などを許可するときはtrueにしたらいい)
    }
}
