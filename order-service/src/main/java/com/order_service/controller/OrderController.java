package com.order_service.controller;

import com.order_service.model.OrderModel;
import com.order_service.producer.OrderProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping
    public String createOrder(@RequestBody OrderModel orderJson) {
        orderProducer.sendOrderEvent(orderJson);
        return "Order event sent!";
    }
}
