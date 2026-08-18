package com.atguigu.product.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * ClassName: ProductServiceConfig
 * Package:com.atguigu.product.config
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */

@Configuration
public class ProductServiceConfig {


    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
