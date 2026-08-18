package com.atguigu.order.feign;

import com.atguigu.order.feign.fallback.ProductFeignClientFallback;
import com.atguigu.product.bean.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


/**
 * ClassName: ProductFeignClient
 * Package:com.atguigu.order.feign
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */
@FeignClient(value = "service-product",fallback = ProductFeignClientFallback.class)
public interface ProductFeignClient {

        @GetMapping("/product/{id}")
        Product getProductById(@PathVariable("id") Long id);
}
