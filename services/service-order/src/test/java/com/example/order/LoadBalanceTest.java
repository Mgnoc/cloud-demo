package com.example.order;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

@SpringBootTest
public class LoadBalanceTest {

    @Autowired
    LoadBalancerClient loadBalancerClient;


    @Test
    void Test(){
        ServiceInstance choose=loadBalancerClient.choose("service-product");
        System.out.println("choose="+choose.getHost()+":"+choose.getPort());
        choose=loadBalancerClient.choose("service-product");
        System.out.println("choose="+choose.getHost()+":"+choose.getPort());
        choose=loadBalancerClient.choose("service-product");
        System.out.println("choose="+choose.getHost()+":"+choose.getPort());
        choose=loadBalancerClient.choose("service-product");
        System.out.println("choose="+choose.getHost()+":"+choose.getPort());
        choose=loadBalancerClient.choose("service-product");
    }
}
