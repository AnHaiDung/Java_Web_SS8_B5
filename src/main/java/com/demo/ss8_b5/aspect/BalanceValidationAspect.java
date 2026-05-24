package com.demo.ss8_b5.aspect;

import com.demo.ss8_b5.exception.InsufficientFundsException;
import com.demo.ss8_b5.model.dto.OrderRequest;
import com.demo.ss8_b5.model.entity.AccountBalance;
import com.demo.ss8_b5.repository.AccountBalanceRepository;
import lombok.AllArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
@AllArgsConstructor
public class BalanceValidationAspect {
    private final AccountBalanceRepository accountBalanceRepository;

    @Before("execution(* com.demo.ss8_b5.service.PlaceOrderService.placeOrder(..))")
    public void checkBalance(JoinPoint joinPoint) {
        OrderRequest request = (OrderRequest) joinPoint.getArgs()[0];
        String username = (String) joinPoint.getArgs()[1];

        AccountBalance accountBalance = accountBalanceRepository.findByUsername(username)
                .orElseThrow(() -> new InsufficientFundsException("Không tìm thấy tài khoản của người dùng: " + username));

        double requiredAmount = request.getQuantity() * request.getPrice();
        if (accountBalance.getBalance() < requiredAmount) {
            throw new InsufficientFundsException("Số dư không đủ. Cần: " + requiredAmount + ", số dư hiện có: " + accountBalance.getBalance());
        }
    }
}
