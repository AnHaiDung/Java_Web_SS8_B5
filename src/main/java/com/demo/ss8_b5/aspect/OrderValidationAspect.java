package com.demo.ss8_b5.aspect;

import com.demo.ss8_b5.exception.MarginViolationException;
import com.demo.ss8_b5.exception.OrderValidationException;
import com.demo.ss8_b5.model.dto.OrderRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(0)
public class OrderValidationAspect {
    private static final double REFERENCE_PRICE = 100.0;
    private static final double MAX_PRICE_DEVIATION = 0.07;

    @Before("execution(* com.demo.ss8_b5.service.PlaceOrderService.placeOrder(..))")
    public void validateOrder(JoinPoint joinPoint) {
        OrderRequest request = (OrderRequest) joinPoint.getArgs()[0];
        String username = (String) joinPoint.getArgs()[1];

        if (username == null || username.isBlank()) {
            throw new OrderValidationException("Thiếu header X-User");
        }

        if (!request.getStockCode().matches("^[A-Z]{3}$")) {
            throw new OrderValidationException("Mã chứng khoán phải gồm đúng 3 chữ cái in hoa");
        }

        if (request.getQuantity() % 100 != 0) {
            throw new OrderValidationException("Số lượng đặt lệnh phải là bội số của 100");
        }

        String orderType = request.getOrderType().toUpperCase();
        if (!orderType.equals("BUY") && !orderType.equals("SELL")) {
            throw new OrderValidationException("Loại lệnh phải là BUY hoặc SELL");
        }

        double deviation = Math.abs(request.getPrice() - REFERENCE_PRICE) / REFERENCE_PRICE;
        if (orderType.equals("BUY") && deviation > MAX_PRICE_DEVIATION) {
            throw new MarginViolationException("Giá mua không được lệch quá 7% so với giá tham chiếu 100.0");
        }
    }
}
