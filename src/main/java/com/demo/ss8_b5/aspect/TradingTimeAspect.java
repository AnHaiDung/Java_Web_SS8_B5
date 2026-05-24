package com.demo.ss8_b5.aspect;

import com.demo.ss8_b5.exception.MarketClosedException;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Aspect
@Component
@Order(2)
public class TradingTimeAspect {
    @Value("${market.close-time:15:00}")
    private String marketCloseTime;

    @Before("execution(* com.demo.ss8_b5.service.PlaceOrderService.placeOrder(..))")
    public void checkTradingTime() {
        LocalTime closeTime = LocalTime.parse(marketCloseTime);
        if (!LocalTime.now().isBefore(closeTime)) {
            throw new MarketClosedException("Thị trường đã đóng cửa sau " + closeTime);
        }
    }
}
