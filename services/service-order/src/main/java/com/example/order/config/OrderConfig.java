package com.example.order.config;


import com.example.order.service.OrderService;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class OrderConfig {

    @LoadBalanced//注解式负载均衡
    @Bean
    RestTemplate restTemplate() {
       return new RestTemplate();
    }

}
