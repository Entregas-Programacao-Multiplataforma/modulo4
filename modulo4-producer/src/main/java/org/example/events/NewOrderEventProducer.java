package org.example.events;

import org.example.dto.OrderDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class NewOrderEventProducer {
    @Value("${spring.kafka.topic}")
    private String topic;
    private final KafkaTemplate<String, OrderDto> kafkaTemplate;

    public NewOrderEventProducer(KafkaTemplate<String, OrderDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public String sendNewOrderEvent(OrderDto orderDto) {
        var messageId = UUID.randomUUID().toString();
        kafkaTemplate.send(topic, messageId, orderDto);
        return messageId;
    }
}
