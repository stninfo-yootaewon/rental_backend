package com.project.itam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;

// 시큐리티 기본 로그인 계정 안 쓰려고 제외
@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class ItamApplication {

	public static void main(String[] args) {
		SpringApplication.run(ItamApplication.class, args);
	}

}
