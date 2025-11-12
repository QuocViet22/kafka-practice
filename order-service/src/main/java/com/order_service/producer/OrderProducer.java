package com.order_service.producer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.order_service.model.OrderModel;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private static final String TOPIC = "orders";

    public OrderProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrderEvent(OrderModel orderJson) {
        try {
            var mapper = new ObjectMapper();
            var data = mapper.writeValueAsString(orderJson);
            kafkaTemplate.send(TOPIC, data);
            System.out.println("✅ Sent order event: " + data);
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}
