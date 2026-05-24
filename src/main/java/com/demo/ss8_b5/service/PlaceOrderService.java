package com.demo.ss8_b5.service;

import com.demo.ss8_b5.model.dto.OrderRequest;
import com.demo.ss8_b5.model.entity.StockOrder;
import com.demo.ss8_b5.repository.StockOrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class PlaceOrderService {
    private final StockOrderRepository stockOrderRepository;

    @Transactional
    public StockOrder placeOrder(OrderRequest request, String username) {
        StockOrder order = new StockOrder();
        order.setStockCode(request.getStockCode());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());
        order.setOrderType(request.getOrderType().toUpperCase());
        order.setUsername(username);
        order.setCreatedAt(LocalDateTime.now());

        return stockOrderRepository.save(order);
    }
}
