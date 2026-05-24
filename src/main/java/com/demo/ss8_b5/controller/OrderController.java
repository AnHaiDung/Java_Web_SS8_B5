package com.demo.ss8_b5.controller;

import com.demo.ss8_b5.model.dto.OrderRequest;
import com.demo.ss8_b5.model.entity.StockOrder;
import com.demo.ss8_b5.service.PlaceOrderService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@AllArgsConstructor
public class OrderController {
    private final PlaceOrderService placeOrderService;

    @PostMapping("/place")
    public ResponseEntity<StockOrder> placeOrder(
            @RequestHeader("X-User") String username,
            @Valid @RequestBody OrderRequest request
    ) {
        StockOrder stockOrder = placeOrderService.placeOrder(request, username);
        return ResponseEntity.ok(stockOrder);
    }
}
