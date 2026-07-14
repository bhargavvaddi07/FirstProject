package com.flmfoods;

import java.util.concurrent.TimeUnit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;

import com.github.benmanes.caffeine.cache.Caffeine;

@SpringBootApplication
@EnableCaching
public class OrderManagementApplication {
	
	@Bean
	public CacheManager getCacheManager() {
		CaffeineCacheManager cm=new CaffeineCacheManager();
		cm.setCaffeine(Caffeine.newBuilder().maximumSize(100).expireAfterWrite(2,TimeUnit.MINUTES));
		return cm;
	}

	public static void main(String[] args) {
		SpringApplication.run(OrderManagementApplication.class, args);
	}

}
