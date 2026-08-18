package com.atguigu.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * ClassName: ProductMainApplication
 * Package:com.atguigu.product
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ProductMainApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductMainApplication.class, args);
    }
}
