package com.atguigu.order.bean;

import com.atguigu.product.bean.Product;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * ClassName: Order
 * Package:com.atguigu.order.bean
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */
@Data
public class Order {
    private Long id;
    private BigDecimal totalAmount;
    private Long userId;
    private String nickName;
    private String address;
    private List<Product> productList;

}
