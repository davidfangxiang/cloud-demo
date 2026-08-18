package com.atguigu.product.service.impl;
import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

import com.atguigu.product.bean.Product;
import com.atguigu.product.service.ProductService;
import org.springframework.stereotype.Service;

/**
 * ClassName: ProductServiceImpl
 * Package:com.atguigu.product.service.impl
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */
@Service
public class ProductServiceImpl implements ProductService {

    @Override
    public Product getProductByID(Long productId) {
        Product product = new Product();
        product.setId(productId);
        product.setPrice(new BigDecimal("99"));
        product.setProductName("苹果-"+productId);
        product.setNum(2);

//        try {
//            TimeUnit.SECONDS.sleep(100);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }

        return product;
    }
}
