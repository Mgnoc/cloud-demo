package com.example.order.service.impl;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import com.example.order.bean.Order;
import com.example.order.service.OrderService;

import com.example.product.bean.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    DiscoveryClient discoveryClient;

    @Autowired
    RestTemplate restTemplate;

    @Autowired//一定导入spring-cloud-stater-loadbalancer
    LoadBalancerClient loadBalancerClient;


    @Override
    public Order createOrder(Long productId, Long userId) {

        Product product = getProductFromRemoteWithBalanceAnnotation(productId);
        Order order = new Order();
        order.setId(1L);
        //TODD 总金额

        order.setTotalAmount(product.getPrice().multiply(new BigDecimal(product.getNum())));
        order.setUserId(0L);
        order.setNickname("小吴");
        order.setAddress("江岸");
        //TODD 远程查询商品列表
        order.setProductList(Arrays.asList(product));

        return order;
    }


    //进阶1:进行远程调用
    private Product getProductFromRemote(Long productId){
        //1、获取到商品服务所在的所有机器IP+port
        List<ServiceInstance> instances = discoveryClient.getInstances("service-product");
        ServiceInstance instance = instances.get(0);
        //远程URL
        String url="http://"+instance.getHost()+":"+instance.getPort()+"/product/"+productId;
        log.info("远程请求:{}",url);
        //2、给远程发送请求
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }


    //进阶2:完成负载均衡发送请求
    private Product getProductFromRemoteWithBalance(Long productId){
        //1、获取到商品服务所在的所有机器IP+port
        ServiceInstance instance = loadBalancerClient.choose("service-product");
        //远程URL
        String url="http://"+instance.getHost()+":"+instance.getPort()+"/product/"+productId;
        log.info("远程请求:{}",url);
        //2、给远程发送请求
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }

    //进阶3:基于注解的负载均衡发送请求
    private Product getProductFromRemoteWithBalanceAnnotation(Long productId){

        String url="http://service-product/product/"+productId;
        //2、给远程发送请求
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }





}
