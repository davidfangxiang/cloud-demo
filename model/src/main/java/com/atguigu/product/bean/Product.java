package com.atguigu.product.bean;

import lombok.Data;

import java.math.BigDecimal;

/**
 * ClassName: Product
 * Package:com.atguigu.product.bean
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */
@Data
public class Product {
        private Long id;
        private BigDecimal price;
        private String productName;
        private int num;
}
