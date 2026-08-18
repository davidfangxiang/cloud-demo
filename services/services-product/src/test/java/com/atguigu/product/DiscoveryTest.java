package com.atguigu.product;

import com.alibaba.cloud.nacos.discovery.NacosServiceDiscovery;
import com.alibaba.nacos.api.exception.NacosException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.List;

/**
 * ClassName: DiscoveryTest
 * Package:com.atguigu.product
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */
@SpringBootTest
public class DiscoveryTest {

    @Autowired
    DiscoveryClient discoveryClient;

    @Autowired
    NacosServiceDiscovery nacosServiceDiscovery;


    @Test
    void nacosDiscoveryTest() throws NacosException {
        for(String service : nacosServiceDiscovery.getServices()){
            System.out.println("service:" + service);
            List<ServiceInstance> instances = nacosServiceDiscovery.getInstances(service);
            for(ServiceInstance instance : instances){
                System.out.println("ip:" + instance.getHost()+";port:"+instance.getPort());
            }
        }
    }

    @Test
    void discoveryClientTest(){
        for(String service : discoveryClient.getServices()){
            System.out.println("service:" + service);
            List<ServiceInstance> instances = discoveryClient.getInstances(service);
            for(ServiceInstance instance : instances){
                System.out.println("ip:" + instance.getHost()+";port:"+instance.getPort());
            }
        }
    }
}
