package com.atguigu.product.service;

import com.atguigu.product.bean.Product;

/**
 * ClassName: ProductService
 * Package:com.atguigu.product.service
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */
public interface ProductService {
    Product getProductByID(Long productId);
}
