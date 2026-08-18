package com.atguigu.order.service;

import com.atguigu.order.bean.Order;

/**
 * ClassName: OrderService
 * Package:com.atguigu.order.service
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */
public interface OrderService {

    Order createOrder(Long productId, Long userId);
}
