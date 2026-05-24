package com.demo.ss8_b5.aspect;

import com.demo.ss8_b5.model.dto.OrderRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {
    @Before("execution(* com.demo.ss8_b5.service.PlaceOrderService.placeOrder(..))")
    public void logOrder(JoinPoint joinPoint) {
        OrderRequest request = (OrderRequest) joinPoint.getArgs()[0];
        String username = (String) joinPoint.getArgs()[1];

        System.out.printf("Nhận lệnh từ người dùng %s: mã chứng khoán=%s, số lượng=%d, giá=%.2f, loại lệnh=%s%n",
                username,
                request.getStockCode(),
                request.getQuantity(),
                request.getPrice(),
                request.getOrderType());
    }
}
