package com.atguigu.product.controller;
import com.atguigu.product.bean.Product;
import com.atguigu.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


/**
 * ClassName: ProductController
 * Package:com.atguigu.product.controller
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */
@RestController
public class ProductController {

    @Autowired
    ProductService productService;

    //查询商品
    @GetMapping("/product/{id}")
    public Product getProduct(@PathVariable("id") Long productId){
        System.out.println("hellogit33322222");
        System.out.println("hellogit6666");
        System.out.println("hellogit755555557");
        Product product = productService.getProductByID(productId);

        return  product;
    }
}
