package com.notification_service.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.notification_service.model.OrderModel;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
    @KafkaListener(topics = "orders", groupId = "notification-group")
    public void consumeOrder(String orderJson) {
        try {
            var mapper = new ObjectMapper();
            var result = mapper.readValue(orderJson, OrderModel.class);
            System.out.println("📦 Received order event");
            System.out.println("📦 Order name: " + result.getOrderName());
            System.out.println("📦 Order price: " + result.getOrderPrice());
            System.out.println("📨 Sending confirmation email for order...");
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}
