package com.atguigu.order.exception;

import com.alibaba.csp.sentinel.adapter.spring.webmvc_v6x.callback.BlockExceptionHandler;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.atguigu.common.R;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.PrintWriter;

/**
 * ClassName: MyBlockExceptionHandler
 * Package:com.atguigu.order.exception
 * Description:
 *
 * @version 1.0
 * @Author 方翔
 * @Create S{DATE} S{TIME)*
 */
@Component
public class MyBlockExceptionHandler implements BlockExceptionHandler{
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse reponse,
                       String resourceName, BlockException e) throws Exception {
        reponse.setContentType("application/json;charset=utf-8");


        PrintWriter writer = reponse.getWriter();


        R error = R.error(500,"被sentinel限制了，原因："+e.getClass());

        String json = objectMapper.writeValueAsString(error);

        writer.write(json);

        writer.flush();
        writer.close();
    }
}
